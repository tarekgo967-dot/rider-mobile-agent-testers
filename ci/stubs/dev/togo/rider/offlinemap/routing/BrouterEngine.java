package dev.togo.rider.offlinemap.routing;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث BrouterEngineSource (18445). */
public class BrouterEngine extends dev.togo.rider.source18419.BrouterEngineSource {
    public BrouterEngine(java.io.File workDir) { super(workDir); }
    public static abstract class Result extends dev.togo.rider.source18419.BrouterResultSource {
        protected Result() { super(); }
        public Result(kotlin.jvm.internal.DefaultConstructorMarker marker) { super(marker); }
        public static class Ok extends dev.togo.rider.source18419.BrouterOkSource {
            public Ok(dev.togo.rider.offlinemap.routing.BrouterRoute route) { super(route); }
        }
        public static class Failed extends dev.togo.rider.source18419.BrouterFailedSource {
            public Failed(String reason) { super(reason); }
        }
    }
}
