import pathlib, re
B = pathlib.Path.home()/"workspace/goals/rider/hidden_files/source-18423-2027-01-01/tree123/app"
def patch(rel, old, new, name, count=1):
    p = B/rel; t = p.read_text()
    assert t.count(old) == count, f"{name}: count={t.count(old)} expected {count} in {rel}"
    p.write_text(t.replace(old, new)); print("OK", name)

# 18423: Ui102.button view-building body moved to compiled source
# UiButtonView.button (classes5). Wrapper keeps the exact signature all
# 15 call sites use, fetches Typefaces.bold() exactly as the old body did,
# and forwards every argument unchanged. Deleted smali: TextView creation,
# setText/setTextSize/setTextColor/setTypeface/setGravity(0x11),
# bg() background, dp() min-height, dp(16) padding, clickable/focusable.
UI = "smali_classes2/dev/togo/rider/offlinemap/Ui102.smali"
p = B/UI; t = p.read_text()
start = t.index(".method public static button(Landroid/content/Context;Ljava/lang/String;IIIIF)Landroid/widget/TextView;")
end = t.index(".end method", start) + len(".end method")
old_body = t[start:end]
assert "new-instance v1, Landroid/widget/TextView;" in old_body
assert "setGravity" in old_body and "setPadding" in old_body
new_body = """.method public static button(Landroid/content/Context;Ljava/lang/String;IIIIF)Landroid/widget/TextView;
    .locals 8

    # 18423 source: view building moved to UiButtonView (classes5);
    # this wrapper only forwards args + the same Typefaces.bold() as before
    sget-object v7, Ldev/togo/rider/offlinemap/Typefaces;->INSTANCE:Ldev/togo/rider/offlinemap/Typefaces;

    invoke-virtual {v7}, Ldev/togo/rider/offlinemap/Typefaces;->bold()Landroid/graphics/Typeface;

    move-result-object v7

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    move v6, p6

    invoke-static/range {v0 .. v7}, Ldev/togo/rider/source18419/UiButtonView;->button(Landroid/content/Context;Ljava/lang/String;IIIIFLandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v0

    return-object v0
.end method"""
p.write_text(t[:start] + new_body + t[end:])
print("OK Ui102.button->UiButtonView deleted_lines", old_body.count("\n")+1, "new_lines", new_body.count("\n")+1)

patch("apktool.yml", "versionCode: 18422", "versionCode: 18423", "versionCode")
patch("smali/dev/togo/rider/offlinemap/BuildConfig.smali",
".field public static final VERSION_CODE:I = 0x47f6",
".field public static final VERSION_CODE:I = 0x47f7",
"BuildConfig-VERSION_CODE")
print("ALL PATCHED")
