package dev.togo.rider.source18419;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة NavDestination (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 6 حقلًا بترتيبها، فحوص
 * Intrinsics على ['stations', 'source']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * NavDestination في smali غلاف يرث NavDestinationSource.
 */
public class NavDestinationSource {
    protected final double lat;
    protected final double lng;
    protected final List stations;
    protected final String source;
    protected final String sid;
    protected final String name;

    protected NavDestinationSource(double lat, double lng, List stations, String source, String sid, String name) {
        Intrinsics.checkNotNullParameter(stations, "stations");
        Intrinsics.checkNotNullParameter(source, "source");
        this.lat = lat;
        this.lng = lng;
        this.stations = stations;
        this.source = source;
        this.sid = sid;
        this.name = name;
    }

    public final double getLat() { return lat; }
    public final double component1() { return lat; }
    public final double getLng() { return lng; }
    public final double component2() { return lng; }
    public final List getStations() { return stations; }
    public final List component3() { return stations; }
    public final String getSource() { return source; }
    public final String component4() { return source; }
    public final String getSid() { return sid; }
    public final String component5() { return sid; }
    public final String getName() { return name; }
    public final String component6() { return name; }
    public final dev.togo.rider.offlinemap.nav.NavDestination copy(double lat, double lng, List stations, String source, String sid, String name) {
        Intrinsics.checkNotNullParameter(stations, "stations");
        Intrinsics.checkNotNullParameter(source, "source");
        return new dev.togo.rider.offlinemap.nav.NavDestination(lat, lng, stations, source, sid, name);
    }

    public static dev.togo.rider.offlinemap.nav.NavDestination copy$default(dev.togo.rider.offlinemap.nav.NavDestination self, double lat, double lng, List stations, String source, String sid, String name,
            int mask, Object marker) {
        if ((mask & 1) != 0) lat = self.lat;
        if ((mask & 2) != 0) lng = self.lng;
        if ((mask & 4) != 0) stations = self.stations;
        if ((mask & 8) != 0) source = self.source;
        if ((mask & 16) != 0) sid = self.sid;
        if ((mask & 32) != 0) name = self.name;
        return self.copy(lat, lng, stations, source, sid, name);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.nav.NavDestination)) return false;
        dev.togo.rider.offlinemap.nav.NavDestination o = (dev.togo.rider.offlinemap.nav.NavDestination) other;
        if (Double.compare(lat, o.lat) != 0) return false;
        if (Double.compare(lng, o.lng) != 0) return false;
        if (!Intrinsics.areEqual(stations, o.stations)) return false;
        if (!Intrinsics.areEqual(source, o.source)) return false;
        if (!Intrinsics.areEqual(sid, o.sid)) return false;
        if (!Intrinsics.areEqual(name, o.name)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Double.hashCode(lat);
        result = result * 31 + Double.hashCode(lng);
        result = result * 31 + stations.hashCode();
        result = result * 31 + source.hashCode();
        result = result * 31 + (sid != null ? sid.hashCode() : 0);
        result = result * 31 + (name != null ? name.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "NavDestination(lat=" + lat
            + ", lng=" + lng
            + ", stations=" + stations
            + ", source=" + source
            + ", sid=" + sid
            + ", name=" + name
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.nav.NavDestination
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ NavDestinationSource(double a0, double a1, java.util.List a2, java.lang.String a3, java.lang.String a4, java.lang.String a5, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, (mask & 8) != 0 ? "unknown" : a3, (mask & 16) != 0 ? null : a4, (mask & 32) != 0 ? null : a5);
    }
}
