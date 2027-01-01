package dev.togo.rider.offlinemap.routing;
import dev.togo.rider.source18419.OsrmEngineSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.OkHttpClient;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث OsrmEngineSource. */
public class OsrmEngine extends OsrmEngineSource {
    public static final Companion Companion = new Companion();
    public OsrmEngine() { super(); }
    public OsrmEngine(OkHttpClient client, String baseUrl) { super(client, baseUrl); }
    public OsrmEngine(OkHttpClient client, String baseUrl, int mask,
            DefaultConstructorMarker marker) { super(client, baseUrl, mask, marker); }
    public static class Companion extends dev.togo.rider.source18419.OsrmCompanionSource {
        public Companion() { super(); }
        public Companion(DefaultConstructorMarker marker) { super(); }
    }
    public static abstract class Outcome extends dev.togo.rider.source18419.OsrmOutcomeSource {
        protected Outcome() { super(); }
        public Outcome(kotlin.jvm.internal.DefaultConstructorMarker marker) { super(marker); }
        public static class Ok extends dev.togo.rider.source18419.OsrmOkSource {
            public Ok(dev.togo.rider.offlinemap.routing.BrouterRoute primary, java.util.List alternatives) { super(primary, alternatives); }
        }
        public static class Failed extends dev.togo.rider.source18419.OsrmFailedSource {
            public Failed(String reason) { super(reason); }
        }
    }
}
