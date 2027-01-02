package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.NavCamera;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/**
 * 18451: نقل NavCamera (object) من smali إلى سورس Java مترجم
 * (jadx exit 0 متقاطعًا مع smali tree150). الغلاف NavCamera يحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص؛ Padding غلافها القائم
 * من 18441 لم يُلمس. الخريطة ممنوع تتلمس شكلًا وأداءً: القيم
 * والفروع حرفية بلا أي تغيير سلوك.
 */
public class NavCameraSource {
    public NavCameraSource() {
    }

    public final double zoomFor(double speedMetersPerSecond, double distanceToNextMeters) {
        if (Double.isInfinite(speedMetersPerSecond) || Double.isNaN(speedMetersPerSecond)) {
            speedMetersPerSecond = 0.0d;
        }
        double d = speedMetersPerSecond < 2.0d ? 17.2d : speedMetersPerSecond < 9.0d ? 17.0d : speedMetersPerSecond < 16.0d ? 16.5d : 16.0d;
        return (Double.isInfinite(distanceToNextMeters) || Double.isNaN(distanceToNextMeters) || distanceToNextMeters >= 120.0d) ? d : d + 0.3d;
    }

    public final double smoothZoom(double current, double target, double dtSeconds) {
        return current + ((target - current) * RangesKt.coerceIn(dtSeconds * 1.5d, 0.0d, 1.0d));
    }

    public final NavCamera$Padding paddingFor(int viewHeightPx, int sheetTopPx, float density) {
        return new NavCamera$Padding(MathKt.roundToInt(viewHeightPx * 0.4d), RangesKt.coerceAtLeast((viewHeightPx - sheetTopPx) + MathKt.roundToInt(density * 10.0f), 0), 0, 0);
    }

    public final double smoothBearing(double current, double target, double dtSeconds, double speedMetersPerSecond) {
        if (Double.isInfinite(target) || Double.isNaN(target) || speedMetersPerSecond < 1.0d) {
            return current;
        }
        double d = ((((target - current) % 360.0d) + 540.0d) % 360.0d) - 180.0d;
        if (Math.abs(d) < 0.05d) {
            return current;
        }
        double coerceIn = RangesKt.coerceIn(dtSeconds, 0.0d, 0.5d) * 180.0d;
        if (Math.abs(d) > coerceIn) {
            d = d > 0.0d ? coerceIn : -coerceIn;
        }
        return (((d + current) % 360.0d) + 360.0d) % 360.0d;
    }

    public final double bearing(double fromLat, double fromLng, double toLat, double toLng) {
        double radians = Math.toRadians(fromLat);
        double radians2 = Math.toRadians(toLat);
        double radians3 = Math.toRadians(toLng - fromLng);
        return (Math.toDegrees(Math.atan2(Math.sin(radians3) * Math.cos(radians2), (Math.cos(radians) * Math.sin(radians2)) - ((Math.sin(radians) * Math.cos(radians2)) * Math.cos(radians3)))) + 360.0d) % 360.0d;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.NavCamera بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.NavCamera clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.NavCamera();
    }
}
