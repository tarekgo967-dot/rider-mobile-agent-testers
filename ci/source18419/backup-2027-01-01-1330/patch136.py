import pathlib, re, shutil
D = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18436-2027-01-01"
B = D/"tree136/app"
OFF = "smali/dev/togo/rider/offlinemap/"
S = "Ldev/togo/rider/source18419/"

def kept_methods(old, names):
    out=[]
    for name in names:
        m=re.search(r"^\.method public static (?:synthetic )?"+re.escape(name)+r"\(.*?^\.end method$",old,re.M|re.S)
        assert m,name; out.append(m.group(0))
    return out

# DataApiClient wrapper
page=B/(OFF+"DataApiClient.smali"); old=page.read_text()
kept=kept_methods(old,["courierState$default","rpc$default"])
page.write_text(f""".class public final Ldev/togo/rider/offlinemap/DataApiClient;
.super {S}DataApiSource;
.source "DataApiClient.kt"

# 18436: الجسم كله في DataApiSource (سورس Java مترجم في classes5.dex)
# Companion وcourierState$default وrpc$default بنفس التوقيع الأصلي
# DATA_URL/ORIGIN/PROFILE موروثة من DataApiSource بنفس القيم

.field public static final Companion:Ldev/togo/rider/offlinemap/DataApiClient$Companion;

.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ldev/togo/rider/offlinemap/DataApiClient$Companion;

    const/4 v1, 0x0

    invoke-direct {{v0, v1}}, Ldev/togo/rider/offlinemap/DataApiClient$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Ldev/togo/rider/offlinemap/DataApiClient;->Companion:Ldev/togo/rider/offlinemap/DataApiClient$Companion;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {{p0, p1}}, {S}DataApiSource;-><init>(Ljava/lang/String;)V

    return-void
.end method

"""+"\n\n".join(kept)+"\n")
print("DataApiClient",len(old.splitlines()),"->",len(page.read_text().splitlines()))

# PostgrestClient wrapper
page=B/(OFF+"PostgrestClient.smali"); old=page.read_text()
kept=kept_methods(old,["table$default"])
page.write_text(f""".class public final Ldev/togo/rider/offlinemap/PostgrestClient;
.super {S}PostgrestSource;
.source "PostgrestClient.kt"

# 18436: الجسم كله في PostgrestSource (سورس Java مترجم في classes5.dex)
# table$default بنفس التوقيع الأصلي، DATA_URL موروثة بنفس القيمة

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {{p0, p1}}, {S}PostgrestSource;-><init>(Ljava/lang/String;)V

    return-void
.end method

"""+"\n\n".join(kept)+"\n")
print("PostgrestClient",len(old.splitlines()),"->",len(page.read_text().splitlines()))

# Session wrapper
page=B/(OFF+"Session.smali"); old=page.read_text()
page.write_text(f""".class public final Ldev/togo/rider/offlinemap/Session;
.super {S}SessionSource;
.source "Session.kt"

# 18436: الجسم كله في SessionSource (سورس Java مترجم في classes5.dex)
# INSTANCE بنفس التوقيع الأصلي، Renew باقية smali زي ما هي

.field public static final INSTANCE:Ldev/togo/rider/offlinemap/Session;

.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ldev/togo/rider/offlinemap/Session;

    invoke-direct {{v0}}, Ldev/togo/rider/offlinemap/Session;-><init>()V

    sput-object v0, Ldev/togo/rider/offlinemap/Session;->INSTANCE:Ldev/togo/rider/offlinemap/Session;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {{p0}}, {S}SessionSource;-><init>()V

    return-void
.end method
""")
print("Session",len(old.splitlines()),"->",len(page.read_text().splitlines()))

# UpdateParts wrapper
page=B/(OFF+"UpdateParts.smali"); old=page.read_text()
page.write_text(f""".class public final Ldev/togo/rider/offlinemap/UpdateParts;
.super {S}UpdatePartsSource;
.source "UpdateParts.kt"

# 18436: الجسم كله في UpdatePartsSource (سورس Java مترجم في classes5.dex)
# INSTANCE بنفس التوقيع الأصلي، TAG موروثة بنفس القيمة

.field public static final INSTANCE:Ldev/togo/rider/offlinemap/UpdateParts;

.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ldev/togo/rider/offlinemap/UpdateParts;

    invoke-direct {{v0}}, Ldev/togo/rider/offlinemap/UpdateParts;-><init>()V

    sput-object v0, Ldev/togo/rider/offlinemap/UpdateParts;->INSTANCE:Ldev/togo/rider/offlinemap/UpdateParts;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {{p0}}, {S}UpdatePartsSource;-><init>()V

    return-void
.end method
""")
print("UpdateParts",len(old.splitlines()),"->",len(page.read_text().splitlines()))

dst=B/"unknown/classes5.dex"
shutil.copy2(D/"classes5.dex",dst)
print("classes5.dex",dst.stat().st_size)

def patch(rel,old_s,new_s,name):
    p=B/rel; txt=p.read_text()
    assert txt.count(old_s)==1,f"{name}: {txt.count(old_s)}"
    p.write_text(txt.replace(old_s,new_s)); print("OK",name)

patch("apktool.yml","versionCode: 18435","versionCode: 18436","versionCode")
patch("smali/dev/togo/rider/offlinemap/BuildConfig.smali",
      ".field public static final VERSION_CODE:I = 0x4803",
      ".field public static final VERSION_CODE:I = 0x4804",
      "BuildConfig-VERSION_CODE")
print("ALL PATCHED")
