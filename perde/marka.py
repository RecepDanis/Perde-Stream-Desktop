# SPDX-License-Identifier: GPL-3.0-or-later
"""Perde Stream Desktop kimliği: ad, simgeler, veri klasörü, güncelleme deposu, kurulum sihirbazı ve
ilk açılışta TurkSinema deposu.

Asıl proje (errorcode26/cloudstream-desktop-unofficial) güncellendiğinde: `python perde/uygula.py`.
Veri klasörü ve kurulum kimliği farklı olduğu için asıl CloudStream Desktop ile yan yana kurulur;
kurulum sihirbazı asıl uygulamayı kaldırmaz."""
import os, re, sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
K = 'desktop-app/src/main/kotlin/com/lagradost/cloudstream3/desktop/'
NAME = 'Perde Stream Desktop'
EXE = 'Perde-Stream-Desktop'
REPO = 'RecepDanis/Perde-Stream-Desktop'
TURKSINEMA = 'https://raw.githubusercontent.com/Wiojelt/TurkSinema/main/repo.json'

# (dosya, eski, yeni, kaç kez: None = hepsi)
EDITS = [
    ('desktop-app/build.gradle.kts', '"CloudStream-Desktop', '"' + EXE, None),
    ('desktop-app/build.gradle.kts', '/app/CloudStream-Desktop', '/app/' + EXE, None),
    ('desktop-app/build.gradle.kts', 'CloudStream-Desktop.exe', EXE + '.exe', None),
    ('desktop-app/build.gradle.kts', 'CloudStream-Portable', 'Perde-Stream-Portable', None),
    ('desktop-app/build.gradle.kts', 'description = "CloudStream Desktop Client"', 'description = "%s"' % NAME, 1),
    ('desktop-app/build.gradle.kts', 'vendor = "CloudStream"', 'vendor = "Perde"', 1),
    ('desktop-app/build.gradle.kts', 'copyright = "Copyright (C) CloudStream"', 'copyright = "GPL-3.0 · Perde (CloudStream Desktop tabanlı)"', 1),
    ('desktop-app/build.gradle.kts', 'menuGroup = "CloudStream Desktop"', 'menuGroup = "%s"' % NAME, 1),
    ('desktop-app/build.gradle.kts', 'd7e9b04f-723a-4467-84df-fcf470c1ae02', 'b8f7a2e9-b6f8-4866-9193-385bf884cef6', 2),
    (K + 'Main.kt', 'title = "CloudStream - Unofficial Desktop Client (Alpha)"', 'title = "%s"' % NAME, 1),
    (K + 'Main.kt', 'title = "CloudStream Dev Studio & Live LogCat"', 'title = "%s · Günlük"' % NAME, 1),
    (K + 'AppConfig.kt', 'const val GITHUB_REPO = "errorcode26/cloudstream-desktop-unofficial"', 'const val GITHUB_REPO = "%s"' % REPO, 1),
    (K + 'updates/UnifiedUpdateManager.kt', '"CloudStream-Setup"', '"Perde-Stream-Setup"', None),
    (K + 'updates/UnifiedUpdateManager.kt', '"CloudStream-Portable-', '"Perde-Stream-Portable-', None),
    ('common/src/main/kotlin/com/lagradost/common/platform/PlatformPaths.kt', 'File(basePath, "CloudStreamDesktop")', 'File(basePath, "PerdeStreamDesktop")', 1),
    (K + 'network/webview/WindowsWebView2Runtime.kt', '"CloudStreamDesktop/webview2_runtime"', '"PerdeStreamDesktop/webview2_runtime"', 1),
    # İlk açılışta TurkSinema deposu (bir kez; kullanıcı kaldırırsa geri gelmez).
    (K + 'init/PluginInit.kt', '            loadInstalledPlugins()\n        } catch (t: Throwable) {\n            AppLogger.e("Failed during loadInstalledPlugins()", t)\n        }\n',
     '            loadInstalledPlugins()\n        } catch (t: Throwable) {\n            AppLogger.e("Failed during loadInstalledPlugins()", t)\n        }\n'
     '        try {\n'
     '            if (DesktopDataStore.getKey<Boolean>("perde_turksinema_eklendi") != true) {\n'
     '                DesktopDataStore.setKey("perde_turksinema_eklendi", true)\n'
     '                DesktopRepositoryManager.addRepositoryFromInput("%s")\n'
     '            }\n'
     '        } catch (t: Throwable) {\n'
     '            AppLogger.w("Perde: TurkSinema deposu eklenemedi: ${t.message}")\n'
     '        }\n' % TURKSINEMA, 1),
]


def main():
    bad = 0
    for rel, old, new, count in EDITS:
        p = os.path.join(ROOT, *rel.split('/'))
        s = open(p, encoding='utf-8-sig').read()
        n = s.count(old)
        if new in s and (old not in new or s.count(new) >= max(count or 1, 1)):
            continue  # zaten uygulanmış
        if n and (count is None or n == count):
            open(p, 'w', encoding='utf-8', newline='\n').write(s.replace(old, new))
        elif new not in s:
            print('BULUNAMADI:', rel, repr(old[:70]), n); bad += 1
    installer()
    icons()
    for wf in ('ci.yml', 'release.yml'):  # yerine .github/workflows/perde-derle.yml
        p = os.path.join(ROOT, '.github', 'workflows', wf)
        if os.path.exists(p):
            os.remove(p)
    print('marka tamam' if not bad else 'eksik var')
    return 1 if bad else 0


def installer():
    p = os.path.join(ROOT, 'installer', 'setup.iss')
    s = open(p, encoding='utf-8-sig').read()
    reps = [
        ('AppId={{C626E83F-8C3A-4D78-B5B3-FA19FE223E0C}', 'AppId={{819EE8B9-69B9-48B9-B10A-90FAEFD06D7F}'),
        ('AppName=CloudStream\n', 'AppName=%s\n' % NAME),
        ('AppPublisher=CloudStream\n', 'AppPublisher=Perde\n'),
        ('https://github.com/errorcode26/cloudstream-desktop-unofficial', 'https://github.com/' + REPO),
        ('VersionInfoCompany=CloudStream', 'VersionInfoCompany=Perde'),
        ('VersionInfoDescription=CloudStream Desktop Installer', 'VersionInfoDescription=%s Kurulumu' % NAME),
        ('VersionInfoProductName=CloudStream Desktop', 'VersionInfoProductName=' + NAME),
        ('VersionInfoCopyright=Copyright (C) CloudStream', 'VersionInfoCopyright=GPL-3.0 Perde'),
        ('DefaultDirName={autopf}\\CloudStream', 'DefaultDirName={autopf}\\' + EXE),
        ('DefaultGroupName=CloudStream', 'DefaultGroupName=' + NAME),
        ('CloudStream-Desktop.exe', EXE + '.exe'),
        ('OutputBaseFilename=CloudStream-Setup-', 'OutputBaseFilename=Perde-Stream-Setup-'),
        ('Name: "english"; MessagesFile: "compiler:Default.isl"', 'Name: "turkish"; MessagesFile: "compiler:Languages\\Turkish.isl"'),
        ('app\\CloudStream-Desktop\\*', 'app\\%s\\*' % EXE),
        ('Name: "{group}\\CloudStream"', 'Name: "{group}\\%s"' % NAME),
        ('{cm:UninstallProgram,CloudStream}', '{cm:UninstallProgram,%s}' % NAME),
        ('Name: "{autodesktop}\\CloudStream"', 'Name: "{autodesktop}\\%s"' % NAME),
        ('{cm:LaunchProgram,CloudStream}', '{cm:LaunchProgram,%s}' % NAME),
        ("'Installing CloudStream Desktop, please wait...'", "'%s kuruluyor, lütfen bekleyin...'" % NAME),
        ("'Setup is downloading required prerequisites for CloudStream Desktop...'", "'Gerekli bileşenler indiriliyor...'"),
        ("'Extracting CloudStream Desktop application files...'", "'Uygulama dosyaları açılıyor...'"),
        ("'Finalizing installation and registering shortcuts...'", "'Kurulum tamamlanıyor, kısayollar oluşturuluyor...'"),
        ("'Removing previous MSI installation...'", "'Önceki MSI kurulumu kaldırılıyor...'"),
        ("'Installing Microsoft Edge WebView2 Runtime...'", "'Microsoft Edge WebView2 kuruluyor...'"),
        ("'Installing Visual C++ Redistributable...'", "'Visual C++ bileşenleri kuruluyor...'"),
        # Asıl CloudStream Desktop'a dokunma: yalnızca Perde'nin eski MSI kurulumunu kaldır.
        ("(DisplayName = 'CloudStream-Desktop') or (DisplayName = 'CloudStream Desktop')", "(DisplayName = '%s') or (DisplayName = '%s')" % (EXE, NAME)),
        ("{localappdata}\\Programs\\CloudStream-Desktop", "{localappdata}\\Programs\\" + EXE),
        ("{commonpf}\\CloudStream-Desktop", "{commonpf}\\" + EXE),
        ("'Microsoft Edge WebView2 Runtime was not detected on your system.'", "'Bu bilgisayarda Microsoft Edge WebView2 bulunamadı.'"),
        ("'CloudStream Desktop uses WebView2 for streaming player controls.'", "'%s bazı oynatıcı denetimleri için WebView2 kullanır.'" % NAME),
        ("'Would you like Setup to download and install Microsoft Edge WebView2 now?'", "'Şimdi indirilip kurulsun mu?'"),
        ("'Do you also want to remove all CloudStream Desktop user data, watch history, bookmarks, and plugin caches?'",
         "'%s kullanıcı verileri (izleme geçmişi, kütüphane, eklentiler) de silinsin mi?'" % NAME),
        ("{userappdata}\\CloudStreamDesktop", "{userappdata}\\PerdeStreamDesktop"),
    ]
    for old, new in reps:
        if old in s:
            s = s.replace(old, new)
        elif new not in s:
            print('BULUNAMADI: installer/setup.iss', repr(old[:70]))
    open(p, 'w', encoding='utf-8-sig', newline='\r\n').write(s.replace('\r\n', '\n'))  # Inno: BOM'lu UTF-8


def icons():
    from PIL import Image
    src = Image.open(os.path.join(ROOT, 'perde', 'perde-ikon-512.png')).convert('RGBA')
    res = os.path.join(ROOT, 'desktop-app', 'src', 'main', 'resources')
    src.resize((1024, 1024), Image.LANCZOS).save(os.path.join(res, 'app_icon.png'))
    src.resize((64, 64), Image.LANCZOS).save(os.path.join(res, 'app_icon_small.png'))
    src.save(os.path.join(res, 'app_icon.ico'), sizes=[(16, 16), (24, 24), (32, 32), (48, 48), (64, 64), (128, 128), (256, 256)])


if __name__ == '__main__':
    sys.exit(main())
