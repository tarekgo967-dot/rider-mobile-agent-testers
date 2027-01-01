package dev.togo.rider.offlinemap.nav;
import dev.togo.rider.source18419.NavStateSource;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث NavStateSource. */
public class NavState extends NavStateSource {
    public static final long ROTATION_MS = 330L;
    public NavState() {
        this(false, false, Double.NaN, null, null, Double.NaN, null, null,
            Collections.emptyList(), null, "0", false, false, false, null,
            Collections.emptyList(), Double.NaN, Double.NaN, null, false, 0.0);
    }
    public NavState(boolean hasRoute, boolean fallback,
            double distanceToManeuver, RouteStepView step,
            RouteStepView following, double followingDistance, String status,
            String alternative, List altLabels, String etaText,
            String speedText, boolean muted, boolean follow, boolean arrived,
            String customer, List stations, double fixLat, double fixLng,
            Double heading, boolean headingUp, double mapBearing) {
        super(hasRoute, fallback, distanceToManeuver, step, following,
            followingDistance, status, alternative, altLabels, etaText,
            speedText, muted, follow, arrived, customer, stations, fixLat,
            fixLng, heading, headingUp, mapBearing);
    }
    public NavState(boolean hasRoute, boolean fallback,
            double distanceToManeuver, RouteStepView step,
            RouteStepView following, double followingDistance, String status,
            String alternative, List altLabels, String etaText,
            String speedText, boolean muted, boolean follow, boolean arrived,
            String customer, List stations, double fixLat, double fixLng,
            Double heading, boolean headingUp, double mapBearing, int mask,
            DefaultConstructorMarker marker) {
        this(hasRoute, fallback, distanceToManeuver, step, following,
            followingDistance, status, alternative, altLabels, etaText,
            speedText, muted, follow, arrived, customer, stations, fixLat,
            fixLng, heading, headingUp, mapBearing);
    }
}
