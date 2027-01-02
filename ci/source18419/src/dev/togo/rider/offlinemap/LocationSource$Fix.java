package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.LocationSource;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة LocationSource$Fix (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 6 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * LocationSource$Fix في smali غلاف يرث LocationSource$Fix.
 */
public final class LocationSource$Fix {
    protected final double lat;
    protected final double lng;
    protected final float accuracyMeters;
    protected final float speedMps;
    protected final Float bearing;
    protected final long timeMillis;

    public LocationSource$Fix(double lat, double lng, float accuracyMeters, float speedMps, Float bearing, long timeMillis) {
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
    public final LocationSource$Fix copy(double lat, double lng, float accuracyMeters, float speedMps, Float bearing, long timeMillis) {
        return new LocationSource$Fix(lat, lng, accuracyMeters, speedMps, bearing, timeMillis);
    }

    public static LocationSource$Fix copy$default(LocationSource$Fix self, double lat, double lng, float accuracyMeters, float speedMps, Float bearing, long timeMillis,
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
        if (!(other instanceof LocationSource$Fix)) return false;
        LocationSource$Fix o = (LocationSource$Fix) other;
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
