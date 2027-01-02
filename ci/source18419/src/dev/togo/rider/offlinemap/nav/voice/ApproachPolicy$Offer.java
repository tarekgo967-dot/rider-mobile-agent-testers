package dev.togo.rider.offlinemap.nav.voice;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة ApproachPolicy$Offer (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 5 حقلًا بترتيبها، فحوص
 * Intrinsics على ['leg']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * ApproachPolicy$Offer في smali غلاف يرث ApproachPolicy$Offer.
 */
public final class ApproachPolicy$Offer {
    protected final String leg;
    protected final int quarter;
    protected final int remainingMeters;
    protected final long offeredAt;
    protected final long epoch;

    public ApproachPolicy$Offer(String leg, int quarter, int remainingMeters, long offeredAt, long epoch) {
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
    public final dev.togo.rider.offlinemap.nav.voice.ApproachPolicy$Offer copy(String leg, int quarter, int remainingMeters, long offeredAt, long epoch) {
        Intrinsics.checkNotNullParameter(leg, "leg");
        return new dev.togo.rider.offlinemap.nav.voice.ApproachPolicy$Offer(leg, quarter, remainingMeters, offeredAt, epoch);
    }

    public static dev.togo.rider.offlinemap.nav.voice.ApproachPolicy$Offer copy$default(dev.togo.rider.offlinemap.nav.voice.ApproachPolicy$Offer self, String leg, int quarter, int remainingMeters, long offeredAt, long epoch,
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
        if (!(other instanceof dev.togo.rider.offlinemap.nav.voice.ApproachPolicy$Offer)) return false;
        dev.togo.rider.offlinemap.nav.voice.ApproachPolicy$Offer o = (dev.togo.rider.offlinemap.nav.voice.ApproachPolicy$Offer) other;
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
