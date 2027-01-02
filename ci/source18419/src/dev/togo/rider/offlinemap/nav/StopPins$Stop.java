package dev.togo.rider.offlinemap.nav;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة StopPins$Stop (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على ['id']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * StopPins$Stop في smali غلاف يرث StopPins$Stop.
 */
public final class StopPins$Stop {
    protected final String id;
    protected final double lat;
    protected final double lng;
    protected final String zoneHex;

    public StopPins$Stop(String id, double lat, double lng, String zoneHex) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.lat = lat;
        this.lng = lng;
        this.zoneHex = zoneHex;
    }

    public final String getId() { return id; }
    public final String component1() { return id; }
    public final double getLat() { return lat; }
    public final double component2() { return lat; }
    public final double getLng() { return lng; }
    public final double component3() { return lng; }
    public final String getZoneHex() { return zoneHex; }
    public final String component4() { return zoneHex; }
    public final dev.togo.rider.offlinemap.nav.StopPins$Stop copy(String id, double lat, double lng, String zoneHex) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new dev.togo.rider.offlinemap.nav.StopPins$Stop(id, lat, lng, zoneHex);
    }

    public static dev.togo.rider.offlinemap.nav.StopPins$Stop copy$default(dev.togo.rider.offlinemap.nav.StopPins$Stop self, String id, double lat, double lng, String zoneHex,
            int mask, Object marker) {
        if ((mask & 1) != 0) id = self.id;
        if ((mask & 2) != 0) lat = self.lat;
        if ((mask & 4) != 0) lng = self.lng;
        if ((mask & 8) != 0) zoneHex = self.zoneHex;
        return self.copy(id, lat, lng, zoneHex);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.nav.StopPins$Stop)) return false;
        dev.togo.rider.offlinemap.nav.StopPins$Stop o = (dev.togo.rider.offlinemap.nav.StopPins$Stop) other;
        if (!Intrinsics.areEqual(id, o.id)) return false;
        if (Double.compare(lat, o.lat) != 0) return false;
        if (Double.compare(lng, o.lng) != 0) return false;
        if (!Intrinsics.areEqual(zoneHex, o.zoneHex)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = id.hashCode();
        result = result * 31 + Double.hashCode(lat);
        result = result * 31 + Double.hashCode(lng);
        result = result * 31 + (zoneHex != null ? zoneHex.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "Stop(id=" + id
            + ", lat=" + lat
            + ", lng=" + lng
            + ", zoneHex=" + zoneHex
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.nav.StopPins$Stop
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ StopPins$Stop(java.lang.String a0, double a1, double a2, java.lang.String a3, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, (mask & 8) != 0 ? null : a3);
    }
}
