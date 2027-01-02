package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MapSheet;

/** 18470: نقل MapSheet$$ExternalSyntheticLambda9؛ اسم $r8
 * فيه شرطة فجسم onAnimationUpdate حرفي في غلاف smali
 * (الغلاف .implements AnimatorUpdateListener كما الأصل)
 * والسورس يحمل f$0 والكونستركتور. */
public class MapSheetExternalSyntheticLambda9Source  implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final MapSheet f$0;

    protected MapSheetExternalSyntheticLambda9Source(MapSheet f0) {
        this.f$0 = f0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onAnimationUpdate(android.animation.ValueAnimator a0) {
        dev.togo.rider.offlinemap.MapSheet.access$r8$lambda$qM__fatRwubgy0qvmQnF_0tQoQA(this.f$0, a0);
    }
}
