import pathlib
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18425-2027-01-01/tree125/app"
C2 = "smali_classes2/dev/togo/rider/offlinemap/"
PV = "Ldev/togo/rider/source18419/PartialView;"
SV = "Ldev/togo/rider/source18419/SmallUnitsView;"

def replace_method(path, sig, new_body):
    t = path.read_text()
    start = t.index(sig)
    end = t.index(".end method", start) + len(".end method")
    old = t[start:end]
    print(path.name, sig.split("(")[0].split()[-1], "old", old.count("\n")+1, "new", new_body.count("\n")+1)
    path.write_text(t[:start] + new_body + t[end:])

P = B/(C2+"Partial102.smali")
def wrap(sig, call, ret=None, locals_=0):
    body = f"{sig}\n    .locals {locals_}\n\n    # 18425 source: PartialView\n    {call}\n"
    if ret == "object": body += "\n    move-result-object p0\n\n    return-object p0\n"
    elif ret == "wide": body += "\n    move-result-wide v0\n\n    return-wide v0\n"
    elif ret == "int": body += "\n    move-result p0\n\n    return p0\n"
    else: body += "\n    return-void\n"
    return body + ".end method"

replace_method(P, ".method private static calc()V",
    wrap(".method private static calc()V", f"invoke-static {{}}, {PV}->calc()V"))
replace_method(P, ".method public static enrich(Lorg/json/JSONObject;Ljava/lang/String;)V",
    wrap(".method public static enrich(Lorg/json/JSONObject;Ljava/lang/String;)V",
         f"invoke-static {{p0, p1}}, {PV}->enrich(Lorg/json/JSONObject;Ljava/lang/String;)V"))
replace_method(P, ".method public static fields(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/lang/String;Ldev/togo/rider/offlinemap/OrdersPage$Order;)V",
    wrap(".method public static fields(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/lang/String;Ldev/togo/rider/offlinemap/OrdersPage$Order;)V",
         f"invoke-static/range {{p0 .. p3}}, {PV}->fields(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/lang/String;Ldev/togo/rider/offlinemap/OrdersPage$Order;)V"))
replace_method(P, ".method private static input(Landroid/content/Context;Landroid/widget/LinearLayout;Z)Landroid/widget/EditText;",
    wrap(".method private static input(Landroid/content/Context;Landroid/widget/LinearLayout;Z)Landroid/widget/EditText;",
         f"invoke-static {{p0, p1, p2}}, {PV}->input(Landroid/content/Context;Landroid/widget/LinearLayout;Z)Landroid/widget/EditText;", "object"))
replace_method(P, ".method private static label(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/lang/String;)V",
    wrap(".method private static label(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/lang/String;)V",
         f"invoke-static {{p0, p1, p2}}, {PV}->label(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/lang/String;)V"))
replace_method(P, ".method private static money(J)Ljava/lang/String;",
    wrap(".method private static money(J)Ljava/lang/String;",
         f"invoke-static {{p0, p1}}, {PV}->money(J)Ljava/lang/String;", "object"))
replace_method(P, ".method private static parseMinor(Ljava/lang/String;)J",
    wrap(".method private static parseMinor(Ljava/lang/String;)J",
         f"invoke-static {{p0}}, {PV}->parseMinor(Ljava/lang/String;)J", "wide", locals_=2))
replace_method(P, ".method private static plain(J)Ljava/lang/String;",
    wrap(".method private static plain(J)Ljava/lang/String;",
         f"invoke-static {{p0, p1}}, {PV}->plain(J)Ljava/lang/String;", "object"))
replace_method(P, ".method public static setTerms(Lorg/json/JSONObject;)V",
    wrap(".method public static setTerms(Lorg/json/JSONObject;)V",
         f"invoke-static {{p0}}, {PV}->setTerms(Lorg/json/JSONObject;)V"))
replace_method(P, ".method private static shipText()Ljava/lang/String;",
    wrap(".method private static shipText()Ljava/lang/String;",
         f"invoke-static {{}}, {PV}->shipText()Ljava/lang/String;", "object"))
replace_method(P, ".method private static textOf(Landroid/widget/EditText;)Ljava/lang/String;",
    wrap(".method private static textOf(Landroid/widget/EditText;)Ljava/lang/String;",
         f"invoke-static {{p0}}, {PV}->textOf(Landroid/widget/EditText;)Ljava/lang/String;", "object"))
replace_method(P, ".method public static validate(Landroid/content/Context;Ljava/lang/String;)Z",
    wrap(".method public static validate(Landroid/content/Context;Ljava/lang/String;)Z",
         f"invoke-static {{p0, p1}}, {PV}->validate(Landroid/content/Context;Ljava/lang/String;)Z", "int"))
replace_method(P, ".method public afterTextChanged(Landroid/text/Editable;)V",
    wrap(".method public afterTextChanged(Landroid/text/Editable;)V",
         f"invoke-static {{}}, {PV}->calc()V"))
replace_method(P, ".method public beforeTextChanged(Ljava/lang/CharSequence;III)V",
    ".method public beforeTextChanged(Ljava/lang/CharSequence;III)V\n    .locals 0\n\n    return-void\n.end method")
replace_method(P, ".method public onTextChanged(Ljava/lang/CharSequence;III)V",
    ".method public onTextChanged(Ljava/lang/CharSequence;III)V\n    .locals 0\n\n    return-void\n.end method")

C = B/(C2+"Copy113.smali")
replace_method(C, ".method public onClick(Landroid/view/View;)V",
""".method public onClick(Landroid/view/View;)V
    .locals 2

    # 18425 source: SmallUnitsView.copyAccount
    iget-object v0, p0, Ldev/togo/rider/offlinemap/Copy113;->ctx:Landroid/content/Context;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Copy113;->text:Ljava/lang/String;

    invoke-static {v0, v1}, """ + SV + """->copyAccount(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method""")

H = B/(C2+"Home104.smali")
replace_method(H, ".method public static clean(Ljava/lang/String;)Ljava/lang/String;",
    wrap(".method public static clean(Ljava/lang/String;)Ljava/lang/String;",
         f"invoke-static {{p0}}, {SV}->homeClean(Ljava/lang/String;)Ljava/lang/String;", "object"))
replace_method(H, ".method public static wrap(Lorg/json/JSONObject;)Lorg/json/JSONObject;",
    wrap(".method public static wrap(Lorg/json/JSONObject;)Lorg/json/JSONObject;",
         f"invoke-static {{p0}}, {SV}->homeWrap(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "object"))

S = B/(C2+"Stations106.smali")
replace_method(S, ".method public static confirm(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V",
""".method public static confirm(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V
    .locals 5

    # 18425 source: SmallUnitsView.stationConfirm + Typefaces.bold()
    sget-object v4, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {v4}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v4

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-static/range {v0 .. v4}, """ + SV + """->stationConfirm(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;Landroid/graphics/Typeface;)V

    return-void
.end method""")

def patch(rel, old, new, name):
    p = B/rel; t = p.read_text()
    assert t.count(old) == 1, f"{name}: {t.count(old)}"
    p.write_text(t.replace(old, new)); print("OK", name)

patch("apktool.yml", "versionCode: 18424", "versionCode: 18425", "versionCode")
patch("smali/dev/togo/rider/offlinemap/BuildConfig.smali",
".field public static final VERSION_CODE:I = 0x47f8",
".field public static final VERSION_CODE:I = 0x47f9",
"BuildConfig-VERSION_CODE")
print("ALL PATCHED")
