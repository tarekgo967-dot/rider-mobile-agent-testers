package dev.togo.rider.offlinemap.nav;
import dev.togo.rider.source18419.NavStateSource;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث NavStateSource. */
public class NavState extends NavStateSource {
    public static final Companion Companion = new Companion();
    public static final long ROTATION_MS = 330L;
    public static class Companion
            extends dev.togo.rider.source18419.NavStateCompanionSource {
        private Companion() { super(); }
        public Companion(DefaultConstructorMarker marker) { super(); }
    }
    public NavState() {
        this(false, false, Double.NaN, null, null, Double.NaN, null, null,
            Collections.emptyList(), null, "0", false, true, false, null,
            Collections.emptyList(), Double.NaN, Double.NaN, null, true, 0.0);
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
        // 18483: synthetic في NavStateSource بالماسك حرفيًا
        super(hasRoute, fallback, distanceToManeuver, step, following, followingDistance, status, alternative, altLabels, etaText, speedText, muted, follow, arrived, customer, stations, fixLat, fixLng, heading, headingUp, mapBearing, mask, marker);
    }
}
