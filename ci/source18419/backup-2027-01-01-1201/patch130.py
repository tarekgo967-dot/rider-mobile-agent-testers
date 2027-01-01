import pathlib, re
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18430-2027-01-01/tree130/app"
OFF = "smali/dev/togo/rider/offlinemap/"
S = "Ldev/togo/rider/source18419/"

# --- SpeedModel: غلافات public static declared-synchronized إلى SpeedModelView ---
P = B/(OFF+"SpeedModel.smali")
old = P.read_text()
methods = []
for m in re.finditer(r"^\.method (public static declared-synchronized) (\w+)\(([^)]*)\)(\S+)$", old, re.M):
    methods.append(m.groups())
print("SpeedModel public methods", len(methods))
out = [".class public final Ldev/togo/rider/offlinemap/SpeedModel;",
       ".super Ljava/lang/Object;",
       '.source "SpeedModel.java"',
       "",
       "# 18430: الجسم كله في SpeedModelView (سورس Java مترجم في classes5.dex)",
       "# الغلافات declared-synchronized زي الأصل فالقفل على SpeedModel.class",
       "",
       ".method private constructor <init>()V",
       "    .locals 0",
       "",
       "    invoke-direct {p0}, Ljava/lang/Object;-><init>()V",
       "",
       "    return-void",
       ".end method", ""]
for mods, name, args, ret in methods:
    arg_types = re.findall(r"L[^;]+;|\[[^ ]+|[ZBCSIFJD]", args)
    regs = []
    r = 0
    for t in arg_types:
        regs.append(f"p{r}")
        if t in "JD":
            regs.append(f"p{r+1}")
            r += 2
        else:
            r += 1
    reg_str = ", ".join(regs)
    invoke = (f"invoke-static/range {{{regs[0]} .. {regs[-1]}}}"
              if len(regs) > 5 else f"invoke-static {{{reg_str}}}")
    out += [f".method {mods} {name}({args}){ret}",
            "    .locals 2", "",
            f"    {invoke}, {S}SpeedModelView;->{name}({args}){ret}"]
    if ret == "V":
        out += ["", "    return-void"]
    elif ret in "JD":
        out += ["", "    move-result-wide v0", "", "    return-wide v0"]
    elif ret.startswith("L") or ret.startswith("["):
        out += ["", "    move-result-object v0", "", "    return-object v0"]
    else:
        out += ["", "    move-result v0", "", "    return v0"]
    out += [".end method", ""]
P.write_text("\n".join(out))
print("SpeedModel", len(old.splitlines()), "->", len(P.read_text().splitlines()))

# --- LoginPage: غلاف رفيع يرث LoginView + Companion + render$default ---
login = B/(OFF+"LoginPage.smali")
old_login = login.read_text()
# render$default الأصلي حرفيًا (توقيعه مرجع خارجي من MainActivity)
m = re.search(r"^\.method public static synthetic render\$default\(.*?^\.end method$",
              old_login, re.M | re.S)
assert m, "render$default not found"
render_default = m.group(0)
login.write_text(f""".class public final Ldev/togo/rider/offlinemap/LoginPage;
.super {S}LoginView;
.source "LoginPage.kt"

# 18430: الجسم كله في LoginView (سورس Java مترجم في classes5.dex)
# Companion وrender$default بنفس التوقيع الأصلي

.field public static final Companion:Ldev/togo/rider/offlinemap/LoginPage$Companion;

.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ldev/togo/rider/offlinemap/LoginPage$Companion;

    const/4 v1, 0x0

    invoke-direct {{v0, v1}}, Ldev/togo/rider/offlinemap/LoginPage$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Ldev/togo/rider/offlinemap/LoginPage;->Companion:Ldev/togo/rider/offlinemap/LoginPage$Companion;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {{p0, p1}}, {S}LoginView;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public static final synthetic access$getAUTH_BG$cp()I
    .locals 1

    sget v0, {S}LoginView;->AUTH_BG:I

    return v0
.end method

.method public static final synthetic access$getBAD$cp()I
    .locals 1

    sget v0, {S}LoginView;->BAD:I

    return v0
.end method

.method public static final synthetic access$getINK$cp()I
    .locals 1

    sget v0, {S}LoginView;->INK:I

    return v0
.end method

{render_default}
""")
print("LoginPage", len(old_login.splitlines()), "->",
      len(login.read_text().splitlines()))
for i in range(6):
    lam = B/(OFF+f"LoginPage$$ExternalSyntheticLambda{i}.smali")
    print(lam.name, len(lam.read_text().splitlines()), "deleted")
    lam.unlink()
watcher = B/(OFF+"LoginPage$field$2.smali")
print(watcher.name, len(watcher.read_text().splitlines()), "deleted")
watcher.unlink()

def patch(rel, old, new, name):
    p = B/rel; txt = p.read_text()
    assert txt.count(old) == 1, f"{name}: {txt.count(old)}"
    p.write_text(txt.replace(old, new)); print("OK", name)

patch("apktool.yml", "versionCode: 18429", "versionCode: 18430", "versionCode")
patch(OFF+"BuildConfig.smali",
      ".field public static final VERSION_CODE:I = 0x47fd",
      ".field public static final VERSION_CODE:I = 0x47fe",
      "BuildConfig-VERSION_CODE")
print("ALL PATCHED")
