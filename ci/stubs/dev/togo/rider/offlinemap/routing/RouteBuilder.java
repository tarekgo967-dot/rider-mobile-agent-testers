package dev.togo.rider.offlinemap.routing;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث RouteBuilderSource (18445). */
public class RouteBuilder extends dev.togo.rider.source18419.RouteBuilderSource {
    public static final RouteBuilder INSTANCE = new RouteBuilder();
    public RouteBuilder() { super(); }
    public static class RawHint extends dev.togo.rider.source18419.RawHintSource {
        public RawHint(double seconds, String command, int exit, int nodeIndex, Double angleDegrees, String roadName) { super(seconds, command, exit, nodeIndex, angleDegrees, roadName); }
        public RawHint(double seconds, String command, int exit, int nodeIndex, Double angleDegrees, String roadName, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(seconds, command, exit, nodeIndex, angleDegrees, roadName, mask, marker);
        }
    }
    public static class RawPoint extends dev.togo.rider.source18419.RawPointSource {
        public RawPoint(double lat, double lng, double meters, double seconds) { super(lat, lng, meters, seconds); }
    }
}
