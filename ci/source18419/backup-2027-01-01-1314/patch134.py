import pathlib, re, shutil
D = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18434-2027-01-01"
B = D/"tree134/app"
OFF = "smali_classes2/dev/togo/rider/offlinemap/"
S = "Ldev/togo/rider/source18419/"

page = B/(OFF+"ProfilePage.smali")
old = page.read_text()
kept = []
for name in ["render$default"]:
    m = re.search(r"^\.method public static synthetic " + re.escape(name)
                  + r"\(.*?^\.end method$", old, re.M | re.S)
    assert m, name
    kept.append(m.group(0))
synthetic = re.search(
    r"^\.method public synthetic constructor <init>\(Landroid/content/Context;"
    r"Ldev/togo/rider/offlinemap/ProfileStyle;ILkotlin/jvm/internal/DefaultConstructorMarker;\)V"
    r".*?^\.end method$", old, re.M | re.S)
assert synthetic
kept.append(synthetic.group(0))

colors = ["AVATAR_BG","BG","DANGER","FIELD_BG","IC_BG","IC_INK","INK",
          "LINE","MUTED","ORANGE","SECTION","SHIFT_BG","SHUT_BG",
          "SHUT_INK","SUCCESS_INK"]
access = []
for c in colors:
    access.append(f""".method public static final synthetic access$get{c}$cp()I
    .locals 1

    sget v0, {S}ProfileView;->{c}:I

    return v0
.end method""")

page.write_text(f""".class public final Ldev/togo/rider/offlinemap/ProfilePage;
.super {S}ProfileView;
.source "ProfilePage.kt"

# 18434: الجسم كله في ProfileView (سورس Java مترجم في classes5.dex)
# Companion وrender$default والكونستركتور الافتراضي بنفس التوقيع الأصلي
# access$get*$cp بتقرأ ثوابت ProfileView بنفس قيم clinit الأصلية

.field public static final Companion:Ldev/togo/rider/offlinemap/ProfilePage$Companion;

.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ldev/togo/rider/offlinemap/ProfilePage$Companion;

    const/4 v1, 0x0

    invoke-direct {{v0, v1}}, Ldev/togo/rider/offlinemap/ProfilePage$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Ldev/togo/rider/offlinemap/ProfilePage;->Companion:Ldev/togo/rider/offlinemap/ProfilePage$Companion;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ldev/togo/rider/offlinemap/ProfileStyle;)V
    .locals 0

    invoke-direct {{p0, p1, p2}}, {S}ProfileView;-><init>(Landroid/content/Context;Ldev/togo/rider/offlinemap/ProfileStyle;)V

    return-void
.end method

""" + "\n\n".join(kept + access) + "\n")
print("ProfilePage", len(old.splitlines()), "->",
      len(page.read_text().splitlines()))

for name in [f"ProfilePage$$ExternalSyntheticLambda{i}" for i in range(7)] + [
        "ProfilePage$push$1", "ProfilePage$scoreRow$half$1",
        "ProfilePage$scoreRow$rule$1", "ProfilePage$WhenMappings",
        "ProfilePage$Bar", "ProfilePage$NumSpan"]:
    lam = B/(OFF+name+".smali")
    print(lam.name, len(lam.read_text().splitlines()), "deleted")
    lam.unlink()

# classes5.dex الجديد من CI
dst = B/"unknown/classes5.dex"
shutil.copy2(D/"classes5.dex", dst)
print("classes5.dex", dst.stat().st_size)

def patch(rel, old_s, new_s, name):
    p = B/rel; txt = p.read_text()
    assert txt.count(old_s) == 1, f"{name}: {txt.count(old_s)}"
    p.write_text(txt.replace(old_s, new_s)); print("OK", name)

patch("apktool.yml", "versionCode: 18433", "versionCode: 18434",
      "versionCode")
patch("smali/dev/togo/rider/offlinemap/BuildConfig.smali",
      ".field public static final VERSION_CODE:I = 0x4801",
      ".field public static final VERSION_CODE:I = 0x4802",
      "BuildConfig-VERSION_CODE")
print("ALL PATCHED")
