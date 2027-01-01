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
        // 18457: defaults الماسك حرفيًا من الغلاف الحقيقي عشان
        // اختبار of() الذهبي يشتغل على JVM؛ وقت التشغيل الغلاف
        // smali هو اللي بيتنفذ بنفس المنطق.
        this((mask & 1) != 0 ? false : hasRoute,
            (mask & 2) != 0 ? false : fallback,
            (mask & 4) != 0 ? Double.NaN : distanceToManeuver,
            (mask & 8) != 0 ? null : step,
            (mask & 16) != 0 ? null : following,
            (mask & 32) != 0 ? Double.NaN : followingDistance,
            (mask & 64) != 0 ? null : status,
            (mask & 128) != 0 ? null : alternative,
            (mask & 256) != 0 ? Collections.emptyList() : altLabels,
            (mask & 512) != 0 ? null : etaText,
            (mask & 1024) != 0 ? "0" : speedText,
            (mask & 2048) != 0 ? false : muted,
            (mask & 4096) != 0 ? true : follow,
            (mask & 8192) != 0 ? false : arrived,
            (mask & 16384) != 0 ? null : customer,
            (mask & 32768) != 0 ? Collections.emptyList() : stations,
            (mask & 65536) != 0 ? Double.NaN : fixLat,
            (mask & 131072) != 0 ? Double.NaN : fixLng,
            (mask & 262144) != 0 ? null : heading,
            (mask & 524288) != 0 ? true : headingUp,
            (mask & 1048576) != 0 ? 0.0 : mapBearing);
    }
}
