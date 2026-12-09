package com.lagradost.cloudstream3.desktop.utils

object DesktopStrings {
    // Dock & Navigation
    const val HOME = "Ana Sayfa"
    const val SEARCH = "Ara"
    const val LIBRARY = "Kütüphane"
    const val EXTENSIONS = "Eklentiler"
    const val SETTINGS = "Ayarlar"

    // Home Screen
    const val NO_PROVIDERS_FOUND = "Kaynak bulunamadı"
    const val PLEASE_INSTALL_PLUGINS = "Eklentiler sekmesinden birkaç eklenti kur."
    const val GO_TO_EXTENSIONS = "Eklentilere git"

    // Extensions Screen
    const val INSTALLED = "Kurulu"
    const val BROWSE = "Göz at"
    const val ADD_REPOSITORY = "Depo ekle"
    const val REPOSITORY_URL = "Depo adresi"
    const val REPOSITORY_NAME = "Depo adı (isteğe bağlı)"
    const val ADD = "Ekle"
    const val CANCEL = "Vazgeç"
    const val NO_EXTENSIONS_INSTALLED = "Kurulu eklenti yok"

    // Updates
    const val UPDATES = "Güncellemeler"
    const val NO_UPDATES = "Yeni güncelleme yok"
    const val PLUGIN_UPDATED = "güncellendi:"
    const val PLUGIN_INSTALLED = "kuruldu"

    // Details
    const val WATCH_TRAILER = "Fragmanı izle"
    const val MORE_INFO = "Daha fazla bilgi"
}

object DeveloperModeManager {
    private const val KEY = "developer_mode_enabled"

    private val _isEnabled = androidx.compose.runtime.mutableStateOf(
        com.lagradost.common.storage.DesktopDataStore.getKey<Boolean>(KEY) ?: true,
    )
    val isEnabled: Boolean get() = true

    fun setEnabled(enabled: Boolean) {
        _isEnabled.value = enabled
        com.lagradost.common.storage.DesktopDataStore.setKey(KEY, enabled)
    }

    fun toggle() {
        setEnabled(!isEnabled)
    }
}
