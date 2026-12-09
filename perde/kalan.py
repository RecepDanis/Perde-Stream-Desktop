# Görünen bağlamlarda (turkce.py CTX) hâlâ İngilizce kalan yazıları listeler -> perde/kalan.txt
import os, re, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import turkce
ROOT = turkce.ROOT; BASE = turkce.BASE
SKIP = ('/manga', '/mihon', '/debrid', '/discord', '/tracking', '/sync', '/studio', '/sandbox', '/dev/', '/perde', '/torrent', '/explore', '/profile/')
SKIPF = ('SettingsAccounts', 'SettingsIntegrations', 'SettingsDeveloper', 'SettingsLogcat', 'SettingsDiagnostic', 'SettingsAdvanced', 'SettingsDebrid', 'SettingsCustomSites', 'SettingsSearchIndex', 'SettingsStorageEngine', 'MihonExtensionsTab', 'Torbox', 'AniList', 'Simkl', 'Trakt', 'Mal', 'DetailsTrackerDrawer', 'SettingsExploreCatalogs', 'SettingsPosterEditor', 'Downloads', 'SettingsDownload', 'Tracker', 'Shadow', 'Backup', 'Debug', 'Logcat')
CTX2 = turkce.CTX.replace('|header|', '|header|subtitleText|desc|summary|badge|emptyText|caption|body|heading|confirmLabel|actionLabel|sectionTitle|')
rx = re.compile('(' + CTX2 + ')"((?:[^"\\\n]|\\.)*)"', re.M)
done = set(); trs = set()
for line in open(os.path.join(ROOT, 'perde', 'ceviriler.tsv'), encoding='utf-8'):
    if '\t' in line: done.add(line.split('\t')[0])
out = {}
for d, _, fs in os.walk(BASE):
    rel = '/' + os.path.relpath(d, BASE).replace(os.sep, '/') + '/'
    if any(s in rel for s in SKIP): continue
    for f in fs:
        if not f.endswith('.kt') or any(f.startswith(x) or x in f for x in SKIPF): continue
        s = open(os.path.join(d, f), encoding='utf-8').read()
        for m in rx.finditer(s):
            t = m.group(2)
            plain = re.sub(r'\$\{[^}]*\}|\$[a-zA-Z_][\w.]*', '', t)
            if not re.search(r'[A-Za-z]{2}', plain) or not re.search(r'[a-z]', plain): continue
            if re.search(r'[çğıöşüÇĞİÖŞÜ]', t) or t in done or t in trs: continue
            if ' ' not in t and re.fullmatch(r'[A-Za-z_][\w$]*', t) and (re.search(r'[a-z][A-Z]|_', t) or t[0].islower()): continue
            if re.fullmatch(r'[\w.-]+\.(ttf|png|json|kt|md|svg)', t): continue
            out.setdefault(t, rel + f)
with open(os.path.join(ROOT, 'perde', 'kalan.txt'), 'w', encoding='utf-8') as w:
    for t, f in out.items(): w.write(t + '\n')
print(len(out))
