package dev.togo.rider.source18419;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة LatLng (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 2 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * LatLng في smali غلاف يرث LatLngSource.
 */
public class LatLngSource {
    protected final double lat;
    protected final double lng;

    protected LatLngSource(double lat, double lng) {
        this.lat = lat;
        this.lng = lng;
    }

    public final double getLat() { return lat; }
    public final double component1() { return lat; }
    public final double getLng() { return lng; }
    public final double component2() { return lng; }
    public final dev.togo.rider.offlinemap.routing.LatLng copy(double lat, double lng) {
        return new dev.togo.rider.offlinemap.routing.LatLng(lat, lng);
    }

    public static dev.togo.rider.offlinemap.routing.LatLng copy$default(dev.togo.rider.offlinemap.routing.LatLng self, double lat, double lng,
            int mask, Object marker) {
        if ((mask & 1) != 0) lat = self.lat;
        if ((mask & 2) != 0) lng = self.lng;
        return self.copy(lat, lng);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.routing.LatLng)) return false;
        dev.togo.rider.offlinemap.routing.LatLng o = (dev.togo.rider.offlinemap.routing.LatLng) other;
        if (Double.compare(lat, o.lat) != 0) return false;
        if (Double.compare(lng, o.lng) != 0) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Double.hashCode(lat);
        result = result * 31 + Double.hashCode(lng);
        return result;
    }

    @Override public String toString() {
        return "LatLng(lat=" + lat
            + ", lng=" + lng
            + ")";
    }
}
