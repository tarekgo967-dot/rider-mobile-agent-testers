package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.voice.ApproachPolicy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/**
 * 18446: نقل وحدة ApproachPolicy كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس الحقول (epoch/initialDistance/leg/spokenQuarter)
 * ودوال declared-synchronized كلها (القفل على نفس الـinstance)
 * وعتبات valid (>35م) وquarter (coerceIn 0..3) ونافذة canPlay
 * 5000ms وrestore (quarterSpoken<4). Offer فضلت غلاف سورس 18441.
 * ApproachPolicy في smali غلاف يرث ApproachPolicySource
 * وكونستركتوره العام ()V بنفس التوقيع.
 */
/* loaded from: classes.dex */
public class ApproachPolicySource {

    public ApproachPolicySource() {
    }

    private long epoch;
    private double initialDistance;
    private String leg;
    private int spokenQuarter;

        public final synchronized void startLeg(String legId, double meters) {
        String str = legId;
        if (str != null && str.length() != 0 && !Double.isInfinite(meters) && !Double.isNaN(meters) && meters > 0.0d) {
            if (Intrinsics.areEqual(legId, this.leg)) {
                return;
            }
            this.leg = legId;
            this.initialDistance = meters;
            this.spokenQuarter = 0;
            this.epoch++;
        }
    }

    public final synchronized int quarter(double metersLeft) {
        double d = this.initialDistance;
        if (d <= 0.0d) {
            return 0;
        }
        return RangesKt.coerceIn((int) (((1.0d - (metersLeft / d)) * 4.0d) + 1.0E-9d), 0, 3);
    }

    private final boolean valid(String legId, double metersLeft, boolean onRoute, boolean moving) {
        String str = this.leg;
        return str != null && Intrinsics.areEqual(str, legId) && onRoute && moving && !Double.isInfinite(metersLeft) && !Double.isNaN(metersLeft) && metersLeft > 35.0d && this.initialDistance > 0.0d;
    }

    public final synchronized ApproachPolicy$Offer offer(String legId, double metersLeft, long nowMs, boolean onRoute, boolean moving, boolean arrived) {
        Intrinsics.checkNotNullParameter(legId, "legId");
        if (nowMs >= 0 && !arrived) {
            if (!valid(legId, metersLeft, onRoute, moving)) {
                return null;
            }
            int quarter = quarter(metersLeft);
            if (quarter <= this.spokenQuarter) {
                return null;
            }
            String str = this.leg;
            return new ApproachPolicy$Offer(str == null ? legId : str, quarter, (int) Math.round(metersLeft), nowMs, this.epoch);
        }
        return null;
    }

    public final synchronized boolean canPlay(ApproachPolicy$Offer offer, String legId, double metersLeft, long nowMs, boolean onRoute, boolean moving, boolean arrived) {
        Intrinsics.checkNotNullParameter(legId, "legId");
        if (offer == null) {
            return false;
        }
        if (offer.getEpoch() != this.epoch) {
            return false;
        }
        if (!Intrinsics.areEqual(offer.getLeg(), legId)) {
            return false;
        }
        if (offer.getQuarter() <= this.spokenQuarter) {
            return false;
        }
        if (offer.getQuarter() != quarter(metersLeft)) {
            return false;
        }
        if (nowMs < offer.getOfferedAt() || nowMs - offer.getOfferedAt() > 5000) {
            return false;
        }
        if (arrived) {
            return false;
        }
        return valid(legId, metersLeft, onRoute, moving);
    }

    public final synchronized boolean commit(ApproachPolicy$Offer offer, String legId, double metersLeft, long nowMs, boolean onRoute, boolean moving, boolean arrived) {
        Intrinsics.checkNotNullParameter(legId, "legId");
        if (!canPlay(offer, legId, metersLeft, nowMs, onRoute, moving, arrived)) {
            return false;
        }
        Intrinsics.checkNotNull(offer);
        this.spokenQuarter = offer.getQuarter();
        return true;
    }

    public final synchronized void finishLeg(String legId) {
        Intrinsics.checkNotNullParameter(legId, "legId");
        if (Intrinsics.areEqual(this.leg, legId)) {
            this.leg = null;
            this.initialDistance = 0.0d;
            this.spokenQuarter = 0;
            this.epoch++;
        }
    }

    public final synchronized String legId() {
        return this.leg;
    }

    public final synchronized double initialMeters() {
        return this.initialDistance;
    }

    public final synchronized int spokenQuarter() {
        return this.spokenQuarter;
    }

    public final synchronized void restore(String legId, double meters, int quarterSpoken) {
        if (legId != null) {
            if (!Double.isInfinite(meters) && !Double.isNaN(meters) && meters > 0.0d) {
                if (quarterSpoken < 0 || quarterSpoken >= 4) {
                    return;
                }
                startLeg(legId, meters);
                if (Intrinsics.areEqual(legId, this.leg)) {
                    this.spokenQuarter = Math.max(this.spokenQuarter, quarterSpoken);
                }
            }
        }
    }
}
