import pathlib, sys
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18421-2027-01-01/tree121/app"
def patch(rel, old, new, name):
    p = B/rel; t = p.read_text()
    assert t.count(old) == 1, f"{name}: count={t.count(old)} in {rel}"
    p.write_text(t.replace(old, new)); print("OK", name)

# 1. TextWatcher: reasonValid from source, delete trim/length>=5 smali
patch("smali/dev/togo/rider/offlinemap/SupportSheet$showReason$1.smali",
"""    const/4 v0, 0x0

    if-eqz p1, :cond_0

    .line 182
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    check-cast p1, Ljava/lang/CharSequence;

    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    const/4 v1, 0x5

    if-lt p1, v1, :cond_1

    const/4 v0, 0x1

    .line 183
    :cond_1""",
"""    # 18421 source: reasonValid (SupportInstapayRules) replaces trim/length smali
    const/4 v0, 0x0

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ldev/togo/rider/source18419/SupportInstapayRules;->reasonValid(Ljava/lang/String;)Z

    move-result v0

    .line 183
    :cond_1""", "reasonValid-watcher")

SEND = "smali/dev/togo/rider/offlinemap/SupportSheet$showReason$send$1.smali"
# 2. send: reasonValid guard, delete length<5 compare (log keeps length)
patch(SEND,
"""    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x5

    const-string v4, "RiderSupport"

    if-ge v2, v3, :cond_3""",
"""    # 18421 source: reasonValid guard replaces length<5 smali
    invoke-static {v0}, Ldev/togo/rider/source18419/SupportInstapayRules;->reasonValid(Ljava/lang/String;)Z

    move-result v2

    const-string v4, "RiderSupport"

    if-nez v2, :cond_3""", "reasonValid-send")

# 3. send: canReview(reason, custody) replaces custody-only branch
patch(SEND,
"""    iget-object v2, p0, Ldev/togo/rider/offlinemap/SupportSheet$showReason$send$1;->this$0:Ldev/togo/rider/offlinemap/SupportSheet;

    iget-object v2, v2, Ldev/togo/rider/offlinemap/SupportSheet;->decideCustody115:Landroid/widget/CheckBox;

    if-eqz v2, :cond_custody115_bad

    invoke-virtual {v2}, Landroid/widget/CheckBox;->isChecked()Z

    move-result v2

    if-nez v2, :cond_custody115_ok

    :cond_custody115_bad""",
"""    # 18421 source: DecideRules.canReview(reason, custody) replaces custody-only smali
    iget-object v2, p0, Ldev/togo/rider/offlinemap/SupportSheet$showReason$send$1;->this$0:Ldev/togo/rider/offlinemap/SupportSheet;

    iget-object v2, v2, Ldev/togo/rider/offlinemap/SupportSheet;->decideCustody115:Landroid/widget/CheckBox;

    const/4 v3, 0x0

    if-eqz v2, :cond_custody121_eval

    invoke-virtual {v2}, Landroid/widget/CheckBox;->isChecked()Z

    move-result v3

    :cond_custody121_eval
    invoke-static {v0, v3}, Ldev/togo/rider/source18419/DecideRules;->canReview(Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_custody115_ok

    :cond_custody115_bad""", "canReview")

# 4. send: postponeDateValid replaces regex-only smali (real calendar validity)
patch(SEND,
"""    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_date115_done

    const-string v2, "\\\\d{4}-\\\\d{2}-\\\\d{2}"

    invoke-virtual {v6, v2}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_date115_done""",
"""    # 18421 source: DecideRules.postponeDateValid replaces regex-only smali
    invoke-static {v6}, Ldev/togo/rider/source18419/DecideRules;->postponeDateValid(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_date115_done""", "postponeDateValid")

# 5. Instapay accountName: source fallback/clean replaces null-only fallback smali
patch("smali_classes2/dev/togo/rider/offlinemap/Home103.smali",
"""    :cond_2
    if-nez v2, :cond_3

    const-string v2, "\\u0627\\u0644\\u062d\\u0633\\u0627\\u0628 \\u0628\\u0627\\u0633\\u0645 \\u0637\\u0627\\u0631\\u0642 \\u0639\\u0628\\u062f \\u0627\\u0644\\u062c\\u0644\\u064a\\u0644"

    :cond_3""",
"""    :cond_2
    # 18421 source: SupportInstapayRules.accountName (clean + fallback) replaces null-only smali
    invoke-static {v2}, Ldev/togo/rider/source18419/SupportInstapayRules;->accountName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_3""", "accountName")

# 6. Folded note blank check: FoldedCardRules.clean replaces trim/"null" smali in blank498
patch("smali/dev/togo/rider/offlinemap/MapSheet.smali",
""".method private static blank498(Ljava/lang/String;)Z
    .locals 2

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    # 18403: literal "null" (JSON null) counts as blank, never shown to rider
    const-string v1, "null"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0""",
""".method private static blank498(Ljava/lang/String;)Z
    .locals 1

    # 18421 source: FoldedCardRules.clean replaces trim/"null" smali (18403 rule in source)
    invoke-static {p0}, Ldev/togo/rider/source18419/FoldedCardRules;->clean(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0""", "clean-blank498")

# version bump
patch("apktool.yml", "versionCode: 18420", "versionCode: 18421", "versionCode")
print("ALL PATCHED")
