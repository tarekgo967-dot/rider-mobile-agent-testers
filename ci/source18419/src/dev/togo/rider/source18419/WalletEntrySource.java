package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.WalletPage;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة WalletPage$Entry (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 5 حقلًا بترتيبها، فحوص
 * Intrinsics على ['kind', 'day']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * WalletPage$Entry في smali غلاف يرث WalletEntrySource.
 */
public class WalletEntrySource {
    protected final String kind;
    protected final boolean historical;
    protected final String day;
    protected final long amount;
    protected final long balance;

    protected WalletEntrySource(String kind, boolean historical, String day, long amount, long balance) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(day, "day");
        this.kind = kind;
        this.historical = historical;
        this.day = day;
        this.amount = amount;
        this.balance = balance;
    }

    public final String getKind() { return kind; }
    public final String component1() { return kind; }
    public final boolean getHistorical() { return historical; }
    public final boolean component2() { return historical; }
    public final String getDay() { return day; }
    public final String component3() { return day; }
    public final long getAmount() { return amount; }
    public final long component4() { return amount; }
    public final long getBalance() { return balance; }
    public final long component5() { return balance; }
    public final WalletPage.Entry copy(String kind, boolean historical, String day, long amount, long balance) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(day, "day");
        return new WalletPage.Entry(kind, historical, day, amount, balance);
    }

    public static WalletPage.Entry copy$default(WalletPage.Entry self, String kind, boolean historical, String day, long amount, long balance,
            int mask, Object marker) {
        if ((mask & 1) != 0) kind = self.kind;
        if ((mask & 2) != 0) historical = self.historical;
        if ((mask & 4) != 0) day = self.day;
        if ((mask & 8) != 0) amount = self.amount;
        if ((mask & 16) != 0) balance = self.balance;
        return self.copy(kind, historical, day, amount, balance);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof WalletPage.Entry)) return false;
        WalletPage.Entry o = (WalletPage.Entry) other;
        if (!Intrinsics.areEqual(kind, o.kind)) return false;
        if (historical != o.historical) return false;
        if (!Intrinsics.areEqual(day, o.day)) return false;
        if (amount != o.amount) return false;
        if (balance != o.balance) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = kind.hashCode();
        result = result * 31 + Boolean.hashCode(historical);
        result = result * 31 + day.hashCode();
        result = result * 31 + Long.hashCode(amount);
        result = result * 31 + Long.hashCode(balance);
        return result;
    }

    @Override public String toString() {
        return "Entry(kind=" + kind
            + ", historical=" + historical
            + ", day=" + day
            + ", amount=" + amount
            + ", balance=" + balance
            + ")";
    }
}
