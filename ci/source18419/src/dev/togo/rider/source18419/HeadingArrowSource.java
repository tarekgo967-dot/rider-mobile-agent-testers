package dev.togo.rider.source18419;

/**
 * 18455: نقل HeadingArrow (object في nav) من smali إلى
 * سورس Java مترجم؛ INSTANCE وclinit في الغلاف،
 * وheadingUsable وrotationHeadingUp وrotationNorthUp
 * بنفس حدود السرعة 1.0 وتطبيع 360 ومعالجة NaN/Infinity.
 */
public class HeadingArrowSource {
    protected HeadingArrowSource() {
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
    public static dev.togo.rider.offlinemap.nav.HeadingArrow clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.HeadingArrow();
    }
}
