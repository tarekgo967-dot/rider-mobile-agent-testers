package dev.togo.rider.offlinemap.routing;
import dev.togo.rider.source18419.OsrmEngineSource;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.OkHttpClient;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث OsrmEngineSource. */
public class OsrmEngine extends OsrmEngineSource {
    public static final Companion Companion = new Companion();
    public OsrmEngine() { super(); }
    public OsrmEngine(OkHttpClient client, String baseUrl) { super(client, baseUrl); }
    public OsrmEngine(OkHttpClient client, String baseUrl, int mask,
            DefaultConstructorMarker marker) { super(client, baseUrl, mask, marker); }
    public static class Companion {
        public OkHttpClient defaultClient() { return null; }
        public double distanceMeters(LatLng a, LatLng b) { return 0; }
    }
    public static abstract class Outcome {
        protected Outcome() { }
        public Outcome(kotlin.jvm.internal.DefaultConstructorMarker marker) { }
        public static class Ok extends dev.togo.rider.source18419.OsrmOkSource {
            public Ok(dev.togo.rider.offlinemap.routing.BrouterRoute primary, java.util.List alternatives) { super(primary, alternatives); }
        }
        public static class Failed extends dev.togo.rider.source18419.OsrmFailedSource {
            public Failed(String reason) { super(reason); }
        }
    }
}
