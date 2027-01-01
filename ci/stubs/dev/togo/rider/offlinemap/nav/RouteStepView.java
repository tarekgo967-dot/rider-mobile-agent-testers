package dev.togo.rider.offlinemap.nav;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث سورس 18441
 * وبيحتفظ بـCompanion وclinit؛ Companion غلاف يرث
 * RouteStepViewCompanionSource (18457). */
public class RouteStepView extends dev.togo.rider.source18419.RouteStepViewSource {
    public static final Companion Companion = new Companion();
    public static class Companion
            extends dev.togo.rider.source18419.RouteStepViewCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super();
        }
    }
    public RouteStepView(dev.togo.rider.offlinemap.routing.ManeuverType type, dev.togo.rider.offlinemap.routing.TurnSide side, Integer exit, String roadName) { super(type, side, exit, roadName); }
}
