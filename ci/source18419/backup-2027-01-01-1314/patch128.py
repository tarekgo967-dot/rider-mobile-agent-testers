import pathlib
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18428-2027-01-01/tree128/app"
C2 = "smali_classes2/dev/togo/rider/offlinemap/"
S = "Ldev/togo/rider/source18419/"
JC = "InstapayView;"

def replace_method(path, sig, new_body):
    t = path.read_text()
    start = t.index(sig)
    end = t.index(".end method", start) + len(".end method")
    old = t[start:end]
    print(path.name, sig.split("(")[0].split()[-1], "old", old.count("\n")+1, "new", new_body.count("\n")+1)
    path.write_text(t[:start] + new_body + t[end:])

def bold_wrap(sig, java_method, arg_types, ret=None):
    n = len(arg_types)
    lines = [sig, f"    .locals {n+1}", "", "    # 18428 source + Typefaces.bold()",
             "    sget-object v%d, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;" % n, "",
             "    invoke-virtual {v%d}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;" % n, "",
             "    move-result-object v%d" % n, ""]
    for i, ty in enumerate(arg_types):
        op = "move-object/from16" if ty.startswith("L") or ty.startswith("[") else "move/from16"
        lines += [f"    {op} v{i}, p{i}", ""]
    lines.append(f"    invoke-static/range {{v0 .. v{n}}}, {S}{JC}->{java_method}({''.join(arg_types)}Landroid/graphics/Typeface;){ret or 'V'}")
    if ret and ret != "V":
        if ret.startswith("L"):
            lines += ["", "    move-result-object v0", "", "    return-object v0"]
        else:
            lines += ["", "    move-result v0", "", "    return v0"]
    else:
        lines += ["", "    return-void"]
    lines.append(".end method")
    return "\n".join(lines)

def plain_wrap(sig, java_method, arg_types, ret="V"):
    regs = ", ".join(f"p{i}" for i in range(len(arg_types)))
    lines = [sig, "    .locals 1", "", "    # 18428 source",
             f"    invoke-static {{{regs}}}, {S}{JC}->{java_method}({''.join(arg_types)}){ret}"]
    if ret != "V":
        if ret.startswith("L"):
            lines += ["", "    move-result-object v0", "", "    return-object v0"]
        else:
            lines += ["", "    move-result v0", "", "    return v0"]
    else:
        lines += ["", "    return-void"]
    lines.append(".end method")
    return "\n".join(lines)

CTX="Landroid/content/Context;"; ACT="Ldev/togo/rider/offlinemap/MainActivity;"
LL="Landroid/widget/LinearLayout;"; STR="Ljava/lang/String;"; VIEW="Landroid/view/View;"
SHEET="Ldev/togo/rider/offlinemap/SupportSheet;"; BMP="Landroid/graphics/Bitmap;"
JSON="Lorg/json/JSONObject;"

P = B/(C2+"Instapay102.smali")
replace_method(P, ".method private static addBeforeLast(Landroid/widget/LinearLayout;Landroid/view/View;)V",
    plain_wrap(".method private static addBeforeLast(Landroid/widget/LinearLayout;Landroid/view/View;)V",
               "addBeforeLast", [LL, VIEW]))
replace_method(P, ".method public static attach(Ldev/togo/rider/offlinemap/SupportSheet;Landroid/widget/LinearLayout;)V",
    bold_wrap(".method public static attach(Ldev/togo/rider/offlinemap/SupportSheet;Landroid/widget/LinearLayout;)V",
              "attach", [SHEET, LL]))
replace_method(P, ".method private static invRow(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V",
    bold_wrap(".method private static invRow(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V",
              "invRow", [CTX, LL, STR, STR]))
replace_method(P, ".method private static isSeen(Landroid/content/Context;Ljava/lang/String;)Z",
    plain_wrap(".method private static isSeen(Landroid/content/Context;Ljava/lang/String;)Z",
               "isSeen", [CTX, STR], "Z"))
replace_method(P, ".method private static markSeen(Landroid/content/Context;Ljava/lang/String;)V",
    plain_wrap(".method private static markSeen(Landroid/content/Context;Ljava/lang/String;)V",
               "markSeen", [CTX, STR]))
replace_method(P, ".method public static onResult(Ldev/togo/rider/offlinemap/MainActivity;IILandroid/content/Intent;)Z",
    plain_wrap(".method public static onResult(Ldev/togo/rider/offlinemap/MainActivity;IILandroid/content/Intent;)Z",
               "onResult", [ACT, "I", "I", "Landroid/content/Intent;"], "Z"))
# processBitmap owner conversion
replace_method(P, ".method private static processBitmap(Ldev/togo/rider/offlinemap/Instapay102;Landroid/graphics/Bitmap;Ljava/lang/String;)V",
""".method private static processBitmap(Ldev/togo/rider/offlinemap/Instapay102;Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .locals 4

    # 18428 source: InstapayView.processBitmap (owner fields copied in/out)
    new-instance v0, """ + S + JC + """

    const/4 v1, 0x0

    invoke-direct {v0, v1}, """ + S + JC + """-><init>(I)V

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->act:Ldev/togo/rider/offlinemap/MainActivity;

    iput-object v1, v0, """ + S + JC + """->act:Ldev/togo/rider/offlinemap/MainActivity;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->preview:Landroid/widget/ImageView;

    iput-object v1, v0, """ + S + JC + """->preview:Landroid/widget/ImageView;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->previewText:Landroid/widget/TextView;

    iput-object v1, v0, """ + S + JC + """->previewText:Landroid/widget/TextView;

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->sendBtn:Landroid/widget/TextView;

    iput-object v1, v0, """ + S + JC + """->sendBtn:Landroid/widget/TextView;

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    invoke-static {v0, v1, v2}, """ + S + JC + """->processBitmap(""" + S + JC + """Landroid/graphics/Bitmap;Ljava/lang/String;)V

    iget-object v1, v0, """ + S + JC + """->b64:Ljava/lang/String;

    iput-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->b64:Ljava/lang/String;

    iget-object v1, v0, """ + S + JC + """->source:Ljava/lang/String;

    iput-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->source:Ljava/lang/String;

    return-void
.end method""")
replace_method(P, ".method private static rejBtn(Ldev/togo/rider/offlinemap/MainActivity;Landroid/widget/LinearLayout;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V",
    bold_wrap(".method private static rejBtn(Ldev/togo/rider/offlinemap/MainActivity;Landroid/widget/LinearLayout;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V",
              "rejBtn", [ACT, LL, STR, "I", "I", "I", STR, STR, JSON]))
# rowBtn owner param ignored in Java except type; wrapper passes fresh owner
replace_method(P, ".method private static rowBtn(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/lang/String;IIILdev/togo/rider/offlinemap/Instapay102;)V",
""".method private static rowBtn(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/lang/String;IIILdev/togo/rider/offlinemap/Instapay102;)V
    .locals 8

    # 18428 source: InstapayView.rowBtn + Typefaces.bold()
    new-instance v6, """ + S + JC + """

    const/4 v7, 0x0

    invoke-direct {v6, v7}, """ + S + JC + """-><init>(I)V

    sget-object v7, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {v7}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v7

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move/from16 v5, p5

    invoke-static/range {v0 .. v7}, """ + S + JC + """->rowBtn(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/lang/String;III""" + S + JC + """Landroid/graphics/Typeface;)V

    return-void
.end method""")
replace_method(P, ".method private static scaleTo(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;",
    plain_wrap(".method private static scaleTo(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;",
               "scaleTo", [BMP, "I"], BMP))
replace_method(P, ".method private static showRejection(Ldev/togo/rider/offlinemap/MainActivity;Lorg/json/JSONObject;)V",
    bold_wrap(".method private static showRejection(Ldev/togo/rider/offlinemap/MainActivity;Lorg/json/JSONObject;)V",
              "showRejection", [ACT, JSON]))
replace_method(P, ".method public static startPoll(Ldev/togo/rider/offlinemap/MainActivity;)V",
    bold_wrap(".method public static startPoll(Ldev/togo/rider/offlinemap/MainActivity;)V",
              "startPoll", [ACT]))
replace_method(P, ".method private static tryCompress(Landroid/graphics/Bitmap;)Ljava/lang/String;",
    plain_wrap(".method private static tryCompress(Landroid/graphics/Bitmap;)Ljava/lang/String;",
               "tryCompress", [BMP], STR))

def delegate(sig, call):
    fields = [("act", ACT), ("b64", STR), ("claimId", STR),
              ("dlg", "Landroid/app/Dialog;"), ("maps", STR), ("orderId", STR),
              ("phone", STR), ("preview", "Landroid/widget/ImageView;"),
              ("previewText", "Landroid/widget/TextView;"), ("resultMsg", STR),
              ("sendBtn", "Landroid/widget/TextView;"), ("sheet", SHEET),
              ("source", STR)]
    lines = [sig, "    .locals 2", "", "    # 18428 source: InstapayView delegate",
             f"    new-instance v0, {S}{JC}", "",
             "    iget v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->action:I", "",
             f"    invoke-direct {{v0, v1}}, {S}{JC}-><init>(I)V", ""]
    for name, ty in fields:
        lines += [f"    iget-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->{name}:{ty}", "",
                  f"    iput-object v1, v0, {S}{JC}->{name}:{ty}", ""]
    lines += ["    iget-boolean v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->resultOk:Z", "",
              f"    iput-boolean v1, v0, {S}{JC}->resultOk:Z", "",
              "    sget-object v1, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;", "",
              "    invoke-virtual {v1}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;", "",
              "    move-result-object v1", "",
              f"    iput-object v1, v0, {S}{JC}->bold:Landroid/graphics/Typeface;", "",
              f"    {call}", ""]
    for name, ty in fields:
        lines += [f"    iget-object v1, v0, {S}{JC}->{name}:{ty}", "",
                  f"    iput-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->{name}:{ty}", ""]
    lines += [f"    iget-boolean v1, v0, {S}{JC}->resultOk:Z", "",
              "    iput-boolean v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->resultOk:Z", "",
              f"    iget v1, v0, {S}{JC}->action:I", "",
              "    iput v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->action:I", "",
              "    return-void", ".end method"]
    return "\n".join(lines)

replace_method(P, ".method public onClick(Landroid/view/View;)V",
    delegate(".method public onClick(Landroid/view/View;)V",
        f"invoke-virtual {{v0, p1}}, {S}{JC}->onClick(Landroid/view/View;)V"))
replace_method(P, ".method public run()V",
    delegate(".method public run()V",
        f"invoke-virtual {{v0}}, {S}{JC}->run()V"))

P = B/(C2+"Instapay102$RejOk.smali")
replace_method(P, ".method public onClick(Landroid/content/DialogInterface;I)V",
""".method public onClick(Landroid/content/DialogInterface;I)V
    .locals 1

    # 18428 source: owner.onClick(null) via Instapay102 wrapper
    iget-object v0, p0, Ldev/togo/rider/offlinemap/Instapay102$RejOk;->owner:Ldev/togo/rider/offlinemap/Instapay102;

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Ldev/togo/rider/offlinemap/Instapay102;->onClick(Landroid/view/View;)V

    return-void
.end method""")

def patch(rel, old, new, name):
    p = B/rel; t = p.read_text()
    assert t.count(old) == 1, f"{name}: {t.count(old)}"
    p.write_text(t.replace(old, new)); print("OK", name)

patch("apktool.yml", "versionCode: 18427", "versionCode: 18428", "versionCode")
patch("smali/dev/togo/rider/offlinemap/BuildConfig.smali",
".field public static final VERSION_CODE:I = 0x47fb",
".field public static final VERSION_CODE:I = 0x47fc",
"BuildConfig-VERSION_CODE")
print("ALL PATCHED")
