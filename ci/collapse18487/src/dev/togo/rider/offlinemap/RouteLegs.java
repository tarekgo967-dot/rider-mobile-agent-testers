package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.offlinemap.routing.BrouterEngine;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.source18419.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class RouteLegs {

    private static final String TAG = "RiderRouteLegs";

    public RouteLegs() {
    }

    public final String timeText(Double seconds) {
        if (seconds == null) return "—";
        double value = seconds.doubleValue();
        if (Double.isInfinite(value) || Double.isNaN(value) || value < 0.0d) {
            return "—";
        }
        int minutes = Math.max(1, (int) Math.round(value / 60.0d));
        if (minutes < 60) return minutes + " د";
        int hours = minutes / 60;
        int rest = minutes % 60;
        if (rest == 0) return hours + " س";
        return hours + " س " + rest + " د";
    }

    public final String distanceText(Double meters) {
        if (meters == null) return "—";
        double value = meters.doubleValue();
        if (Double.isInfinite(value) || Double.isNaN(value) || value < 0.0d) {
            return "—";
        }
        int rounded = (int) Math.round(value);
        if (rounded < 1000) return rounded + " م";
        String format = String.format(Locale.US, "%.1f كم",
            Double.valueOf(rounded / 1000.0d));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final RouteLegs.Plan build(BrouterEngine engine, List stops) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(stops, "stops");
        if (stops.size() < 2) {
            return new RouteLegs.Plan(Collections.emptyList(),
                Collections.emptyList(), Collections.emptyList());
        }
        ArrayList distances = new ArrayList(stops.size() - 1);
        ArrayList seconds = new ArrayList(stops.size() - 1);
        ArrayList points = new ArrayList();
        for (int i = 0; i < stops.size() - 1; i++) {
            Object result = BrouterEngine.route$default(engine,
                (LatLng) stops.get(i), (LatLng) stops.get(i + 1), 0L, 4, null);
            if (result instanceof BrouterEngine.Result.Ok) {
                BrouterEngine.Result.Ok ok = (BrouterEngine.Result.Ok) result;
                distances.add(Double.valueOf(ok.getRoute().getTotalMeters()));
                seconds.add(Double.valueOf(
                    SpeedModel.effSec(ok.getRoute().getTotalMeters())));
                List routePoints = ok.getRoute().getPoints();
                int start = points.isEmpty() ? 0 : 1;
                for (int j = start; j < routePoints.size(); j++) {
                    points.add(routePoints.get(j));
                }
            } else if (result instanceof BrouterEngine.Result.Failed) {
                Log.i(TAG, "leg-failed index=" + i + " reason="
                    + ((BrouterEngine.Result.Failed) result).getReason());
                distances.add(null);
                seconds.add(null);
            }
        }
        int routed = 0;
        for (Object item : distances) {
            if (item != null) routed++;
        }
        Log.i(TAG, "legs count=" + distances.size() + " routed=" + routed
            + " points=" + points.size() + " m=" + joinRounded(distances)
            + " s=" + joinRounded(seconds));
        return new RouteLegs.Plan(distances, seconds, points);
    }

    private static String joinRounded(List values) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) out.append(",");
            Double value = (Double) values.get(i);
            out.append(value == null ? "-"
                : String.valueOf(Math.round(value.doubleValue())));
        }
        return out.toString();
    }

    public final BrouterEngine engineFor(File filesDir) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        return new BrouterEngine(new File(filesDir, "routing"));
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.RouteLegs بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.RouteLegs INSTANCE = new dev.togo.rider.offlinemap.RouteLegs();
    public static final class Plan {

        protected final List distances;
        protected final List seconds;
        protected final List points;

        public Plan(List distances, List seconds, List points) {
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
}
