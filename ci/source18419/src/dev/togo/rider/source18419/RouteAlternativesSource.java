package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/**
 * 18445: نقل وحدة RouteAlternatives كاملة من smali إلى سورس Java
 * مترجم، تكافؤ حرفي: MAX_CHIPS=2 وMIN_DETOUR_METERS=40 وFRACTIONS
 * ‏{0.25,0.5,0.75} وفروع deviationMeters/isDistinct/keep/
 * distanceToSegment/minutesDelta/label بنفس النصوص وpointAt.
 * الغلاف في smali يرث RouteAlternativesSource وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص.
 */
/* loaded from: classes.dex */
public class RouteAlternativesSource {
    public static final int MAX_CHIPS = 2;
    public static final double MIN_DETOUR_METERS = 40.0d;
    private static final double[] FRACTIONS = {0.25d, 0.5d, 0.75d};

    protected RouteAlternativesSource() {
    }

    public final double deviationMeters(BrouterRoute candidate, BrouterRoute current) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(current, "current");
        double d = 0.0d;
        if (candidate.getPoints().isEmpty() || current.getPoints().size() < 2) {
            return 0.0d;
        }
        double[] dArr = FRACTIONS;
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            LatLng latLng = (LatLng) candidate.getPoints().get(RangesKt.coerceIn((int) (candidate.getPoints().size() * dArr[i2]), i, candidate.getPoints().size() - 1));
            int size = current.getPoints().size() - 1;
            int i3 = i;
            double d2 = Double.MAX_VALUE;
            while (i3 < size) {
                LatLng latLng2 = (LatLng) current.getPoints().get(i3);
                i3++;
                double distanceToSegment = distanceToSegment(latLng, latLng2, (LatLng) current.getPoints().get(i3));
                if (distanceToSegment < d2) {
                    d2 = distanceToSegment;
                }
            }
            if (d2 != Double.MAX_VALUE && d2 > d) {
                d = d2;
            }
            i2++;
            i = 0;
        }
        return d;
    }

    public final boolean isDistinct(BrouterRoute candidate, BrouterRoute current) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(current, "current");
        return deviationMeters(candidate, current) > 40.0d;
    }

    public final List keep(List candidates, BrouterRoute current) {
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Intrinsics.checkNotNullParameter(current, "current");
        ArrayList arrayList = new ArrayList();
        for (Object obj : candidates) {
            if (isDistinct((BrouterRoute) obj, current)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.take(arrayList, 2);
    }

    private final double distanceToSegment(LatLng point, LatLng a, LatLng b) {
        double cos = Math.cos(Math.toRadians(point.getLat())) * 111320.0d;
        double lng = (point.getLng() - a.getLng()) * cos;
        double lat = (point.getLat() - a.getLat()) * 111320.0d;
        double lng2 = (b.getLng() - a.getLng()) * cos;
        double lat2 = (b.getLat() - a.getLat()) * 111320.0d;
        double d = (lng2 * lng2) + (lat2 * lat2);
        if (d <= 1.0E-9d) {
            return Math.sqrt((lng * lng) + (lat * lat));
        }
        double coerceIn = RangesKt.coerceIn(((lng * lng2) + (lat * lat2)) / d, 0.0d, 1.0d);
        double d2 = lng - (lng2 * coerceIn);
        double d3 = lat - (coerceIn * lat2);
        return Math.sqrt((d2 * d2) + (d3 * d3));
    }

    public final int minutesDelta(BrouterRoute alternative, double currentRemainingSeconds) {
        Intrinsics.checkNotNullParameter(alternative, "alternative");
        return MathKt.roundToInt((SpeedModel.effSec(alternative.getTotalMeters()) - currentRemainingSeconds) / 60.0d);
    }

    public final String label(int minutesDelta, String distanceText) {
        String str;
        Intrinsics.checkNotNullParameter(distanceText, "distanceText");
        if (minutesDelta > 0) {
            str = "\u200e+" + minutesDelta + " د";
        } else if (minutesDelta < 0) {
            str = "\u200e−" + (-minutesDelta) + " د";
        } else {
            str = "نفس الوقت";
        }
        return "مسار بديل · " + str + " · " + distanceText;
    }

    public final LatLng pointAt(BrouterRoute route, double meters) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (route.getPoints().isEmpty()) {
            return null;
        }
        double coerceIn = RangesKt.coerceIn(meters, 0.0d, route.getTotalMeters());
        int segmentIndexAt = route.segmentIndexAt(coerceIn);
        if (segmentIndexAt >= route.getPoints().size() - 1) {
            return (LatLng) CollectionsKt.last((List) route.getPoints());
        }
        LatLng latLng = (LatLng) route.getPoints().get(segmentIndexAt);
        int i = segmentIndexAt + 1;
        LatLng latLng2 = (LatLng) route.getPoints().get(i);
        double d = route.getCumulativeMeters()[segmentIndexAt];
        double d2 = route.getCumulativeMeters()[i];
        double coerceIn2 = d2 > d ? RangesKt.coerceIn((coerceIn - d) / (d2 - d), 0.0d, 1.0d) : 0.0d;
        return new LatLng(latLng.getLat() + ((latLng2.getLat() - latLng.getLat()) * coerceIn2), latLng.getLng() + ((latLng2.getLng() - latLng.getLng()) * coerceIn2));
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.routing.RouteAlternatives بنفس الترتيب
    public static dev.togo.rider.offlinemap.routing.RouteAlternatives clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.routing.RouteAlternatives();
    }
}
