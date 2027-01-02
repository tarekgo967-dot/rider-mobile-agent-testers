package dev.togo.rider.offlinemap;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NtLineSpan implements LineHeightSpan {

    private final float factor;

    public NtLineSpan(float factor) {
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
