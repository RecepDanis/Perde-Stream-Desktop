# SPDX-License-Identifier: GPL-3.0-or-later
"""Perde Stream Desktop: sade menü ve Perde özelliklerinin asıl koda bağlanması.

- Menü (dock): Ana Sayfa, Ara, Keşfet (Kütüphane'nin yerinde: başka rastgele kaynaklar), Eklentiler, Ayarlar.
- Üst çubukta Discord yok; açılış ekranı Perde Stream Desktop; açılışta eklentiler güncellenir.
- Ayarlar: Görünüm, Oynatıcı, Eklentiler, Eklentileri test et, Ağ; altta Güncellemeler ve Hakkında.
- Eklentiler: Manga (Mihon) sekmesi gizli; depo sayfasında "Dene ve kur".
- Ana sayfa: Karışık (perde/kotlin/Perde.kt).
- Test ekranı: "Çalışmayanları kaldır".
Gizlenen bölümlerin kodu yerinde durur (asıl proje güncellenince çakışma az olsun diye)."""
import os, shutil, sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
K = 'desktop-app/src/main/kotlin/com/lagradost/cloudstream3/desktop/'
P = 'com.lagradost.cloudstream3.desktop.perde.Perde'

EDITS = [
    # Eklenti ekranı modeli Perde'ye de verilsin.
    (K + 'ui/navigation/components/ScreenComponents.kt',
     'val viewModel = rootInstanceKeeper.getOrCreate(key = "ExtensionsViewModel") { ExtensionsViewModel() }',
     'val viewModel = rootInstanceKeeper.getOrCreate(key = "ExtensionsViewModel") { ExtensionsViewModel() }.also { %s.extensions = it }' % P),
    # Menü.
    (K + 'ui/components/Dock.kt',
     'dockOrder.filter { it !in dockDisabled }.forEach { itemKey ->',
     'dockOrder.filter { (it !in dockDisabled || it.name == "EXTENSIONS") && it.name !in setOf("EXPLORE", "MANGA", "DOWNLOADS", "HISTORY") }.forEach { itemKey ->'),
    # Ayarlar.
    (K + 'ui/screens/settings/ComposeSettingsScreen.kt',
     '    ABOUT("About", Icons.Outlined.Info),\n',
     '    ABOUT("About", Icons.Outlined.Info),\n    TESTING("Eklentileri test et", Icons.Outlined.FactCheck),\n'),
    (K + 'ui/screens/settings/ComposeSettingsScreen.kt',
     'internal val MAIN_NAV_ITEMS: List<LeafTab> = listOf(\n    LeafTab.APPEARANCE,\n    LeafTab.PLAYER,\n    LeafTab.ACCOUNTS,\n    LeafTab.INTEGRATIONS,\n    LeafTab.EXTENSIONS,\n    LeafTab.NETWORK,\n    LeafTab.DEVELOPER,\n    LeafTab.ADVANCED,\n)',
     'internal val MAIN_NAV_ITEMS: List<LeafTab> = listOf(\n    LeafTab.APPEARANCE,\n    LeafTab.PLAYER,\n    LeafTab.EXTENSIONS,\n    LeafTab.TESTING,\n    LeafTab.NETWORK,\n)'),
    (K + 'ui/screens/settings/ComposeSettingsScreen.kt',
     '                                        LeafTab.ABOUT -> SettingsAboutScreen()\n',
     '                                        LeafTab.ABOUT -> SettingsAboutScreen()\n                                        LeafTab.TESTING -> SettingsTesting(viewModel = settingsViewModel)\n'),
    # Eklentiler: Manga sekmesi yok.
    (K + 'ui/screens/extensions/ExtensionsScreen.kt',
     '            ExtensionEcosystemTabItem("Mihon Manga", Icons.AutoMirrored.Filled.MenuBook),\n', ''),
    # Depo sayfası: Dene ve kur.
    (K + 'ui/screens/extensions/RepositoriesTab.kt',
     '            if (selectedItems.isNotEmpty()) {\n                DesktopOutlinedButton(\n                    onClick = { selectedDetailInternalNames = emptySet() },',
     '            run {\n'
     '                val perdeDurum by %s.durum.collectAsState()\n'
     '                val denenecek = remember(allRepoPlugins, uiState.installedPlugins, perdeDurum) { %s.denenecekler(repo.name, allRepoPlugins) }\n'
     '                DesktopButton(\n'
     '                    onClick = { %s.deneVeKur(denenecek) },\n'
     '                    enabled = perdeDurum == null && denenecek.isNotEmpty() && uiState.batchInstallProgress == null,\n'
     '                    modifier = Modifier.height(40.dp),\n'
     '                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),\n'
     '                ) {\n'
     '                    Text(text = perdeDurum ?: "Dene ve kur (${denenecek.size})", fontSize = 12.sp, fontWeight = FontWeight.Bold)\n'
     '                }\n'
     '            }\n\n'
     '            if (selectedItems.isNotEmpty()) {\n                DesktopOutlinedButton(\n                    onClick = { selectedDetailInternalNames = emptySet() },' % (P, P, P)),
    # Ana sayfa: Karışık.
    (K + 'ui/screens/home/DesktopHomeViewModel.kt',
     '            activeProviderRepository.allRealProviders.collectLatest { realProviders ->\n                updateState { copy(providers = realProviders) }\n',
     '            activeProviderRepository.allRealProviders.collectLatest { realProviders ->\n                updateState { copy(providers = realProviders) }\n                %s.karisikIlkAcilis(realProviders)\n' % P),
    (K + 'ui/screens/home/DesktopHomeViewModel.kt',
     '            is HomeUiEvent.OnToggleProviderActive -> {\n',
     '            is HomeUiEvent.OnToggleProviderActive -> {\n                %s.karisikKapat()\n' % P),
    (K + 'ui/screens/home/DesktopHomeViewModel.kt',
     '            is HomeUiEvent.OnSetSingleProvider -> {\n',
     '            is HomeUiEvent.OnSetSingleProvider -> {\n                %s.karisikKapat()\n' % P),
    (K + 'ui/screens/home/HomeManagementDialog.kt',
     '                    Row(verticalAlignment = Alignment.CenterVertically) {\n                        Text("Enable Multi-Provider Feed"',
     '                    Row(verticalAlignment = Alignment.CenterVertically) {\n'
     '                        com.lagradost.cloudstream3.desktop.ui.components.DesktopButton(\n'
     '                            onClick = { %s.karisikSec(allProviders); onDismissRequest() },\n'
     '                        ) { Text("Karışık (rastgele ${%s.KARISIK_SAYI} kaynak)") }\n'
     '                        Spacer(modifier = Modifier.width(16.dp))\n'
     '                        Text("Enable Multi-Provider Feed"' % (P, P)),
    # Test ekranı: Çalışmayanları kaldır.
    (K + 'ui/screens/settings/SettingsTesting.kt',
     '            if (testState.total > 0) {\n                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {',
     '            if (!testState.isRunning && testState.failed > 0) {\n'
     '                val kotu = remember(testState.results, testState.isRunning) {\n'
     '                    %s.calismayanlar(testState.results.mapValues { it.value.success })\n'
     '                }\n'
     '                var sor by remember { mutableStateOf(false) }\n'
     '                if (kotu.isNotEmpty()) {\n'
     '                    DesktopOutlinedButton(\n'
     '                        onClick = { sor = true },\n'
     '                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),\n'
     '                    ) { Text("Çalışmayanları kaldır (${kotu.size})") }\n'
     '                }\n'
     '                if (sor) {\n'
     '                    AlertDialog(\n'
     '                        onDismissRequest = { sor = false },\n'
     '                        title = { Text("${kotu.size} eklenti kaldırılsın mı?") },\n'
     '                        text = { Text("Testten hiçbir kaynağı geçemeyenler: " + kotu.joinToString(", ") { it.name } + ". Sonra depodan yine kurabilirsin.") },\n'
     '                        confirmButton = { TextButton(onClick = { sor = false; %s.kaldir(kotu) }) { Text("Kaldır") } },\n'
     '                        dismissButton = { TextButton(onClick = { sor = false }) { Text("Vazgeç") } },\n'
     '                    )\n'
     '                }\n'
     '            }\n\n'
     '            if (testState.total > 0) {\n                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {' % (P, P)),

    # Menü: Kütüphane yerine Keşfet (başka rastgele kaynaklar), Eklentiler Türkçe.
    (K + 'ui/components/Dock.kt',
     '                    icon = PremiumIcons.Library,\n                    label = com.lagradost.cloudstream3.desktop.utils.DesktopStrings.LIBRARY,\n                    selected = currentTitle == "Library",',
     '                    icon = PremiumIcons.Explore,\n                    label = "Keşfet",\n                    selected = false,'),
    (K + 'ui/components/Dock.kt',
     '                    onClick = { onNavigate(com.lagradost.cloudstream3.desktop.ui.navigation.Config.Library) },',
     '                    onClick = { %s.kesfet(); if (currentTitle != "Home") onNavigate(com.lagradost.cloudstream3.desktop.ui.navigation.Config.Home) },' % P),
    (K + 'ui/components/Dock.kt',
     '                    label = "Extensions",', '                    label = "Eklentiler",'),
    # Üst çubuk: Discord yok; çoklu kaynak yazısı.
    (K + 'ui/components/TopBar.kt', '                    TopBarDiscordButton()\n', ''),
    (K + 'ui/components/WindowControlsPill.kt',
     'activeProviders.size > 1 -> "Multi-Provider"',
     'activeProviders.size > 1 -> if (%s.karisikAcik) "Karışık" else "Çoklu kaynak"' % P),
    # Açılış ekranı.
    (K + 'ui/components/AppStartupSplashScreen.kt', '"C L O U D S T R E A M"', '"P E R D E   S T R E A M"'),
    (K + 'ui/components/AppStartupSplashScreen.kt', '"U N O F F I C I A L   D E S K T O P"', '"D E S K T O P"'),
    # Açılışta eklentiler güncellensin (40 sn ve 4 saat bekleme yerine).
    (K + 'Main.kt', 'kotlinx.coroutines.delay(40_000L)', 'kotlinx.coroutines.delay(8_000L)'),
    (K + 'Main.kt',
     'if (initiallyOnline && !com.lagradost.cloudstream3.desktop.init.SafeModeState.isSafeMode.value) {\n                                launchAutoUpdater()',
     'if (initiallyOnline && !com.lagradost.cloudstream3.desktop.init.SafeModeState.isSafeMode.value) {\n                                launchAutoUpdater(force = true)'),
    # Test ekranı: her zaman görünen "Test et ve çalışmayanları kaldır".
    (K + 'ui/screens/settings/SettingsTesting.kt',
     '            // Cancel button — only visible while batch running\n',
     '            run {\n'
     '                val perdeDurum by %s.durum.collectAsState()\n'
     '                DesktopButton(\n'
     '                    onClick = { %s.testEtVeTemizle() },\n'
     '                    enabled = perdeDurum == null && !testState.isRunning,\n'
     '                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),\n'
     '                ) { Text(perdeDurum ?: "Test et, çalışmayanları sil") }\n'
     '            }\n\n'
     '            // Cancel button — only visible while batch running\n' % (P, P)),
    (K + 'ui/screens/extensions/ExtensionsScreen.kt',
     'DesktopTabHeader(title = "Extensions", actions = actionBarContent)',
     'DesktopTabHeader(title = "Eklentiler", actions = actionBarContent)'),
]


def main():
    dst = os.path.join(ROOT, *(K + 'perde').split('/'))
    os.makedirs(dst, exist_ok=True)
    src = os.path.join(ROOT, 'perde', 'kotlin')
    for f in os.listdir(src):
        shutil.copyfile(os.path.join(src, f), os.path.join(dst, f))
    bad = 0
    for rel, old, new in EDITS:
        p = os.path.join(ROOT, *rel.split('/'))
        s = open(p, encoding='utf-8').read()
        eklenen = [l for l in new.splitlines() if l.strip() and l not in old.splitlines()]
        if (new and new in s) or (eklenen and all(l in s for l in eklenen)):
            continue  # zaten uygulanmış
        if s.count(old) == 1:
            open(p, 'w', encoding='utf-8', newline='\n').write(s.replace(old, new))
        elif new and new not in s:
            print('BULUNAMADI:', rel, repr(old[:70]), s.count(old)); bad += 1
    print('sade tamam' if not bad else 'eksik var')
    return 1 if bad else 0


if __name__ == '__main__':
    sys.exit(main())
