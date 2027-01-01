package dev.togo.rider.source18419;

import kotlin.jvm.internal.DefaultConstructorMarker;

/**
 * 18446: نقل وحدة OffRouteGate كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس الافتراضيات في synthetic ctor (35/80/1.5/60/1.5/
 * 3/15000 بماسكاتها) وtolerance وupdate بعتباتها (داخل التسامح أو
 * باقي غير صالح أو سرعة غير كافية ← تصفير، requiredReadings،
 * minIntervalMs). update أُعيد بناؤها من smali لأن jadx قلب شرط
 * remainingMeters (isInfinite بدل !isInfinite) ولخبط الفروع؛
 * وjadx سمّى offCount() باسم getOffCount فأُعيد الاسم حرفيًا.
 * OffRouteGate في smali غلاف يرث OffRouteGateSource
 * وكونستركتوراته الثلاثة بنفس التوقيعات.
 */
/* loaded from: classes.dex */
public class OffRouteGateSource {
    private final double accuracyFactor;
    private long lastRerouteAt;
    private final double maxToleranceMeters;
    private final long minIntervalMs;
    private final double minRemainingMeters;
    private final double minSpeedMps;
    private final double minToleranceMeters;
    private int offCount;
    private final int requiredReadings;

    public OffRouteGateSource() {
        this(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, 0L, 127, null);
    }

    public OffRouteGateSource(double d, double d2, double d3, double d4, double d5, int i, long j) {
        this.minToleranceMeters = d;
        this.maxToleranceMeters = d2;
        this.accuracyFactor = d3;
        this.minRemainingMeters = d4;
        this.minSpeedMps = d5;
        this.requiredReadings = i;
        this.minIntervalMs = j;
        this.lastRerouteAt = Long.MIN_VALUE;
    }

    public /* synthetic */ OffRouteGateSource(double d, double d2, double d3, double d4, double d5, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 35.0d : d, (i2 & 2) != 0 ? 80.0d : d2, (i2 & 4) != 0 ? 1.5d : d3, (i2 & 8) != 0 ? 60.0d : d4, (i2 & 16) == 0 ? d5 : 1.5d, (i2 & 32) != 0 ? 3 : i, (i2 & 64) != 0 ? 15000L : j);
    }

    public final double tolerance(double accuracyMeters) {
        if (Double.isInfinite(accuracyMeters) || Double.isNaN(accuracyMeters) || accuracyMeters <= 0.0d) {
            return this.minToleranceMeters;
        }
        return Math.max(this.minToleranceMeters, Math.min(accuracyMeters * this.accuracyFactor, this.maxToleranceMeters));
    }

    public final int offCount() {
        return this.offCount;
    }

    public final boolean isOff() {
        return this.offCount > 0;
    }

    public final void markReroute(long nowMs) {
        this.offCount = 0;
        this.lastRerouteAt = nowMs;
    }

    public final void reset() {
        this.offCount = 0;
        this.lastRerouteAt = Long.MIN_VALUE;
    }

    public final boolean update(double offMeters, double accuracyMeters,
            double remainingMeters, Double speedMps, long nowMs) {
        boolean withinTolerance = offMeters <= tolerance(accuracyMeters);
        boolean speedOk = speedMps != null
                && !Double.isInfinite(speedMps.doubleValue())
                && !Double.isNaN(speedMps.doubleValue())
                && speedMps.doubleValue() >= this.minSpeedMps;
        boolean remainingOk = !Double.isInfinite(remainingMeters)
                && !Double.isNaN(remainingMeters)
                && remainingMeters > this.minRemainingMeters;
        if (withinTolerance || !remainingOk || !speedOk) {
            this.offCount = 0;
            return false;
        }
        int count = this.offCount + 1;
        this.offCount = count;
        if (count < this.requiredReadings) {
            return false;
        }
        long last = this.lastRerouteAt;
        if (last != Long.MIN_VALUE && nowMs - last <= this.minIntervalMs) {
            return false;
        }
        this.offCount = 0;
        this.lastRerouteAt = nowMs;
        return true;
    }
}
