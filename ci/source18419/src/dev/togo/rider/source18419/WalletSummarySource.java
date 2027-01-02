package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.WalletPage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة WalletPage$Summary (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 18 حقلًا بترتيبها، فحوص
 * Intrinsics على ['entries']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * WalletPage$Summary في smali غلاف يرث WalletSummarySource.
 */
public class WalletSummarySource {
    protected final String from;
    protected final String to;
    protected final Long income;
    protected final Long bonus;
    protected final Long paidOut;
    protected final Long settlement;
    protected final Long collection;
    protected final Long custody;
    protected final Long net;
    protected final Long opening;
    protected final Long closing;
    protected final Long totalDue;
    protected final Long payable;
    protected final Integer trips;
    protected final Long blockAmount;
    protected final String payMode;
    protected final Long deductions;
    protected final List entries;

    protected WalletSummarySource(String from, String to, Long income, Long bonus, Long paidOut, Long settlement, Long collection, Long custody, Long net, Long opening, Long closing, Long totalDue, Long payable, Integer trips, Long blockAmount, String payMode, Long deductions, List entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.from = from;
        this.to = to;
        this.income = income;
        this.bonus = bonus;
        this.paidOut = paidOut;
        this.settlement = settlement;
        this.collection = collection;
        this.custody = custody;
        this.net = net;
        this.opening = opening;
        this.closing = closing;
        this.totalDue = totalDue;
        this.payable = payable;
        this.trips = trips;
        this.blockAmount = blockAmount;
        this.payMode = payMode;
        this.deductions = deductions;
        this.entries = entries;
    }

    public final String getFrom() { return from; }
    public final String component1() { return from; }
    public final String getTo() { return to; }
    public final String component2() { return to; }
    public final Long getIncome() { return income; }
    public final Long component3() { return income; }
    public final Long getBonus() { return bonus; }
    public final Long component4() { return bonus; }
    public final Long getPaidOut() { return paidOut; }
    public final Long component5() { return paidOut; }
    public final Long getSettlement() { return settlement; }
    public final Long component6() { return settlement; }
    public final Long getCollection() { return collection; }
    public final Long component7() { return collection; }
    public final Long getCustody() { return custody; }
    public final Long component8() { return custody; }
    public final Long getNet() { return net; }
    public final Long component9() { return net; }
    public final Long getOpening() { return opening; }
    public final Long component10() { return opening; }
    public final Long getClosing() { return closing; }
    public final Long component11() { return closing; }
    public final Long getTotalDue() { return totalDue; }
    public final Long component12() { return totalDue; }
    public final Long getPayable() { return payable; }
    public final Long component13() { return payable; }
    public final Integer getTrips() { return trips; }
    public final Integer component14() { return trips; }
    public final Long getBlockAmount() { return blockAmount; }
    public final Long component15() { return blockAmount; }
    public final String getPayMode() { return payMode; }
    public final String component16() { return payMode; }
    public final Long getDeductions() { return deductions; }
    public final Long component17() { return deductions; }
    public final List getEntries() { return entries; }
    public final List component18() { return entries; }
    public final WalletPage.Summary copy(String from, String to, Long income, Long bonus, Long paidOut, Long settlement, Long collection, Long custody, Long net, Long opening, Long closing, Long totalDue, Long payable, Integer trips, Long blockAmount, String payMode, Long deductions, List entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new WalletPage.Summary(from, to, income, bonus, paidOut, settlement, collection, custody, net, opening, closing, totalDue, payable, trips, blockAmount, payMode, deductions, entries);
    }

    public static WalletPage.Summary copy$default(WalletPage.Summary self, String from, String to, Long income, Long bonus, Long paidOut, Long settlement, Long collection, Long custody, Long net, Long opening, Long closing, Long totalDue, Long payable, Integer trips, Long blockAmount, String payMode, Long deductions, List entries,
            int mask, Object marker) {
        if ((mask & 1) != 0) from = self.from;
        if ((mask & 2) != 0) to = self.to;
        if ((mask & 4) != 0) income = self.income;
        if ((mask & 8) != 0) bonus = self.bonus;
        if ((mask & 16) != 0) paidOut = self.paidOut;
        if ((mask & 32) != 0) settlement = self.settlement;
        if ((mask & 64) != 0) collection = self.collection;
        if ((mask & 128) != 0) custody = self.custody;
        if ((mask & 256) != 0) net = self.net;
        if ((mask & 512) != 0) opening = self.opening;
        if ((mask & 1024) != 0) closing = self.closing;
        if ((mask & 2048) != 0) totalDue = self.totalDue;
        if ((mask & 4096) != 0) payable = self.payable;
        if ((mask & 8192) != 0) trips = self.trips;
        if ((mask & 16384) != 0) blockAmount = self.blockAmount;
        if ((mask & 32768) != 0) payMode = self.payMode;
        if ((mask & 65536) != 0) deductions = self.deductions;
        if ((mask & 131072) != 0) entries = self.entries;
        return self.copy(from, to, income, bonus, paidOut, settlement, collection, custody, net, opening, closing, totalDue, payable, trips, blockAmount, payMode, deductions, entries);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof WalletPage.Summary)) return false;
        WalletPage.Summary o = (WalletPage.Summary) other;
        if (!Intrinsics.areEqual(from, o.from)) return false;
        if (!Intrinsics.areEqual(to, o.to)) return false;
        if (!Intrinsics.areEqual(income, o.income)) return false;
        if (!Intrinsics.areEqual(bonus, o.bonus)) return false;
        if (!Intrinsics.areEqual(paidOut, o.paidOut)) return false;
        if (!Intrinsics.areEqual(settlement, o.settlement)) return false;
        if (!Intrinsics.areEqual(collection, o.collection)) return false;
        if (!Intrinsics.areEqual(custody, o.custody)) return false;
        if (!Intrinsics.areEqual(net, o.net)) return false;
        if (!Intrinsics.areEqual(opening, o.opening)) return false;
        if (!Intrinsics.areEqual(closing, o.closing)) return false;
        if (!Intrinsics.areEqual(totalDue, o.totalDue)) return false;
        if (!Intrinsics.areEqual(payable, o.payable)) return false;
        if (!Intrinsics.areEqual(trips, o.trips)) return false;
        if (!Intrinsics.areEqual(blockAmount, o.blockAmount)) return false;
        if (!Intrinsics.areEqual(payMode, o.payMode)) return false;
        if (!Intrinsics.areEqual(deductions, o.deductions)) return false;
        if (!Intrinsics.areEqual(entries, o.entries)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = (from != null ? from.hashCode() : 0);
        result = result * 31 + (to != null ? to.hashCode() : 0);
        result = result * 31 + (income != null ? income.hashCode() : 0);
        result = result * 31 + (bonus != null ? bonus.hashCode() : 0);
        result = result * 31 + (paidOut != null ? paidOut.hashCode() : 0);
        result = result * 31 + (settlement != null ? settlement.hashCode() : 0);
        result = result * 31 + (collection != null ? collection.hashCode() : 0);
        result = result * 31 + (custody != null ? custody.hashCode() : 0);
        result = result * 31 + (net != null ? net.hashCode() : 0);
        result = result * 31 + (opening != null ? opening.hashCode() : 0);
        result = result * 31 + (closing != null ? closing.hashCode() : 0);
        result = result * 31 + (totalDue != null ? totalDue.hashCode() : 0);
        result = result * 31 + (payable != null ? payable.hashCode() : 0);
        result = result * 31 + (trips != null ? trips.hashCode() : 0);
        result = result * 31 + (blockAmount != null ? blockAmount.hashCode() : 0);
        result = result * 31 + (payMode != null ? payMode.hashCode() : 0);
        result = result * 31 + (deductions != null ? deductions.hashCode() : 0);
        result = result * 31 + entries.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Summary(from=" + from
            + ", to=" + to
            + ", income=" + income
            + ", bonus=" + bonus
            + ", paidOut=" + paidOut
            + ", settlement=" + settlement
            + ", collection=" + collection
            + ", custody=" + custody
            + ", net=" + net
            + ", opening=" + opening
            + ", closing=" + closing
            + ", totalDue=" + totalDue
            + ", payable=" + payable
            + ", trips=" + trips
            + ", blockAmount=" + blockAmount
            + ", payMode=" + payMode
            + ", deductions=" + deductions
            + ", entries=" + entries
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.WalletPage.Summary
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ WalletSummarySource(java.lang.String a0, java.lang.String a1, java.lang.Long a2, java.lang.Long a3, java.lang.Long a4, java.lang.Long a5, java.lang.Long a6, java.lang.Long a7, java.lang.Long a8, java.lang.Long a9, java.lang.Long a10, java.lang.Long a11, java.lang.Long a12, java.lang.Integer a13, java.lang.Long a14, java.lang.String a15, java.lang.Long a16, java.util.List a17, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this((mask & 1) != 0 ? null : a0, (mask & 2) != 0 ? null : a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3, (mask & 16) != 0 ? null : a4, (mask & 32) != 0 ? null : a5, (mask & 64) != 0 ? null : a6, (mask & 128) != 0 ? null : a7, (mask & 256) != 0 ? null : a8, (mask & 512) != 0 ? null : a9, (mask & 1024) != 0 ? null : a10, (mask & 2048) != 0 ? null : a11, (mask & 4096) != 0 ? null : a12, (mask & 8192) != 0 ? null : a13, (mask & 16384) != 0 ? null : a14, (mask & 32768) != 0 ? null : a15, (mask & 65536) != 0 ? null : a16, (mask & 131072) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a17);
    }
}
