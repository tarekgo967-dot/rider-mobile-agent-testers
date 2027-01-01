package dev.togo.rider.offlinemap;
import android.content.Context;
import kotlin.jvm.functions.Function1;
/** Stub تجميع فقط. */
public class LocationSource {
    public static class Fix extends dev.togo.rider.source18419.LocationFixSource {
        public Fix(double lat, double lng, float accuracyMeters, float speedMps, Float bearing, long timeMillis) { super(lat, lng, accuracyMeters, speedMps, bearing, timeMillis); }
    }
    public LocationSource(Context context) {}
    public void requestOneShot(long timeoutMs, Function1 callback) {}
    public Fix getLastFix() { return null; }
}
