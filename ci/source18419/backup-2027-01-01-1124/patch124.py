import pathlib
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18424-2027-01-01/tree124/app"
UI = B/"smali_classes2/dev/togo/rider/offlinemap/Ui102.smali"
SRC = "Ldev/togo/rider/source18419/Ui102View;"

def replace_method(t, sig, new_body):
    start = t.index(sig)
    end = t.index(".end method", start) + len(".end method")
    old = t[start:end]
    print("replace", sig.split("(")[0], "old_lines", old.count("\n")+1,
          "new_lines", new_body.count("\n")+1)
    return t[:start] + new_body + t[end:]

t = UI.read_text()

# bg(ctx,color,cornerDp)
t = replace_method(t,
".method public static bg(Landroid/content/Context;II)Landroid/graphics/drawable/GradientDrawable;",
f""".method public static bg(Landroid/content/Context;II)Landroid/graphics/drawable/GradientDrawable;
    .locals 0

    # 18424 source: Ui102View.bg
    invoke-static {{p0, p1, p2}}, {SRC}->bg(Landroid/content/Context;II)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p0

    return-object p0
.end method""")

# bgStroke(ctx,color,cornerDp,strokeColor,strokeWidthDp)
t = replace_method(t,
".method public static bgStroke(Landroid/content/Context;IIII)Landroid/graphics/drawable/GradientDrawable;",
f""".method public static bgStroke(Landroid/content/Context;IIII)Landroid/graphics/drawable/GradientDrawable;
    .locals 0

    # 18424 source: Ui102View.bgStroke
    invoke-static/range {{p0 .. p4}}, {SRC}->bgStroke(Landroid/content/Context;IIII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p0

    return-object p0
.end method""")

# dp(ctx,value)
t = replace_method(t,
".method public static dp(Landroid/content/Context;I)I",
f""".method public static dp(Landroid/content/Context;I)I
    .locals 0

    # 18424 source: Ui102View.dp
    invoke-static {{p0, p1}}, {SRC}->dp(Landroid/content/Context;I)I

    move-result p0

    return p0
.end method""")

# lp(w,h)
t = replace_method(t,
".method public static lp(II)Landroid/widget/LinearLayout$LayoutParams;",
f""".method public static lp(II)Landroid/widget/LinearLayout$LayoutParams;
    .locals 0

    # 18424 source: Ui102View.lp
    invoke-static {{p0, p1}}, {SRC}->lp(II)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p0

    return-object p0
.end method""")

# sheet(ctx,title,content,okText,okL,cancelText,cancelL,okColor,flags) + bold
t = replace_method(t,
".method public static sheet(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;II)Landroid/app/Dialog;",
f""".method public static sheet(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;II)Landroid/app/Dialog;
    .locals 10

    # 18424 source: whole sheet building in Ui102View.sheet;
    # wrapper forwards args + the same Typefaces.bold() as before
    sget-object v9, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {{v9}}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v9

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-static/range {{v0 .. v9}}, {SRC}->sheet(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;IILandroid/graphics/Typeface;)Landroid/app/Dialog;

    move-result-object v0

    return-object v0
.end method""")

# toast(ctx,text)
t = replace_method(t,
".method public static toast(Landroid/content/Context;Ljava/lang/String;)V",
f""".method public static toast(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    # 18424 source: Ui102View.toast
    invoke-static {{p0, p1}}, {SRC}->toast(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method""")

# tv(ctx,text,sp,color,bold) + boldTypeface
t = replace_method(t,
".method public static tv(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;",
f""".method public static tv(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;
    .locals 6

    # 18424 source: Ui102View.tv; bold() is a pure getter as before
    sget-object v5, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {{v5}}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v5

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    invoke-static/range {{v0 .. v5}}, {SRC}->tv(Landroid/content/Context;Ljava/lang/String;FIZLandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v0

    return-object v0
.end method""")

# onCancel(dialog) -> handleCancel(cancelL, dialog)
t = replace_method(t,
".method public onCancel(Landroid/content/DialogInterface;)V",
f""".method public onCancel(Landroid/content/DialogInterface;)V
    .locals 1

    # 18424 source: Ui102View.handleCancel
    iget-object v0, p0, Ldev/togo/rider/offlinemap/Ui102;->cancelL:Landroid/content/DialogInterface$OnClickListener;

    invoke-static {{v0, p1}}, {SRC}->handleCancel(Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface;)V

    return-void
.end method""")

# onClick(view) -> handleClick(action,flags,btn,okL,cancelL,dlg,keepOpen)
t = replace_method(t,
".method public onClick(Landroid/view/View;)V",
f""".method public onClick(Landroid/view/View;)V
    .locals 7

    # 18424 source: Ui102View.handleClick with this instance's fields
    iget v0, p0, Ldev/togo/rider/offlinemap/Ui102;->action:I

    iget v1, p0, Ldev/togo/rider/offlinemap/Ui102;->flags:I

    iget-object v2, p0, Ldev/togo/rider/offlinemap/Ui102;->btn:Landroid/widget/TextView;

    iget-object v3, p0, Ldev/togo/rider/offlinemap/Ui102;->okL:Landroid/content/DialogInterface$OnClickListener;

    iget-object v4, p0, Ldev/togo/rider/offlinemap/Ui102;->cancelL:Landroid/content/DialogInterface$OnClickListener;

    iget-object v5, p0, Ldev/togo/rider/offlinemap/Ui102;->dlg:Landroid/app/Dialog;

    iget-boolean v6, p0, Ldev/togo/rider/offlinemap/Ui102;->keepOpen:Z

    invoke-static/range {{v0 .. v6}}, {SRC}->handleClick(IILandroid/widget/TextView;Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnClickListener;Landroid/app/Dialog;Z)V

    return-void
.end method""")

UI.write_text(t)

def patch(rel, old, new, name):
    p = B/rel; tx = p.read_text()
    assert tx.count(old) == 1, f"{name}: count={tx.count(old)}"
    p.write_text(tx.replace(old, new)); print("OK", name)

patch("apktool.yml", "versionCode: 18423", "versionCode: 18424", "versionCode")
patch("smali/dev/togo/rider/offlinemap/BuildConfig.smali",
".field public static final VERSION_CODE:I = 0x47f7",
".field public static final VERSION_CODE:I = 0x47f8",
"BuildConfig-VERSION_CODE")
print("ALL PATCHED")
