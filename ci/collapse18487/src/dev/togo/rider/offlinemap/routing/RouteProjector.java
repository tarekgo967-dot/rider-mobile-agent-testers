package dev.togo.rider.offlinemap.routing;

import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.source18419.*;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class RouteProjector {

    private static final double EARTH_METERS_PER_DEGREE = 111320.0d;

        public RouteProjector() {
    }

    public static /* synthetic */ RouteProjector.Fix project$default(RouteProjector routeProjector, double lat, double lng, BrouterRoute route, int fromIndex, int windowSegments, int mask, Object obj) {
        if ((mask & 8) != 0) {
            fromIndex = 0;
        }
        if ((mask & 16) != 0) {
            windowSegments = 120;
        }
        return routeProjector.project(lat, lng, route, fromIndex, windowSegments);
    }

    public final RouteProjector.Fix project(double lat, double lng, BrouterRoute route, int fromIndex, int windowSegments) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (Double.isInfinite(lat) || Double.isNaN(lat) || Double.isInfinite(lng) || Double.isNaN(lng)) {
            return null;
        }
        List points = route.getPoints();
        if (points.size() < 2) {
            return null;
        }
        int coerceIn = RangesKt.coerceIn(fromIndex, 0, points.size() - 2);
        RouteProjector.Fix scan = scan(lat, lng, route, coerceIn, RangesKt.coerceAtMost(coerceIn + windowSegments, points.size() - 2));
        return (scan == null || scan.getOffRouteMeters() > 50.0d) ? scan(lat, lng, route, 0, points.size() - 2) : scan;
    }

    private final RouteProjector.Fix scan(double lat, double lng, BrouterRoute route, int from, int to) {
        int i;
        int i2 = from;
        RouteProjector.Fix fix = null;
        if (to < i2) {
            return null;
        }
        List points = route.getPoints();
        double[] cumulativeMeters = route.getCumulativeMeters();
        double cos = Math.cos(Math.toRadians(lat));
        double d = EARTH_METERS_PER_DEGREE;
        double d2 = cos * EARTH_METERS_PER_DEGREE;
        if (i2 <= to) {
            while (true) {
                LatLng latLng = (LatLng) points.get(i2);
                int i3 = i2 + 1;
                LatLng latLng2 = (LatLng) points.get(i3);
                double lng2 = (latLng.getLng() - lng) * d2;
                double lat2 = (latLng.getLat() - lat) * d;
                double lng3 = (latLng2.getLng() - latLng.getLng()) * d2;
                double lat3 = (latLng2.getLat() - latLng.getLat()) * d;
                double d3 = (lng3 * lng3) + (lat3 * lat3);
                double coerceIn = RangesKt.coerceIn(d3 > 0.0d ? (-((lng2 * lng3) + (lat2 * lat3))) / d3 : 0.0d, 0.0d, 1.0d);
                double hypot = Math.hypot(lng2 + (lng3 * coerceIn), lat2 + (lat3 * coerceIn));
                if (Double.isInfinite(hypot) || Double.isNaN(hypot) || (fix != null && hypot >= fix.getOffRouteMeters())) {
                    i = i3;
                } else {
                    double d4 = cumulativeMeters[i2];
                    i = i3;
                    fix = new RouteProjector.Fix(i2, hypot, d4 + ((cumulativeMeters[i3] - d4) * coerceIn), latLng.getLat() + ((latLng2.getLat() - latLng.getLat()) * coerceIn), latLng.getLng() + ((latLng2.getLng() - latLng.getLng()) * coerceIn));
                }
                if (i2 == to) {
                    break;
                }
                i2 = i;
                d = EARTH_METERS_PER_DEGREE;
            }
        }
        return fix;
    }

    public final boolean offRoute(int consecutiveOutside, double remainingMeters, double speedMetersPerSecond, double corridorMeters, RouteProjector.Fix fix) {
        Intrinsics.checkNotNullParameter(fix, "fix");
        return fix.getOffRouteMeters() > corridorMeters && consecutiveOutside >= 3 && remainingMeters > 60.0d && speedMetersPerSecond >= 1.5d;
    }

    public final double corridorMeters(double accuracyMeters) {
        if (Double.isInfinite(accuracyMeters) || Double.isNaN(accuracyMeters)) {
            accuracyMeters = 15.0d;
        }
        return RangesKt.coerceIn(accuracyMeters * 1.5d, 35.0d, 80.0d);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.routing.RouteProjector بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.routing.RouteProjector INSTANCE = new dev.togo.rider.offlinemap.routing.RouteProjector();
    public static final class Fix {

        protected final int segmentIndex;
        protected final double offRouteMeters;
        protected final double routeMeters;
        protected final double lat;
        protected final double lng;

        public Fix(int segmentIndex, double offRouteMeters, double routeMeters, double lat, double lng) {
            this.segmentIndex = segmentIndex;
            this.offRouteMeters = offRouteMeters;
            this.routeMeters = routeMeters;
            this.lat = lat;
            this.lng = lng;
        }

        public final int getSegmentIndex() { return segmentIndex; }
        public final int component1() { return segmentIndex; }
        public final double getOffRouteMeters() { return offRouteMeters; }
        public final double component2() { return offRouteMeters; }
        public final double getRouteMeters() { return routeMeters; }
        public final double component3() { return routeMeters; }
        public final double getLat() { return lat; }
        public final double component4() { return lat; }
        public final double getLng() { return lng; }
        public final double component5() { return lng; }
        public final dev.togo.rider.offlinemap.routing.RouteProjector.Fix copy(int segmentIndex, double offRouteMeters, double routeMeters, double lat, double lng) {
            return new dev.togo.rider.offlinemap.routing.RouteProjector.Fix(segmentIndex, offRouteMeters, routeMeters, lat, lng);
        }

        public static dev.togo.rider.offlinemap.routing.RouteProjector.Fix copy$default(dev.togo.rider.offlinemap.routing.RouteProjector.Fix self, int segmentIndex, double offRouteMeters, double routeMeters, double lat, double lng,
                int mask, Object marker) {
            if ((mask & 1) != 0) segmentIndex = self.segmentIndex;
            if ((mask & 2) != 0) offRouteMeters = self.offRouteMeters;
            if ((mask & 4) != 0) routeMeters = self.routeMeters;
            if ((mask & 8) != 0) lat = self.lat;
            if ((mask & 16) != 0) lng = self.lng;
            return self.copy(segmentIndex, offRouteMeters, routeMeters, lat, lng);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof dev.togo.rider.offlinemap.routing.RouteProjector.Fix)) return false;
            dev.togo.rider.offlinemap.routing.RouteProjector.Fix o = (dev.togo.rider.offlinemap.routing.RouteProjector.Fix) other;
            if (segmentIndex != o.segmentIndex) return false;
            if (Double.compare(offRouteMeters, o.offRouteMeters) != 0) return false;
            if (Double.compare(routeMeters, o.routeMeters) != 0) return false;
            if (Double.compare(lat, o.lat) != 0) return false;
            if (Double.compare(lng, o.lng) != 0) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = segmentIndex;
            result = result * 31 + Double.hashCode(offRouteMeters);
            result = result * 31 + Double.hashCode(routeMeters);
            result = result * 31 + Double.hashCode(lat);
            result = result * 31 + Double.hashCode(lng);
            return result;
        }

        @Override public String toString() {
            return "Fix(segmentIndex=" + segmentIndex
                + ", offRouteMeters=" + offRouteMeters
                + ", routeMeters=" + routeMeters
                + ", lat=" + lat
                + ", lng=" + lng
                + ")";
        }
    }
}
