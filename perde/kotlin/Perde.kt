// SPDX-License-Identifier: GPL-3.0-or-later
// Perde Stream Desktop eklemeleri (perde/uygula.py bu dosyayı kaynak ağacına kopyalar):
//   - Karışık ana sayfa: her açılışta ana sayfası olan kaynaklardan rastgele birkaçı;
//   - Dene ve kur: bir deponun kurulmamış eklentilerini kurar, test eder, çalışmayanları kaldırır;
//   - Çalışmayanları kaldır: testten hiçbir kaynağı geçemeyen eklentileri kaldırır.
// Çalışmadığı görülen eklentiler sürümüyle hatırlanır; "Dene ve kur" onları bir daha denemez.
package com.lagradost.cloudstream3.desktop.perde

import com.lagradost.cloudstream3.APIHolder
import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.desktop.repo.ActiveProviderRepository
import com.lagradost.cloudstream3.desktop.ui.components.AppToastManager
import com.lagradost.cloudstream3.desktop.ui.screens.extensions.ExtensionsViewModel
import com.lagradost.cloudstream3.desktop.ui.screens.extensions.LocalPlugin
import com.lagradost.cloudstream3.desktop.ui.screens.extensions.contract.ExtensionsUiEvent
import com.lagradost.cloudstream3.desktop.ui.screens.settings.SettingsSession
import com.lagradost.cloudstream3.desktop.ui.screens.settings.contract.SettingsUiEvent
import com.lagradost.cloudstream3.desktop.repo.SitePlugin
import com.lagradost.common.logging.AppLogger
import com.lagradost.common.storage.DesktopDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

object Perde {
    private const val KARISIK_KEY = "perde_karisik"
    private const val FAILED_KEY = "perde_calismayan"
    const val KARISIK_SAYI = 8

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    /** Uygulama boyunca tek eklenti ekranı modeli (ScreenComponents oluşturunca buraya yazar). */
    @Volatile
    var extensions: ExtensionsViewModel? = null

    private fun extensionsModel(): ExtensionsViewModel =
        extensions ?: ExtensionsViewModel().also { extensions = it }

    // ---- Karışık ana sayfa ------------------------------------------------------------------------

    @Volatile
    private var karisikYapildi = false
    private var karisikIs: Job? = null
    private const val SON_KEY = "perde_karisik_son"

    val karisikAcik: Boolean get() = DesktopDataStore.getKey<Boolean>(KARISIK_KEY) != false

    /**
     * Ana sayfa açılınca bir kez (uygulama başına): Karışık açıksa rastgele kaynaklar seçilir.
     * Eklentiler açılışta tek tek yüklendiği için liste 4 sn durulunca seçilir; yoksa hep ilk yüklenen
     * birkaç kaynak gelirdi.
     */
    fun karisikIlkAcilis(providers: List<MainAPI>) {
        if (karisikYapildi || providers.isEmpty() || !karisikAcik) return
        karisikIs?.cancel()
        karisikIs = scope.launch {
            delay(4000)
            if (karisikYapildi) return@launch
            karisikYapildi = true
            karisikSec(ActiveProviderRepository.allRealProviders.value.ifEmpty { providers })
        }
    }

    /** Rastgele kaynaklar; son seçilenler (ve [haric]) mümkünse tekrar gelmez. */
    fun karisikSec(providers: List<MainAPI>, haric: Set<String> = emptySet()): List<String> {
        val adaylar = providers.filter { it.hasMainPage && it.mainPage.isNotEmpty() }
            .map { ActiveProviderRepository.getProviderKey(it) to it }
        if (adaylar.isEmpty()) return emptyList()
        val son = (DesktopDataStore.getKey<List<String>>(SON_KEY) ?: emptyList()).toSet() + haric
        val yeni = adaylar.filter { it.first !in son }.shuffled()
        val eski = adaylar.filter { it.first in son }.shuffled()
        val secilen = (yeni + eski).take(KARISIK_SAYI).map { it.first }
        // Son gösterilenleri hatırla: kaynakların yarısından fazlasını tutma ki seçecek kalsın.
        val tut = (adaylar.size / 2).coerceAtLeast(KARISIK_SAYI).coerceAtMost(60)
        val gecmis = (secilen + (DesktopDataStore.getKey<List<String>>(SON_KEY) ?: emptyList())).distinct().take(tut)
        DesktopDataStore.setKey(SON_KEY, gecmis)
        DesktopDataStore.setKey(KARISIK_KEY, true)
        ActiveProviderRepository.setActiveProviders(secilen)
        return secilen
    }

    /** Keşfet: şu an gösterilenlerden başka rastgele kaynaklar. */
    fun kesfet() {
        val simdiki = ActiveProviderRepository.activeProviderKeys.value.toSet()
        val secilen = karisikSec(ActiveProviderRepository.allRealProviders.value, simdiki)
        if (secilen.isEmpty()) {
            AppToastManager.showError("Ana sayfası olan kaynak yok. Eklentiler'den kaynak kur.")
        } else {
            val adlar = ActiveProviderRepository.allRealProviders.value
                .filter { ActiveProviderRepository.getProviderKey(it) in secilen }.map { it.name }
            AppToastManager.showSuccess("Keşfet: " + adlar.joinToString(", "), 4000L)
        }
    }

    /** Kullanıcı kaynakları elle seçince Karışık kapanır (seçimi korunur). */
    fun karisikKapat() {
        DesktopDataStore.setKey(KARISIK_KEY, false)
    }

    // ---- Çalışmayan eklentiler --------------------------------------------------------------------

    private fun failedEntry(internalName: String, version: Int) = "${internalName.lowercase()}@$version"

    fun calismadi(internalName: String, version: Int): Boolean =
        failedEntry(internalName, version) in (DesktopDataStore.getKey<Set<String>>(FAILED_KEY) ?: emptySet())

    private fun calismadiIsaretle(plugins: List<LocalPlugin>) {
        val set = (DesktopDataStore.getKey<Set<String>>(FAILED_KEY) ?: emptySet()).toMutableSet()
        plugins.forEach { set += failedEntry(it.internalName, it.version) }
        DesktopDataStore.setKey(FAILED_KEY, set)
    }

    private fun providersOf(plugin: LocalPlugin): List<MainAPI> = APIHolder.allProviders.filter { p ->
        p.sourcePlugin?.equals(plugin.file.absolutePath, ignoreCase = true) == true ||
            p.sourcePlugin?.equals(runCatching { plugin.file.canonicalPath }.getOrNull(), ignoreCase = true) == true
    }

    /**
     * Test sonuçlarına göre çalışmayan eklentiler: kaynaklarından en az biri test edilmiş ve hiçbiri geçmemiş.
     * [sadece] verilirse yalnızca o eklentilere (internalName) bakılır; onlarda kaynağı hiç yüklenmeyen de sayılır.
     */
    fun calismayanlar(sonuclar: Map<String, Boolean>, sadece: Set<String>? = null): List<LocalPlugin> {
        val installed = extensionsModel().uiState.value.installedPlugins
        return installed.filter { plugin ->
            if (sadece != null && plugin.internalName.lowercase() !in sadece) return@filter false
            val names = providersOf(plugin).map { it.name }
            if (names.isEmpty()) return@filter sadece != null
            val tested = names.mapNotNull { sonuclar[it] }
            tested.isNotEmpty() && tested.none { it }
        }
    }

    fun kaldir(plugins: List<LocalPlugin>) {
        if (plugins.isEmpty()) return
        calismadiIsaretle(plugins)
        extensionsModel().onEvent(ExtensionsUiEvent.OnUninstallPlugins(plugins))
    }

    /** Kurulu tüm eklentileri test eder, hiçbir kaynağı çalışmayanları kaldırır. */
    fun testEtVeTemizle() {
        if (_durum.value != null) return
        scope.launch {
            try {
                _durum.value = "Test ediliyor…"
                ActiveProviderRepository.refreshProviders()
                val svm = SettingsSession.settingsViewModel
                svm.onEvent(SettingsUiEvent.StartProviderTests)
                delay(1500)
                withTimeoutOrNull(60 * 60_000L) {
                    svm.uiState.first { !it.providerTestState.isRunning && it.providerTestState.currentlyTestingProvider == null }
                }
                val sonuclar = svm.uiState.value.providerTestState.results.mapValues { it.value.success }
                val kotu = calismayanlar(sonuclar)
                kaldir(kotu)
                if (kotu.isEmpty()) AppToastManager.showSuccess("Test bitti: kaldırılacak eklenti yok", 6000L)
                else AppToastManager.showSuccess("Test bitti: ${kotu.size} çalışmayan eklenti kaldırıldı (" + kotu.joinToString(", ") { it.name } + ")", 10000L)
            } catch (t: Throwable) {
                AppLogger.e("Perde: test et ve temizle", t)
                AppToastManager.showError("Test yarıda kaldı: ${t.message ?: t.javaClass.simpleName}")
            } finally {
                _durum.value = null
            }
        }
    }

    // ---- Dene ve kur ------------------------------------------------------------------------------

    private val _durum = MutableStateFlow<String?>(null)

    /** Dene ve kur sürerken gösterilecek yazı (bitince null). */
    val durum: StateFlow<String?> = _durum

    /** Bir deponun kurulmamış ve daha önce çalışmadığı görülmemiş eklentileri. */
    fun denenecekler(repoName: String, plugins: List<SitePlugin>): List<Pair<String, SitePlugin>> {
        val installed = extensionsModel().uiState.value.installedPlugins.map { it.internalName.lowercase() }.toSet()
        return plugins
            .filter { it.internalName.lowercase() !in installed && it.status != 0 && !calismadi(it.internalName, it.version) }
            .map { repoName to it }
    }

    fun deneVeKur(items: List<Pair<String, SitePlugin>>) {
        if (items.isEmpty() || _durum.value != null) return
        val names = items.map { it.second.internalName.lowercase() }.toSet()
        val vm = extensionsModel()
        scope.launch {
            try {
                _durum.value = "Kuruluyor: ${items.size} eklenti…"
                vm.onEvent(ExtensionsUiEvent.OnInstallPlugins(items))
                delay(1500)
                withTimeoutOrNull(30 * 60_000L) {
                    vm.uiState.first { it.installingPlugins.isEmpty() && it.batchInstallProgress == null }
                }
                delay(3000) // kaynaklar yüklensin
                ActiveProviderRepository.refreshProviders()
                _durum.value = "Test ediliyor…"
                val svm = SettingsSession.settingsViewModel
                svm.onEvent(SettingsUiEvent.StartProviderTests)
                delay(1500)
                withTimeoutOrNull(60 * 60_000L) {
                    svm.uiState.first { !it.providerTestState.isRunning && it.providerTestState.currentlyTestingProvider == null }
                }
                val sonuclar = svm.uiState.value.providerTestState.results.mapValues { it.value.success }
                val kotu = calismayanlar(sonuclar, names)
                kaldir(kotu)
                val kalan = names.size - kotu.size
                AppToastManager.showSuccess("Dene ve kur bitti: $kalan eklenti kuruldu, ${kotu.size} çalışmadığı için kaldırıldı", 8000L)
            } catch (t: Throwable) {
                AppLogger.e("Perde: dene ve kur", t)
                AppToastManager.showError("Dene ve kur yarıda kaldı: ${t.message ?: t.javaClass.simpleName}")
            } finally {
                _durum.value = null
            }
        }
    }
}
