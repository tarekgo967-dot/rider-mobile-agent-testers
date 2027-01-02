package dev.togo.rider.offlinemap.routing;

import android.util.Log;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.RouteStep;
import dev.togo.rider.offlinemap.routing.StepSource;
import dev.togo.rider.offlinemap.routing.TurnSide;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class OsrmEngine {

    public static final String DEFAULT_BASE_URL =
        "https://router.project-osrm.org";
    private static final String TAG = "OsrmEngine";
    public static final long TIMEOUT_MS = 8000L;

    private final OkHttpClient client;
    private final String baseUrl;

    public OsrmEngine() {
        this(null, null, 3, null);
    }

    public OsrmEngine(OkHttpClient client, String baseUrl) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.client = client;
        this.baseUrl = baseUrl;
    }

    public OsrmEngine(OkHttpClient client, String baseUrl, int mask,
            DefaultConstructorMarker marker) {
        this((mask & 1) != 0 ? OsrmEngine.Companion.defaultClient() : client,
            (mask & 2) != 0 ? "https://router.project-osrm.org"
                : baseUrl);
    }

    public final OsrmEngine.Outcome route(LatLng from, LatLng to) {
        OsrmEngine.Outcome outcome = routeOnce(from, to);
        if (outcome instanceof OsrmEngine.Outcome.Ok) return outcome;
        if (Nav053.bearingsSuffix().length() == 0) return outcome;
        double speed = Nav053.speed;
        Nav053.speed = 0.0;
        outcome = routeOnce(from, to);
        Nav053.speed = speed;
        return outcome;
    }

    private OsrmEngine.Outcome routeOnce(LatLng from, LatLng to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String url = baseUrl + "/route/v1/driving/"
            + from.getLng() + ',' + from.getLat() + ';'
            + Nav053.gatePart()
            + to.getLng() + ',' + to.getLat()
            + "?overview=full&geometries=geojson&steps=true"
            + Nav053.bearingsSuffix();
        Request request = new Request.Builder().url(url)
            .header("Accept", "application/json").build();
        try {
            String body;
            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    Log.w(TAG, "osrm-http code=" + response.code());
                    return new OsrmEngine.Outcome.Failed(
                        "osrm-http-" + response.code());
                }
                ResponseBody responseBody = response.body();
                body = responseBody == null ? null
                    : responseBody.string();
                if (body == null) {
                    return new OsrmEngine.Outcome.Failed("osrm-empty");
                }
            }
            try {
                return parse(body);
            } catch (Throwable e) {
                Log.w(TAG, "osrm-parse-failed "
                    + e.getClass().getSimpleName() + ": "
                    + e.getMessage());
                return new OsrmEngine.Outcome.Failed("osrm-parse");
            }
        } catch (Throwable e) {
            Log.w(TAG, "osrm-failed " + e.getClass().getSimpleName()
                + ": " + e.getMessage());
            return new OsrmEngine.Outcome.Failed("osrm-offline");
        }
    }

    public final List alternatives(LatLng from, LatLng to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String url = baseUrl + "/route/v1/driving/"
            + from.getLng() + ',' + from.getLat() + ';'
            + to.getLng() + ',' + to.getLat()
            + "?overview=full&geometries=geojson&steps=true"
            + "&alternatives=true";
        Request request = new Request.Builder().url(url)
            .header("Accept", "application/json").build();
        try {
            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    Log.w(TAG, "osrm-alts-http code=" + response.code());
                    return CollectionsKt.emptyList();
                }
                ResponseBody responseBody = response.body();
                String body = responseBody == null ? null
                    : responseBody.string();
                if (body == null) return CollectionsKt.emptyList();
                JSONObject json = new JSONObject(body);
                if (!Intrinsics.areEqual(json.optString("code"), "Ok")) {
                    return CollectionsKt.emptyList();
                }
                JSONArray routes = json.optJSONArray("routes");
                if (routes == null) return CollectionsKt.emptyList();
                Intrinsics.checkNotNull(routes);
                ArrayList result = new ArrayList(routes.length());
                for (int i = 0; i < routes.length(); i++) {
                    JSONObject routeJson = routes.getJSONObject(i);
                    Intrinsics.checkNotNullExpressionValue(routeJson,
                        "getJSONObject(...)");
                    BrouterRoute route = toRoute(routeJson);
                    if (route != null) result.add(route);
                }
                Log.i(TAG, "osrm-alts routes=" + result.size());
                return result;
            }
        } catch (Throwable e) {
            Log.w(TAG, "osrm-alts-failed "
                + e.getClass().getSimpleName());
            return CollectionsKt.emptyList();
        }
    }

    private OsrmEngine.Outcome parse(String body) throws Exception {
        JSONObject json = new JSONObject(body);
        String code = json.optString("code");
        if (!Intrinsics.areEqual(code, "Ok")) {
            Intrinsics.checkNotNull(code);
            return new OsrmEngine.Outcome.Failed(
                "osrm-" + code.toLowerCase(Locale.ROOT));
        }
        JSONArray routes = json.optJSONArray("routes");
        if (routes == null || routes.length() == 0) {
            return new OsrmEngine.Outcome.Failed("osrm-no-routes");
        }
        ArrayList parsed = new ArrayList(routes.length());
        for (int i = 0; i < routes.length(); i++) {
            JSONObject routeJson = routes.getJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(routeJson,
                "getJSONObject(...)");
            BrouterRoute route = toRoute(routeJson);
            if (route != null) parsed.add(route);
        }
        if (parsed.isEmpty()) {
            return new OsrmEngine.Outcome.Failed(
                "osrm-unusable-route");
        }
        BrouterRoute primary = (BrouterRoute) parsed.get(0);
        Log.i(TAG, "osrm-ok routes=" + parsed.size()
            + " meters=" + (int) primary.getTotalMeters()
            + " steps=" + primary.getSteps().size());
        Intrinsics.checkNotNullExpressionValue(primary, "get(...)");
        return new OsrmEngine.Outcome.Ok(primary,
            CollectionsKt.drop(parsed, 1));
    }

    private BrouterRoute toRoute(JSONObject route) throws Exception {
        JSONObject geometry = route.optJSONObject("geometry");
        if (geometry == null) return null;
        JSONArray coordinates = geometry.optJSONArray("coordinates");
        if (coordinates == null) return null;
        if (coordinates.length() < 2) return null;
        ArrayList points = new ArrayList(coordinates.length());
        for (int i = 0; i < coordinates.length(); i++) {
            JSONArray point = coordinates.getJSONArray(i);
            double lng = point.getDouble(0);
            double lat = point.getDouble(1);
            if (!Double.isInfinite(lat) && !Double.isNaN(lat)
                    && !Double.isInfinite(lng) && !Double.isNaN(lng)) {
                points.add(new LatLng(lat, lng));
            }
        }
        if (points.size() < 2) return null;
        double[] cumulative = new double[points.size()];
        double total = 0.0;
        for (int i = 1; i < points.size(); i++) {
            LatLng previous = (LatLng) points.get(i - 1);
            Intrinsics.checkNotNullExpressionValue(previous, "get(...)");
            LatLng current = (LatLng) points.get(i);
            Intrinsics.checkNotNullExpressionValue(current, "get(...)");
            total += OsrmEngine.Companion.distanceMeters(previous, current);
            cumulative[i] = total;
        }
        double totalMeters = ArraysKt.last(cumulative);
        if (!(totalMeters > 0.0)) return null;
        ArrayList steps = new ArrayList(4);
        ArrayList anchors = new ArrayList(8);
        JSONArray legs = route.optJSONArray("legs");
        if (legs != null) {
            double elapsed = 0.0;
            for (int legIndex = 0; legIndex < legs.length();
                    legIndex++) {
                JSONObject leg = legs.optJSONObject(legIndex);
                if (leg == null) continue;
                JSONArray legSteps = leg.optJSONArray("steps");
                if (legSteps == null) continue;
                for (int stepIndex = 0; stepIndex < legSteps.length();
                        stepIndex++) {
                    JSONObject step = legSteps.optJSONObject(stepIndex);
                    if (step == null) continue;
                    double duration = step.optDouble("duration", 0.0);
                    JSONObject maneuver = step.optJSONObject("maneuver");
                    JSONArray location = maneuver == null ? null
                        : maneuver.optJSONArray("location");
                    int index = 0;
                    if (location != null && location.length() >= 2) {
                        index = nearestIndex(points,
                            location.getDouble(1),
                            location.getDouble(0));
                    }
                    double startMeters = index >= 0
                            && index < points.size()
                        ? cumulative[index] : totalMeters;
                    String typeText = maneuver == null ? null
                        : maneuver.optString("type");
                    if (typeText == null) typeText = "";
                    String modifierText = maneuver == null ? null
                        : maneuver.optString("modifier");
                    if (modifierText == null) modifierText = "";
                    ManeuverType type = maneuverType(typeText,
                        modifierText);
                    String sideText = maneuver == null ? null
                        : maneuver.optString("modifier");
                    if (sideText == null) sideText = "";
                    TurnSide side = sideOf(sideText);
                    Integer exit = maneuver != null
                            && maneuver.has("exit")
                        ? Integer.valueOf(maneuver.optInt("exit"))
                        : null;
                    String name = step.optString("name");
                    Intrinsics.checkNotNull(name);
                    String roadName = !StringsKt.isBlank(name)
                            && !Intrinsics.areEqual(name, "-")
                        ? name : null;
                    if (type != null) {
                        Maneuver value = new Maneuver(type, side, exit,
                            roadName);
                        if (maneuver != null) {
                            value.type498 = maneuver.optString("type");
                            value.modifier498 =
                                maneuver.optString("modifier");
                        }
                        steps.add(new RouteStep(startMeters,
                            step.optDouble("distance", 0.0), duration,
                            value));
                    }
                    anchors.add(TuplesKt.to(Integer.valueOf(index),
                        Double.valueOf(elapsed)));
                    elapsed += duration;
                }
            }
        }
        if (steps.isEmpty()) return null;
        double[] seconds = new double[points.size()];
        for (int i = 0; i < points.size(); i++) {
            Pair before = null;
            Pair after = null;
            for (Object item : anchors) {
                Pair anchor = (Pair) item;
                int anchorIndex =
                    ((Number) anchor.getFirst()).intValue();
                if (anchorIndex <= i) before = anchor;
                if (anchorIndex >= i && after == null) after = anchor;
            }
            double value;
            if (before == null && after == null) {
                value = 0.0;
            } else if (before == null) {
                Intrinsics.checkNotNull(after);
                value = ((Number) after.getSecond()).doubleValue();
            } else if (after == null) {
                value = ((Number) before.getSecond()).doubleValue();
            } else if (((Number) before.getFirst()).intValue()
                    == ((Number) after.getFirst()).intValue()) {
                value = ((Number) before.getSecond()).doubleValue();
            } else {
                double span = (double) (((Number) after.getFirst())
                    .intValue()
                    - ((Number) before.getFirst()).intValue());
                double fraction = (double) (i
                    - ((Number) before.getFirst()).intValue()) / span;
                double beforeSeconds =
                    ((Number) before.getSecond()).doubleValue();
                value = beforeSeconds
                    + (((Number) after.getSecond()).doubleValue()
                        - beforeSeconds) * fraction;
            }
            seconds[i] = value;
        }
        double totalSeconds = RangesKt.coerceAtLeast(
            ArraysKt.last(seconds), 0.0);
        List sortedSteps = CollectionsKt.sortedWith(steps,
            new Comparator() {
                public int compare(Object a, Object b) {
                    Double left = Double.valueOf(
                        ((RouteStep) a).getStartMeters());
                    Double right = Double.valueOf(
                        ((RouteStep) b).getStartMeters());
                    return left.compareTo(right);
                }
            });
        return new BrouterRoute(points, cumulative, seconds,
            sortedSteps, totalMeters, totalSeconds, StepSource.HINTS);
    }

    private int nearestIndex(List points, double lat, double lng) {
        int best = 0;
        double bestDistance = Double.MAX_VALUE;
        for (int i = 0; i < points.size(); i++) {
            double distance = OsrmEngine.Companion.distanceMeters(
                (LatLng) points.get(i), new LatLng(lat, lng));
            if (distance < bestDistance) {
                best = i;
                bestDistance = distance;
            }
        }
        return best;
    }

    private ManeuverType maneuverType(String type, String modifier) {
        if ("depart".equals(type)) return ManeuverType.DEPART;
        if ("arrive".equals(type)) return ManeuverType.ARRIVE;
        if ("turn".equals(type) || "continue".equals(type)
                || "new name".equals(type)) {
            if (contains(modifier, "uturn")) {
                return ManeuverType.UTURN;
            }
            if (contains(modifier, "slight")) {
                return ManeuverType.SLIGHT;
            }
            if (contains(modifier, "sharp")) {
                return ManeuverType.SHARP;
            }
            if (contains(modifier, "left")
                    || contains(modifier, "right")) {
                return ManeuverType.TURN;
            }
            return ManeuverType.STRAIGHT;
        }
        if ("end of road".equals(type)) {
            return ManeuverType.END_OF_ROAD;
        }
        if ("fork".equals(type)) return ManeuverType.FORK;
        if ("merge".equals(type)) return ManeuverType.MERGE;
        if ("on ramp".equals(type)) return ManeuverType.ON_RAMP;
        if ("off ramp".equals(type)) return ManeuverType.OFF_RAMP;
        if ("roundabout".equals(type) || "rotary".equals(type)) {
            return ManeuverType.ROUNDABOUT;
        }
        if ("exit roundabout".equals(type)
                || "exit rotary".equals(type)) {
            return ManeuverType.EXIT_ROUNDABOUT;
        }
        if ("roundabout turn".equals(type)) {
            return ManeuverType.ROUNDABOUT;
        }
        return null;
    }

    private static boolean contains(String text, String part) {
        return StringsKt.contains$default(text, part, false, 2, null);
    }

    private TurnSide sideOf(String modifier) {
        if (contains(modifier, "left")) return TurnSide.LEFT;
        if (contains(modifier, "right")) return TurnSide.RIGHT;
        return TurnSide.NONE;
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.routing.OsrmEngine بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.routing.OsrmEngine.Companion Companion = new dev.togo.rider.offlinemap.routing.OsrmEngine.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    public static final class Companion {

        private Companion() {
        }

        public final OkHttpClient defaultClient() {
            return new OkHttpClient.Builder().connectTimeout(4L, TimeUnit.SECONDS).readTimeout(6L, TimeUnit.SECONDS).callTimeout(dev.togo.rider.offlinemap.routing.OsrmEngine.TIMEOUT_MS, TimeUnit.MILLISECONDS).build();
        }

        public final double distanceMeters(LatLng a, LatLng b) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            double radians = Math.toRadians(a.getLat());
            double radians2 = Math.toRadians(b.getLat());
            double d = 2;
            double d2 = (radians2 - radians) / d;
            double radians3 = Math.toRadians(b.getLng() - a.getLng()) / d;
            return Math.asin(Math.sqrt(RangesKt.coerceIn((Math.sin(d2) * Math.sin(d2)) + (Math.cos(radians) * Math.cos(radians2) * Math.sin(radians3) * Math.sin(radians3)), 0.0d, 1.0d))) * 1.2742E7d;
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
    public static abstract class Outcome {

        private Outcome() {
        }

        public Outcome(DefaultConstructorMarker marker) {
            this();
        }
        public static final class Ok extends dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome {

            protected final dev.togo.rider.offlinemap.routing.BrouterRoute primary;
            protected final List alternatives;

            public Ok(dev.togo.rider.offlinemap.routing.BrouterRoute primary, List alternatives) {
                super((kotlin.jvm.internal.DefaultConstructorMarker) null);
                Intrinsics.checkNotNullParameter(primary, "primary");
                Intrinsics.checkNotNullParameter(alternatives, "alternatives");
                this.primary = primary;
                this.alternatives = alternatives;
            }

            public final dev.togo.rider.offlinemap.routing.BrouterRoute getPrimary() { return primary; }
            public final dev.togo.rider.offlinemap.routing.BrouterRoute component1() { return primary; }
            public final List getAlternatives() { return alternatives; }
            public final List component2() { return alternatives; }
            public final dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok copy(dev.togo.rider.offlinemap.routing.BrouterRoute primary, List alternatives) {
                Intrinsics.checkNotNullParameter(primary, "primary");
                Intrinsics.checkNotNullParameter(alternatives, "alternatives");
                return new dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok(primary, alternatives);
            }

            public static dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok copy$default(dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok self, dev.togo.rider.offlinemap.routing.BrouterRoute primary, List alternatives,
                    int mask, Object marker) {
                if ((mask & 1) != 0) primary = self.primary;
                if ((mask & 2) != 0) alternatives = self.alternatives;
                return self.copy(primary, alternatives);
            }

            @Override public boolean equals(Object other) {
                if (this == other) return true;
                if (!(other instanceof dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok)) return false;
                dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok o = (dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok) other;
                if (!Intrinsics.areEqual(primary, o.primary)) return false;
                if (!Intrinsics.areEqual(alternatives, o.alternatives)) return false;
                return true;
            }

            @Override public int hashCode() {
                int result = primary.hashCode();
                result = result * 31 + alternatives.hashCode();
                return result;
            }

            @Override public String toString() {
                return "Ok(primary=" + primary
                    + ", alternatives=" + alternatives
                    + ")";
            }
        }
        public static final class Failed extends dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome {

            protected final String reason;

            public Failed(String reason) {
                super((kotlin.jvm.internal.DefaultConstructorMarker) null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() { return reason; }
            public final String component1() { return reason; }
            public final dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed(reason);
            }

            public static dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed copy$default(dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed self, String reason,
                    int mask, Object marker) {
                if ((mask & 1) != 0) reason = self.reason;
                return self.copy(reason);
            }

            @Override public boolean equals(Object other) {
                if (this == other) return true;
                if (!(other instanceof dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed)) return false;
                dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed o = (dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed) other;
                if (!Intrinsics.areEqual(reason, o.reason)) return false;
                return true;
            }

            @Override public int hashCode() {
                int result = reason.hashCode();
                return result;
            }

            @Override public String toString() {
                return "Failed(reason=" + reason
                    + ")";
            }
        }
    }
}
