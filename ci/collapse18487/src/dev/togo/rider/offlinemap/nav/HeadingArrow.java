package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class HeadingArrow {

    public HeadingArrow() {
    }

    public final boolean headingUsable(
            Double headingDegrees, double speedMetersPerSecond) {
        return headingDegrees != null
                && !Double.isInfinite(headingDegrees.doubleValue())
                && !Double.isNaN(headingDegrees.doubleValue())
                && speedMetersPerSecond >= 1.0d;
    }

    public final double rotationHeadingUp(
            double headingDegrees, double mapBearingDegrees) {
        if (Double.isInfinite(headingDegrees)
                || Double.isNaN(headingDegrees)) {
            return 0.0d;
        }
        double bearing = mapBearingDegrees;
        if (Double.isInfinite(bearing) || Double.isNaN(bearing)) {
            bearing = 0.0d;
        }
        double value = headingDegrees - bearing;
        value %= 360.0d;
        value += 360.0d;
        value %= 360.0d;
        return value;
    }

    public final double rotationNorthUp(double headingDegrees) {
        if (Double.isInfinite(headingDegrees)
                || Double.isNaN(headingDegrees)) {
            return 0.0d;
        }
        double value = headingDegrees;
        value %= 360.0d;
        value += 360.0d;
        value %= 360.0d;
        return value;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.HeadingArrow بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.nav.HeadingArrow INSTANCE = new dev.togo.rider.offlinemap.nav.HeadingArrow();
}
