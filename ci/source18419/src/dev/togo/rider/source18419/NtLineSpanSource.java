package dev.togo.rider.source18419;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/**
 * 18457: نقل NtLineSpan (عنقود C3، من classes2) إلى سورس Java
 * مترجم، تكافؤ حرفي: chooseHeight بنفس factor والمعاملين
 * ‎-0.337121f و0.136364f وMath.round وكتابة ascent/top و
 * descent/bottom بنفس الترتيب. NtLineSpan في smali غلاف يرث
 * هذا السورس وبيحتفظ بالكونستركتور (F) بنفس التوقيع.
 */
public class NtLineSpanSource implements LineHeightSpan {
    private final float factor;

    protected NtLineSpanSource(float factor) {
        this.factor = factor;
    }

    @Override
    public void chooseHeight(CharSequence text, int start, int end,
            int spanstartv, int v, Paint.FontMetricsInt fm) {
        float f = (fm.descent - fm.ascent) * this.factor;
        int round = Math.round(f * (-0.337121f));
        fm.ascent = round;
        fm.top = round;
        int round2 = Math.round(f * 0.136364f);
        fm.descent = round2;
        fm.bottom = round2;
    }
}
