package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.RouteStep;
import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class RouteStepView {

    protected final dev.togo.rider.offlinemap.routing.ManeuverType type;
    protected final dev.togo.rider.offlinemap.routing.TurnSide side;
    protected final Integer exit;
    protected final String roadName;
    public String modifier498;
    public String type498;

    public RouteStepView(dev.togo.rider.offlinemap.routing.ManeuverType type, dev.togo.rider.offlinemap.routing.TurnSide side, Integer exit, String roadName) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(side, "side");
        this.type = type;
        this.side = side;
        this.exit = exit;
        this.roadName = roadName;
    }

    public final dev.togo.rider.offlinemap.routing.ManeuverType getType() { return type; }
    public final dev.togo.rider.offlinemap.routing.ManeuverType component1() { return type; }
    public final dev.togo.rider.offlinemap.routing.TurnSide getSide() { return side; }
    public final dev.togo.rider.offlinemap.routing.TurnSide component2() { return side; }
    public final Integer getExit() { return exit; }
    public final Integer component3() { return exit; }
    public final String getRoadName() { return roadName; }
    public final String component4() { return roadName; }
    public final dev.togo.rider.offlinemap.nav.RouteStepView copy(dev.togo.rider.offlinemap.routing.ManeuverType type, dev.togo.rider.offlinemap.routing.TurnSide side, Integer exit, String roadName) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(side, "side");
        return new dev.togo.rider.offlinemap.nav.RouteStepView(type, side, exit, roadName);
    }

    public static dev.togo.rider.offlinemap.nav.RouteStepView copy$default(dev.togo.rider.offlinemap.nav.RouteStepView self, dev.togo.rider.offlinemap.routing.ManeuverType type, dev.togo.rider.offlinemap.routing.TurnSide side, Integer exit, String roadName,
            int mask, Object marker) {
        if ((mask & 1) != 0) type = self.type;
        if ((mask & 2) != 0) side = self.side;
        if ((mask & 4) != 0) exit = self.exit;
        if ((mask & 8) != 0) roadName = self.roadName;
        return self.copy(type, side, exit, roadName);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.nav.RouteStepView)) return false;
        dev.togo.rider.offlinemap.nav.RouteStepView o = (dev.togo.rider.offlinemap.nav.RouteStepView) other;
        if (!Intrinsics.areEqual(type, o.type)) return false;
        if (!Intrinsics.areEqual(side, o.side)) return false;
        if (!Intrinsics.areEqual(exit, o.exit)) return false;
        if (!Intrinsics.areEqual(roadName, o.roadName)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = type.hashCode();
        result = result * 31 + side.hashCode();
        result = result * 31 + (exit != null ? exit.hashCode() : 0);
        result = result * 31 + (roadName != null ? roadName.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "RouteStepView(type=" + type
            + ", side=" + side
            + ", exit=" + exit
            + ", roadName=" + roadName
            + ")";
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.nav.RouteStepView بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.nav.RouteStepView.Companion Companion = new dev.togo.rider.offlinemap.nav.RouteStepView.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    public static final class Companion {

        private Companion() {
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
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
}
