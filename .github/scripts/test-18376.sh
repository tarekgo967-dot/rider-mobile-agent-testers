#!/usr/bin/env bash
set -u
TARGET="$1"
PKG="dev.togo.rider.offlinemap"
EV="evidence-v18376-${TARGET}"
mkdir -p "$EV"
note() { echo "$*" | tee -a "$EV/summary.txt"; }
adb wait-for-device
note "target=${TARGET} api=$(adb shell getprop ro.build.version.sdk | tr -d '\r') release=$(adb shell getprop ro.build.version.release | tr -d '\r') abi=$(adb shell getprop ro.product.cpu.abi | tr -d '\r')"
adb shell 'cat /proc/meminfo | head -3; getprop ro.product.model' | tee -a "$EV/summary.txt"

launch_and_measure() {
  label="$1"
  adb logcat -c || true; sleep 1
  note "=== LAUNCH ${label} $(date -Is)"
  t0=$(date +%s%3N)
  timeout 180 adb shell am start -W --activity-clear-task -n "$PKG/.MainActivity" > "$EV/launch-${label}.txt" 2>&1
  note "${label} am_start_exit=$? wall_ms=$(( $(date +%s%3N)-t0 ))"
  cat "$EV/launch-${label}.txt" | tee -a "$EV/summary.txt"
  cum=0; for s in 5 10 15 15; do sleep $s; cum=$((cum+s)); note "${label} pid_cum+${cum}s='$(adb shell pidof $PKG 2>/dev/null | tr -d '\r')'"; done
  if [ "${2:-}" = "waitstyle" ]; then
    waited=0
    while [ $waited -lt 180 ]; do
      adb logcat -d > "$EV/logcat-${label}-stylepoll.txt" 2>&1 || true
      if grep -q 'style-ready' "$EV/logcat-${label}-stylepoll.txt"; then note "${label} style-ready seen after extra_wait=${waited}s"; break; fi
      if [ -z "$(adb shell pidof $PKG 2>/dev/null | tr -d '\r ')" ]; then note "${label} pid dead before style-ready extra_wait=${waited}s"; break; fi
      sleep 10; waited=$((waited+10))
    done
    note "${label} style_wait_done extra_wait=${waited}s pid='$(adb shell pidof $PKG 2>/dev/null | tr -d '\r')'"
    adb shell input keyevent 4; sleep 3
    note "${label} pid_after_back='$(adb shell pidof $PKG 2>/dev/null | tr -d '\r')'"
    adb exec-out screencap -p > "$EV/screen-${label}-afterback.png" 2>/dev/null || true
    ls -l "$EV/screen-${label}-afterback.png" | tee -a "$EV/summary.txt"
  fi
  adb shell dumpsys activity activities > "$EV/activity-${label}.txt" 2>&1 || true
  grep -E 'topResumedActivity|ResumedActivity' "$EV/activity-${label}.txt" | head -3 | tee -a "$EV/summary.txt" || true
  adb logcat -d > "$EV/logcat-${label}-full.txt" 2>&1 || true
  grep -E 'FATAL EXCEPTION|VerifyError|NoSuchMethod|ResourcesNotFound|ANR in|bootguard122|style-ready|local-style-loaded|startup-progress|map-source|Process dev.togo.*has died|AndroidRuntime|crash110|startup-fail' "$EV/logcat-${label}-full.txt" > "$EV/grep-${label}.txt" || true
  note "--- grep ${label} ($(wc -l < "$EV/grep-${label}.txt") lines, logcat $(wc -l < "$EV/logcat-${label}-full.txt") lines) FATAL=$(grep -c 'FATAL EXCEPTION' "$EV/logcat-${label}-full.txt" || true) VerifyError=$(grep -c 'VerifyError' "$EV/logcat-${label}-full.txt" || true) style-ready=$(grep -c 'style-ready' "$EV/logcat-${label}-full.txt" || true) bootguard_begin=$(grep -c 'bootguard122 begin' "$EV/logcat-${label}-full.txt" || true) bootguard_ok=$(grep -c 'bootguard122 ok' "$EV/logcat-${label}-full.txt" || true) NoSuchMethod=$(grep -c 'NoSuchMethod' "$EV/logcat-${label}-full.txt" || true) ResourcesNotFound=$(grep -c 'ResourcesNotFound' "$EV/logcat-${label}-full.txt" || true) ---"
  head -80 "$EV/grep-${label}.txt" | tee -a "$EV/summary.txt"
  adb exec-out screencap -p > "$EV/screen-${label}.png" 2>/dev/null || true
  adb shell uiautomator dump /sdcard/window_dump.xml >/dev/null 2>&1; adb pull /sdcard/window_dump.xml "$EV/dump-${label}.xml" >/dev/null 2>&1 || true
  grep -o 'text="[^"]*"' "$EV/dump-${label}.xml" 2>/dev/null | sort -u > "$EV/texts-${label}.txt" || true
  ls -l "$EV/screen-${label}.png" | tee -a "$EV/summary.txt"
  note "${label} bootguard_prefs:"
  adb shell "cat /data/data/$PKG/shared_prefs/rider-bootguard.xml 2>&1; ls /data/data/$PKG/shared_prefs/ 2>&1" | tee -a "$EV/summary.txt"
  note "${label} cache_counts cache=$(adb shell "find /data/data/$PKG/cache -type f 2>/dev/null | wc -l" | tr -d '\r ') code_cache=$(adb shell "find /data/data/$PKG/code_cache -type f 2>/dev/null | wc -l" | tr -d '\r ') ext=$(adb shell "find /sdcard/Android/data/$PKG/cache -type f 2>/dev/null | wc -l" | tr -d '\r ')"
}

# 1) install + open 18372
adb uninstall "$PKG" > "$EV/uninstall.txt" 2>&1 || true
adb install rider-18372.apk 2>&1 | tee "$EV/install-18372.txt" | tee -a "$EV/summary.txt"
adb shell dumpsys package "$PKG" 2>/dev/null | grep -E 'versionCode=|versionName=' | head -2 | tee -a "$EV/summary.txt"
launch_and_measure 18372-fresh
adb shell am force-stop "$PKG"; sleep 2

# 2) seed dirty state
note "=== SEED $(date -Is)"
python3 - <<'PY'
import os, tarfile
base="/tmp/seed"; os.makedirs(base, exist_ok=True)
for name,count,sub,sz in [("cache",3000,30,1024),("code_cache",2000,20,512),("extcache",2000,20,2048)]:
    per=count//sub
    for d in range(sub):
        p=f"{base}/{name}/sub{d:02d}"; os.makedirs(p,exist_ok=True)
        for i in range(per):
            with open(f"{p}/f{i:03d}.bin","wb") as fh:
                fh.write(os.urandom(512)); fh.truncate(sz*(1+(i%64)))
for i in range(10):
    with open(f"{base}/cache/big{i}.bin","wb") as fh:
        fh.write(os.urandom(4096)); fh.truncate(3*1024*1024)
with tarfile.open("/tmp/seed.tar","w") as t:
    for n in ["cache","code_cache","extcache"]: t.add(f"{base}/{n}",arcname=n)
print("seed tar", os.path.getsize("/tmp/seed.tar"))
PY
ls -lh /tmp/seed.tar | tee -a "$EV/summary.txt"
adb root 2>&1 | tee -a "$EV/summary.txt"; sleep 3; adb wait-for-device
note "id after adb root: $(adb shell id 2>&1 | tr -d '\r')"
adb shell "ls -la /data/data/$PKG/; ls -la /data/data/$PKG/shared_prefs/ 2>&1; for f in /data/data/$PKG/shared_prefs/*.xml; do echo \"== \$f\"; cat \"\$f\"; echo; done" > "$EV/prefs-before-seed.txt" 2>&1
cat "$EV/prefs-before-seed.txt" | tee -a "$EV/summary.txt"
adb push /tmp/seed.tar /data/local/tmp/seed.tar 2>&1 | tee -a "$EV/summary.txt"
adb shell "
set -x
DATA=/data/data/$PKG
EXT=/sdcard/Android/data/$PKG
mkdir -p \$DATA/cache \$DATA/code_cache \$DATA/shared_prefs \$EXT/cache
cd /data/local/tmp && tar -xf seed.tar
cp -a cache/. \$DATA/cache/
cp -a code_cache/. \$DATA/code_cache/
cp -a extcache/. \$EXT/cache/
rm -rf /data/local/tmp/cache /data/local/tmp/code_cache /data/local/tmp/extcache /data/local/tmp/seed.tar
printf '%s\n' \"<?xml version='1.0' encoding='utf-8' standalone='yes' ?>\" '<map>' '    <string name=\"crash\">old crash 2026-12-20 RuntimeException</string>' '    <string name=\"crash110\">old crash110</string>' '    <string name=\"diag_pending\">old diag pending</string>' '    <string name=\"stage\">seed-old-stage</string>' '</map>' > \$DATA/shared_prefs/diag.xml
printf '%s\n' \"<?xml version='1.0' encoding='utf-8' standalone='yes' ?>\" '<map>' '    <float name=\"lat\" value=\"29.9765\" />' '    <float name=\"lng\" value=\"31.1313\" />' '    <string name=\"label\">seed-dest</string>' '</map>' > \$DATA/shared_prefs/rider-dest.xml
printf '%s\n' \"<?xml version='1.0' encoding='utf-8' standalone='yes' ?>\" '<map>' '    <float name=\"lat\" value=\"30.0444\" />' '    <float name=\"lng\" value=\"31.2357\" />' '    <string name=\"label\">seed-return</string>' '</map>' > \$DATA/shared_prefs/rider-return.xml
printf '%s\n' \"<?xml version='1.0' encoding='utf-8' standalone='yes' ?>\" '<map>' '    <int name=\"step\" value=\"3\" />' '    <boolean name=\"done\" value=\"false\" />' '</map>' > \$DATA/shared_prefs/rider-tour.xml
printf '%s\n' \"<?xml version='1.0' encoding='utf-8' standalone='yes' ?>\" '<map>' '    <string name=\"model\">seed-speed</string>' '</map>' > \$DATA/shared_prefs/togo_speed_model.xml
rm -f \$DATA/shared_prefs/rider-bootguard.xml
UID=\$(stat -c %u \$DATA); echo app_uid=\$UID
chown -R \$UID:\$UID \$DATA/cache \$DATA/code_cache \$DATA/shared_prefs
chmod 771 \$DATA/cache \$DATA/code_cache \$DATA/shared_prefs
chmod 660 \$DATA/shared_prefs/*.xml
sync
echo seeded_counts cache=\$(find \$DATA/cache -type f | wc -l) code_cache=\$(find \$DATA/code_cache -type f | wc -l) ext=\$(find \$EXT/cache -type f | wc -l)
du -sh \$DATA/cache \$DATA/code_cache \$EXT/cache
ls -la \$DATA/shared_prefs/
ls \$DATA/shared_prefs/rider-bootguard.xml 2>&1
" 2>&1 | tee "$EV/seed.txt" | tee -a "$EV/summary.txt"

# 3) upgrade in place to 18373, no wipe
note "=== UPGRADE 18373 $(date -Is)"
adb install -r rider-18373.apk 2>&1 | tee "$EV/install-18373.txt" | tee -a "$EV/summary.txt"
adb shell dumpsys package "$PKG" 2>/dev/null | grep -E 'versionCode=|versionName=|firstInstallTime|lastUpdateTime' | head -4 | tee -a "$EV/summary.txt"
launch_and_measure 18373-attempt1

# 4) attempts 2 and 3
for n in 2 3; do
  adb shell am force-stop "$PKG"; sleep 2
  launch_and_measure 18373-attempt$n
done
# 5) upgrade in place 18373 -> 18376 over same seeded/crashed state
adb shell am force-stop "$PKG"; sleep 2
note "=== UPGRADE 18376 $(date -Is)"
adb install -r rider-18376.apk 2>&1 | tee "$EV/install-18376.txt" | tee -a "$EV/summary.txt"
adb shell dumpsys package "$PKG" 2>/dev/null | grep -E 'versionCode=|versionName=|firstInstallTime|lastUpdateTime' | head -4 | tee -a "$EV/summary.txt"
note "=== COMPILE VERIFY 18376 $(date -Is)"
timeout 300 adb shell cmd package compile -m verify -f "$PKG" > "$EV/compile-verify-18376.txt" 2>&1; cv_exit=$?
note "compile_verify_exit=${cv_exit}"
cat "$EV/compile-verify-18376.txt" | tee -a "$EV/summary.txt"
launch_and_measure 18376-attempt1 waitstyle
for n in 2 3; do
  adb shell am force-stop "$PKG"; sleep 2
  launch_and_measure 18376-attempt$n waitstyle
done

# 6) FRESH 18376: uninstall wipes data, compile verify BEFORE first open, 3 cold opens
adb shell am force-stop "$PKG"; sleep 2
note "=== FRESH 18376 $(date -Is)"
adb uninstall "$PKG" > "$EV/uninstall-fresh.txt" 2>&1 || true
adb install rider-18376.apk 2>&1 | tee "$EV/install-18376-fresh.txt" | tee -a "$EV/summary.txt"
adb shell dumpsys package "$PKG" 2>/dev/null | grep -E 'versionCode=|versionName=|firstInstallTime|lastUpdateTime' | head -4 | tee -a "$EV/summary.txt"
note "=== COMPILE VERIFY 18376 FRESH $(date -Is)"
timeout 300 adb shell cmd package compile -m verify -f "$PKG" > "$EV/compile-verify-18376-fresh.txt" 2>&1; cv_exit=$?
note "compile_verify_fresh_exit=${cv_exit}"
cat "$EV/compile-verify-18376-fresh.txt" | tee -a "$EV/summary.txt"
launch_and_measure 18376-fresh-attempt1 waitstyle
for n in 2 3; do
  adb shell am force-stop "$PKG"; sleep 2
  launch_and_measure 18376-fresh-attempt$n waitstyle
done
note "VERDICT-INPUT dirty+fresh done; PASS iff every 18376 grep line FATAL=0 VerifyError=0 NoSuchMethod=0 ResourcesNotFound=0 (Rider-scoped), pid alive, style-ready present, both compile-verify Success exit 0"
note "DONE $(date -Is)"
# never fail the job on app death: evidence is the result
exit 0
