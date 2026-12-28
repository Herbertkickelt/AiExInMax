#!/usr/bin/env python3
"""
Verifiziert den Modell-Katalog (ModelCatalog.java) gegen die Live-APIs.
Laeuft in der CI bei jedem Push - bricht den Build ab, wenn ein Modell
nicht mehr existiert oder als 'free' markiert ist, aber Geld kostet.
Exit-Code 1 = Fehler (CI rot), 0 = alles OK.
"""
import json, re, sys, urllib.request, os

SRC = os.path.join(os.path.dirname(__file__), '..', 'app', 'src', 'main', 'java', 'com', 'ghostmax', 'ModelCatalog.java')
OR_URL = 'https://openrouter.ai/api/v1/models'

def fetch(url):
    req = urllib.request.Request(url, headers={'User-Agent': 'GhostMax-Catalog-Check'})
    with urllib.request.urlopen(req, timeout=30) as r:
        return json.load(r)

def main():
    src = open(SRC, encoding='utf-8').read()
    pat = re.compile(
        r'new ModelEntry\("([^"]+)",\s*"([^"]+)",\s*"([^"]*)",\s*"([^"]+)",\s*"([^"]+)",'
        r'\s*"([^"]*)",\s*(true|false),\s*(true|false),\s*([A-Z_]+|"[^"]+")\s*\)')
    consts = dict(re.findall(r'String (\w+) = "([^"]+)"', src))

    try:
        data = fetch(OR_URL)['data']
    except Exception as e:
        print(f'::warning::OpenRouter nicht erreichbar ({e}) - Skip Modell-Check')
        return 0
    ids = {m['id'] for m in data}
    free_ids = {m['id'] for m in data
                if m.get('pricing', {}).get('prompt', '1') == '0'
                and m.get('pricing', {}).get('completion', '1') == '0'}

    errors, checked = [], 0
    for m in pat.finditer(src):
        name, prov, mid, cat, ft, desc, needs, free, url = m.groups()
        url = consts.get(url, url.strip('"'))
        checked += 1
        if not url:
            errors.append(f'{name}: keine apiBase-URL')
        if prov == 'OpenRouter':
            if mid not in ids:
                errors.append(f'{name}: Modell "{mid}" existiert NICHT mehr bei OpenRouter')
            elif (free == 'true') != (mid in free_ids):
                errors.append(f'{name}: free={free}, aber API sagt free={mid in free_ids} ({mid})')

    print(f'Katalog: {checked} Eintraege geprueft, {len(errors)} Fehler')
    for e in errors:
        print(f'  ::error::{e}')
    return 1 if errors else 0

if __name__ == '__main__':
    sys.exit(main())
