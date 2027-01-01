import pathlib
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18427-2027-01-01/tree127/app"
C2 = "smali_classes2/dev/togo/rider/offlinemap/"
S = "Ldev/togo/rider/source18419/"

def replace_method(path, sig, new_body):
    t = path.read_text()
    start = t.index(sig)
    end = t.index(".end method", start) + len(".end method")
    old = t[start:end]
    print(path.name, sig.split("(")[0].split()[-1], "old", old.count("\n")+1, "new", new_body.count("\n")+1)
    path.write_text(t[:start] + new_body + t[end:])

def bold_wrap(sig, java_class, java_method, arg_types, ret=None, extra=""):
    # args p0..pn-1 copied to v0..vn-1, bold in vn
    n = len(arg_types)
    lines = [sig, f"    .locals {n+1}", "", "    # 18427 source + Typefaces.bold()",
             "    sget-object v%d, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;" % n, "",
             "    invoke-virtual {v%d}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;" % n, "",
             "    move-result-object v%d" % n, ""]
    for i, ty in enumerate(arg_types):
        op = "move-object" if ty.startswith("L") or ty.startswith("[") else "move"
        lines += [f"    {op} v{i}, p{i}", ""]
    lines.append(f"    invoke-static/range {{v0 .. v{n}}}, {S}{java_class}->{java_method}({''.join(arg_types)}Landroid/graphics/Typeface;){ret or 'V'}")
    if ret and ret != "V":
        if ret.startswith("L") or ret.startswith("["):
            lines += ["", "    move-result-object v0", "", "    return-object v0"]
        else:
            lines += ["", "    move-result v0", "", "    return v0"]
    else:
        lines += ["", "    return-void"]
    lines.append(".end method")
    return "\n".join(lines)

def plain_wrap(sig, java_class, java_method, arg_types, ret="V"):
    regs = ", ".join(f"p{i}" for i in range(len(arg_types)))
    lines = [sig, "    .locals 1", "", "    # 18427 source",
             f"    invoke-static {{{regs}}}, {S}{java_class}->{java_method}({''.join(arg_types)}){ret}"]
    if ret != "V":
        if ret.startswith("L"):
            lines += ["", "    move-result-object v0", "", "    return-object v0"]
        elif ret == "J":
            lines += ["", "    move-result-wide v0", "", "    return-wide v0"]
        else:
            lines += ["", "    move-result v0", "", "    return v0"]
    else:
        lines += ["", "    return-void"]
    lines.append(".end method")
    return "\n".join(lines)

CTX="Landroid/content/Context;"; ACT="Ldev/togo/rider/offlinemap/MainActivity;"
LL="Landroid/widget/LinearLayout;"; STR="Ljava/lang/String;"; VIEW="Landroid/view/View;"

# Support102
P = B/(C2+"Support102.smali"); JC="SupportChatView;"
replace_method(P, ".method private static bubble(Ldev/togo/rider/offlinemap/MainActivity;Landroid/widget/LinearLayout;Ljava/lang/String;Z)V",
    bold_wrap(".method private static bubble(Ldev/togo/rider/offlinemap/MainActivity;Landroid/widget/LinearLayout;Ljava/lang/String;Z)V",
              JC, "bubble", [ACT, LL, STR, "Z"]))
# chip: owner conversion handled by Java-side current; wrapper passes a fresh owner copy
replace_method(P, ".method private static chip(Ldev/togo/rider/offlinemap/MainActivity;Landroid/widget/LinearLayout;Ljava/lang/String;Ldev/togo/rider/offlinemap/Support102;)V",
""".method private static chip(Ldev/togo/rider/offlinemap/MainActivity;Landroid/widget/LinearLayout;Ljava/lang/String;Ldev/togo/rider/offlinemap/Support102;)V
    .locals 5

    # 18427 source: SupportChatView.chip (owner fields copied)
    new-instance v3, """ + S + JC + """

    const/4 v4, 0x0

    invoke-direct {v3, v4}, """ + S + JC + """-><init>(I)V

    iget-object v4, p3, Ldev/togo/rider/offlinemap/Support102;->act:Ldev/togo/rider/offlinemap/MainActivity;

    iput-object v4, v3, """ + S + JC + """->act:Ldev/togo/rider/offlinemap/MainActivity;

    iget-object v4, p3, Ldev/togo/rider/offlinemap/Support102;->input:Landroid/widget/EditText;

    iput-object v4, v3, """ + S + JC + """->input:Landroid/widget/EditText;

    iget-object v4, p3, Ldev/togo/rider/offlinemap/Support102;->msgs:Landroid/widget/LinearLayout;

    iput-object v4, v3, """ + S + JC + """->msgs:Landroid/widget/LinearLayout;

    iget-object v4, p3, Ldev/togo/rider/offlinemap/Support102;->scroll:Landroid/widget/ScrollView;

    iput-object v4, v3, """ + S + JC + """->scroll:Landroid/widget/ScrollView;

    iget-object v4, p3, Ldev/togo/rider/offlinemap/Support102;->dlg:Landroid/app/Dialog;

    iput-object v4, v3, """ + S + JC + """->dlg:Landroid/app/Dialog;

    sget-object v4, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {v4}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v4

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-static/range {v0 .. v4}, """ + S + JC + """->chip(Ldev/togo/rider/offlinemap/MainActivity;Landroid/widget/LinearLayout;Ljava/lang/String;""" + S + JC + """Landroid/graphics/Typeface;)V

    return-void
.end method""")
replace_method(P, ".method public static entry(Landroid/content/Context;Landroid/widget/LinearLayout;)V",
    bold_wrap(".method public static entry(Landroid/content/Context;Landroid/widget/LinearLayout;)V",
              JC, "entry", [CTX, LL]))
replace_method(P, ".method private static http(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
    plain_wrap(".method private static http(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
               JC, "http", [STR, STR, STR, STR], STR))
replace_method(P, ".method public static openChat(Ldev/togo/rider/offlinemap/MainActivity;Ljava/lang/String;)V",
    bold_wrap(".method public static openChat(Ldev/togo/rider/offlinemap/MainActivity;Ljava/lang/String;)V",
              JC, "openChat", [ACT, STR]))

def support_delegate(sig, call):
    fields = [("act", ACT), ("chip", STR), ("dlg", "Landroid/app/Dialog;"),
              ("input", "Landroid/widget/EditText;"), ("loaded", STR),
              ("msgs", LL), ("scroll", "Landroid/widget/ScrollView;"),
              ("threadId", STR)]
    lines = [sig, "    .locals 2", "", "    # 18427 source: SupportChatView delegate",
             f"    new-instance v0, {S}{JC}", "",
             f"    iget v1, p0, Ldev/togo/rider/offlinemap/Support102;->action:I", "",
             f"    invoke-direct {{v0, v1}}, {S}{JC}-><init>(I)V", ""]
    for name, ty in fields:
        lines += [f"    iget-object v1, p0, Ldev/togo/rider/offlinemap/Support102;->{name}:{ty}", "",
                  f"    iput-object v1, v0, {S}{JC}->{name}:{ty}", ""]
    for name in ("open", "sending"):
        lines += [f"    iget-boolean v1, p0, Ldev/togo/rider/offlinemap/Support102;->{name}:Z", "",
                  f"    iput-boolean v1, v0, {S}{JC}->{name}:Z", ""]
    lines += ["    sget-object v1, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;", "",
              "    invoke-virtual {v1}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;", "",
              "    move-result-object v1", "",
              f"    iput-object v1, v0, {S}{JC}->bold:Landroid/graphics/Typeface;", "",
              f"    {call}", ""]
    for name, ty in fields:
        lines += [f"    iget-object v1, v0, {S}{JC}->{name}:{ty}", "",
                  f"    iput-object v1, p0, Ldev/togo/rider/offlinemap/Support102;->{name}:{ty}", ""]
    for name in ("open", "sending"):
        lines += [f"    iget-boolean v1, v0, {S}{JC}->{name}:Z", "",
                  f"    iput-boolean v1, p0, Ldev/togo/rider/offlinemap/Support102;->{name}:Z", ""]
    lines += [f"    iget v1, v0, {S}{JC}->action:I", "",
              "    iput v1, p0, Ldev/togo/rider/offlinemap/Support102;->action:I", "",
              "    return-void", ".end method"]
    return "\n".join(lines)

replace_method(P, ".method public onClick(Landroid/view/View;)V",
    support_delegate(".method public onClick(Landroid/view/View;)V",
        f"invoke-virtual {{v0, p1}}, {S}{JC}->onClick(Landroid/view/View;)V"))
replace_method(P, ".method public onDismiss(Landroid/content/DialogInterface;)V",
    support_delegate(".method public onDismiss(Landroid/content/DialogInterface;)V",
        f"invoke-virtual {{v0, p1}}, {S}{JC}->onDismiss(Landroid/content/DialogInterface;)V"))
replace_method(P, ".method public run()V",
    support_delegate(".method public run()V",
        f"invoke-virtual {{v0}}, {S}{JC}->run()V"))

# Home103
P = B/(C2+"Home103.smali"); JC="Home103View;"
replace_method(P, ".method private static card(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;",
    bold_wrap(".method private static card(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;",
              JC, "card", [CTX, STR, STR, STR], VIEW))
replace_method(P, ".method private static closeBtn(Landroid/content/Context;)Landroid/widget/TextView;",
    bold_wrap(".method private static closeBtn(Landroid/content/Context;)Landroid/widget/TextView;",
              JC, "closeBtn", [CTX], "Landroid/widget/TextView;"))
replace_method(P, ".method public static confirm(Landroid/content/Context;Lkotlin/jvm/functions/Function4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
    bold_wrap(".method public static confirm(Landroid/content/Context;Lkotlin/jvm/functions/Function4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
              JC, "confirm", [CTX, "Lkotlin/jvm/functions/Function4;", STR, STR, STR, STR]))
replace_method(P, ".method public static diag(Landroid/content/Context;)V",
    bold_wrap(".method public static diag(Landroid/content/Context;)V", JC, "diag", [CTX]))
replace_method(P, ".method private static diagLine(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/TextView;",
    bold_wrap(".method private static diagLine(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/TextView;",
              JC, "diagLine", [CTX, STR], "Landroid/widget/TextView;"))
replace_method(P, ".method private static moneyFmt(Ljava/lang/String;)Ljava/lang/String;",
    plain_wrap(".method private static moneyFmt(Ljava/lang/String;)Ljava/lang/String;",
               JC, "moneyFmt", [STR], STR))
replace_method(P, ".method private static moveChild(Landroid/widget/LinearLayout;II)V",
    plain_wrap(".method private static moveChild(Landroid/widget/LinearLayout;II)V",
               JC, "moveChild", [LL, "I", "I"]))
replace_method(P, ".method public static noopCtx(Landroid/content/Context;)Landroid/content/Context;",
    plain_wrap(".method public static noopCtx(Landroid/content/Context;)Landroid/content/Context;",
               JC, "noopCtx", [CTX], CTX))
replace_method(P, ".method public static show(Ldev/togo/rider/offlinemap/SupportSheet;Landroid/widget/LinearLayout;Ljava/lang/String;)V",
    bold_wrap(".method public static show(Ldev/togo/rider/offlinemap/SupportSheet;Landroid/widget/LinearLayout;Ljava/lang/String;)V",
              JC, "show", ["Ldev/togo/rider/offlinemap/SupportSheet;", LL, STR]))
replace_method(P, ".method public static stash(Ljava/lang/String;Ljava/lang/String;)V",
    plain_wrap(".method public static stash(Ljava/lang/String;Ljava/lang/String;)V",
               JC, "stash", [STR, STR]))

def home_delegate(sig, call):
    fields = [("a", STR), ("act", CTX), ("b", STR), ("c", STR), ("code", STR),
              ("d", STR), ("fn", "Lkotlin/jvm/functions/Function4;"), ("msg", STR)]
    lines = [sig, "    .locals 2", "", "    # 18427 source: Home103View delegate",
             f"    new-instance v0, {S}{JC}", "",
             f"    invoke-direct {{v0}}, {S}{JC}-><init>()V", ""]
    for name, ty in fields:
        lines += [f"    iget-object v1, p0, Ldev/togo/rider/offlinemap/Home103;->{name}:{ty}", "",
                  f"    iput-object v1, v0, {S}{JC}->{name}:{ty}", ""]
    lines += ["    sget-object v1, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;", "",
              "    invoke-virtual {v1}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;", "",
              "    move-result-object v1", "",
              f"    iput-object v1, v0, {S}{JC}->bold:Landroid/graphics/Typeface;", "",
              f"    {call}", "", "    return-void", ".end method"]
    return "\n".join(lines)

replace_method(P, ".method public onClick(Landroid/content/DialogInterface;I)V",
    home_delegate(".method public onClick(Landroid/content/DialogInterface;I)V",
        f"invoke-virtual {{v0, p1, p2}}, {S}{JC}->onClick(Landroid/content/DialogInterface;I)V"))
replace_method(P, ".method public onClick(Landroid/view/View;)V",
    home_delegate(".method public onClick(Landroid/view/View;)V",
        f"invoke-virtual {{v0, p1}}, {S}{JC}->onClick(Landroid/view/View;)V"))
replace_method(P, ".method public run()V",
    home_delegate(".method public run()V",
        f"invoke-virtual {{v0}}, {S}{JC}->run()V"))

# Fetch92
P = B/(C2+"Fetch92.smali"); JC="SmallUnits18427View;"
replace_method(P, ".method public static cacheTime(Landroid/content/Context;)Ljava/lang/String;",
    plain_wrap(".method public static cacheTime(Landroid/content/Context;)Ljava/lang/String;",
               JC, "cacheTime", [CTX], STR))
replace_method(P, ".method public static onLoading(Ldev/togo/rider/offlinemap/MainActivity;)V",
    plain_wrap(".method public static onLoading(Ldev/togo/rider/offlinemap/MainActivity;)V",
               JC, "onLoading", [ACT]))
replace_method(P, ".method public static onNoSession(Ldev/togo/rider/offlinemap/MainActivity;)V",
    plain_wrap(".method public static onNoSession(Ldev/togo/rider/offlinemap/MainActivity;)V",
               JC, "onNoSession", [ACT]))
replace_method(P, ".method public run()V",
""".method public run()V
    .locals 2

    # 18427 source: SmallUnits18427View.run
    new-instance v0, """ + S + JC + """

    invoke-direct {v0}, """ + S + JC + """-><init>()V

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Fetch92;->act:Ldev/togo/rider/offlinemap/MainActivity;

    iput-object v1, v0, """ + S + JC + """->act:Ldev/togo/rider/offlinemap/MainActivity;

    iget v1, p0, Ldev/togo/rider/offlinemap/Fetch92;->mode:I

    iput v1, v0, """ + S + JC + """->mode:I

    invoke-virtual {v0}, """ + S + JC + """->run()V

    return-void
.end method""")

# Safe114
P = B/(C2+"Safe114.smali")
replace_method(P, ".method public static attach(Landroid/view/View;)V",
    plain_wrap(".method public static attach(Landroid/view/View;)V",
               JC, "attachSafe", [VIEW]))
P = B/(C2+"Safe114$1.smali")
replace_method(P, ".method public onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;",
""".method public onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 6

    # 18427 source: same insets logic as SmallUnits18427View.attachSafe listener
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :done

    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    move-result v0

    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2, v0}, Landroid/view/WindowInsets;->getInsets(I)Landroid/graphics/Insets;

    move-result-object v0

    iget v1, p0, Ldev/togo/rider/offlinemap/Safe114$1;->baseTop:I

    iget v2, v0, Landroid/graphics/Insets;->top:I

    add-int/2addr v1, v2

    iget v2, p0, Ldev/togo/rider/offlinemap/Safe114$1;->baseBottom:I

    iget v3, v0, Landroid/graphics/Insets;->bottom:I

    add-int/2addr v2, v3

    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    move-result v3

    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    move-result v4

    invoke-virtual {p1, v3, v1, v4, v2}, Landroid/view/View;->setPadding(IIII)V

    :done
    return-object p2
.end method""")

# ReturnFix108
P = B/(C2+"ReturnFix108.smali")
replace_method(P, ".method public static enrich108(Landroid/content/Context;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z",
    plain_wrap(".method public static enrich108(Landroid/content/Context;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z",
               JC, "enrich108", [CTX, "Lorg/json/JSONObject;", STR, STR, STR], "Z"))
replace_method(P, ".method private static iso(J)Ljava/lang/String;",
""".method private static iso(J)Ljava/lang/String;
    .locals 1

    # 18427 source
    invoke-static {p0, p1}, """ + S + JC + """->iso(J)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method""")
replace_method(P, ".method private static numText(D)Ljava/lang/String;",
""".method private static numText(D)Ljava/lang/String;
    .locals 1

    # 18427 source
    invoke-static {p0, p1}, """ + S + JC + """->numText(D)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method""")
P = B/(C2+"ReturnFix108$Cb.smali")
replace_method(P, ".method public invoke(Ljava/lang/Object;)Ljava/lang/Object;",
""".method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    # 18427 source: SmallUnits18427View$Cb delegate
    iget-object v1, p0, Ldev/togo/rider/offlinemap/ReturnFix108$Cb;->latch:Ljava/util/concurrent/CountDownLatch;

    iget-object v2, p0, Ldev/togo/rider/offlinemap/ReturnFix108$Cb;->holder:[Ldev/togo/rider/offlinemap/LocationSource$Fix;

    new-instance v0, """ + S + """SmallUnits18427View$Cb;

    invoke-direct {v0, v1, v2}, """ + S + """SmallUnits18427View$Cb;-><init>(Ljava/util/concurrent/CountDownLatch;[Ldev/togo/rider/offlinemap/LocationSource$Fix;)V

    invoke-virtual {v0, p1}, """ + S + """SmallUnits18427View$Cb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method""")

def patch(rel, old, new, name):
    p = B/rel; t = p.read_text()
    assert t.count(old) == 1, f"{name}: {t.count(old)}"
    p.write_text(t.replace(old, new)); print("OK", name)

patch("apktool.yml", "versionCode: 18426", "versionCode: 18427", "versionCode")
patch("smali/dev/togo/rider/offlinemap/BuildConfig.smali",
".field public static final VERSION_CODE:I = 0x47fa",
".field public static final VERSION_CODE:I = 0x47fb",
"BuildConfig-VERSION_CODE")
print("ALL PATCHED")
