package dev.togo.rider.offlinemap.nav.alert;

import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class LastKilometre {

    private String routeKey;
    private boolean spoken;
    private final double thresholdMeters;

    public LastKilometre() {
        this(0.0d, 1, null);
    }

    public LastKilometre(double d) {
        this.thresholdMeters = d;
    }

    public LastKilometre(double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1000.0d : d);
    }

    public final void reset(String routeKey) {
        this.routeKey = routeKey;
        this.spoken = false;
    }

    public final boolean hasSpoken() {
        return this.spoken;
    }

    public final boolean update(String key, double remainingRoadMeters, boolean arrived) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!Intrinsics.areEqual(key, this.routeKey)) {
            this.routeKey = key;
            this.spoken = false;
        }
        if (this.spoken || arrived || Double.isInfinite(remainingRoadMeters) || Double.isNaN(remainingRoadMeters) || remainingRoadMeters <= 0.0d || remainingRoadMeters > this.thresholdMeters) {
            return false;
        }
        this.spoken = true;
        return true;
    }
}
