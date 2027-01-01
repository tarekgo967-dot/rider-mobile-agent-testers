package dev.togo.rider.source18419;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18446: نقل وحدة LastKilometre كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس thresholdMeters (افتراضي 1000.0 في synthetic ctor
 * بماسك 1) وreset/update بعتباتهما. jadx سمّى hasSpoken() باسم
 * getSpoken من ميتاداتا الـgetter؛ الاسم في smali هو hasSpoken()
 * فأُعيد حرفيًا. LastKilometre في smali غلاف يرث
 * LastKilometreSource وكونستركتوراته الثلاثة بنفس التوقيعات.
 */
/* loaded from: classes.dex */
public class LastKilometreSource {
    private String routeKey;
    private boolean spoken;
    private final double thresholdMeters;

    public LastKilometreSource() {
        this(0.0d, 1, null);
    }

    public LastKilometreSource(double d) {
        this.thresholdMeters = d;
    }

    public /* synthetic */ LastKilometreSource(double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
