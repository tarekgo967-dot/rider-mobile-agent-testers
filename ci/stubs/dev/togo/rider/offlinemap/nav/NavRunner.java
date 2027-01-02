package dev.togo.rider.offlinemap.nav;
/** Stub تجميع فقط: الغلافات الحقيقية ترث سورس 18451. */
public final class NavRunner extends dev.togo.rider.source18419.NavRunnerSource {
    private static final Companion Companion = new Companion(null);
    public static final long OSRM_SLOW_MS = 4000L;
    public static final String TAG = "NavRunner";
    public NavRunner(android.content.Context context, java.io.File workDir,
            kotlin.jvm.functions.Function0 fixProvider,
            kotlin.jvm.functions.Function0 wayNames,
            kotlin.jvm.functions.Function4 onStarted,
            kotlin.jvm.functions.Function2 onFailed) {
        super(context, workDir, fixProvider, wayNames, onStarted, onFailed);
    }
    public static final class Companion extends dev.togo.rider.source18419.NavRunnerCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { super(); }
    }
    public static abstract class Failure extends dev.togo.rider.source18419.NavRunnerFailureSource {
        private Failure(String code, String message) { super(code, message); }
        public Failure(String code, String message,
                kotlin.jvm.internal.DefaultConstructorMarker marker) { super(code, message); }
        public static final class Busy extends dev.togo.rider.source18419.NavRunnerFailureBusySource {
            public Busy() { super(); }
        }
        public static final class NoDestination extends dev.togo.rider.source18419.NavRunnerFailureNoDestinationSource {
            public NoDestination() { super(); }
        }
        public static final class NoFix extends dev.togo.rider.source18419.NavRunnerFailureNoFixSource {
            public NoFix() { super(); }
        }
        public static final class NoRoute extends dev.togo.rider.source18419.NavRunnerFailureNoRouteSource {
            public NoRoute(String detail) { super(detail); }
        }
    }
}
