# Çevrilecek arayüz yazılarını bulur (yalnızca görünen bölümler). Çıktı: perde/aday.json {dosya: [yazı, ...]}
import os, re, json, sys
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
BASE = os.path.join(ROOT, 'desktop-app', 'src', 'main', 'kotlin', 'com', 'lagradost', 'cloudstream3', 'desktop')
SKIP_DIRS = ('manga', 'mihon', 'debrid', 'discord', 'tracking', 'sync', 'studio', 'shadow', 'sandbox', '/dev', 'backup', 'perde', 'torrent', '/explore', '/metadata', '/badges', '/subtitles', '/network', '/download', '/models', '/domain', '/data', '/repo', '/di', '/init', '/core', '/profile')
SKIP_FILES = ('SettingsAccounts', 'SettingsIntegrations', 'SettingsDeveloper', 'SettingsLogcat', 'SettingsDiagnostic', 'SettingsAdvanced',
              'SettingsDebrid', 'SettingsCustomSites', 'SettingsSearchIndex', 'SettingsStorageEngine', 'DesktopStrings', 'MihonExtensionsTab', 'Torbox', 'AniList', 'DetailsTrackerDrawer', 'AppConfig', 'DefaultRootComponent', 'BaseMpvPlayer', 'PlayerConfig', 'SettingsExploreCatalogs', 'SettingsPosterEditor', 'StreamTechTag', 'Simkl', 'Mal', 'Trakt')
LIT = re.compile(r'"((?:[^"\\n]|\.)*)"')
BAD_LINE = re.compile(r'AppLogger|Log\.|println|throw |Exception\(|require\(|check\(|error\(|@JsonProperty|getKey|setKey|Regex\(|\.matches|startsWith|endsWith|contains\(|equals\(|== "|!= "|header\(|"User-Agent"|mapOf\("|key =|Key\(|label = "[a-z]')
out, total = {}, 0
for d, _, fs in os.walk(BASE):
    rel_d = '/' + os.path.relpath(d, BASE).replace(os.sep, '/')
    if any(s in rel_d for s in SKIP_DIRS):
        continue
    for f in fs:
        if not f.endswith('.kt') or any(f.startswith(s) for s in SKIP_FILES):
            continue
        p = os.path.join(d, f)
        found = []
        for line in open(p, encoding='utf-8'):
            if BAD_LINE.search(line) or line.strip().startswith(('//', '*', 'import', 'package')):
                continue
            for m in LIT.finditer(line):
                s = m.group(1)
                plain = re.sub(r'\$\{[^}]*\}|\$[a-zA-Z_][a-zA-Z0-9_.]*', '', s)
                if not re.search(r'[A-Za-z]{2}', plain) or not re.match(r'^\W*[A-Z]', plain):
                    continue
                if re.fullmatch(r'[A-Z0-9_]+', plain) or re.fullmatch(r'[A-Za-z]+[A-Z][a-z]+[A-Za-z]*', plain) and ' ' not in plain:
                    continue  # SABİT_ADLAR, camelCase anahtarlar
                if re.search(r'https?://|\.json|\.kt|/', plain) and ' ' not in plain:
                    continue
                if s not in found:
                    found.append(s)
        if found:
            out[os.path.relpath(p, os.path.join(ROOT, 'desktop-app', 'src', 'main', 'kotlin', 'com', 'lagradost', 'cloudstream3', 'desktop')).replace(os.sep, '/')] = found
            total += len(found)
json.dump(out, open(os.path.join(ROOT, 'perde', 'aday.json'), 'w', encoding='utf-8'), ensure_ascii=False, indent=1)
uniq = {s for v in out.values() for s in v}
print('dosya', len(out), 'yazı', total, 'farklı', len(uniq))
