#!/usr/bin/env bash
# Rebuild Rider 18376 APK from channel 18350 + zstd patch kept in this repo.
# No source, no secrets: patch parts + public channel parts only, sha256 verified.
set -euo pipefail
python3 - <<'PYEOF'
import hashlib, urllib.request
UA = {"User-Agent": "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 Chrome/120 Safari/537.36"}
BASE = "https://rider-updates.togo-rider-test.pages.dev/updates/18350/"
blob = b""
for i in range(10):
    name = f"rider-18350.apk.part{i:02d}"
    with urllib.request.urlopen(urllib.request.Request(BASE + name, headers=UA), timeout=120) as r:
        blob += r.read()
h = hashlib.sha256(blob).hexdigest()
print("18350 size", len(blob), "sha256", h)
assert len(blob) == 79900523
assert h == "e2283f588e910fcee701cffec27a14b63d898e999d8a61a97eb2daaaf6a287b2"
open("rider-18350.apk", "wb").write(blob)
PYEOF
cat patch18376/part00.b64 patch18376/part01.b64 | grep -v '^#' | base64 -d > patch-18350-to-18376.zst
echo "78b644ac396aaa8a0a92e35d366489b313d9e4151a604bde54cb030e0c933dc8  patch-18350-to-18376.zst" | sha256sum -c -
zstd -d --long=27 --patch-from=rider-18350.apk patch-18350-to-18376.zst -o rider-18376.apk -f
echo "72f0c157a10fc85d4cecbc3210df5c84310f2acd3cd8ddba929b7bc8444c3e52  rider-18376.apk" | sha256sum -c -
ls -l rider-18376.apk
