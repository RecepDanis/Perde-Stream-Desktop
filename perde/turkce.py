# SPDX-License-Identifier: GPL-3.0-or-later
"""Arayüzü Türkçeleştirir: perde/ceviriler.tsv (İngilizce<TAB>Türkçe).
Yazı yalnızca ekrana yazıldığı yerde değişir (Text(...), text/title/label/... =, bildirim, enum başlığı);
karşılaştırılan ya da kaydedilen değerlere dokunulmaz."""
import os, re, sys
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
BASE = os.path.join(ROOT, 'desktop-app', 'src', 'main', 'kotlin', 'com', 'lagradost', 'cloudstream3', 'desktop')
NAV = {'Home', 'Search', 'Library', 'Extensions', 'Settings', 'Watch History', 'Explore & Catalogs', 'Manga', 'Downloads'}
CTX = r'(?:\bText\(\s*(?:text\s*=\s*)?|\b(?:text|title|label|subtitle|description|placeholder|message|confirmText|dismissText|buttonText|header|tooltip|hint)\s*=\s*|\bshow(?:Success|Error|Info)\(\s*|^\s*[A-Z][A-Z0-9_]*\(\s*)'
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
        line = line.rstrip('\n').rstrip('\r')
        if '\t' in line:
            en, tr = line.split('\t', 1)
            pairs[en] = tr
    alt = '|'.join(re.escape(k) for k in sorted(pairs, key=len, reverse=True))
    rx = re.compile('(' + CTX + ')"(' + alt + ')"', re.M)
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
                def rep(m):
                    if m.group(2) in NAV and 'Text(' not in m.group(1):
                        return m.group(0)
                    return m.group(1) + '"' + pairs[m.group(2)] + '"'
                t = rx.sub(rep, s)
            if t != s:
                c = sum(1 for a, b in zip(s.splitlines(), t.splitlines()) if a != b)
                n += c; files += 1
                open(p, 'w', encoding='utf-8', newline='').write(t)
    print('türkçe: %d dosyada %d satır' % (files, n))


if __name__ == '__main__':
    sys.exit(main())
