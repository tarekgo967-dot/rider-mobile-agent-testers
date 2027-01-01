package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.RouteLegs;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة RouteLegs$Plan (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على ['distances', 'seconds', 'points']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * RouteLegs$Plan في smali غلاف يرث RouteLegsPlanSource.
 */
public class RouteLegsPlanSource {
    protected final List distances;
    protected final List seconds;
    protected final List points;

    protected RouteLegsPlanSource(List distances, List seconds, List points) {
        Intrinsics.checkNotNullParameter(distances, "distances");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        Intrinsics.checkNotNullParameter(points, "points");
        this.distances = distances;
        this.seconds = seconds;
        this.points = points;
    }

    public final List getDistances() { return distances; }
    public final List component1() { return distances; }
    public final List getSeconds() { return seconds; }
    public final List component2() { return seconds; }
    public final List getPoints() { return points; }
    public final List component3() { return points; }

    public final boolean getOk() {
        return points.size() >= 2;
    }

    public final RouteLegs.Plan copy(List distances, List seconds, List points) {
        Intrinsics.checkNotNullParameter(distances, "distances");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        Intrinsics.checkNotNullParameter(points, "points");
        return new RouteLegs.Plan(distances, seconds, points);
    }

    public static RouteLegs.Plan copy$default(RouteLegs.Plan self, List distances, List seconds, List points,
            int mask, Object marker) {
        if ((mask & 1) != 0) distances = self.distances;
        if ((mask & 2) != 0) seconds = self.seconds;
        if ((mask & 4) != 0) points = self.points;
        return self.copy(distances, seconds, points);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof RouteLegs.Plan)) return false;
        RouteLegs.Plan o = (RouteLegs.Plan) other;
        if (!Intrinsics.areEqual(distances, o.distances)) return false;
        if (!Intrinsics.areEqual(seconds, o.seconds)) return false;
        if (!Intrinsics.areEqual(points, o.points)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = distances.hashCode();
        result = result * 31 + seconds.hashCode();
        result = result * 31 + points.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Plan(distances=" + distances
            + ", seconds=" + seconds
            + ", points=" + points
            + ")";
    }
}
