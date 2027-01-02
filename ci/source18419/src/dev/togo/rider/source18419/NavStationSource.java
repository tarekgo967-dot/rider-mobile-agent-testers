package dev.togo.rider.source18419;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة NavStation (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * حقول جسم إضافية ['zoneHex'] بنفس الوصول.
 * NavStation في smali غلاف يرث NavStationSource.
 */
public class NavStationSource {
    protected final double lat;
    protected final double lng;
    protected final int number;
    protected final boolean current;
    protected String zoneHex;

    protected NavStationSource(double lat, double lng, int number, boolean current) {
        this.lat = lat;
        this.lng = lng;
        this.number = number;
        this.current = current;
    }

    public final double getLat() { return lat; }
    public final double component1() { return lat; }
    public final double getLng() { return lng; }
    public final double component2() { return lng; }
    public final int getNumber() { return number; }
    public final int component3() { return number; }
    public final boolean getCurrent() { return current; }
    public final boolean component4() { return current; }
    public final String getZoneHex() { return zoneHex; }
    public final dev.togo.rider.offlinemap.nav.NavStation copy(double lat, double lng, int number, boolean current) {
        return new dev.togo.rider.offlinemap.nav.NavStation(lat, lng, number, current);
    }

    public static dev.togo.rider.offlinemap.nav.NavStation copy$default(dev.togo.rider.offlinemap.nav.NavStation self, double lat, double lng, int number, boolean current,
            int mask, Object marker) {
        if ((mask & 1) != 0) lat = self.lat;
        if ((mask & 2) != 0) lng = self.lng;
        if ((mask & 4) != 0) number = self.number;
        if ((mask & 8) != 0) current = self.current;
        return self.copy(lat, lng, number, current);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.nav.NavStation)) return false;
        dev.togo.rider.offlinemap.nav.NavStation o = (dev.togo.rider.offlinemap.nav.NavStation) other;
        if (Double.compare(lat, o.lat) != 0) return false;
        if (Double.compare(lng, o.lng) != 0) return false;
        if (number != o.number) return false;
        if (current != o.current) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Double.hashCode(lat);
        result = result * 31 + Double.hashCode(lng);
        result = result * 31 + number;
        result = result * 31 + Boolean.hashCode(current);
        return result;
    }

    @Override public String toString() {
        return "NavStation(lat=" + lat
            + ", lng=" + lng
            + ", number=" + number
            + ", current=" + current
            + ")";
    }

    // 18483: كونستركتور ثانوي منقول حرفيًا من NavStation
    public NavStationSource(double lat, double lng, int number,
            boolean current, String zoneHex) {
        this(lat, lng, number, current);
        this.zoneHex = zoneHex;
    }
}
