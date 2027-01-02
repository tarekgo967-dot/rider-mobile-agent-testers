package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.DataApiSource;
import org.json.JSONObject;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث DataApiSource. */
public class DataApiClient extends DataApiSource {
    public static class Outcome extends dev.togo.rider.source18419.DataApiOutcomeSource {
        public Outcome(boolean ok, String error, org.json.JSONObject row) { super(ok, error, row); }
        public Outcome(boolean ok, String error, org.json.JSONObject row, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(ok, error, row, mask, marker);
        }
    }
    public static class Companion
            extends dev.togo.rider.source18419.DataApiClientCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super();
        }
    }
    public DataApiClient(String jwt) { super(jwt); }

    public static Outcome courierState$default(DataApiClient c, String a, Object b, int mask, Object marker) { return null; }

}
