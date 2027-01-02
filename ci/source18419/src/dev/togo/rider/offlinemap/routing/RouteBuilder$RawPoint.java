package dev.togo.rider.offlinemap.routing;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة RouteBuilder$RawPoint (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * RouteBuilder$RawPoint في smali غلاف يرث RouteBuilder$RawPoint.
 */
public final class RouteBuilder$RawPoint {
    protected final double lat;
    protected final double lng;
    protected final double meters;
    protected final double seconds;

    public RouteBuilder$RawPoint(double lat, double lng, double meters, double seconds) {
        this.lat = lat;
        this.lng = lng;
        this.meters = meters;
        this.seconds = seconds;
    }

    public final double getLat() { return lat; }
    public final double component1() { return lat; }
    public final double getLng() { return lng; }
    public final double component2() { return lng; }
    public final double getMeters() { return meters; }
    public final double component3() { return meters; }
    public final double getSeconds() { return seconds; }
    public final double component4() { return seconds; }
    public final dev.togo.rider.offlinemap.routing.RouteBuilder$RawPoint copy(double lat, double lng, double meters, double seconds) {
        return new dev.togo.rider.offlinemap.routing.RouteBuilder$RawPoint(lat, lng, meters, seconds);
    }

    public static dev.togo.rider.offlinemap.routing.RouteBuilder$RawPoint copy$default(dev.togo.rider.offlinemap.routing.RouteBuilder$RawPoint self, double lat, double lng, double meters, double seconds,
            int mask, Object marker) {
        if ((mask & 1) != 0) lat = self.lat;
        if ((mask & 2) != 0) lng = self.lng;
        if ((mask & 4) != 0) meters = self.meters;
        if ((mask & 8) != 0) seconds = self.seconds;
        return self.copy(lat, lng, meters, seconds);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.routing.RouteBuilder$RawPoint)) return false;
        dev.togo.rider.offlinemap.routing.RouteBuilder$RawPoint o = (dev.togo.rider.offlinemap.routing.RouteBuilder$RawPoint) other;
        if (Double.compare(lat, o.lat) != 0) return false;
        if (Double.compare(lng, o.lng) != 0) return false;
        if (Double.compare(meters, o.meters) != 0) return false;
        if (Double.compare(seconds, o.seconds) != 0) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Double.hashCode(lat);
        result = result * 31 + Double.hashCode(lng);
        result = result * 31 + Double.hashCode(meters);
        result = result * 31 + Double.hashCode(seconds);
        return result;
    }

    @Override public String toString() {
        return "RawPoint(lat=" + lat
            + ", lng=" + lng
            + ", meters=" + meters
            + ", seconds=" + seconds
            + ")";
    }
}
