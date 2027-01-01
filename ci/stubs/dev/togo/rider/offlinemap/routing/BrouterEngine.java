package dev.togo.rider.offlinemap.routing;
/** Stub تجميع فقط: Result الحقيقية sealed في smali وOk/Failed غلافات ترث سورس 18441. */
public class BrouterEngine {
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
