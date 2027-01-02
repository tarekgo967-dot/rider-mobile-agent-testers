package dev.togo.rider.offlinemap;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.content.ContextCompat;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class LocationSource {

    public static final float MIN_DISTANCE_M = 1.0f;
    public static final long MIN_TIME_MS = 1000L;
    public static final String TAG = "RiderLocation";

    private final Context context;
    private volatile LocationSource.Fix lastFix;
    private String lastProvider;
    private LocationListener listener;
    private LocationManager manager;

    public LocationSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final LocationSource.Fix getLastFix() { return lastFix; }

    public final boolean hasPermission() {
        return ContextCompat.checkSelfPermission(context,
                "android.permission.ACCESS_FINE_LOCATION") == 0
            || ContextCompat.checkSelfPermission(context,
                "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final boolean isEnabled() {
        Object service = context.getSystemService("location");
        LocationManager m = service instanceof LocationManager
            ? (LocationManager) service : null;
        if (m == null) return false;
        try {
            return m.isProviderEnabled("gps") || m.isProviderEnabled("network");
        } catch (Throwable unused) {
            return false;
        }
    }

    public final LocationSource.Fix lastKnown() {
        if (!hasPermission()) return null;
        Object service = context.getSystemService("location");
        LocationManager m = service instanceof LocationManager
            ? (LocationManager) service : null;
        if (m == null) return null;
        Location best = null;
        for (String provider : providers(m)) {
            Location location;
            try {
                location = m.getLastKnownLocation(provider);
            } catch (Throwable unused) {
                location = null;
            }
            if (location != null
                    && (best == null || location.getTime() > best.getTime())) {
                best = location;
            }
        }
        return best != null ? toFix(best) : null;
    }

    public final LocationSource.Fix acceptFix(Location location) {
        String provider = location.getProvider();
        if (provider == null) provider = "";
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        long time = location.getTime();
        float accuracy = location.hasAccuracy() ? location.getAccuracy() : 1000.0f;
        Float bearing = location.hasBearing()
            ? Float.valueOf(location.getBearing()) : null;
        LocationSource.Fix prev = lastFix;
        float speed = 0.0f;
        long dt = 0L;
        if (prev != null) {
            float prevAccuracy = prev.getAccuracyMeters();
            if (Float.isNaN(prevAccuracy)) prevAccuracy = 1000.0f;
            dt = time - prev.getTimeMillis();
            if (dt < 0) return null;
            if (dt < 8000L) {
                if (accuracy > 50.0f && prevAccuracy <= 50.0f) return null;
                if (!provider.equals("gps")
                        && "gps".equals(lastProvider)
                        && accuracy > prevAccuracy) {
                    return null;
                }
            }
        }
        if (location.hasSpeed()) {
            speed = location.getSpeed();
            if (speed <= 0.0f) speed = 0.0f;
        } else if (prev != null && dt > 0) {
            double dist = Nav053.haversine(prev.getLat(), prev.getLng(),
                                           latitude, longitude);
            if (dist > 6.0d) {
                double seconds = dt / 1000.0d;
                if (seconds < 0.5d) seconds = 0.5d;
                double derived = dist / seconds;
                if (derived > 40.0d) derived = 40.0d;
                speed = (float) derived;
            }
        }
        lastProvider = provider;
        return new LocationSource.Fix(latitude, longitude, accuracy, speed,
                                      bearing, time);
    }

    public static void requestOneShot$default(LocationSource self, long timeoutMs,
            Function1 onFix, int mask, Object marker) {
        if ((mask & 1) != 0) timeoutMs = 10000L;
        self.requestOneShot(timeoutMs, onFix);
    }

    public final void requestOneShot(long timeoutMs, final Function1 onFix) {
        Intrinsics.checkNotNullParameter(onFix, "onFix");
        if (!hasPermission()) {
            Log.w(TAG, "one-shot skip reason=no-permission");
            onFix.invoke(null);
            return;
        }
        Object service = context.getSystemService("location");
        final LocationManager m = service instanceof LocationManager
            ? (LocationManager) service : null;
        if (m == null) {
            Log.w(TAG, "one-shot skip reason=no-service");
            onFix.invoke(null);
            return;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        final AtomicBoolean settled = new AtomicBoolean(false);
        String chosen = null;
        for (String provider : providers(m)) {
            boolean enabled;
            try {
                enabled = m.isProviderEnabled(provider);
            } catch (Throwable unused) {
                enabled = false;
            }
            if (enabled) { chosen = provider; break; }
        }
        if (chosen == null) {
            Log.w(TAG, "one-shot skip reason=no-provider");
            onFix.invoke(null);
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                m.getCurrentLocation(chosen, null, context.getMainExecutor(),
                    new Consumer() {
                        @Override public void accept(Object value) {
                            requestOneShot$lambda$3(
                                (LocationSource) LocationSource.this,
                                settled, onFix, (Location) value);
                        }
                    });
            } else {
                m.requestSingleUpdate(chosen, new LocationListener() {
                    @Override public void onLocationChanged(Location location) {
                        try {
                            onLocationChanged$orig111(location);
                        } catch (Throwable th) {
                            Log.e(MainActivity.TAG,
                                  "async-guard111 locOneShot", th);
                        }
                    }
                    @Override public void onProviderDisabled(String p) {
                        Intrinsics.checkNotNullParameter(p, "p");
                    }
                    @Override public void onProviderEnabled(String p) {
                        Intrinsics.checkNotNullParameter(p, "p");
                    }
                    @Override public void onStatusChanged(
                            String p, int status, Bundle extras) {
                    }
                    public void onLocationChanged$orig111(Location location) {
                        Intrinsics.checkNotNullParameter(location, "location");
                        requestOneShot$answer(settled,
                            (LocationSource) LocationSource.this, onFix,
                            toFix(location));
                    }
                }, Looper.getMainLooper());
            }
            handler.postDelayed(new Runnable() {
                @Override public void run() {
                    try {
                        run$orig111();
                    } catch (Throwable th) {
                        Log.e(MainActivity.TAG,
                              "async-guard111 locOneShotTimeout", th);
                    }
                }
                public void run$orig111() {
                    requestOneShot$lambda$4(settled,
                        (LocationSource) LocationSource.this, onFix);
                }
            }, timeoutMs);
        } catch (Throwable th) {
            Log.w(TAG, "one-shot failed " + th.getClass().getSimpleName());
            requestOneShot$answer(settled, (LocationSource) this, onFix, null);
        }
    }

    private static final void requestOneShot$answer(AtomicBoolean settled,
            LocationSource self, Function1 onFix, LocationSource.Fix fix) {
        if (!settled.compareAndSet(false, true)) return;
        if (fix != null) ((LocationSource) self).lastFix = fix;
        String detail = fix != null ? "ok acc=" + fix.getAccuracyMeters()
                                    : "none";
        Log.i(TAG, "one-shot " + detail);
        onFix.invoke(fix);
    }

    public static final void access$requestOneShot$answer(AtomicBoolean settled,
            LocationSource self, Function1 onFix, LocationSource.Fix fix) {
        requestOneShot$answer(settled, self, onFix, fix);
    }

    private static final void requestOneShot$lambda$3(LocationSource this$0,
            AtomicBoolean settled, Function1 onFix, Location location) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(settled, "$settled");
        Intrinsics.checkNotNullParameter(onFix, "$onFix");
        requestOneShot$answer(settled, this$0, onFix,
            location != null
                ? ((LocationSource) this$0).toFix(location) : null);
    }

    private static final void requestOneShot$lambda$4(AtomicBoolean settled,
            LocationSource this$0, Function1 onFix) {
        Intrinsics.checkNotNullParameter(settled, "$settled");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onFix, "$onFix");
        requestOneShot$answer(settled, this$0, onFix, null);
    }

    public static void $r8$lambda$QuvwWEiqIEiC2gTxVNxDtZTK3pI(
            LocationSource self, AtomicBoolean settled, Function1 onFix,
            Location location) {
        requestOneShot$lambda$3(self, settled, onFix, location);
    }

    public static void $r8$lambda$4UWfaZbM0sR3iceRuTQ4E9shmEc(
            AtomicBoolean settled, LocationSource self, Function1 onFix) {
        try {
            requestOneShot$lambda$4(settled, self, onFix);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard111 locOneShotTimeout", th);
        }
    }

    public final void start(final Function1 onFix) {
        Intrinsics.checkNotNullParameter(onFix, "onFix");
        if (listener != null) return;
        if (!hasPermission()) {
            Log.w(TAG, "location-permission missing: no fix will arrive");
            return;
        }
        Object service = context.getSystemService("location");
        LocationManager m = service instanceof LocationManager
            ? (LocationManager) service : null;
        if (m == null) {
            Log.w(TAG, "location-service missing");
            return;
        }
        manager = m;
        LocationListener callback = new LocationListener() {
            @Override public void onLocationChanged(Location location) {
                try {
                    onLocationChanged$orig110(location);
                } catch (Throwable th) {
                    Log.e(MainActivity.TAG,
                          "async-guard110 onLocationChanged", th);
                }
            }
            @Override public void onProviderDisabled(String provider) {
                try {
                    onProviderDisabled$orig111(provider);
                } catch (Throwable th) {
                    Log.e(MainActivity.TAG,
                          "async-guard111 locProviderOff", th);
                }
            }
            @Override public void onProviderEnabled(String provider) {
                try {
                    onProviderEnabled$orig111(provider);
                } catch (Throwable th) {
                    Log.e(MainActivity.TAG,
                          "async-guard111 locProviderOn", th);
                }
            }
            @Override public void onStatusChanged(
                    String provider, int status, Bundle extras) {
            }
            public void onLocationChanged$orig110(Location location) {
                Intrinsics.checkNotNullParameter(location, "location");
                LocationSource.Fix fix = acceptFix(location);
                if (fix == null) return;
                lastFix = fix;
                Log.i(TAG, "fix lat=" + fix.getLat() + " lng=" + fix.getLng()
                    + " acc=" + fix.getAccuracyMeters()
                    + " spd=" + fix.getSpeedMps());
                onFix.invoke(fix);
            }
            public void onProviderEnabled$orig111(String provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                Log.i(TAG, "provider-enabled " + provider);
            }
            public void onProviderDisabled$orig111(String provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                Log.w(TAG, "provider-disabled " + provider);
            }
        };
        listener = callback;
        try {
            for (String provider : providers(m)) {
                m.requestLocationUpdates(provider, 1000L, 1.0f, callback,
                                         Looper.getMainLooper());
                Log.i(TAG, "listening provider=" + provider);
            }
        } catch (Throwable th) {
            Log.w(TAG, "location-listen-failed "
                + th.getClass().getSimpleName() + ": " + th.getMessage());
        }
    }

    public final void stop() {
        LocationManager m = manager;
        LocationListener current = listener;
        if (m == null || current == null) return;
        try {
            m.removeUpdates(current);
        } catch (Throwable unused) {
        }
        listener = null;
    }

    private final List<String> providers(LocationManager m) {
        ArrayList<String> out = new ArrayList<String>(2);
        for (String provider : new String[] {"gps", "network"}) {
            try {
                if (m.isProviderEnabled(provider)) out.add(provider);
            } catch (Throwable unused) {
            }
        }
        return out;
    }

    private final LocationSource.Fix toFix(Location location) {
        return new LocationSource.Fix(
            location.getLatitude(), location.getLongitude(),
            location.hasAccuracy() ? location.getAccuracy() : Float.NaN,
            location.hasSpeed() ? location.getSpeed() : 0.0f,
            location.hasBearing() ? Float.valueOf(location.getBearing()) : null,
            location.getTime());
    }

    public static final LocationSource.Fix access$toFix(
            LocationSource self, Location location) {
        return ((LocationSource) self).toFix(location);
    }

    public static final void access$setLastFix$p(
            LocationSource self, LocationSource.Fix fix) {
        ((LocationSource) self).lastFix = fix;
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.LocationSource بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    private static final dev.togo.rider.offlinemap.LocationSource.Companion Companion = new dev.togo.rider.offlinemap.LocationSource.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    public static final class Companion {

        private Companion() {}
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
    public static final class Fix {

        protected final double lat;
        protected final double lng;
        protected final float accuracyMeters;
        protected final float speedMps;
        protected final Float bearing;
        protected final long timeMillis;

        public Fix(double lat, double lng, float accuracyMeters, float speedMps, Float bearing, long timeMillis) {
            this.lat = lat;
            this.lng = lng;
            this.accuracyMeters = accuracyMeters;
            this.speedMps = speedMps;
            this.bearing = bearing;
            this.timeMillis = timeMillis;
        }

        public final double getLat() { return lat; }
        public final double component1() { return lat; }
        public final double getLng() { return lng; }
        public final double component2() { return lng; }
        public final float getAccuracyMeters() { return accuracyMeters; }
        public final float component3() { return accuracyMeters; }
        public final float getSpeedMps() { return speedMps; }
        public final float component4() { return speedMps; }
        public final Float getBearing() { return bearing; }
        public final Float component5() { return bearing; }
        public final long getTimeMillis() { return timeMillis; }
        public final long component6() { return timeMillis; }
        public final LocationSource.Fix copy(double lat, double lng, float accuracyMeters, float speedMps, Float bearing, long timeMillis) {
            return new LocationSource.Fix(lat, lng, accuracyMeters, speedMps, bearing, timeMillis);
        }

        public static LocationSource.Fix copy$default(LocationSource.Fix self, double lat, double lng, float accuracyMeters, float speedMps, Float bearing, long timeMillis,
                int mask, Object marker) {
            if ((mask & 1) != 0) lat = self.lat;
            if ((mask & 2) != 0) lng = self.lng;
            if ((mask & 4) != 0) accuracyMeters = self.accuracyMeters;
            if ((mask & 8) != 0) speedMps = self.speedMps;
            if ((mask & 16) != 0) bearing = self.bearing;
            if ((mask & 32) != 0) timeMillis = self.timeMillis;
            return self.copy(lat, lng, accuracyMeters, speedMps, bearing, timeMillis);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof LocationSource.Fix)) return false;
            LocationSource.Fix o = (LocationSource.Fix) other;
            if (Double.compare(lat, o.lat) != 0) return false;
            if (Double.compare(lng, o.lng) != 0) return false;
            if (Float.compare(accuracyMeters, o.accuracyMeters) != 0) return false;
            if (Float.compare(speedMps, o.speedMps) != 0) return false;
            if (!Intrinsics.areEqual(bearing, o.bearing)) return false;
            if (timeMillis != o.timeMillis) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Double.hashCode(lat);
            result = result * 31 + Double.hashCode(lng);
            result = result * 31 + Float.hashCode(accuracyMeters);
            result = result * 31 + Float.hashCode(speedMps);
            result = result * 31 + (bearing != null ? bearing.hashCode() : 0);
            result = result * 31 + Long.hashCode(timeMillis);
            return result;
        }

        @Override public String toString() {
            return "Fix(lat=" + lat
                + ", lng=" + lng
                + ", accuracyMeters=" + accuracyMeters
                + ", speedMps=" + speedMps
                + ", bearing=" + bearing
                + ", timeMillis=" + timeMillis
                + ")";
        }
    }
}
