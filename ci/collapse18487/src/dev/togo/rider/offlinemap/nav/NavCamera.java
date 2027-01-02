package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NavCamera {

    public NavCamera() {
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

    public final NavCamera.Padding paddingFor(int viewHeightPx, int sheetTopPx, float density) {
        return new NavCamera.Padding(MathKt.roundToInt(viewHeightPx * 0.4d), RangesKt.coerceAtLeast((viewHeightPx - sheetTopPx) + MathKt.roundToInt(density * 10.0f), 0), 0, 0);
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.nav.NavCamera INSTANCE = new dev.togo.rider.offlinemap.nav.NavCamera();
    public static final class Padding {

        protected final int top;
        protected final int bottom;
        protected final int left;
        protected final int right;

        public Padding(int top, int bottom, int left, int right) {
            this.top = top;
            this.bottom = bottom;
            this.left = left;
            this.right = right;
        }

        public final int getTop() { return top; }
        public final int component1() { return top; }
        public final int getBottom() { return bottom; }
        public final int component2() { return bottom; }
        public final int getLeft() { return left; }
        public final int component3() { return left; }
        public final int getRight() { return right; }
        public final int component4() { return right; }
        public final dev.togo.rider.offlinemap.nav.NavCamera.Padding copy(int top, int bottom, int left, int right) {
            return new dev.togo.rider.offlinemap.nav.NavCamera.Padding(top, bottom, left, right);
        }

        public static dev.togo.rider.offlinemap.nav.NavCamera.Padding copy$default(dev.togo.rider.offlinemap.nav.NavCamera.Padding self, int top, int bottom, int left, int right,
                int mask, Object marker) {
            if ((mask & 1) != 0) top = self.top;
            if ((mask & 2) != 0) bottom = self.bottom;
            if ((mask & 4) != 0) left = self.left;
            if ((mask & 8) != 0) right = self.right;
            return self.copy(top, bottom, left, right);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof dev.togo.rider.offlinemap.nav.NavCamera.Padding)) return false;
            dev.togo.rider.offlinemap.nav.NavCamera.Padding o = (dev.togo.rider.offlinemap.nav.NavCamera.Padding) other;
            if (top != o.top) return false;
            if (bottom != o.bottom) return false;
            if (left != o.left) return false;
            if (right != o.right) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = top;
            result = result * 31 + bottom;
            result = result * 31 + left;
            result = result * 31 + right;
            return result;
        }

        @Override public String toString() {
            return "Padding(top=" + top
                + ", bottom=" + bottom
                + ", left=" + left
                + ", right=" + right
                + ")";
        }
    }
}
