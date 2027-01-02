package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.RouteProjector;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/**
 * 18445: نقل وحدة RouteProjector كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس EARTH_METERS_PER_DEGREE وفروع project/scan/
 * offRoute/corridorMeters وproject$default بماسكه (8 ← fromIndex=0،
 * 16 ← windowSegments=120؛ jadx حذفه فاتعاد بناؤه من smali).
 * الغلاف في smali يرث RouteProjectorSource وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص؛ Fix (غلاف سورس من قبل) فضل في smali.
 */
/* loaded from: classes.dex */
public class RouteProjectorSource {
    private static final double EARTH_METERS_PER_DEGREE = 111320.0d;

        protected RouteProjectorSource() {
    }

    public static /* synthetic */ RouteProjector$Fix project$default(RouteProjector routeProjector, double lat, double lng, BrouterRoute route, int fromIndex, int windowSegments, int mask, Object obj) {
        if ((mask & 8) != 0) {
            fromIndex = 0;
        }
        if ((mask & 16) != 0) {
            windowSegments = 120;
        }
        return routeProjector.project(lat, lng, route, fromIndex, windowSegments);
    }

    public final RouteProjector$Fix project(double lat, double lng, BrouterRoute route, int fromIndex, int windowSegments) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (Double.isInfinite(lat) || Double.isNaN(lat) || Double.isInfinite(lng) || Double.isNaN(lng)) {
            return null;
        }
        List points = route.getPoints();
        if (points.size() < 2) {
            return null;
        }
        int coerceIn = RangesKt.coerceIn(fromIndex, 0, points.size() - 2);
        RouteProjector$Fix scan = scan(lat, lng, route, coerceIn, RangesKt.coerceAtMost(coerceIn + windowSegments, points.size() - 2));
        return (scan == null || scan.getOffRouteMeters() > 50.0d) ? scan(lat, lng, route, 0, points.size() - 2) : scan;
    }

    private final RouteProjector$Fix scan(double lat, double lng, BrouterRoute route, int from, int to) {
        int i;
        int i2 = from;
        RouteProjector$Fix fix = null;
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
                    fix = new RouteProjector$Fix(i2, hypot, d4 + ((cumulativeMeters[i3] - d4) * coerceIn), latLng.getLat() + ((latLng2.getLat() - latLng.getLat()) * coerceIn), latLng.getLng() + ((latLng2.getLng() - latLng.getLng()) * coerceIn));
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

    public final boolean offRoute(int consecutiveOutside, double remainingMeters, double speedMetersPerSecond, double corridorMeters, RouteProjector$Fix fix) {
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
    public static dev.togo.rider.offlinemap.routing.RouteProjector clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.routing.RouteProjector();
    }
}
