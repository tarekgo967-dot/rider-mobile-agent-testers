package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.nav.ArrivalRule;
import dev.togo.rider.offlinemap.nav.NavFormat;
import dev.togo.rider.offlinemap.nav.RouteStepView;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.RouteStep;
import dev.togo.rider.source18419.*;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NavState {

    protected final boolean hasRoute;
    protected final boolean fallback;
    protected final double distanceToManeuver;
    protected final RouteStepView step;
    protected final RouteStepView following;
    protected final double followingDistance;
    protected final String status;
    protected final String alternative;
    protected final List altLabels;
    protected final String etaText;
    protected final String speedText;
    protected final boolean muted;
    protected final boolean follow;
    protected final boolean arrived;
    protected final String customer;
    protected final List stations;
    protected final double fixLat;
    protected final double fixLng;
    protected final Double heading;
    protected final boolean headingUp;
    protected final double mapBearing;

    public NavState(boolean hasRoute, boolean fallback, double distanceToManeuver, RouteStepView step, RouteStepView following, double followingDistance, String status, String alternative, List altLabels, String etaText, String speedText, boolean muted, boolean follow, boolean arrived, String customer, List stations, double fixLat, double fixLng, Double heading, boolean headingUp, double mapBearing) {
        Intrinsics.checkNotNullParameter(altLabels, "altLabels");
        Intrinsics.checkNotNullParameter(speedText, "speedText");
        Intrinsics.checkNotNullParameter(stations, "stations");
        this.hasRoute = hasRoute;
        this.fallback = fallback;
        this.distanceToManeuver = distanceToManeuver;
        this.step = step;
        this.following = following;
        this.followingDistance = followingDistance;
        this.status = status;
        this.alternative = alternative;
        this.altLabels = altLabels;
        this.etaText = etaText;
        this.speedText = speedText;
        this.muted = muted;
        this.follow = follow;
        this.arrived = arrived;
        this.customer = customer;
        this.stations = stations;
        this.fixLat = fixLat;
        this.fixLng = fixLng;
        this.heading = heading;
        this.headingUp = headingUp;
        this.mapBearing = mapBearing;
    }

    public final boolean getHasRoute() { return hasRoute; }
    public final boolean component1() { return hasRoute; }
    public final boolean getFallback() { return fallback; }
    public final boolean component2() { return fallback; }
    public final double getDistanceToManeuver() { return distanceToManeuver; }
    public final double component3() { return distanceToManeuver; }
    public final RouteStepView getStep() { return step; }
    public final RouteStepView component4() { return step; }
    public final RouteStepView getFollowing() { return following; }
    public final RouteStepView component5() { return following; }
    public final double getFollowingDistance() { return followingDistance; }
    public final double component6() { return followingDistance; }
    public final String getStatus() { return status; }
    public final String component7() { return status; }
    public final String getAlternative() { return alternative; }
    public final String component8() { return alternative; }
    public final List getAltLabels() { return altLabels; }
    public final List component9() { return altLabels; }
    public final String getEtaText() { return etaText; }
    public final String component10() { return etaText; }
    public final String getSpeedText() { return speedText; }
    public final String component11() { return speedText; }
    public final boolean getMuted() { return muted; }
    public final boolean component12() { return muted; }
    public final boolean getFollow() { return follow; }
    public final boolean component13() { return follow; }
    public final boolean getArrived() { return arrived; }
    public final boolean component14() { return arrived; }
    public final String getCustomer() { return customer; }
    public final String component15() { return customer; }
    public final List getStations() { return stations; }
    public final List component16() { return stations; }
    public final double getFixLat() { return fixLat; }
    public final double component17() { return fixLat; }
    public final double getFixLng() { return fixLng; }
    public final double component18() { return fixLng; }
    public final Double getHeading() { return heading; }
    public final Double component19() { return heading; }
    public final boolean getHeadingUp() { return headingUp; }
    public final boolean component20() { return headingUp; }
    public final double getMapBearing() { return mapBearing; }
    public final double component21() { return mapBearing; }

    public final NavState copy(boolean hasRoute, boolean fallback, double distanceToManeuver, RouteStepView step, RouteStepView following, double followingDistance, String status, String alternative, List altLabels, String etaText, String speedText, boolean muted, boolean follow, boolean arrived, String customer, List stations, double fixLat, double fixLng, Double heading, boolean headingUp, double mapBearing) {
        Intrinsics.checkNotNullParameter(altLabels, "altLabels");
        Intrinsics.checkNotNullParameter(speedText, "speedText");
        Intrinsics.checkNotNullParameter(stations, "stations");
        return new NavState(hasRoute, fallback, distanceToManeuver, step, following, followingDistance, status, alternative, altLabels, etaText, speedText, muted, follow, arrived, customer, stations, fixLat, fixLng, heading, headingUp, mapBearing);
    }

    public static NavState copy$default(NavState self, boolean hasRoute, boolean fallback, double distanceToManeuver, RouteStepView step, RouteStepView following, double followingDistance, String status, String alternative, List altLabels, String etaText, String speedText, boolean muted, boolean follow, boolean arrived, String customer, List stations, double fixLat, double fixLng, Double heading, boolean headingUp, double mapBearing,
            int mask, Object marker) {
        if ((mask & 1) != 0) hasRoute = self.hasRoute;
        if ((mask & 2) != 0) fallback = self.fallback;
        if ((mask & 4) != 0) distanceToManeuver = self.distanceToManeuver;
        if ((mask & 8) != 0) step = self.step;
        if ((mask & 16) != 0) following = self.following;
        if ((mask & 32) != 0) followingDistance = self.followingDistance;
        if ((mask & 64) != 0) status = self.status;
        if ((mask & 128) != 0) alternative = self.alternative;
        if ((mask & 256) != 0) altLabels = self.altLabels;
        if ((mask & 512) != 0) etaText = self.etaText;
        if ((mask & 1024) != 0) speedText = self.speedText;
        if ((mask & 2048) != 0) muted = self.muted;
        if ((mask & 4096) != 0) follow = self.follow;
        if ((mask & 8192) != 0) arrived = self.arrived;
        if ((mask & 16384) != 0) customer = self.customer;
        if ((mask & 32768) != 0) stations = self.stations;
        if ((mask & 65536) != 0) fixLat = self.fixLat;
        if ((mask & 131072) != 0) fixLng = self.fixLng;
        if ((mask & 262144) != 0) heading = self.heading;
        if ((mask & 524288) != 0) headingUp = self.headingUp;
        if ((mask & 1048576) != 0) mapBearing = self.mapBearing;
        return self.copy(hasRoute, fallback, distanceToManeuver, step, following, followingDistance, status, alternative, altLabels, etaText, speedText, muted, follow, arrived, customer, stations, fixLat, fixLng, heading, headingUp, mapBearing);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof NavState)) return false;
        NavState o = (NavState) other;
        if (hasRoute != o.hasRoute) return false;
        if (fallback != o.fallback) return false;
        if (Double.compare(distanceToManeuver, o.distanceToManeuver) != 0) return false;
        if (!Intrinsics.areEqual(step, o.step)) return false;
        if (!Intrinsics.areEqual(following, o.following)) return false;
        if (Double.compare(followingDistance, o.followingDistance) != 0) return false;
        if (!Intrinsics.areEqual(status, o.status)) return false;
        if (!Intrinsics.areEqual(alternative, o.alternative)) return false;
        if (!Intrinsics.areEqual(altLabels, o.altLabels)) return false;
        if (!Intrinsics.areEqual(etaText, o.etaText)) return false;
        if (!Intrinsics.areEqual(speedText, o.speedText)) return false;
        if (muted != o.muted) return false;
        if (follow != o.follow) return false;
        if (arrived != o.arrived) return false;
        if (!Intrinsics.areEqual(customer, o.customer)) return false;
        if (!Intrinsics.areEqual(stations, o.stations)) return false;
        if (Double.compare(fixLat, o.fixLat) != 0) return false;
        if (Double.compare(fixLng, o.fixLng) != 0) return false;
        if (!Intrinsics.areEqual(heading, o.heading)) return false;
        if (headingUp != o.headingUp) return false;
        if (Double.compare(mapBearing, o.mapBearing) != 0) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Boolean.hashCode(hasRoute);
        result = result * 31 + Boolean.hashCode(fallback);
        result = result * 31 + Double.hashCode(distanceToManeuver);
        result = result * 31 + (step != null ? step.hashCode() : 0);
        result = result * 31 + (following != null ? following.hashCode() : 0);
        result = result * 31 + Double.hashCode(followingDistance);
        result = result * 31 + (status != null ? status.hashCode() : 0);
        result = result * 31 + (alternative != null ? alternative.hashCode() : 0);
        result = result * 31 + altLabels.hashCode();
        result = result * 31 + (etaText != null ? etaText.hashCode() : 0);
        result = result * 31 + speedText.hashCode();
        result = result * 31 + Boolean.hashCode(muted);
        result = result * 31 + Boolean.hashCode(follow);
        result = result * 31 + Boolean.hashCode(arrived);
        result = result * 31 + (customer != null ? customer.hashCode() : 0);
        result = result * 31 + stations.hashCode();
        result = result * 31 + Double.hashCode(fixLat);
        result = result * 31 + Double.hashCode(fixLng);
        result = result * 31 + (heading != null ? heading.hashCode() : 0);
        result = result * 31 + Boolean.hashCode(headingUp);
        result = result * 31 + Double.hashCode(mapBearing);
        return result;
    }

    @Override public String toString() {
        return "NavState(hasRoute=" + hasRoute
            + ", fallback=" + fallback
            + ", distanceToManeuver=" + distanceToManeuver
            + ", step=" + step
            + ", following=" + following
            + ", followingDistance=" + followingDistance
            + ", status=" + status
            + ", alternative=" + alternative
            + ", altLabels=" + altLabels
            + ", etaText=" + etaText
            + ", speedText=" + speedText
            + ", muted=" + muted
            + ", follow=" + follow
            + ", arrived=" + arrived
            + ", customer=" + customer
            + ", stations=" + stations
            + ", fixLat=" + fixLat
            + ", fixLng=" + fixLng
            + ", heading=" + heading
            + ", headingUp=" + headingUp
            + ", mapBearing=" + mapBearing + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.nav.NavState
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public NavState(boolean a0, boolean a1, double a2, dev.togo.rider.offlinemap.nav.RouteStepView a3, dev.togo.rider.offlinemap.nav.RouteStepView a4, double a5, java.lang.String a6, java.lang.String a7, java.util.List a8, java.lang.String a9, java.lang.String a10, boolean a11, boolean a12, boolean a13, java.lang.String a14, java.util.List a15, double a16, double a17, java.lang.Double a18, boolean a19, double a20, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this((mask & 1) != 0 ? false : a0, (mask & 2) != 0 ? false : a1, (mask & 4) != 0 ? Double.NaN : a2, (mask & 8) != 0 ? null : a3, (mask & 16) != 0 ? null : a4, (mask & 32) != 0 ? Double.NaN : a5, (mask & 64) != 0 ? null : a6, (mask & 128) != 0 ? null : a7, (mask & 256) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a8, (mask & 512) != 0 ? null : a9, (mask & 1024) != 0 ? "0" : a10, (mask & 2048) != 0 ? false : a11, (mask & 4096) != 0 ? true : a12, (mask & 8192) != 0 ? false : a13, (mask & 16384) != 0 ? null : a14, (mask & 32768) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a15, (mask & 65536) != 0 ? Double.NaN : a16, (mask & 131072) != 0 ? Double.NaN : a17, (mask & 262144) != 0 ? null : a18, (mask & 524288) != 0 ? true : a19, (mask & 1048576) != 0 ? 0.0 : a20);
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.nav.NavState بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final long ROTATION_MS = 0x14aL;
    public static final dev.togo.rider.offlinemap.nav.NavState.Companion Companion = new dev.togo.rider.offlinemap.nav.NavState.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    public NavState() {
        this(false, false, 0x0, null, null, 0x0, null, null, null, null, null, false, false, false, null, null, 0x0, 0x0, null, false, 0x0, 0x1fffff, null);
    }
    public static final class Companion {

        private Companion() {
        }

        public static /* synthetic */ NavState of$default(
                NavState.Companion self, BrouterRoute route, double at,
                double speedMps, boolean muted, boolean follow, int mask,
                Object marker) {
            if ((mask & 4) != 0) {
                speedMps = 0.0d;
            }
            if ((mask & 8) != 0) {
                muted = false;
            }
            if ((mask & 16) != 0) {
                follow = true;
            }
            return self.of(route, at, speedMps, muted, follow);
        }

        public final NavState of(BrouterRoute route, double at, double speedMps,
                boolean muted, boolean follow) {
            Intrinsics.checkNotNullParameter(route, "route");
            int stepIndexAt = route.stepIndexAt(at);
            RouteStep routeStep = (RouteStep) CollectionsKt.getOrNull(
                    route.getSteps(), stepIndexAt);
            RouteStep routeStep2 = (RouteStep) CollectionsKt.getOrNull(
                    route.getSteps(), stepIndexAt + 1);
            boolean arrived = route.remainingMeters(at)
                    <= ArrivalRule.INSTANCE.limit(speedMps);
            double distanceToNextStep = route.distanceToNextStep(at);
            RouteStepView step = routeStep != null
                    ? RouteStepView.Companion.of(routeStep) : null;
            RouteStepView following = routeStep2 != null
                    ? RouteStepView.Companion.of(routeStep2) : null;
            double followingDistance = routeStep2 != null
                    ? routeStep2.getStartMeters() - at : Double.NaN;
            String alternative = (arrived || routeStep2 == null
                    || routeStep2.getStartMeters() - at > 300.0d
                    || route.distanceToNextStep(at) >= 400.0d) ? null
                    : "ثم " + CollectionsKt.first(StringsKt.split$default(
                            NavFormat.INSTANCE.instructionWithRoad(
                                    RouteStepView.Companion.of(routeStep2)),
                            new String[]{" إلى ", " على "}, false, 0, 6, null));
            String speed = NavFormat.INSTANCE.speed(speedMps);
            LatLng latLng = (LatLng) CollectionsKt.getOrNull(route.getPoints(),
                    route.segmentIndexAt(at));
            double lat = latLng != null ? latLng.getLat() : Double.NaN;
            LatLng latLng2 = (LatLng) CollectionsKt.getOrNull(route.getPoints(),
                    route.segmentIndexAt(at));
            double lng = latLng2 != null ? latLng2.getLng() : Double.NaN;
            return new NavState(true, false, distanceToNextStep, step, following,
                    followingDistance, null, alternative, null, null, speed,
                    muted, follow, arrived, null, null, lat, lng, null, false,
                    0.0d, 1884994, null);
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
}
