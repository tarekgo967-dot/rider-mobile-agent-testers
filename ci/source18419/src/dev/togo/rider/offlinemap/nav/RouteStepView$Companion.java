package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.nav.RouteStepView;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.RouteStep;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18457: نقل RouteStepView$Companion (عنقود C3) من smali إلى
 * سورس Java مترجم، تكافؤ حرفي: of تبني RouteStepView من
 * maneuver (type/side/exit/roadName) وتنسخ type498/modifier498
 * بنفس الترتيب. الغلاف في smali بيحتفظ بالكونستركتور الخاص
 * والـsynthetic؛ RouteStepView نفسه غلاف سورس 18441.
 */
public final class RouteStepView$Companion {
    private RouteStepView$Companion() {
    }

    public final RouteStepView of(RouteStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        Maneuver maneuver = step.getManeuver();
        RouteStepView view = new RouteStepView(maneuver.getType(),
                maneuver.getSide(), maneuver.getExit(),
                maneuver.getRoadName());
        view.type498 = maneuver.type498;
        view.modifier498 = maneuver.modifier498;
        return view;
    }

    public RouteStepView$Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this();
    }
}
