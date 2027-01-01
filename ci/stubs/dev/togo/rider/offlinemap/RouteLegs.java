package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: RouteLegs الحقيقية غلاف smali يرث RouteLegsSource. */
public class RouteLegs extends dev.togo.rider.source18419.RouteLegsSource {
    public static final RouteLegs INSTANCE = new RouteLegs();
    private RouteLegs() { super(); }
    public static class Plan extends dev.togo.rider.source18419.RouteLegsPlanSource {
        public Plan(java.util.List distances, java.util.List seconds, java.util.List points) { super(distances, seconds, points); }
    }
}
