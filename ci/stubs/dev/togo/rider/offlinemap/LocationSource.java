package dev.togo.rider.offlinemap;
import android.content.Context;
import kotlin.jvm.functions.Function1;
/** Stub تجميع فقط. */
public class LocationSource {
    public static class Fix {
        public double getLat() { return 0; }
        public double getLng() { return 0; }
        public float getAccuracyMeters() { return 0; }
        public long getTimeMillis() { return 0; }
    }
    public LocationSource(Context context) {}
    public void requestOneShot(long timeoutMs, Function1 callback) {}
    public Fix getLastFix() { return null; }
}
