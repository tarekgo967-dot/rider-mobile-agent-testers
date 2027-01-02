package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.ShiftCounts;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة ShiftCounts (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 2 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * الحقول الاستاتيكية وclinit باقية حرفيًا في الغلاف.
 * ShiftCounts في smali غلاف يرث ShiftCountsSource.
 */
public class ShiftCountsSource {
    protected final int doneToday;
    protected final int activeInShift;

    protected ShiftCountsSource(int doneToday, int activeInShift) {
        this.doneToday = doneToday;
        this.activeInShift = activeInShift;
    }

    public final int getDoneToday() { return doneToday; }
    public final int component1() { return doneToday; }
    public final int getActiveInShift() { return activeInShift; }
    public final int component2() { return activeInShift; }

    public final int getTotal() {
        return doneToday + activeInShift;
    }

    public final int getPercent() {
        return getTotal() > 0 ? doneToday * 100 / getTotal() : 0;
    }

    public final ShiftCounts copy(int doneToday, int activeInShift) {
        return new ShiftCounts(doneToday, activeInShift);
    }

    public static ShiftCounts copy$default(ShiftCounts self, int doneToday, int activeInShift,
            int mask, Object marker) {
        if ((mask & 1) != 0) doneToday = self.doneToday;
        if ((mask & 2) != 0) activeInShift = self.activeInShift;
        return self.copy(doneToday, activeInShift);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ShiftCounts)) return false;
        ShiftCounts o = (ShiftCounts) other;
        if (doneToday != o.doneToday) return false;
        if (activeInShift != o.activeInShift) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = doneToday;
        result = result * 31 + activeInShift;
        return result;
    }

    @Override public String toString() {
        return "ShiftCounts(doneToday=" + doneToday
            + ", activeInShift=" + activeInShift
            + ")";
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.ShiftCounts بنفس الترتيب
    public static dev.togo.rider.offlinemap.ShiftCounts$Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.ShiftCounts$Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
