package com.lagradost.cloudstream3.desktop.ui.screens.settings

data class SettingsSearchEntry(
    val title: String,
    val tab: SettingsTab,
    val keywords: List<String> = emptyList(),
    val uiLabel: String = title,
    val subScreen: SettingsSubScreen? = null,
)

object SettingsSearchIndex {
    val searchIndex = listOf(
        // Appearance & Theme tab (Modular Sub-Screens)
        SettingsSearchEntry("Menü stili", LeafTab.APPEARANCE, listOf("dock", "island", "floating", "navbar", "seamless", "style", "rail"), uiLabel = "Menü stili", subScreen = SettingsSubScreen.APPEARANCE_NAV_DOCK),
        SettingsSearchEntry("Navigation Dock Position", LeafTab.APPEARANCE, listOf("sidebar", "dock", "left", "top", "bottom", "right", "navigation", "position"), uiLabel = "Menü konumu", subScreen = SettingsSubScreen.APPEARANCE_NAV_DOCK),
        SettingsSearchEntry("Arayüz boyutu", LeafTab.APPEARANCE, listOf("scale", "zoom", "ctrl", "magnify", "percent", "ui scale", "density"), uiLabel = "Arayüz boyutu", subScreen = SettingsSubScreen.APPEARANCE_NAV_DOCK),
        SettingsSearchEntry("Dock Buttons & Custom Order", LeafTab.APPEARANCE, listOf("dock", "order", "buttons", "items", "reorder", "hide tabs", "sidebar items"), uiLabel = "Dock Buttons & Custom Order", subScreen = SettingsSubScreen.APPEARANCE_NAV_DOCK),
        SettingsSearchEntry("Üst çubuktaki kaynak düğmesi", LeafTab.APPEARANCE, listOf("topbar", "provider", "button", "icon only", "icon and name", "badge", "hide provider"), uiLabel = "Üst çubuktaki kaynak düğmesi", subScreen = SettingsSubScreen.APPEARANCE_NAV_DOCK),
        SettingsSearchEntry("Saat ve tarih gösterimi", LeafTab.APPEARANCE, listOf("clock", "date", "time", "format", "topbar", "timer", "corner"), uiLabel = "Saat ve tarih gösterimi", subScreen = SettingsSubScreen.APPEARANCE_NAV_DOCK),

        SettingsSearchEntry("Kartlarda kaynak rozeti", LeafTab.APPEARANCE, listOf("provider", "badges", "cards", "posters", "plugins", "hide", "icon only", "full badge", "branding"), uiLabel = "Kartlarda kaynak rozeti", subScreen = SettingsSubScreen.APPEARANCE_POSTERS_BADGES),
        SettingsSearchEntry("Karışık başlıkları temizle", LeafTab.APPEARANCE, listOf("clean", "titles", "strip", "1080p", "web-dl", "tags", "release", "names"), uiLabel = "Karışık başlıkları temizle", subScreen = SettingsSubScreen.APPEARANCE_POSTERS_BADGES),
        SettingsSearchEntry("Quality Badges", LeafTab.APPEARANCE, listOf("poster", "quality", "resolution", "hd", "4k", "badge", "1080p"), uiLabel = "Kalite rozetleri (4K / 1080p)", subScreen = SettingsSubScreen.APPEARANCE_POSTERS_BADGES),
        SettingsSearchEntry("Altyazı / dublaj rozetleri", LeafTab.APPEARANCE, listOf("poster", "language", "dub", "sub", "badge", "audio"), uiLabel = "Altyazı / dublaj rozetleri", subScreen = SettingsSubScreen.APPEARANCE_POSTERS_BADGES),
        SettingsSearchEntry("Rating Badges", LeafTab.APPEARANCE, listOf("poster", "rating", "score", "star", "badge", "gold pill"), uiLabel = "Puan rozetleri (★)", subScreen = SettingsSubScreen.APPEARANCE_POSTERS_BADGES),
        SettingsSearchEntry("Continue Watching Card Style", LeafTab.APPEARANCE, listOf("continue watching", "style", "wide", "classic", "thumbnail", "card"), uiLabel = "Continue Watching Card Style", subScreen = SettingsSubScreen.APPEARANCE_POSTERS_BADGES),
        SettingsSearchEntry("Gölgeler", LeafTab.APPEARANCE, listOf("shadow", "drop shadow", "depth", "elevation", "cards"), uiLabel = "Gölgeler", subScreen = SettingsSubScreen.APPEARANCE_POSTERS_BADGES),
        SettingsSearchEntry("Yazı gölgeleri", LeafTab.APPEARANCE, listOf("text shadow", "legibility", "readability", "titles"), uiLabel = "Yazı gölgeleri", subScreen = SettingsSubScreen.APPEARANCE_POSTERS_BADGES),
        SettingsSearchEntry("Poster Studio", LeafTab.APPEARANCE, listOf("poster", "studio", "editor", "preview", "customize", "width", "spacing", "rounding", "workshop"), uiLabel = "Poster Studio", subScreen = SettingsSubScreen.POSTER_EDITOR),

        SettingsSearchEntry("Accent Color", LeafTab.APPEARANCE, listOf("accent", "theme", "color", "purple", "blue", "green", "red", "orange", "hex", "custom"), uiLabel = "Tema ve renkler", subScreen = SettingsSubScreen.APPEARANCE_THEME_WALLPAPER),
        SettingsSearchEntry("Şekiller ve köşeler", LeafTab.APPEARANCE, listOf("button", "shape", "cast", "profile", "avatar", "person", "circle", "rounded", "pill", "soft", "sharp", "corners", "radius"), uiLabel = "Şekiller ve köşeler", subScreen = SettingsSubScreen.APPEARANCE_THEME_WALLPAPER),
        SettingsSearchEntry("Açık tema", LeafTab.APPEARANCE, listOf("light", "white", "day", "bright", "theme", "mode"), uiLabel = "Açık tema", subScreen = SettingsSubScreen.APPEARANCE_THEME_WALLPAPER),
        SettingsSearchEntry("AMOLED Pure Black Mode", LeafTab.APPEARANCE, listOf("amoled", "oled", "pure black", "pitch black", "battery", "dark"), uiLabel = "AMOLED Pure Black Mode", subScreen = SettingsSubScreen.APPEARANCE_THEME_WALLPAPER),
        SettingsSearchEntry("App Background Palette", LeafTab.APPEARANCE, listOf("background", "navy", "midnight", "slate", "mocha", "pure black", "tint", "custom hex"), uiLabel = "App Background Palette", subScreen = SettingsSubScreen.APPEARANCE_THEME_WALLPAPER),
        SettingsSearchEntry("App Typography & Font", LeafTab.APPEARANCE, listOf("font", "typography", "inter", "roboto", "poppins", "outfit", "text"), uiLabel = "App Typography & Font", subScreen = SettingsSubScreen.APPEARANCE_TYPOGRAPHY),
        SettingsSearchEntry("Ortam ışıması", LeafTab.APPEARANCE, listOf("ambient", "glow", "backlight", "lighting", "cinematic", "intensity"), uiLabel = "Ortam ışıması", subScreen = SettingsSubScreen.APPEARANCE_WALLPAPER_AMBIENCE),
        SettingsSearchEntry("Background Wallpaper", LeafTab.APPEARANCE, listOf("wallpaper", "background image", "blur", "brightness", "vignette", "tint", "custom wallpaper"), uiLabel = "Background Wallpaper", subScreen = SettingsSubScreen.APPEARANCE_WALLPAPER_AMBIENCE),
        SettingsSearchEntry("Performans modu", LeafTab.APPEARANCE, listOf("performance", "blur", "gpu", "low spec", "lag", "fps", "hardware"), uiLabel = "Performans modu", subScreen = SettingsSubScreen.APPEARANCE_WALLPAPER_AMBIENCE),

        SettingsSearchEntry("Açılışta gösterilecek ekran", LeafTab.APPEARANCE, listOf("startup", "default", "landing", "home", "explore", "manga", "library", "search", "launch", "initial screen"), uiLabel = "Açılışta gösterilecek ekran", subScreen = SettingsSubScreen.APPEARANCE_HOME_FEED),
        SettingsSearchEntry("Discord düğmesini göster", LeafTab.APPEARANCE, listOf("discord", "top bar", "topbar", "header", "community", "button", "hide", "disable", "home"), uiLabel = "Discord düğmesini göster", subScreen = SettingsSubScreen.APPEARANCE_HOME_FEED),
        SettingsSearchEntry("Öne çıkanlar kaydırıcısı", LeafTab.APPEARANCE, listOf("hero", "carousel", "banner", "home", "slider", "featured", "spotlight"), uiLabel = "Öne çıkanlar kaydırıcısı", subScreen = SettingsSubScreen.APPEARANCE_HOME_FEED),
        SettingsSearchEntry("Öne çıkanlar yerleşimi", LeafTab.APPEARANCE, listOf("hero style", "cinema", "fullscreen", "filmstrip", "banner layout"), uiLabel = "Öne çıkanlar yerleşimi", subScreen = SettingsSubScreen.APPEARANCE_HOME_FEED),
        SettingsSearchEntry("Arka plan bulanıklığı", LeafTab.APPEARANCE, listOf("hero", "blur", "background", "backdrop", "frosted", "glass", "gaussian", "details"), uiLabel = "Arka plan bulanıklığı", subScreen = SettingsSubScreen.APPEARANCE_HOME_FEED),
        SettingsSearchEntry("UI Container & Card Glass Opacity", LeafTab.APPEARANCE, listOf("glass", "opacity", "card opacity", "translucent", "transparency"), uiLabel = "UI Container & Card Glass Opacity", subScreen = SettingsSubScreen.APPEARANCE_WALLPAPER_AMBIENCE),

        SettingsSearchEntry("Details Page Sections & Layout", LeafTab.APPEARANCE, listOf("details", "order", "drag", "section", "layout", "modular", "reorder"), uiLabel = "Ayrıntı sayfası bölümleri", subScreen = SettingsSubScreen.DETAILS_LAYOUT),
        SettingsSearchEntry("Çıkmamış bölümleri kilitle", LeafTab.PLAYER, listOf("lock", "unreleased", "episodes", "future", "upcoming", "air date", "countdown", "schedule", "anime", "protect"), uiLabel = "Çıkmamış bölümleri kilitle", subScreen = SettingsSubScreen.PLAYER_AUTOPLAY_SKIP),
        SettingsSearchEntry("Sürpriz bozan koruması", LeafTab.PLAYER, listOf("spoiler", "anti-spoiler", "hide", "blur", "thumbnails", "descriptions", "episodes"), uiLabel = "Sürpriz bozan koruması", subScreen = SettingsSubScreen.PLAYER_AUTOPLAY_SKIP),
        SettingsSearchEntry("Details Current & End Time Badges", LeafTab.APPEARANCE, listOf("time", "current", "end time", "badges", "details", "clock"), uiLabel = "Show Current / End Time", subScreen = SettingsSubScreen.DETAILS_LAYOUT),

        // Playback & Video Tab (Modular Sub-Screens under LeafTab.PLAYER)
        SettingsSearchEntry("Hardware Decoding", LeafTab.PLAYER, listOf("hwdec", "hardware", "decoding", "acceleration", "gpu", "mpv"), uiLabel = "Donanım hızlandırma", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("Grafik arabirimi", LeafTab.PLAYER, listOf("d3d11", "opengl", "gpu", "api", "vulkan", "fullscreen", "black screen"), uiLabel = "Grafik arabirimi", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("Video çıkış sürücüsü", LeafTab.PLAYER, listOf("vo", "gpu", "gpu-next", "libplacebo", "hdr", "driver"), uiLabel = "Video çıkış sürücüsü", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("Smooth Video / Interpolation", LeafTab.PLAYER, listOf("interpolation", "smooth", "motion", "video", "60fps", "display resample"), uiLabel = "Akıcı video (ekrana uydur)", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("Ortam modu (bulanık kenarlar)", LeafTab.PLAYER, listOf("ambient", "blur", "borders", "letterbox", "black bars", "gpu-next", "libplacebo", "cinematic"), uiLabel = "Ortam modu (bulanık kenarlar)", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("Ortam bulanıklığı", LeafTab.PLAYER, listOf("ambient", "blur", "radius", "intensity", "borders", "letterbox"), uiLabel = "Ortam bulanıklığı", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("HDR ton eşleme eğrisi", LeafTab.PLAYER, listOf("hdr", "tone mapping", "spline", "mobius", "bt.2446a", "sdr"), uiLabel = "HDR ton eşleme eğrisi", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("Bant giderme süzgeci", LeafTab.PLAYER, listOf("deband", "banding", "compression", "macroblocks", "gradients"), uiLabel = "Bant giderme süzgeci", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("Video ön belleği (RAM)", LeafTab.PLAYER, listOf("buffer", "cache", "ram", "memory", "demuxer"), uiLabel = "Video ön belleği (RAM)", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("İleri ön bellek süresi", LeafTab.PLAYER, listOf("buffer", "duration", "readahead", "seconds"), uiLabel = "İleri ön bellek süresi", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("Sarma adımı", LeafTab.PLAYER, listOf("seek", "step", "arrow keys", "jump", "seconds"), uiLabel = "Sarma adımı", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("Duraklatınca bilgi göster", LeafTab.PLAYER, listOf("pause", "osd", "overlay", "synopsis", "badges", "idle"), uiLabel = "Duraklatınca bilgi göster", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("Oynatıcıda saati göster", LeafTab.PLAYER, listOf("clock", "time", "player", "osd", "topbar"), uiLabel = "Oynatıcıda saati göster", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),
        SettingsSearchEntry("Özel mpv.conf yükle", LeafTab.PLAYER, listOf("mpv.conf", "custom", "mpv", "config", "advanced"), uiLabel = "Özel mpv.conf yükle", subScreen = SettingsSubScreen.PLAYER_RENDERING_ENGINE),

        // Stream Priorities Sub-Screen
        SettingsSearchEntry("Stream & Quality Priorities", LeafTab.PLAYER, listOf("priority", "quality", "source", "4k", "1080p", "ranking", "server", "sort"), uiLabel = "Yayın öncelikleri", subScreen = SettingsSubScreen.STREAM_PRIORITIES),
        SettingsSearchEntry("Audio Language Priorities", LeafTab.PLAYER, listOf("audio", "language", "priority", "dub", "order", "ranking", "preferred audio", "track"), uiLabel = "Ses dilleri", subScreen = SettingsSubScreen.STREAM_PRIORITIES),
        SettingsSearchEntry("Subtitle Language Priorities", LeafTab.PLAYER, listOf("subtitle", "language", "priority", "sub", "order", "ranking", "preferred subtitle"), uiLabel = "Altyazı dilleri", subScreen = SettingsSubScreen.STREAM_PRIORITIES),

        // Auto-Play & Skip Sub-Screen
        SettingsSearchEntry("Yayınları otomatik oynat", LeafTab.PLAYER, listOf("auto", "play", "next", "episode", "binge", "streams"), uiLabel = "Yayınları otomatik oynat", subScreen = SettingsSubScreen.PLAYER_AUTOPLAY_SKIP),
        SettingsSearchEntry("Auto Play Timeout", LeafTab.PLAYER, listOf("auto", "play", "timeout", "delay", "fallback", "probe"), uiLabel = "Yayın deneme zaman aşımı", subScreen = SettingsSubScreen.PLAYER_AUTOPLAY_SKIP),
        SettingsSearchEntry("Intro & Outro Skipping", LeafTab.PLAYER, listOf("skip", "intro", "outro", "openings", "endings", "aniskip"), uiLabel = "Giriş ve bitişi bul", subScreen = SettingsSubScreen.PLAYER_AUTOPLAY_SKIP),
        SettingsSearchEntry("Auto-Skip Openings", LeafTab.PLAYER, listOf("skip", "openings", "intros", "aniskip"), uiLabel = "Girişleri kendiliğinden atla", subScreen = SettingsSubScreen.PLAYER_AUTOPLAY_SKIP),
        SettingsSearchEntry("Auto-Skip Endings", LeafTab.PLAYER, listOf("skip", "endings", "outros", "credits"), uiLabel = "Bitişleri kendiliğinden atla", subScreen = SettingsSubScreen.PLAYER_AUTOPLAY_SKIP),
        SettingsSearchEntry("Keyboard Shortcuts Reference", LeafTab.PLAYER, listOf("keyboard", "shortcuts", "hotkeys", "controls", "keys", "gestures"), uiLabel = "Keyboard Shortcuts Reference", subScreen = SettingsSubScreen.KEYBOARD_SHORTCUTS),

        // Audio & Equalizer Sub-Screen
        SettingsSearchEntry("Volume Normalization", LeafTab.PLAYER, listOf("audio", "normalization", "volume", "loudness", "night mode", "drc", "compression"), uiLabel = "Ses dengeleme", subScreen = SettingsSubScreen.PLAYER_AUDIO_EQ),
        SettingsSearchEntry("Ekolayzer profili", LeafTab.PLAYER, listOf("audio", "equalizer", "eq", "preset", "bass", "treble", "vocal"), uiLabel = "Ekolayzer profili", subScreen = SettingsSubScreen.PLAYER_AUDIO_EQ),
        SettingsSearchEntry("Spatial Audio", LeafTab.PLAYER, listOf("audio", "spatializer", "surround", "3d", "stereo", "widener"), uiLabel = "3B uzamsal ses", subScreen = SettingsSubScreen.PLAYER_AUDIO_EQ),
        SettingsSearchEntry("Audio Sync / Delay Offset", LeafTab.PLAYER, listOf("audio", "delay", "sync", "offset", "lip sync", "bluetooth"), uiLabel = "Ses gecikmesi", subScreen = SettingsSubScreen.PLAYER_AUDIO_EQ),
        SettingsSearchEntry("Volume Overdrive", LeafTab.PLAYER, listOf("boost", "volume", "200", "overdrive", "loud"), uiLabel = "Ses yükseltme (%200'e kadar)", subScreen = SettingsSubScreen.PLAYER_AUDIO_EQ),

        // Subtitles Sub-Screen
        SettingsSearchEntry("Altyazı varsayılan olarak açık", LeafTab.PLAYER, listOf("subtitle", "enable", "on", "off", "visibility", "sub"), uiLabel = "Altyazı varsayılan olarak açık", subScreen = SettingsSubScreen.SUBTITLES),
        SettingsSearchEntry("Subtitle Styling & Customization", LeafTab.PLAYER, listOf("subtitle", "font", "color", "size", "background", "border", "shadow", "ass", "srt"), uiLabel = "Altyazı görünümü", subScreen = SettingsSubScreen.SUBTITLES),

        // Downloads Engine Sub-Screen
        SettingsSearchEntry("Download Buttons", LeafTab.PLAYER, listOf("download", "buttons", "offline", "storage"), uiLabel = "Show Download Buttons", subScreen = SettingsSubScreen.PLAYER_DOWNLOADS),
        SettingsSearchEntry("Download Storage Location", LeafTab.PLAYER, listOf("download", "directory", "folder", "path", "storage"), uiLabel = "Download Storage Directory", subScreen = SettingsSubScreen.PLAYER_DOWNLOADS),
        SettingsSearchEntry("Parallel Turbo Download Threads", LeafTab.PLAYER, listOf("download", "threads", "parallel", "chunks", "speed"), uiLabel = "Parallel Turbo Download Threads", subScreen = SettingsSubScreen.PLAYER_DOWNLOADS),
        SettingsSearchEntry("Aynı anda en çok indirme", LeafTab.PLAYER, listOf("download", "concurrent", "queue", "tasks", "simultaneous"), uiLabel = "Maximum Concurrent Active Downloads", subScreen = SettingsSubScreen.PLAYER_DOWNLOADS),

        // Extensions > Extensions tab
        SettingsSearchEntry("Browse Extensions", LeafTab.EXTENSIONS, listOf("extensions", "plugins", "browse", "install", "search", "add"), uiLabel = "Browse Extensions"),
        SettingsSearchEntry("Installed Extensions", LeafTab.EXTENSIONS, listOf("extensions", "plugins", "installed", "manage", "update", "uninstall"), uiLabel = "Installed Extensions"),
        SettingsSearchEntry("Extension Repositories", LeafTab.EXTENSIONS, listOf("repositories", "repos", "plugins", "extensions", "sources", "url"), uiLabel = "Depolar"),

        // Extensions > Accounts tab
        SettingsSearchEntry("AniList Account & Sign-In", LeafTab.ACCOUNTS, listOf("anilist", "tracker", "anime", "sync", "scrobble", "login", "oauth"), subScreen = SettingsSubScreen.ACCOUNTS_ANILIST, uiLabel = "AniList Account"),
        SettingsSearchEntry("MAL / MyAnimeList Tracker", LeafTab.ACCOUNTS, listOf("mal", "myanimelist", "tracker", "anime", "sync", "login"), subScreen = SettingsSubScreen.ACCOUNTS_MAL, uiLabel = "MyAnimeList Account"),
        SettingsSearchEntry("SIMKL Tracker", LeafTab.ACCOUNTS, listOf("simkl", "tracker", "anime", "shows", "movies", "sync"), subScreen = SettingsSubScreen.ACCOUNTS_SIMKL, uiLabel = "SIMKL Account"),
        SettingsSearchEntry("Trakt Tracker", LeafTab.ACCOUNTS, listOf("trakt", "tracker", "movies", "shows", "sync", "scrobble"), uiLabel = "Trakt"),
        SettingsSearchEntry("Discord Rich Presence", LeafTab.ACCOUNTS, listOf("discord", "rpc", "rich presence", "status", "activity"), uiLabel = "Discord Rich Presence"),
        SettingsSearchEntry("Torbox Debrid", LeafTab.ACCOUNTS, listOf("torbox", "debrid", "torrent", "cloud", "api key", "login", "seedbox"), uiLabel = "Torbox Debrid"),
        SettingsSearchEntry("Auto-Resolve Torrents via Torbox", LeafTab.ACCOUNTS, listOf("torbox", "resolve", "auto-resolve", "stream", "cdn", "cloud"), uiLabel = "Auto-Resolve Torrents via Torbox"),

        // Metadata & Integrations tab & Sub-screens
        SettingsSearchEntry("Metadata & Integrations Hub", LeafTab.INTEGRATIONS, listOf("metadata", "integrations", "tmdb", "anilist", "kitsu", "stremio"), uiLabel = "Metadata & Integrations Hub"),
        SettingsSearchEntry("The Movie Database (TMDB)", LeafTab.INTEGRATIONS, listOf("tmdb", "metadata", "api key", "backdrops", "logos", "cast", "posters", "language", "financials", "budget", "box office", "trailers", "networks", "studios"), subScreen = SettingsSubScreen.INTEGRATIONS_TMDB, uiLabel = "The Movie Database (TMDB)"),
        SettingsSearchEntry("TMDB API Key", LeafTab.INTEGRATIONS, listOf("tmdb", "api key", "v3", "token", "custom key"), subScreen = SettingsSubScreen.INTEGRATIONS_TMDB, uiLabel = "TMDB API Key"),
        SettingsSearchEntry("TMDB Metadata Language", LeafTab.INTEGRATIONS, listOf("tmdb", "language", "locale", "translation", "synopsis", "overviews", "titles"), subScreen = SettingsSubScreen.INTEGRATIONS_TMDB, uiLabel = "Overview & Title Language"),
        SettingsSearchEntry("Poster & Backdrop Language Priority", LeafTab.INTEGRATIONS, listOf("tmdb", "artwork", "poster", "backdrop", "image language", "textless"), subScreen = SettingsSubScreen.INTEGRATIONS_TMDB, uiLabel = "Poster & Backdrop Language Priority"),
        SettingsSearchEntry("Show Movie Financials", LeafTab.INTEGRATIONS, listOf("budget", "revenue", "box office", "financials", "gross", "earnings", "tmdb"), subScreen = SettingsSubScreen.INTEGRATIONS_TMDB, uiLabel = "Show Movie Financials (Budget & Box Office)"),
        SettingsSearchEntry("Separate Networks & Studios", LeafTab.INTEGRATIONS, listOf("networks", "studios", "hbo", "netflix", "warner bros", "broadcaster", "production", "tmdb"), subScreen = SettingsSubScreen.INTEGRATIONS_TMDB, uiLabel = "Separate Networks & Studios"),
        SettingsSearchEntry("Include Adult Content in TMDB", LeafTab.INTEGRATIONS, listOf("adult", "18+", "nsfw", "tmdb", "search", "filter"), subScreen = SettingsSubScreen.INTEGRATIONS_TMDB, uiLabel = "Include Adult (18+) Content in TMDB Search"),
        SettingsSearchEntry("TVmaze TV Metadata", LeafTab.INTEGRATIONS, listOf("tvmaze", "tv", "series", "schedules", "air dates", "prime video", "apple tv", "webchannel", "metadata"), subScreen = SettingsSubScreen.INTEGRATIONS_TMDB, uiLabel = "TVmaze TV Series Metadata"),
        SettingsSearchEntry("Max Trailers to Load", LeafTab.INTEGRATIONS, listOf("trailers", "clips", "videos", "limit", "tmdb", "youtube"), subScreen = SettingsSubScreen.INTEGRATIONS_TMDB, uiLabel = "Maximum Trailers to Fetch"),
        SettingsSearchEntry("Anime Engines Studio", LeafTab.INTEGRATIONS, listOf("anime", "anilist", "kitsu", "romaji", "voice actors", "characters", "simulcast", "countdown"), subScreen = SettingsSubScreen.INTEGRATIONS_ANIME, uiLabel = "Anime Engines Studio"),
        SettingsSearchEntry("Preferred Anime Title Language", LeafTab.INTEGRATIONS, listOf("romaji", "english", "native", "japanese", "title", "naming", "anime"), subScreen = SettingsSubScreen.INTEGRATIONS_ANIME, uiLabel = "Preferred Title Language"),
        SettingsSearchEntry("AniList Anime Metadata", LeafTab.INTEGRATIONS, listOf("anilist", "anime", "metadata", "voice", "cast", "characters", "simulcast", "air date", "graphql"), subScreen = SettingsSubScreen.INTEGRATIONS_ANIME, uiLabel = "AniList (Official GraphQL Engine)"),
        SettingsSearchEntry("Kitsu Anime Metadata", LeafTab.INTEGRATIONS, listOf("kitsu", "anime", "metadata", "backup", "fallback", "rest"), subScreen = SettingsSubScreen.INTEGRATIONS_ANIME, uiLabel = "Kitsu (REST API Fallback Engine)"),
        SettingsSearchEntry("Japanese Voice Cast & Photos", LeafTab.INTEGRATIONS, listOf("voice", "cast", "seiyuu", "characters", "portraits", "photos", "anime"), subScreen = SettingsSubScreen.INTEGRATIONS_ANIME, uiLabel = "Japanese Voice Cast & Character Photos"),
        SettingsSearchEntry("Simulcast Schedules & Countdowns", LeafTab.INTEGRATIONS, listOf("simulcast", "air date", "countdown", "schedule", "locked", "episodes", "anime"), subScreen = SettingsSubScreen.INTEGRATIONS_ANIME, uiLabel = "Simulcast Schedules & Airing Countdowns"),
        SettingsSearchEntry("Anime Animation Studios", LeafTab.INTEGRATIONS, listOf("studio", "mappa", "ufotable", "madhouse", "bones", "badges", "anime"), subScreen = SettingsSubScreen.INTEGRATIONS_ANIME, uiLabel = "Animation Studio Badges"),
        SettingsSearchEntry("Stremio Metadata & Catalogs", LeafTab.INTEGRATIONS, listOf("stremio", "addon", "manifest", "cinemeta", "metadata", "catalogs"), uiLabel = "Stremio Community Addons"),
        SettingsSearchEntry("Explore & Catalog Shelves", LeafTab.INTEGRATIONS, listOf("explore", "catalog", "shelves", "categories", "reorder", "hide category", "shelf titles"), subScreen = SettingsSubScreen.EXPLORE_CATALOGS, uiLabel = "Explore & Catalog Shelves"),

        // Network tab
        SettingsSearchEntry("DNS over HTTPS (DoH)", LeafTab.NETWORK, listOf("dns", "https", "doh", "cloudflare", "quad9", "adguard", "google", "network", "isp", "bypass"), uiLabel = "DNS over HTTPS (DoH)"),
        SettingsSearchEntry("Deneysel ayarlar", LeafTab.NETWORK, listOf("security", "cloudflare", "scraper", "solver", "captcha", "bypass"), uiLabel = "Deneysel ayarlar"),

        // Advanced tab
        SettingsSearchEntry("Backup & Restore", LeafTab.ADVANCED, listOf("backup", "restore", "export", "import", "snapshot", "profiles", "history", "extensions", "repos", "database"), uiLabel = "Backup & Restore"),
        SettingsSearchEntry("Storage Directories", LeafTab.ADVANCED, listOf("storage", "directory", "path", "files", "data", "appdata", "roaming"), uiLabel = "Storage Directories"),
        SettingsSearchEntry("Clear Image Cache", LeafTab.ADVANCED, listOf("clear", "image", "cache", "storage", "disk", "free space"), uiLabel = "Clear Image Cache"),
        SettingsSearchEntry("Cloned Sites & Custom Provider URLs", LeafTab.ADVANCED, listOf("clone", "provider", "custom", "url", "override", "mirror", "domain"), uiLabel = "Cloned Sites & Custom URLs"),
        SettingsSearchEntry("Factory Reset / Danger Zone", LeafTab.ADVANCED, listOf("reset", "wipe", "delete", "factory", "clear all", "reinstall"), uiLabel = "Danger Zone"),

        // Developer tab
        SettingsSearchEntry("Provider Testing & Benchmarking", LeafTab.DEVELOPER, listOf("developer", "provider", "test", "debug", "benchmark", "extractor"), uiLabel = "Eklentileri test et"),
        SettingsSearchEntry("Network Diagnostics", LeafTab.DEVELOPER, listOf("network", "diagnostics", "debug", "ping", "connectivity"), uiLabel = "Network Diagnostics"),
        SettingsSearchEntry("Logcat Live Viewer", LeafTab.DEVELOPER, listOf("logcat", "logs", "debug", "crash", "console", "f12"), uiLabel = "Logcat Viewer"),

        // Updates tab
        SettingsSearchEntry("Check for App Updates", LeafTab.UPDATES, listOf("update", "version", "check", "new", "release", "download"), uiLabel = "Check for Updates"),

        // About tab
        SettingsSearchEntry("Perde Stream Desktop hakkında", LeafTab.ABOUT, listOf("about", "version", "info", "license", "credits", "github", "discord", "attributions", "tools", "legal", "gpl", "mpv", "shaders", "logs"), uiLabel = "Hakkında"),
    )
}
