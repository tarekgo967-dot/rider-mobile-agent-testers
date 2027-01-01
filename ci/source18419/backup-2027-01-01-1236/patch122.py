import pathlib
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18422-2027-01-01/tree122/app"
SRC = "Ldev/togo/rider/source18419"
def patch(rel, old, new, name, count=1):
    p = B/rel; t = p.read_text()
    assert t.count(old) == count, f"{name}: count={t.count(old)} expected {count} in {rel}"
    p.write_text(t.replace(old, new)); print("OK", name)
def esc(s):
    return ''.join(c if ord(c) < 128 else '\\u%04x' % ord(c) for c in s)

MAP = "smali/dev/togo/rider/offlinemap/MapSheet.smali"
# 1a paymentTitle in factSwap498 payment row (title + swap-key literals deleted)
patch(MAP,
r'''    # 18398 design: payment title always الدفع
    const-string v2, "\u0627\u0644\u062f\u0641\u0639"
    move-object p0, p0

    move-object p1, v1

    const-string p2, "\u0646\u0642\u062f\u064b\u0627"

    const-string p3, "\u0627\u0644\u062f\u0641\u0639"''',
f'''    # 18422 source: FoldedCardRules.paymentTitle replaces title literals
    invoke-static {{}}, {SRC}/FoldedCardRules;->paymentTitle()Ljava/lang/String;

    move-result-object v2

    move-object p0, p0

    move-object p1, v1

    const-string p2, "\\u0646\\u0642\\u062f\\u064b\\u0627"

    move-object p3, v2''', "paymentTitle-factSwap")

# 1b paymentTitle in folded-card build
patch(MAP,
r'''    :cond_22
    :goto_f
    # 18398 design: payment title always الدفع, cash/prepaid is the value
    const-string v0, "\u0627\u0644\u062f\u0641\u0639"''',
f'''    :cond_22
    :goto_f
    # 18422 source: FoldedCardRules.paymentTitle replaces title literal
    invoke-static {{}}, {SRC}/FoldedCardRules;->paymentTitle()Ljava/lang/String;

    move-result-object v0''', "paymentTitle-build")

# 2a detHeight in setDetCap: guard measured>0 kept, so min(cap,measured)
#    == min(cap,max(0,measured)) exactly
patch(MAP,
'''    if-lez v3, :cap96done

    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    move-result p1''',
f'''    if-lez v3, :cap96done

    # 18422 source: FoldedCardRules.detHeight replaces Math.min (measured>0 here)
    invoke-static {{p1, v3}}, {SRC}/FoldedCardRules;->detHeight(II)I

    move-result p1''', "detHeight-setDetCap")

# 2b detHeight in applyNavCap: v0 >= dp(80) > 0 by construction (Math.max),
#    so min(cap92,v0) == min(cap92,max(0,v0)) exactly
patch(MAP,
'''    :cond_3
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1''',
f'''    :cond_3
    # 18422 source: FoldedCardRules.detHeight replaces Math.min (v0>=dp(80)>0)
    invoke-static {{v1, v0}}, {SRC}/FoldedCardRules;->detHeight(II)I

    move-result p1''', "detHeight-applyNavCap")

# 3 DET_CAP_FRACTION (0.92f verified in classes5 static_values) x2
patch(MAP,
"    const v2, 0x3f6b851f    # 0.92f 18395 one-card no clip",
f"    sget v2, {SRC}/FoldedCardRules;->DET_CAP_FRACTION:F    # 18422 source 0.92f",
"DET_CAP_FRACTION", count=2)

# 4 INVOICE_WEIGHT (1.3f verified in classes5 static_values) x2
patch(MAP,
"    const v4, 0x3fa66666    # 1.3f 18398 invoice wider",
f"    sget v4, {SRC}/FoldedCardRules;->INVOICE_WEIGHT:F    # 18422 source 1.3f",
"INVOICE_WEIGHT-factSwap")
patch(MAP,
"    const v1, 0x3fa66666    # 1.3f 18398 invoice wider than payment",
f"    sget v1, {SRC}/FoldedCardRules;->INVOICE_WEIGHT:F    # 18422 source 1.3f",
"INVOICE_WEIGHT-build")

INSTA = "smali_classes2/dev/togo/rider/offlinemap/Instapay102.smali"
# 5 PREVIEW constants (170 / true verified in classes5 static_values)
patch(INSTA,
'''    const/16 v7, 0xaa

    invoke-static {v0, v7}, Ldev/togo/rider/offlinemap/Ui102;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-virtual {v6, v7}, Landroid/widget/ImageView;->setMaxHeight(I)V

    const/4 v7, 0x1

    invoke-virtual {v6, v7}, Landroid/widget/ImageView;->setAdjustViewBounds(Z)V''',
f'''    # 18422 source: PREVIEW_MAX_HEIGHT_DP / PREVIEW_ADJUST_VIEW_BOUNDS replace literals
    sget v7, {SRC}/SupportInstapayRules;->PREVIEW_MAX_HEIGHT_DP:I

    invoke-static {{v0, v7}}, Ldev/togo/rider/offlinemap/Ui102;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-virtual {{v6, v7}}, Landroid/widget/ImageView;->setMaxHeight(I)V

    sget-boolean v7, {SRC}/SupportInstapayRules;->PREVIEW_ADJUST_VIEW_BOUNDS:Z

    invoke-virtual {{v6, v7}}, Landroid/widget/ImageView;->setAdjustViewBounds(Z)V''',
"PREVIEW-constants")

# 6a instapaySendEnabled(false): initial send button, no image yet
patch(INSTA,
'''    const/4 v6, 0x0

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setEnabled(Z)V

    new-instance v6, Ldev/togo/rider/offlinemap/Instapay102;''',
f'''    # 18422 source: instapaySendEnabled(false) - no image loaded yet
    const/4 v6, 0x0

    invoke-static {{v6}}, {SRC}/SupportInstapayRules;->instapaySendEnabled(Z)Z

    move-result v6

    invoke-virtual {{v5, v6}}, Landroid/widget/TextView;->setEnabled(Z)V

    new-instance v6, Ldev/togo/rider/offlinemap/Instapay102;''',
"instapaySendEnabled-initial")

# 6b instapaySendEnabled(true): processBitmap success, image loaded
patch(INSTA,
'''    iget-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->previewText:Landroid/widget/TextView;

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->sendBtn:Landroid/widget/TextView;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setEnabled(Z)V''',
f'''    iget-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->previewText:Landroid/widget/TextView;

    const/16 v2, 0x8

    invoke-virtual {{v1, v2}}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v1, p0, Ldev/togo/rider/offlinemap/Instapay102;->sendBtn:Landroid/widget/TextView;

    # 18422 source: instapaySendEnabled(true) - image loaded in processBitmap
    const/4 v2, 0x1

    invoke-static {{v2}}, {SRC}/SupportInstapayRules;->instapaySendEnabled(Z)Z

    move-result v2

    invoke-virtual {{v1, v2}}, Landroid/widget/TextView;->setEnabled(Z)V''',
"instapaySendEnabled-loaded")

# 7 CUSTODY_TEXT exact literal in both custody checkboxes
custody = esc("البضاعة أو المحتويات المرتجعة معي الآن، ولم أسلّمها للمخزن أو الشركة")
patch("smali/dev/togo/rider/offlinemap/SupportSheet.smali",
f'    const-string v1, "{custody}"',
f'    sget-object v1, {SRC}/DecideRules;->CUSTODY_TEXT:Ljava/lang/String;    # 18422 source',
"CUSTODY_TEXT-SupportSheet")
patch("smali/dev/togo/rider/offlinemap/SupportPage.smali",
f'    const-string v0, "{custody}"',
f'    sget-object v0, {SRC}/DecideRules;->CUSTODY_TEXT:Ljava/lang/String;    # 18422 source',
"CUSTODY_TEXT-SupportPage")

# 8 CONFIRM_FOOTER in decide confirm card (output identical: "\\n" + footer)
footer = esc("تغيير القرار بعد حفظه من الإدارة فقط.")
patch("smali/dev/togo/rider/offlinemap/SupportSheet.smali",
f'''    const-string v3, "\\n{footer}"

    invoke-virtual {{v2, v3}}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {{v2}}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;''',
f'''    # 18422 source: DecideRules.CONFIRM_FOOTER replaces footer literal
    const-string v3, "\\n"

    invoke-virtual {{v2, v3}}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    sget-object v3, {SRC}/DecideRules;->CONFIRM_FOOTER:Ljava/lang/String;

    invoke-virtual {{v2, v3}}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {{v2}}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;''',
"CONFIRM_FOOTER")

# version bump: apktool.yml + BuildConfig (was 0x47f4=18420 in tree121)
patch("apktool.yml", "versionCode: 18421", "versionCode: 18422", "versionCode")
patch("smali/dev/togo/rider/offlinemap/BuildConfig.smali",
".field public static final VERSION_CODE:I = 0x47f4",
".field public static final VERSION_CODE:I = 0x47f6",
"BuildConfig-VERSION_CODE")
print("ALL PATCHED")
