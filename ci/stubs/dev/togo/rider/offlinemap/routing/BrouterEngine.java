package dev.togo.rider.offlinemap.routing;
/** Stub تجميع فقط: BrouterEngine الحقيقية في smali وOk/Failed غلافات ترث سورس 18441. */
public class BrouterEngine {
    public BrouterEngine(java.io.File workDir) { }
    public Result route(LatLng from, LatLng to, long timeoutMillis) { return null; }
    public static Result route$default(BrouterEngine engine, LatLng from, LatLng to,
            long timeoutMillis, int mask, Object marker) {
        return engine.route(from, to, (mask & 4) != 0 ? 0L : timeoutMillis);
    }
    public static abstract class Result {
        protected Result() { }
        public Result(kotlin.jvm.internal.DefaultConstructorMarker marker) { }
        public static class Ok extends dev.togo.rider.source18419.BrouterOkSource {
            public Ok(dev.togo.rider.offlinemap.routing.BrouterRoute route) { super(route); }
        }
        public static class Failed extends dev.togo.rider.source18419.BrouterFailedSource {
            public Failed(String reason) { super(reason); }
        }
    }
}
