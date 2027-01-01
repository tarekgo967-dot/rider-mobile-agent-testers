import pathlib
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18426-2027-01-01/tree126/app"
C2 = "smali_classes2/dev/togo/rider/offlinemap/"
S = "Ldev/togo/rider/source18419/"
BOLD = """    sget-object v9, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {v9}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v9
"""

def replace_method(path, sig, new_body):
    t = path.read_text()
    start = t.index(sig)
    end = t.index(".end method", start) + len(".end method")
    old = t[start:end]
    print(path.name, sig.split("(")[0].split()[-1], "old", old.count("\n")+1, "new", new_body.count("\n")+1)
    path.write_text(t[:start] + new_body + t[end:])

def wrap(sig, call, ret=None, locals_=0, bold=False):
    body = f"{sig}\n    .locals {locals_}\n\n    # 18426 source\n"
    if bold: body += BOLD + "\n"
    body += f"    {call}\n"
    if ret == "object": body += "\n    move-result-object p0\n\n    return-object p0\n"
    elif ret == "int": body += "\n    move-result p0\n\n    return p0\n"
    else: body += "\n    return-void\n"
    return body + ".end method"

OV = S+"OfflineView;"
P = B/(C2+"Offline102.smali")
replace_method(P, ".method public static clearCache(Landroid/content/Context;)V",
    wrap(".method public static clearCache(Landroid/content/Context;)V",
         f"invoke-static {{p0}}, {OV}->clearCache(Landroid/content/Context;)V"))
replace_method(P, ".method public static guard(Landroid/content/Context;)Z",
    wrap(".method public static guard(Landroid/content/Context;)Z",
         f"invoke-static {{p0}}, {OV}->guard(Landroid/content/Context;)Z", "int"))
replace_method(P, ".method public static isStale()Z",
    wrap(".method public static isStale()Z",
         f"invoke-static {{}}, {OV}->isStale()Z", "int", locals_=1))
# isStale wrapper: move-result p0 invalid (no p0) -> fix below
replace_method(P, ".method private static makeOrder(Lorg/json/JSONObject;)Ldev/togo/rider/offlinemap/OrdersPage$Order;",
    wrap(".method private static makeOrder(Lorg/json/JSONObject;)Ldev/togo/rider/offlinemap/OrdersPage$Order;",
         f"invoke-static {{p0}}, {OV}->makeOrder(Lorg/json/JSONObject;)Ldev/togo/rider/offlinemap/OrdersPage$Order;", "object"))
replace_method(P, ".method public static onFail(Landroid/content/Context;)Ljava/lang/String;",
    wrap(".method public static onFail(Landroid/content/Context;)Ljava/lang/String;",
         f"invoke-static {{p0}}, {OV}->onFail(Landroid/content/Context;)Ljava/lang/String;", "object"))
replace_method(P, ".method public static onFresh(Landroid/content/Context;Ljava/util/List;)V",
    wrap(".method public static onFresh(Landroid/content/Context;Ljava/util/List;)V",
         f"invoke-static {{p0, p1}}, {OV}->onFresh(Landroid/content/Context;Ljava/util/List;)V"))
replace_method(P, ".method private static putStr(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)V",
    wrap(".method private static putStr(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)V",
         f"invoke-static {{p0, p1, p2}}, {OV}->putStr(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)V"))
replace_method(P, ".method public static restoreInto(Ldev/togo/rider/offlinemap/MainActivity;)V",
    wrap(".method public static restoreInto(Ldev/togo/rider/offlinemap/MainActivity;)V",
         f"invoke-static {{p0}}, {OV}->restoreInto(Ldev/togo/rider/offlinemap/MainActivity;)V"))
replace_method(P, ".method private static str(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;",
    wrap(".method private static str(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;",
         f"invoke-static {{p0, p1}}, {OV}->str(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;", "object"))
replace_method(P, ".method public run()V",
""".method public run()V
    .locals 2

    # 18426 source: OfflineView.run (instance fields copied)
    new-instance v0, """ + OV + """

    invoke-direct {v0}, """ + OV + """-><init>()V

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Offline102;->ctx:Landroid/content/Context;

    iput-object v1, v0, """ + OV + """->ctx:Landroid/content/Context;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Offline102;->orders:Ljava/util/List;

    iput-object v1, v0, """ + OV + """->orders:Ljava/util/List;

    invoke-virtual {v0}, """ + OV + """->run()V

    return-void
.end method""")
# fix isStale result register
t = P.read_text()
t = t.replace(f"""    invoke-static {{}}, {OV}->isStale()Z

    move-result p0

    return p0""",
f"""    invoke-static {{}}, {OV}->isStale()Z

    move-result v0

    return v0""")
P.write_text(t)

BV = S+"BootView;"
P = B/(C2+"Boot102.smali")
replace_method(P, ".method public static checkReason(Landroid/content/Context;)Ljava/lang/String;",
    wrap(".method public static checkReason(Landroid/content/Context;)Ljava/lang/String;",
         f"invoke-static {{p0}}, {BV}->checkReason(Landroid/content/Context;)Ljava/lang/String;", "object"))
replace_method(P, ".method public static holdIfNeeded(Ldev/togo/rider/offlinemap/MainActivity;)Z",
""".method public static holdIfNeeded(Ldev/togo/rider/offlinemap/MainActivity;)Z
    .locals 2

    # 18426 source: BootView.holdIfNeeded + Typefaces.bold()
    sget-object v1, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {v1}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v1

    move-object v0, p0

    invoke-static {v0, v1}, """ + BV + """->holdIfNeeded(Ldev/togo/rider/offlinemap/MainActivity;Landroid/graphics/Typeface;)Z

    move-result v0

    return v0
.end method""")
replace_method(P, ".method private static menuBtn(Ldev/togo/rider/offlinemap/MainActivity;Landroid/widget/LinearLayout;Ljava/lang/String;IIILjava/lang/String;)V",
""".method private static menuBtn(Ldev/togo/rider/offlinemap/MainActivity;Landroid/widget/LinearLayout;Ljava/lang/String;IIILjava/lang/String;)V
    .locals 8

    # 18426 source: BootView.menuBtn + Typefaces.bold()
    sget-object v7, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {v7}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v7

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    move-object v6, p6

    invoke-static/range {v0 .. v7}, """ + BV + """->menuBtn(Ldev/togo/rider/offlinemap/MainActivity;Landroid/widget/LinearLayout;Ljava/lang/String;IIILjava/lang/String;Landroid/graphics/Typeface;)V

    return-void
.end method""")
replace_method(P, ".method public onClick(Landroid/view/View;)V",
""".method public onClick(Landroid/view/View;)V
    .locals 2

    # 18426 source: BootView.onClick (instance fields copied)
    iget v1, p0, Ldev/togo/rider/offlinemap/Boot102;->action:I

    new-instance v0, """ + BV + """

    invoke-direct {v0, v1}, """ + BV + """-><init>(I)V

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Boot102;->act:Ldev/togo/rider/offlinemap/MainActivity;

    iput-object v1, v0, """ + BV + """->act:Ldev/togo/rider/offlinemap/MainActivity;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Boot102;->menu:Landroid/view/View;

    iput-object v1, v0, """ + BV + """->menu:Landroid/view/View;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Boot102;->reason:Ljava/lang/String;

    iput-object v1, v0, """ + BV + """->reason:Ljava/lang/String;

    invoke-virtual {v0, p1}, """ + BV + """->onClick(Landroid/view/View;)V

    return-void
.end method""")

FV = S+"FirstView;"
P = B/(C2+"First102.smali")
replace_method(P, ".method public static applyFirst(Ljava/util/List;)I",
    wrap(".method public static applyFirst(Ljava/util/List;)I",
         f"invoke-static {{p0}}, {FV}->applyFirst(Ljava/util/List;)I", "int"))
replace_method(P, ".method public static maybeButton(Landroid/content/Context;Landroid/widget/LinearLayout;Ldev/togo/rider/offlinemap/OrdersPage$Order;)V",
""".method public static maybeButton(Landroid/content/Context;Landroid/widget/LinearLayout;Ldev/togo/rider/offlinemap/OrdersPage$Order;)V
    .locals 4

    # 18426 source: FirstView.maybeButton + Typefaces.bold()
    sget-object v3, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {v3}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v3

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-static/range {v0 .. v3}, """ + FV + """->maybeButton(Landroid/content/Context;Landroid/widget/LinearLayout;Ldev/togo/rider/offlinemap/OrdersPage$Order;Landroid/graphics/Typeface;)V

    return-void
.end method""")
replace_method(P, ".method public static onState(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONObject;Z)V",
    wrap(".method public static onState(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONObject;Z)V",
         f"invoke-static {{p0, p1, p2, p3}}, {FV}->onState(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONObject;Z)V"))
replace_method(P, ".method public onClick(Landroid/view/View;)V",
""".method public onClick(Landroid/view/View;)V
    .locals 2

    # 18426 source: FirstView.onClick (instance fields copied + bold)
    new-instance v0, """ + FV + """

    invoke-direct {v0}, """ + FV + """-><init>()V

    iget-object v1, p0, Ldev/togo/rider/offlinemap/First102;->btnView:Landroid/view/View;

    iput-object v1, v0, """ + FV + """->btnView:Landroid/view/View;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/First102;->container:Landroid/widget/LinearLayout;

    iput-object v1, v0, """ + FV + """->container:Landroid/widget/LinearLayout;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/First102;->ctx:Landroid/content/Context;

    iput-object v1, v0, """ + FV + """->ctx:Landroid/content/Context;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/First102;->lineView:Landroid/view/View;

    iput-object v1, v0, """ + FV + """->lineView:Landroid/view/View;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/First102;->order:Ldev/togo/rider/offlinemap/OrdersPage$Order;

    iput-object v1, v0, """ + FV + """->order:Ldev/togo/rider/offlinemap/OrdersPage$Order;

    sget-object v1, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {v1}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v1

    iput-object v1, v0, """ + FV + """->bold:Landroid/graphics/Typeface;

    invoke-virtual {v0, p1}, """ + FV + """->onClick(Landroid/view/View;)V

    return-void
.end method""")

DV = S+"DeleteView;"
P = B/(C2+"Delete102.smali")
replace_method(P, ".method public static open(Ldev/togo/rider/offlinemap/MainActivity;)V",
""".method public static open(Ldev/togo/rider/offlinemap/MainActivity;)V
    .locals 2

    # 18426 source: DeleteView.open + Typefaces.bold()
    sget-object v1, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {v1}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v1

    move-object v0, p0

    invoke-static {v0, v1}, """ + DV + """->open(Ldev/togo/rider/offlinemap/MainActivity;Landroid/graphics/Typeface;)V

    return-void
.end method""")
replace_method(P, ".method public static section(Landroid/content/Context;)Landroid/view/View;",
""".method public static section(Landroid/content/Context;)Landroid/view/View;
    .locals 2

    # 18426 source: DeleteView.section + Typefaces.bold()
    sget-object v1, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {v1}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v1

    move-object v0, p0

    invoke-static {v0, v1}, """ + DV + """->section(Landroid/content/Context;Landroid/graphics/Typeface;)Landroid/view/View;

    move-result-object v0

    return-object v0
.end method""")
# Delete instance methods: copy fields into DeleteView and delegate;
# dlg/edit/act/action/ok copied in; action/ok/dlg copied back for run/onClick(dialog)
def delete_delegate(sig, call):
    return f"""{sig}
    .locals 2

    # 18426 source: DeleteView delegate (fields copied in/out)
    new-instance v0, {DV}

    invoke-direct {{v0}}, {DV}-><init>()V

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Delete102;->act:Ldev/togo/rider/offlinemap/MainActivity;

    iput-object v1, v0, {DV}->act:Ldev/togo/rider/offlinemap/MainActivity;

    iget v1, p0, Ldev/togo/rider/offlinemap/Delete102;->action:I

    iput v1, v0, {DV}->action:I

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Delete102;->dlg:Landroid/app/Dialog;

    iput-object v1, v0, {DV}->dlg:Landroid/app/Dialog;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Delete102;->edit:Landroid/widget/EditText;

    iput-object v1, v0, {DV}->edit:Landroid/widget/EditText;

    iget-boolean v1, p0, Ldev/togo/rider/offlinemap/Delete102;->ok:Z

    iput-boolean v1, v0, {DV}->ok:Z

    sget-object v1, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {{p1}}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v1

    iput-object v1, v0, {DV}->bold:Landroid/graphics/Typeface;

    {call}

    iget v1, v0, {DV}->action:I

    iput v1, p0, Ldev/togo/rider/offlinemap/Delete102;->action:I

    iget-boolean v1, v0, {DV}->ok:Z

    iput-boolean v1, p0, Ldev/togo/rider/offlinemap/Delete102;->ok:Z

    iget-object v1, v0, {DV}->dlg:Landroid/app/Dialog;

    iput-object v1, p0, Ldev/togo/rider/offlinemap/Delete102;->dlg:Landroid/app/Dialog;

    return-void
.end method"""
replace_method(P, ".method public onClick(Landroid/content/DialogInterface;I)V",
    delete_delegate(".method public onClick(Landroid/content/DialogInterface;I)V",
        f"invoke-virtual {{v0, p1, p2}}, {DV}->onClick(Landroid/content/DialogInterface;I)V"))
replace_method(P, ".method public onClick(Landroid/view/View;)V",
    delete_delegate(".method public onClick(Landroid/view/View;)V",
        f"invoke-virtual {{v0, p1}}, {DV}->onClick(Landroid/view/View;)V"))
replace_method(P, ".method public run()V",
    delete_delegate(".method public run()V",
        f"invoke-virtual {{v0}}, {DV}->run()V"))

def patch(rel, old, new, name):
    p = B/rel; t = p.read_text()
    assert t.count(old) == 1, f"{name}: {t.count(old)}"
    p.write_text(t.replace(old, new)); print("OK", name)

patch("apktool.yml", "versionCode: 18425", "versionCode: 18426", "versionCode")
patch("smali/dev/togo/rider/offlinemap/BuildConfig.smali",
".field public static final VERSION_CODE:I = 0x47f9",
".field public static final VERSION_CODE:I = 0x47fa",
"BuildConfig-VERSION_CODE")
print("ALL PATCHED")
