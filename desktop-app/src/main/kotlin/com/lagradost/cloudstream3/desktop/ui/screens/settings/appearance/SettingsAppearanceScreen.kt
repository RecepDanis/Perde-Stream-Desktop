package com.lagradost.cloudstream3.desktop.ui.screens.settings.appearance

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lagradost.cloudstream3.desktop.ui.screens.settings.SettingsDropdownItem
import com.lagradost.cloudstream3.desktop.ui.screens.settings.SettingsGroupCard
import com.lagradost.cloudstream3.desktop.ui.screens.settings.SettingsHubCard
import com.lagradost.cloudstream3.desktop.ui.screens.settings.SettingsScrollablePage
import com.lagradost.cloudstream3.desktop.ui.screens.settings.SettingsSubScreen
import com.lagradost.cloudstream3.desktop.ui.theme.AppearanceConfig

@Composable
fun SettingsAppearanceScreen(onNavigateToSubScreen: (SettingsSubScreen) -> Unit = {}) {
    val isLightMode by AppearanceConfig.isLightMode.collectAsState()
    val amoledMode by AppearanceConfig.amoledMode.collectAsState()
    val themeAccent by AppearanceConfig.themeAccent.collectAsState()
    val selectedFont by AppearanceConfig.selectedFont.collectAsState()
    val ambientGlowEnabled by AppearanceConfig.ambientGlowEnabled.collectAsState()
    val bgImagePath by AppearanceConfig.backgroundImagePath.collectAsState()
    val performanceModeEnabled by AppearanceConfig.performanceModeEnabled.collectAsState()
    val providerBadgeDisplayMode by AppearanceConfig.providerBadgeDisplayMode.collectAsState()
    val heroEnabled by AppearanceConfig.heroEnabled.collectAsState()
    val dockPosition by AppearanceConfig.dockPosition.collectAsState()

    val themeBadge = when {
        isLightMode -> "Light Theme"
        amoledMode -> "AMOLED Black"
        else -> "$themeAccent Accent"
    }

    val ambienceBadge = when {
        performanceModeEnabled -> "Performance Mode"
        bgImagePath.isNotBlank() -> "Wallpaper Active"
        ambientGlowEnabled -> "Ambient Glow"
        else -> "No Effects"
    }

    SettingsScrollablePage(verticalSpacing = 16.dp) {
        // 1 — Theme & Colors
        SettingsHubCard(
            icon = Icons.Default.Palette,
            title = "Tema ve renkler",
            subtitle = "Açık/koyu/AMOLED tema, düğme ve profil şekilleri, vurgu rengi ve hazır temalar.",
            badge = themeBadge,
            onClick = { onNavigateToSubScreen(SettingsSubScreen.APPEARANCE_THEME_WALLPAPER) },
        )

        // 2 — Typography
        SettingsHubCard(
            icon = Icons.Default.TextFields,
            title = "Yazı tipi",
            subtitle = "Uygulamanın yazı tipi ve özel yazı tipi kurma (.ttf / .otf).",
            badge = selectedFont,
            onClick = { onNavigateToSubScreen(SettingsSubScreen.APPEARANCE_TYPOGRAPHY) },
        )

        // 3 — Wallpaper & Ambience
        SettingsHubCard(
            icon = Icons.Default.Wallpaper,
            title = "Duvar kâğıdı ve ortam",
            subtitle = "Arka plan resmi, ışıma, bulanıklık ve zayıf bilgisayarlar için performans modu.",
            badge = ambienceBadge,
            onClick = { onNavigateToSubScreen(SettingsSubScreen.APPEARANCE_WALLPAPER_AMBIENCE) },
        )

        // 4 — Posters & Cards
        SettingsHubCard(
            icon = Icons.Default.Dashboard,
            title = "Afişler ve kartlar",
            subtitle = "Sade mod, kaynak rozetleri, başlık temizleme, kalite etiketleri ve kart gölgeleri.",
            badge = providerBadgeDisplayMode.label,
            onClick = { onNavigateToSubScreen(SettingsSubScreen.APPEARANCE_POSTERS_BADGES) },
        )

        // 5 — Home Screen
        SettingsHubCard(
            icon = Icons.Default.PlayArrow,
            title = "Ana sayfa",
            subtitle = "Öne çıkanlar, İzlemeye devam et satırı, afiş yerleşimi ve arka plan bulanıklığı.",
            badge = if (heroEnabled) "Hero Active" else "Hero Off",
            onClick = { onNavigateToSubScreen(SettingsSubScreen.APPEARANCE_HOME_FEED) },
        )

        // 6 — Details Page Layout
        SettingsHubCard(
            icon = Icons.Default.Layers,
            title = "Ayrıntı sayfası yerleşimi",
            subtitle = "Bölümleri sürükleyerek sırala. Fragman, oyuncular, geçmiş ve önerileri göster/gizle.",
            badge = "Bölümlü",
            onClick = { onNavigateToSubScreen(SettingsSubScreen.DETAILS_LAYOUT) },
        )

        // 7 — Navigation & Dock
        SettingsHubCard(
            icon = Icons.Default.GridView,
            title = "Menü ve yerleşim",
            subtitle = "Menü konumu ve stili, düğme sırası, arayüz boyutu ve saat biçimi.",
            badge = "${dockPosition.label} menü",
            onClick = { onNavigateToSubScreen(SettingsSubScreen.APPEARANCE_NAV_DOCK) },
        )
    }
}

