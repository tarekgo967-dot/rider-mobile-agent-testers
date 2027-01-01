package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.RouteOrder;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة RouteOrder$Stop (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على ['id']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * RouteOrder$Stop في smali غلاف يرث RouteOrderStopSource.
 */
public class RouteOrderStopSource {
    protected final String id;
    protected final Double lat;
    protected final Double lng;

    protected RouteOrderStopSource(String id, Double lat, Double lng) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.lat = lat;
        this.lng = lng;
    }

    public final String getId() { return id; }
    public final String component1() { return id; }
    public final Double getLat() { return lat; }
    public final Double component2() { return lat; }
    public final Double getLng() { return lng; }
    public final Double component3() { return lng; }
    public final RouteOrder.Stop copy(String id, Double lat, Double lng) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new RouteOrder.Stop(id, lat, lng);
    }

    public static RouteOrder.Stop copy$default(RouteOrder.Stop self, String id, Double lat, Double lng,
            int mask, Object marker) {
        if ((mask & 1) != 0) id = self.id;
        if ((mask & 2) != 0) lat = self.lat;
        if ((mask & 4) != 0) lng = self.lng;
        return self.copy(id, lat, lng);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof RouteOrder.Stop)) return false;
        RouteOrder.Stop o = (RouteOrder.Stop) other;
        if (!Intrinsics.areEqual(id, o.id)) return false;
        if (!Intrinsics.areEqual(lat, o.lat)) return false;
        if (!Intrinsics.areEqual(lng, o.lng)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = id.hashCode();
        result = result * 31 + (lat != null ? lat.hashCode() : 0);
        result = result * 31 + (lng != null ? lng.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "Stop(id=" + id
            + ", lat=" + lat
            + ", lng=" + lng
            + ")";
    }
}
