package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.RouteNamer;
import dev.togo.rider.offlinemap.routing.RouteStep;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/**
 * 18445: نقل وحدة RouteNamer كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: DEFAULT_OFFSET_METERS=30 وفروع named/pointAt
 * وnamed$default بماسكه (2 ← 30.0). الغلاف في smali يرث
 * RouteNamerSource وبيحتفظ بـINSTANCE وclinit والكونستركتور الخاص.
 * ملحوظة named: jadx ساب r7 غير معرف في runCatching، فاتعاد بناؤه
 * من smali: lookup في try وأي Throwable يخلي الاسم null.
 */
/* loaded from: classes.dex */
public class RouteNamerSource {
    private static final double DEFAULT_OFFSET_METERS = 30.0d;

    protected RouteNamerSource() {
    }

    public static /* synthetic */ BrouterRoute named$default(RouteNamer routeNamer, BrouterRoute brouterRoute, double d, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            d = DEFAULT_OFFSET_METERS;
        }
        return routeNamer.named(brouterRoute, d, function2);
    }

        public final BrouterRoute named(BrouterRoute route, double offsetMeters, Function2 lookup) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(lookup, "lookup");
        List steps = route.getSteps();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steps, 10));
        boolean z = false;
        for (Object obj : steps) {
            RouteStep routeStep = (RouteStep) obj;
            if (routeStep.getManeuver().getRoadName() == null && routeStep.getManeuver().getType() != ManeuverType.DEPART && routeStep.getManeuver().getType() != ManeuverType.ARRIVE) {
                LatLng pointAt = pointAt(route, routeStep.getStartMeters() + Math.min(offsetMeters, routeStep.getDistanceMeters() * 0.5d));
                String str2 = null;
                if (pointAt != null) {
                    try {
                        str2 = (String) lookup.invoke(Double.valueOf(pointAt.getLat()), Double.valueOf(pointAt.getLng()));
                    } catch (Throwable th) {
                        str2 = null;
                    }
                }
                String str3 = str2;
                if (str3 != null && !StringsKt.isBlank(str3)) {
                    routeStep = RouteStep.copy$default(routeStep, 0.0d, 0.0d, 0.0d, Maneuver.copy$default(routeStep.getManeuver(), null, null, null, str2, 7, null), 7, null);
                    z = true;
                }
            }
            arrayList.add(routeStep);
        }
        return !z ? route : new BrouterRoute(route.getPoints(), route.getCumulativeMeters(), route.getSeconds(), arrayList, route.getTotalMeters(), route.getTotalSeconds(), route.getStepSource());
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

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.routing.RouteNamer بنفس الترتيب
    public static dev.togo.rider.offlinemap.routing.RouteNamer clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.routing.RouteNamer();
    }
}
