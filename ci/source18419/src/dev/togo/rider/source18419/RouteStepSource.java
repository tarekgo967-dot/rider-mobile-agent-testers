package dev.togo.rider.source18419;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة RouteStep (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على ['maneuver']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * RouteStep في smali غلاف يرث RouteStepSource.
 */
public class RouteStepSource {
    protected final double startMeters;
    protected final double distanceMeters;
    protected final double durationSeconds;
    protected final dev.togo.rider.offlinemap.routing.Maneuver maneuver;

    protected RouteStepSource(double startMeters, double distanceMeters, double durationSeconds, dev.togo.rider.offlinemap.routing.Maneuver maneuver) {
        Intrinsics.checkNotNullParameter(maneuver, "maneuver");
        this.startMeters = startMeters;
        this.distanceMeters = distanceMeters;
        this.durationSeconds = durationSeconds;
        this.maneuver = maneuver;
    }

    public final double getStartMeters() { return startMeters; }
    public final double component1() { return startMeters; }
    public final double getDistanceMeters() { return distanceMeters; }
    public final double component2() { return distanceMeters; }
    public final double getDurationSeconds() { return durationSeconds; }
    public final double component3() { return durationSeconds; }
    public final dev.togo.rider.offlinemap.routing.Maneuver getManeuver() { return maneuver; }
    public final dev.togo.rider.offlinemap.routing.Maneuver component4() { return maneuver; }
    public final dev.togo.rider.offlinemap.routing.RouteStep copy(double startMeters, double distanceMeters, double durationSeconds, dev.togo.rider.offlinemap.routing.Maneuver maneuver) {
        Intrinsics.checkNotNullParameter(maneuver, "maneuver");
        return new dev.togo.rider.offlinemap.routing.RouteStep(startMeters, distanceMeters, durationSeconds, maneuver);
    }

    public static dev.togo.rider.offlinemap.routing.RouteStep copy$default(dev.togo.rider.offlinemap.routing.RouteStep self, double startMeters, double distanceMeters, double durationSeconds, dev.togo.rider.offlinemap.routing.Maneuver maneuver,
            int mask, Object marker) {
        if ((mask & 1) != 0) startMeters = self.startMeters;
        if ((mask & 2) != 0) distanceMeters = self.distanceMeters;
        if ((mask & 4) != 0) durationSeconds = self.durationSeconds;
        if ((mask & 8) != 0) maneuver = self.maneuver;
        return self.copy(startMeters, distanceMeters, durationSeconds, maneuver);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.routing.RouteStep)) return false;
        dev.togo.rider.offlinemap.routing.RouteStep o = (dev.togo.rider.offlinemap.routing.RouteStep) other;
        if (Double.compare(startMeters, o.startMeters) != 0) return false;
        if (Double.compare(distanceMeters, o.distanceMeters) != 0) return false;
        if (Double.compare(durationSeconds, o.durationSeconds) != 0) return false;
        if (!Intrinsics.areEqual(maneuver, o.maneuver)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Double.hashCode(startMeters);
        result = result * 31 + Double.hashCode(distanceMeters);
        result = result * 31 + Double.hashCode(durationSeconds);
        result = result * 31 + maneuver.hashCode();
        return result;
    }

    @Override public String toString() {
        return "RouteStep(startMeters=" + startMeters
            + ", distanceMeters=" + distanceMeters
            + ", durationSeconds=" + durationSeconds
            + ", maneuver=" + maneuver
            + ")";
    }
}
