package dev.togo.rider.offlinemap.routing;
import dev.togo.rider.source18419.OsrmEngineSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.OkHttpClient;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث OsrmEngineSource. */
public class OsrmEngine extends OsrmEngineSource {
    public static final OsrmEngine$Companion Companion = new OsrmEngine$Companion();
    public OsrmEngine() { super(); }
    public OsrmEngine(OkHttpClient client, String baseUrl) { super(client, baseUrl); }
    public OsrmEngine(OkHttpClient client, String baseUrl, int mask,
            DefaultConstructorMarker marker) { super(client, baseUrl, mask, marker); }
    public static abstract class Outcome extends dev.togo.rider.source18419.OsrmOutcomeSource {
        protected Outcome() { super(); }
        public Outcome(kotlin.jvm.internal.DefaultConstructorMarker marker) { super(marker); }
    }
}
