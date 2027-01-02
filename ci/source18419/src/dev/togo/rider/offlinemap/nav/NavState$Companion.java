package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.nav.ArrivalRule;
import dev.togo.rider.offlinemap.nav.NavFormat;
import dev.togo.rider.offlinemap.nav.NavState;
import dev.togo.rider.offlinemap.nav.RouteStepView;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.RouteStep;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/**
 * 18457: نقل NavState$Companion (عنقود C3) من smali إلى سورس
 * Java مترجم، تكافؤ حرفي: of بنفس حسابات الخطوة والتالية
 * والوصول (ArrivalRule.limit) و«ثم » بشروطها (300/400)
 * وNavFormat instructionWithRoad/speed والماسك 1884994،
 * وof$default بنفس بتات 0x4/0x8/0x10 وافتراضياتها
 * (0.0/false/true). الغلاف في smali بيحتفظ بالكونستركتور
 * الخاص والـsynthetic؛ NavState نفسه غلاف سورس سابق.
 */
public final class NavState$Companion {
    private NavState$Companion() {
    }

    public static /* synthetic */ NavState of$default(
            NavState$Companion self, BrouterRoute route, double at,
            double speedMps, boolean muted, boolean follow, int mask,
            Object marker) {
        if ((mask & 4) != 0) {
            speedMps = 0.0d;
        }
        if ((mask & 8) != 0) {
            muted = false;
        }
        if ((mask & 16) != 0) {
            follow = true;
        }
        return self.of(route, at, speedMps, muted, follow);
    }

    public final NavState of(BrouterRoute route, double at, double speedMps,
            boolean muted, boolean follow) {
        Intrinsics.checkNotNullParameter(route, "route");
        int stepIndexAt = route.stepIndexAt(at);
        RouteStep routeStep = (RouteStep) CollectionsKt.getOrNull(
                route.getSteps(), stepIndexAt);
        RouteStep routeStep2 = (RouteStep) CollectionsKt.getOrNull(
                route.getSteps(), stepIndexAt + 1);
        boolean arrived = route.remainingMeters(at)
                <= ArrivalRule.INSTANCE.limit(speedMps);
        double distanceToNextStep = route.distanceToNextStep(at);
        RouteStepView step = routeStep != null
                ? RouteStepView$Companion.of(routeStep) : null;
        RouteStepView following = routeStep2 != null
                ? RouteStepView$Companion.of(routeStep2) : null;
        double followingDistance = routeStep2 != null
                ? routeStep2.getStartMeters() - at : Double.NaN;
        String alternative = (arrived || routeStep2 == null
                || routeStep2.getStartMeters() - at > 300.0d
                || route.distanceToNextStep(at) >= 400.0d) ? null
                : "ثم " + CollectionsKt.first(StringsKt.split$default(
                        NavFormat.INSTANCE.instructionWithRoad(
                                RouteStepView$Companion.of(routeStep2)),
                        new String[]{" إلى ", " على "}, false, 0, 6, null));
        String speed = NavFormat.INSTANCE.speed(speedMps);
        LatLng latLng = (LatLng) CollectionsKt.getOrNull(route.getPoints(),
                route.segmentIndexAt(at));
        double lat = latLng != null ? latLng.getLat() : Double.NaN;
        LatLng latLng2 = (LatLng) CollectionsKt.getOrNull(route.getPoints(),
                route.segmentIndexAt(at));
        double lng = latLng2 != null ? latLng2.getLng() : Double.NaN;
        return new NavState(true, false, distanceToNextStep, step, following,
                followingDistance, null, alternative, null, null, speed,
                muted, follow, arrived, null, null, lat, lng, null, false,
                0.0d, 1884994, null);
    }

    public NavState$Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this();
    }
}
