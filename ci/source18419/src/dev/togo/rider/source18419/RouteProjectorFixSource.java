package dev.togo.rider.source18419;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة RouteProjector$Fix (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 5 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * RouteProjector$Fix في smali غلاف يرث RouteProjectorFixSource.
 */
public class RouteProjectorFixSource {
    protected final int segmentIndex;
    protected final double offRouteMeters;
    protected final double routeMeters;
    protected final double lat;
    protected final double lng;

    protected RouteProjectorFixSource(int segmentIndex, double offRouteMeters, double routeMeters, double lat, double lng) {
        this.segmentIndex = segmentIndex;
        this.offRouteMeters = offRouteMeters;
        this.routeMeters = routeMeters;
        this.lat = lat;
        this.lng = lng;
    }

    public final int getSegmentIndex() { return segmentIndex; }
    public final int component1() { return segmentIndex; }
    public final double getOffRouteMeters() { return offRouteMeters; }
    public final double component2() { return offRouteMeters; }
    public final double getRouteMeters() { return routeMeters; }
    public final double component3() { return routeMeters; }
    public final double getLat() { return lat; }
    public final double component4() { return lat; }
    public final double getLng() { return lng; }
    public final double component5() { return lng; }
    public final dev.togo.rider.offlinemap.routing.RouteProjector.Fix copy(int segmentIndex, double offRouteMeters, double routeMeters, double lat, double lng) {
        return new dev.togo.rider.offlinemap.routing.RouteProjector.Fix(segmentIndex, offRouteMeters, routeMeters, lat, lng);
    }

    public static dev.togo.rider.offlinemap.routing.RouteProjector.Fix copy$default(dev.togo.rider.offlinemap.routing.RouteProjector.Fix self, int segmentIndex, double offRouteMeters, double routeMeters, double lat, double lng,
            int mask, Object marker) {
        if ((mask & 1) != 0) segmentIndex = self.segmentIndex;
        if ((mask & 2) != 0) offRouteMeters = self.offRouteMeters;
        if ((mask & 4) != 0) routeMeters = self.routeMeters;
        if ((mask & 8) != 0) lat = self.lat;
        if ((mask & 16) != 0) lng = self.lng;
        return self.copy(segmentIndex, offRouteMeters, routeMeters, lat, lng);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.routing.RouteProjector.Fix)) return false;
        dev.togo.rider.offlinemap.routing.RouteProjector.Fix o = (dev.togo.rider.offlinemap.routing.RouteProjector.Fix) other;
        if (segmentIndex != o.segmentIndex) return false;
        if (Double.compare(offRouteMeters, o.offRouteMeters) != 0) return false;
        if (Double.compare(routeMeters, o.routeMeters) != 0) return false;
        if (Double.compare(lat, o.lat) != 0) return false;
        if (Double.compare(lng, o.lng) != 0) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = segmentIndex;
        result = result * 31 + Double.hashCode(offRouteMeters);
        result = result * 31 + Double.hashCode(routeMeters);
        result = result * 31 + Double.hashCode(lat);
        result = result * 31 + Double.hashCode(lng);
        return result;
    }

    @Override public String toString() {
        return "Fix(segmentIndex=" + segmentIndex
            + ", offRouteMeters=" + offRouteMeters
            + ", routeMeters=" + routeMeters
            + ", lat=" + lat
            + ", lng=" + lng
            + ")";
    }
}
