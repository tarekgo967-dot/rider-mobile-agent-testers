package dev.togo.rider.source18419;


/**
 * 18446: نقل وحدة ArrivalRule كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس MAX_METERS=120/MIN_METERS=35 وصيغتا limit/justArrived.
 * ArrivalRule في smali غلاف يرث ArrivalRuleSource وبيحتفظ بـINSTANCE وclinit
 * والكونستركتور الخاص بنفس التوقيع الأصلي.
 */
/* loaded from: classes.dex */
public class ArrivalRuleSource {
    public static final double MAX_METERS = 120.0d;
    public static final double MIN_METERS = 35.0d;

    protected ArrivalRuleSource() {
    }

    public final double limit(double speedMetersPerSecond) {
        double d = 0.0d;
        if (!Double.isInfinite(speedMetersPerSecond) && !Double.isNaN(speedMetersPerSecond)) {
            d = Math.max(0.0d, speedMetersPerSecond);
        }
        return Math.min(120.0d, Math.max(35.0d, d * 4.0d));
    }

    public final boolean justArrived(double remainingMeters, double speedMetersPerSecond, boolean wasArrived) {
        return (wasArrived || Double.isInfinite(remainingMeters) || Double.isNaN(remainingMeters) || remainingMeters < 0.0d || remainingMeters > limit(speedMetersPerSecond)) ? false : true;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.ArrivalRule بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.ArrivalRule clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.ArrivalRule();
    }
}
