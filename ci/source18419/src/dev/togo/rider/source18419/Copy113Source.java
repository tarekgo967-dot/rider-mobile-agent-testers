package dev.togo.rider.source18419;

/** 18483: نقل كونستركتور Copy113 وحقليه ctx/text حرفيًا من
 * smali tree182؛ الغلاف يرث هذا السورس ويحتفظ بـimplements
 * OnClickListener. رفع علم فقط موثق: ctx/text من private
 * إلى protected لعبور الباكدجة (iget الغلاف يقرأ الموروث). */
public class Copy113Source {
    protected final android.content.Context ctx;
    protected final String text;

    protected Copy113Source(android.content.Context ctx, String text) {
        this.ctx = ctx;
        this.text = text;
    }
}
