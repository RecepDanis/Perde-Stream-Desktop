# SPDX-License-Identifier: GPL-3.0-or-later
"""Arayüzü Türkçeleştirir: perde/ceviriler.tsv (İngilizce<TAB>Türkçe).
Yazı yalnızca ekrana yazıldığı yerde değişir (Text(...), text/title/label/... =, bildirim);
karşılaştırılan ya da kaydedilen değerlere dokunulmaz. Enum başlıkları yalnızca ENUM_FILES içinde
çevrilir (başka enum'ların başlıkları ayar olarak kaydediliyor, ör. DockPosition)."""
import os, re, sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
BASE = os.path.join(ROOT, 'desktop-app', 'src', 'main', 'kotlin', 'com', 'lagradost', 'cloudstream3', 'desktop')
NAV = {'Home', 'Search', 'Library', 'Extensions', 'Settings', 'Watch History', 'Explore & Catalogs', 'Manga', 'Downloads'}
NAMES = ('text|title|label|subtitle|description|placeholder|message|confirmText|dismissText|buttonText|header|tooltip|hint'
         '|subtitleText|desc|summary|badge|emptyText|caption|body|heading|confirmLabel|actionLabel|sectionTitle')
CTX = r'\bText\(\s*(?:text\s*=\s*)?|\b(?:' + NAMES + r')\s*=\s*|\bshow(?:Success|Error|Info)\(\s*'
ENUM = r'^\s*[A-Z][A-Z0-9_]*\(\s*'
ENUM_FILES = ('ComposeSettingsScreen.kt',)
DESKTOP_STRINGS = {
    'Home': 'Ana Sayfa', 'Search': 'Ara', 'Library': 'Kütüphane', 'Extensions': 'Eklentiler', 'Settings': 'Ayarlar',
    'No Providers Found': 'Kaynak bulunamadı',
    'Please go to the Extensions tab to install some plugins.': 'Eklentiler sekmesinden birkaç eklenti kur.',
    'Go to Extensions': 'Eklentilere git', 'Installed': 'Kurulu', 'Browse': 'Göz at', 'Add Repository': 'Depo ekle',
    'Repository URL': 'Depo adresi', 'Repository Name (Optional)': 'Depo adı (isteğe bağlı)', 'Add': 'Ekle',
    'Cancel': 'Vazgeç', 'No extensions installed': 'Kurulu eklenti yok', 'Updates': 'Güncellemeler',
    'No recent updates': 'Yeni güncelleme yok', 'updated to': 'güncellendi:', 'installed': 'kuruldu',
    'Watch Trailer': 'Fragmanı izle', 'More Info': 'Daha fazla bilgi',
}


def main():
    pairs = {}
    for line in open(os.path.join(ROOT, 'perde', 'ceviriler.tsv'), encoding='utf-8'):
        line = line.rstrip('\r\n')
        if '\t' in line:
            en, tr = line.split('\t', 1)
            pairs[en] = tr
    alt = '|'.join(re.escape(k) for k in sorted(pairs, key=len, reverse=True))
    rx = re.compile('(' + CTX + ')"(' + alt + ')"', re.M)
    rx_enum = re.compile('(' + CTX + '|' + ENUM + ')"(' + alt + ')"', re.M)

    def rep(m):
        if m.group(2) in NAV and re.match(r'title\s*=', m.group(1)):
            satir = m.string[m.string.rfind('\n', 0, m.start()) + 1:m.start()]
            if 'Header(' not in satir:
                return m.group(0)  # ekran adı olarak karşılaştırılıyor olabilir
        return m.group(1) + '"' + pairs[m.group(2)] + '"'

    n = files = 0
    for d, _, fs in os.walk(BASE):
        for f in fs:
            if not f.endswith('.kt'):
                continue
            p = os.path.join(d, f)
            s = open(p, encoding='utf-8').read()
            if f == 'DesktopStrings.kt':
                t = s
                for en, tr in DESKTOP_STRINGS.items():
                    t = re.sub(r'(const val [A-Z_]+ = )"' + re.escape(en) + '"', lambda m: m.group(1) + '"' + tr + '"', t)
            else:
                t = (rx_enum if f in ENUM_FILES else rx).sub(rep, s)
            if t != s:
                n += sum(1 for a, b in zip(s.splitlines(), t.splitlines()) if a != b)
                files += 1
                open(p, 'w', encoding='utf-8', newline='').write(t)
    print('türkçe: %d dosyada %d satır' % (files, n))


if __name__ == '__main__':
    sys.exit(main())
