package dev.togo.rider.offlinemap.nav.voice;

import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class ApproachPolicy {


    public ApproachPolicy() {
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

    public final synchronized ApproachPolicy.Offer offer(String legId, double metersLeft, long nowMs, boolean onRoute, boolean moving, boolean arrived) {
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
            return new ApproachPolicy.Offer(str == null ? legId : str, quarter, (int) Math.round(metersLeft), nowMs, this.epoch);
        }
        return null;
    }

    public final synchronized boolean canPlay(ApproachPolicy.Offer offer, String legId, double metersLeft, long nowMs, boolean onRoute, boolean moving, boolean arrived) {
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

    public final synchronized boolean commit(ApproachPolicy.Offer offer, String legId, double metersLeft, long nowMs, boolean onRoute, boolean moving, boolean arrived) {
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
    public static final class Offer {

        protected final String leg;
        protected final int quarter;
        protected final int remainingMeters;
        protected final long offeredAt;
        protected final long epoch;

        public Offer(String leg, int quarter, int remainingMeters, long offeredAt, long epoch) {
            Intrinsics.checkNotNullParameter(leg, "leg");
            this.leg = leg;
            this.quarter = quarter;
            this.remainingMeters = remainingMeters;
            this.offeredAt = offeredAt;
            this.epoch = epoch;
        }

        public final String getLeg() { return leg; }
        public final String component1() { return leg; }
        public final int getQuarter() { return quarter; }
        public final int component2() { return quarter; }
        public final int getRemainingMeters() { return remainingMeters; }
        public final int component3() { return remainingMeters; }
        public final long getOfferedAt() { return offeredAt; }
        public final long component4() { return offeredAt; }
        public final long getEpoch() { return epoch; }
        public final long component5() { return epoch; }
        public final dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer copy(String leg, int quarter, int remainingMeters, long offeredAt, long epoch) {
            Intrinsics.checkNotNullParameter(leg, "leg");
            return new dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer(leg, quarter, remainingMeters, offeredAt, epoch);
        }

        public static dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer copy$default(dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer self, String leg, int quarter, int remainingMeters, long offeredAt, long epoch,
                int mask, Object marker) {
            if ((mask & 1) != 0) leg = self.leg;
            if ((mask & 2) != 0) quarter = self.quarter;
            if ((mask & 4) != 0) remainingMeters = self.remainingMeters;
            if ((mask & 8) != 0) offeredAt = self.offeredAt;
            if ((mask & 16) != 0) epoch = self.epoch;
            return self.copy(leg, quarter, remainingMeters, offeredAt, epoch);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer)) return false;
            dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer o = (dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer) other;
            if (!Intrinsics.areEqual(leg, o.leg)) return false;
            if (quarter != o.quarter) return false;
            if (remainingMeters != o.remainingMeters) return false;
            if (offeredAt != o.offeredAt) return false;
            if (epoch != o.epoch) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = leg.hashCode();
            result = result * 31 + quarter;
            result = result * 31 + remainingMeters;
            result = result * 31 + Long.hashCode(offeredAt);
            result = result * 31 + Long.hashCode(epoch);
            return result;
        }

        @Override public String toString() {
            return "Offer(leg=" + leg
                + ", quarter=" + quarter
                + ", remainingMeters=" + remainingMeters
                + ", offeredAt=" + offeredAt
                + ", epoch=" + epoch
                + ")";
        }
    }
}
