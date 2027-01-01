import pathlib, re
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18433-2027-01-01/tree133/app"
OFF = "smali_classes2/dev/togo/rider/offlinemap/"
S = "Ldev/togo/rider/source18419/"

page = B/(OFF+"WalletPage.smali")
old = page.read_text()
kept = []
for name in ["dismissSheet$default", "render$default"]:
    m = re.search(r"^\.method public static synthetic " + re.escape(name)
                  + r"\(.*?^\.end method$", old, re.M | re.S)
    assert m, name
    kept.append(m.group(0))
clinit = re.search(r"^\.method static constructor <clinit>\(\)V.*?^\.end method$",
                   old, re.M | re.S)
assert clinit
page.write_text(f""".class public final Ldev/togo/rider/offlinemap/WalletPage;
.super {S}WalletView;
.source "WalletPage.kt"

# 18433: الجسم كله في WalletView (سورس Java مترجم في classes5.dex)
# Companion و$defaults بنفس التوقيع الأصلي حرفيًا

.field public static final Companion:Ldev/togo/rider/offlinemap/WalletPage$Companion;

{clinit.group(0)}

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {{p0, p1}}, {S}WalletView;-><init>(Landroid/content/Context;)V

    return-void
.end method

""" + "\n\n".join(kept) + "\n")
print("WalletPage", len(old.splitlines()), "->",
      len(page.read_text().splitlines()))

for name in [f"WalletPage$$ExternalSyntheticLambda{i}" for i in range(9)] + [
        f"WalletPage$tiles${i}" for i in range(1, 4)]:
    lam = B/(OFF+name+".smali")
    print(lam.name, len(lam.read_text().splitlines()), "deleted")
    lam.unlink()

def patch(rel, old_s, new_s, name):
    p = B/rel; txt = p.read_text()
    assert txt.count(old_s) == 1, f"{name}: {txt.count(old_s)}"
    p.write_text(txt.replace(old_s, new_s)); print("OK", name)

patch("apktool.yml", "versionCode: 18432", "versionCode: 18433",
      "versionCode")
patch("smali/dev/togo/rider/offlinemap/BuildConfig.smali",
      ".field public static final VERSION_CODE:I = 0x4800",
      ".field public static final VERSION_CODE:I = 0x4801",
      "BuildConfig-VERSION_CODE")
print("ALL PATCHED")
