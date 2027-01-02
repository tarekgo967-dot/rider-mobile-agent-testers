package dev.togo.rider.source18419;

/** 18483: نقل كونستركتور DigitFaceSpan وحقله face حرفيًا من
 * smali tree182؛ الغلاف DigitFaceSpan يرث هذا السورس بنفس
 * الاسم والتوقيع، وفحص Intrinsics قبل super كما الأصل عبر
 * checkFace18483 من الغلاف. onDraw/update في
 * RemainingSmall18482Source كما 18482. */
public abstract class DigitFaceSpanSource
        extends android.text.style.MetricAffectingSpan {
    public final android.graphics.Typeface face;

    public static void checkFace18483(android.graphics.Typeface face) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(face, "face");
    }

    protected DigitFaceSpanSource(android.graphics.Typeface face) {
        super();
        this.face = face;
    }
}
