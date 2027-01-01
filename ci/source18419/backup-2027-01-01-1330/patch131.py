import pathlib, re
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18431-2027-01-01/tree131/app"
OFF = "smali/dev/togo/rider/offlinemap/"
S = "Ldev/togo/rider/source18419/"

# --- SettingsPage: غلاف رفيع يرث SettingsView + $defaults الأصلية ---
page = B/(OFF+"SettingsPage.smali")
old = page.read_text()
defaults = []
for name in ["render$default", "setPlaceStatus$default", "setStatus$default"]:
    m = re.search(r"^\.method public static synthetic " + re.escape(name)
                  + r"\(.*?^\.end method$", old, re.M | re.S)
    assert m, name
    defaults.append(m.group(0))
page.write_text(f""".class public final Ldev/togo/rider/offlinemap/SettingsPage;
.super {S}SettingsView;
.source "SettingsPage.kt"

# 18431: الجسم كله في SettingsView (سورس Java مترجم في classes5.dex)
# $defaults بنفس التوقيع الأصلي، وSettingsPage$Place فضلت زي ما هي

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {{p0, p1}}, {S}SettingsView;-><init>(Landroid/content/Context;)V

    return-void
.end method

""" + "\n\n".join(defaults) + "\n")
print("SettingsPage", len(old.splitlines()), "->",
      len(page.read_text().splitlines()))
for name in [f"SettingsPage$$ExternalSyntheticLambda{i}" for i in range(7)] + [
        "SettingsPage$placeCard$8", "SettingsPage$placeCard$9",
        "SettingsPage$placeCard$11", "SettingsPage$sectionAlarm$2",
        "SettingsPage$sectionAlarm$6", "SettingsPage$sectionAlarm$11",
        "SettingsPage$sectionProfile$8"]:
    lam = B/(OFF+name+".smali")
    print(lam.name, len(lam.read_text().splitlines()), "deleted")
    lam.unlink()

def patch(rel, old, new, name):
    p = B/rel; txt = p.read_text()
    assert txt.count(old) == 1, f"{name}: {txt.count(old)}"
    p.write_text(txt.replace(old, new)); print("OK", name)

patch("apktool.yml", "versionCode: 18430", "versionCode: 18431",
      "versionCode")
patch(OFF+"BuildConfig.smali",
      ".field public static final VERSION_CODE:I = 0x47fe",
      ".field public static final VERSION_CODE:I = 0x47ff",
      "BuildConfig-VERSION_CODE")

# إصلاح عيب قديم كشفته بوابة 18431: Delete102 كان بينده Typefaces.bold()
# على p1 بدل v1 (INSTANCE) في onClick/onClick/run فالكلاس كله VerifyError
# وصفحة الإعدادات بتوقع التطبيق عند الفتح (موجود قبل 18431).
d = B/"smali_classes2/dev/togo/rider/offlinemap/Delete102.smali"
txt = d.read_text()
bad = "invoke-virtual {p1}, Ldev/togo/rider/offlinemap/Typefaces;->bold()"
assert txt.count(bad) == 3, txt.count(bad)
d.write_text(txt.replace(bad,
    "invoke-virtual {v1}, Ldev/togo/rider/offlinemap/Typefaces;->bold()"))
print("OK Delete102 bold receiver x3")
print("ALL PATCHED")
