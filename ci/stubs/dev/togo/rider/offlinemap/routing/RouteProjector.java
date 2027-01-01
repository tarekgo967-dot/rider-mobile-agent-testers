package dev.togo.rider.offlinemap.routing;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث RouteProjectorSource (18445). */
public class RouteProjector extends dev.togo.rider.source18419.RouteProjectorSource {
    public static final RouteProjector INSTANCE = new RouteProjector();
    private RouteProjector() { super(); }
    public static class Fix extends dev.togo.rider.source18419.RouteProjectorFixSource {
        public Fix(int segmentIndex, double offRouteMeters, double routeMeters, double lat, double lng) { super(segmentIndex, offRouteMeters, routeMeters, lat, lng); }
    }
}
