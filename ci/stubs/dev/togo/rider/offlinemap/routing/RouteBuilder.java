package dev.togo.rider.offlinemap.routing;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث RouteBuilderSource (18445). */
public class RouteBuilder extends dev.togo.rider.source18419.RouteBuilderSource {
    public static final RouteBuilder INSTANCE = new RouteBuilder();
    private RouteBuilder() { super(); }
    public static class RawHint extends dev.togo.rider.source18419.RawHintSource {
        public RawHint(double seconds, String command, int exit, int nodeIndex, Double angleDegrees, String roadName) { super(seconds, command, exit, nodeIndex, angleDegrees, roadName); }
        public RawHint(double seconds, String command, int exit, int nodeIndex, Double angleDegrees, String roadName, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(seconds, command, exit, (mask & 8) != 0 ? -1 : nodeIndex,
                    (mask & 16) != 0 ? null : angleDegrees,
                    (mask & 32) != 0 ? null : roadName);
        }
    }
    public static class RawPoint extends dev.togo.rider.source18419.RawPointSource {
        public RawPoint(double lat, double lng, double meters, double seconds) { super(lat, lng, meters, seconds); }
    }
}
