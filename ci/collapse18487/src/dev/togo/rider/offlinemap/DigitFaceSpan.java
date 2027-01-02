package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\010\002\n\002\020\002\n\000\n\002\030\002\n\002\010\002\010\002\030\0002\0020\001B\r\022\006\020\002\032\0020\003\u00a2\006\002\020\004J\020\020\005\032\0020\0062\006\020\007\032\0020\010H\026J\020\020\t\032\0020\0062\006\020\007\032\0020\010H\026R\016\020\002\032\0020\003X\u0082\004\u00a2\006\002\n\000\u00a8\006\n"}, d2 = {"Ldev/togo/rider/offlinemap/DigitFaceSpan;", "Landroid/text/style/MetricAffectingSpan;", "face", "Landroid/graphics/Typeface;", "(Landroid/graphics/Typeface;)V", "updateDrawState", "", "tp", "Landroid/text/TextPaint;", "updateMeasureState", "app_release"})
public final class DigitFaceSpan extends android.text.style.MetricAffectingSpan {

    public final android.graphics.Typeface face;

    public static void checkFace18483(android.graphics.Typeface face) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(face, "face");
    }

    public DigitFaceSpan(android.graphics.Typeface face) {
        super();
        this.face = face;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public void updateDrawState(android.text.TextPaint a0) {
        dev.togo.rider.source18419.RemainingSmall18482Source.DigitFaceSpanSmall.updateDrawState(this, a0);
        return;
    }
    public void updateMeasureState(android.text.TextPaint a0) {
        dev.togo.rider.source18419.RemainingSmall18482Source.DigitFaceSpanSmall.updateMeasureState(this, a0);
        return;
    }
}
