package dev.togo.rider.offlinemap;
import android.content.Context;
/** Stub تجميع فقط: الغلاف الحقيقي يرث LocationSourceSource. */
public final class LocationSource extends dev.togo.rider.source18419.LocationSourceSource {
    private static final Companion Companion = new Companion(null);
    public static final float MIN_DISTANCE_M = 1.0f;
    public static final long MIN_TIME_MS = 1000L;
    public static final String TAG = "RiderLocation";
    public LocationSource(Context context) { super(context); }
    public static final class Companion extends dev.togo.rider.source18419.LocationSourceCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { super(); }
    }
    public static final class Fix extends dev.togo.rider.source18419.LocationFixSource {
        public Fix(double lat, double lng, float accuracyMeters, float speedMps, Float bearing, long timeMillis) { super(lat, lng, accuracyMeters, speedMps, bearing, timeMillis); }
    }
}
