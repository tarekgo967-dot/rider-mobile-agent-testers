import pathlib, re
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18432-2027-01-01/tree132/app"
OFF = "smali/dev/togo/rider/offlinemap/"
S = "Ldev/togo/rider/source18419/"

def wrapper(page_name, view_name, defaults, extra_fields=""):
    page = B/(OFF+page_name+".smali")
    old = page.read_text()
    kept = []
    for name in defaults:
        m = re.search(r"^\.method public static synthetic " + re.escape(name)
                      + r"\(.*?^\.end method$", old, re.M | re.S)
        assert m, name
        kept.append(m.group(0))
    page.write_text(f""".class public final Ldev/togo/rider/offlinemap/{page_name};
.super {S}{view_name};
.source "{page_name}.kt"

# 18432: الجسم كله في {view_name} (سورس Java مترجم في classes5.dex)
# $defaults بنفس التوقيع الأصلي حرفيًا
{extra_fields}
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {{p0, p1}}, {S}{view_name};-><init>(Landroid/content/Context;)V

    return-void
.end method

""" + "\n\n".join(kept) + "\n")
    print(page_name, len(old.splitlines()), "->",
          len(page.read_text().splitlines()))

wrapper("AccountPage", "AccountView", ["render$default"], extra_fields="""
.field public static final NA:Ljava/lang/String; = "\\u063a\\u064a\\u0631 \\u0645\\u062a\\u0627\\u062d"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final TAG:Ljava/lang/String; = "rider-account"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field
""")
wrapper("AssignmentsPage", "AssignmentsPageView", ["render$default"])

for name in [f"AccountPage$$ExternalSyntheticLambda{i}" for i in range(4)] + [
        "AccountPage$Companion"] + \
        [f"AssignmentsPage$$ExternalSyntheticLambda{i}" for i in range(6)] + [
        "AssignmentsPage$card$1$2$2$1", "AssignmentsPage$card$1$2$2$2"]:
    lam = B/(OFF+name+".smali")
    print(lam.name, len(lam.read_text().splitlines()), "deleted")
    lam.unlink()

def patch(rel, old, new, name):
    p = B/rel; txt = p.read_text()
    assert txt.count(old) == 1, f"{name}: {txt.count(old)}"
    p.write_text(txt.replace(old, new)); print("OK", name)

patch("apktool.yml", "versionCode: 18431", "versionCode: 18432",
      "versionCode")
patch(OFF+"BuildConfig.smali",
      ".field public static final VERSION_CODE:I = 0x47ff",
      ".field public static final VERSION_CODE:I = 0x4800",
      "BuildConfig-VERSION_CODE")
print("ALL PATCHED")
