package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.RouteWindow;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/**
 * 18451: نقل RouteWindow (object) من smali إلى سورس Java مترجم
 * (jadx exit 0 متقاطعًا مع smali tree150). الغلاف يحتفظ بـINSTANCE
 * وAHEAD_METERS وclinit والكونستركتور الخاص، وahead$default هنا
 * بنفس الاسم والتوقيع وموروثة.
 */
public class RouteWindowSource {
    public static final double AHEAD_METERS = 3000.0d;

    public RouteWindowSource() {
    }

    public static List ahead$default(RouteWindow routeWindow, BrouterRoute brouterRoute, double d, double d2, int i, Object obj) {
        if ((i & 4) != 0) {
            d2 = 3000.0d;
        }
        return routeWindow.ahead(brouterRoute, d, d2);
    }

    public final List ahead(BrouterRoute route, double at, double limitMeters) {
        Intrinsics.checkNotNullParameter(route, "route");
        double totalMeters = route.getTotalMeters();
        if (totalMeters <= 0.0d || route.getPoints().isEmpty()) {
            return CollectionsKt.emptyList();
        }
        double coerceIn = RangesKt.coerceIn(at, 0.0d, totalMeters);
        double coerceAtMost = RangesKt.coerceAtMost(limitMeters + coerceIn, totalMeters);
        ArrayList arrayList = new ArrayList();
        arrayList.add(pointAt(route, coerceIn));
        int size = route.getPoints().size();
        for (int i = 0; i < size; i++) {
            double d = route.getCumulativeMeters()[i];
            if (d > coerceIn && d < coerceAtMost) {
                arrayList.add(route.getPoints().get(i));
            }
        }
        if (coerceAtMost > coerceIn) {
            arrayList.add(pointAt(route, coerceAtMost));
        }
        return arrayList;
    }

    public final LatLng pointAt(BrouterRoute route, double meters) {
        Intrinsics.checkNotNullParameter(route, "route");
        int segmentIndexAt = route.segmentIndexAt(meters);
        LatLng latLng = (LatLng) route.getPoints().get(segmentIndexAt);
        int i = segmentIndexAt + 1;
        LatLng latLng2 = (LatLng) CollectionsKt.getOrNull(route.getPoints(), i);
        if (latLng2 == null) {
            latLng2 = latLng;
        }
        double d = route.getCumulativeMeters()[segmentIndexAt];
        Double orNull = ArraysKt.getOrNull(route.getCumulativeMeters(), i);
        double doubleValue = orNull != null ? orNull.doubleValue() : d;
        double coerceIn = doubleValue > d ? RangesKt.coerceIn((meters - d) / (doubleValue - d), 0.0d, 1.0d) : 0.0d;
        return new LatLng(latLng.getLat() + ((latLng2.getLat() - latLng.getLat()) * coerceIn), latLng.getLng() + ((latLng2.getLng() - latLng.getLng()) * coerceIn));
    }

    public final double lengthMeters(List points) {
        Intrinsics.checkNotNullParameter(points, "points");
        int size = points.size() - 1;
        double d = 0.0d;
        int i = 0;
        while (i < size) {
            LatLng latLng = (LatLng) points.get(i);
            i++;
            d += distance(latLng, (LatLng) points.get(i));
        }
        return d;
    }

    private final double distance(LatLng a, LatLng b) {
        double radians = Math.toRadians(b.getLat() - a.getLat());
        double d = 2;
        double d2 = radians / d;
        double radians2 = Math.toRadians(b.getLng() - a.getLng()) / d;
        return d * 6371000.0d * Math.asin(Math.min(1.0d, Math.sqrt((Math.sin(d2) * Math.sin(d2)) + (Math.cos(Math.toRadians(a.getLat())) * Math.cos(Math.toRadians(b.getLat())) * Math.sin(radians2) * Math.sin(radians2)))));
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.RouteWindow بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.RouteWindow clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.RouteWindow();
    }
}
