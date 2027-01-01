import pathlib, re, shutil
D = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18435-2027-01-01"
B = D/"tree135/app"
OFF = "smali/dev/togo/rider/offlinemap/"
S = "Ldev/togo/rider/source18419/"

def kept_methods(old, names):
    out=[]
    for name in names:
        m=re.search(r"^\.method public static synthetic "+re.escape(name)+r"\(.*?^\.end method$",old,re.M|re.S)
        assert m,name; out.append(m.group(0))
    return out

# GatewayClient wrapper
page=B/(OFF+"GatewayClient.smali"); old=page.read_text()
kept=kept_methods(old,["rpc$default","table$default"])
page.write_text(f""".class public final Ldev/togo/rider/offlinemap/GatewayClient;
.super {S}GatewaySource;
.source "GatewayClient.kt"

# 18435: الجسم كله في GatewaySource (سورس Java مترجم في classes5.dex)
# Companion وrpc$default وtable$default بنفس التوقيع الأصلي
# BASE/ORIGIN موروثة من GatewaySource بنفس القيم

.field public static final Companion:Ldev/togo/rider/offlinemap/GatewayClient$Companion;

.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ldev/togo/rider/offlinemap/GatewayClient$Companion;

    const/4 v1, 0x0

    invoke-direct {{v0, v1}}, Ldev/togo/rider/offlinemap/GatewayClient$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Ldev/togo/rider/offlinemap/GatewayClient;->Companion:Ldev/togo/rider/offlinemap/GatewayClient$Companion;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {{p0, p1}}, {S}GatewaySource;-><init>(Ljava/lang/String;)V

    return-void
.end method

"""+"\n\n".join(kept)+"\n")
print("GatewayClient",len(old.splitlines()),"->",len(page.read_text().splitlines()))

# AuthClient wrapper
page=B/(OFF+"AuthClient.smali"); old=page.read_text()
page.write_text(f""".class public final Ldev/togo/rider/offlinemap/AuthClient;
.super {S}AuthSource;
.source "AuthClient.kt"

# 18435: الجسم كله في AuthSource (سورس Java مترجم في classes5.dex)
# Companion بنفس التوقيع الأصلي، AUTH_URL موروثة من AuthSource

.field public static final Companion:Ldev/togo/rider/offlinemap/AuthClient$Companion;

.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ldev/togo/rider/offlinemap/AuthClient$Companion;

    const/4 v1, 0x0

    invoke-direct {{v0, v1}}, Ldev/togo/rider/offlinemap/AuthClient$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Ldev/togo/rider/offlinemap/AuthClient;->Companion:Ldev/togo/rider/offlinemap/AuthClient$Companion;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {{p0, p1}}, {S}AuthSource;-><init>(Landroid/content/Context;)V

    return-void
.end method
""")
print("AuthClient",len(old.splitlines()),"->",len(page.read_text().splitlines()))

dst=B/"unknown/classes5.dex"
shutil.copy2(D/"classes5.dex",dst)
print("classes5.dex",dst.stat().st_size)

def patch(rel,old_s,new_s,name):
    p=B/rel; txt=p.read_text()
    assert txt.count(old_s)==1,f"{name}: {txt.count(old_s)}"
    p.write_text(txt.replace(old_s,new_s)); print("OK",name)

patch("apktool.yml","versionCode: 18434","versionCode: 18435","versionCode")
patch("smali/dev/togo/rider/offlinemap/BuildConfig.smali",
      ".field public static final VERSION_CODE:I = 0x4802",
      ".field public static final VERSION_CODE:I = 0x4803",
      "BuildConfig-VERSION_CODE")
print("ALL PATCHED")
