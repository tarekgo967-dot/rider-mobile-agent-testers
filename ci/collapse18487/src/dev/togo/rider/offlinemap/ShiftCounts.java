package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.OrderRow;
import dev.togo.rider.source18419.*;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class ShiftCounts {

    protected final int doneToday;
    protected final int activeInShift;

    public ShiftCounts(int doneToday, int activeInShift) {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.ShiftCounts.Companion Companion = new dev.togo.rider.offlinemap.ShiftCounts.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    public static final class Companion {

        private Companion() {
        }

        public final ShiftCounts of(List<OrderRow> rows) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            List<OrderRow> list = rows;
            boolean z = list instanceof Collection;
            int i2 = 0;
            int i;
            if (z && list.isEmpty()) {
                i = 0;
            } else {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((OrderRow) it.next()).getCompletedToday() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (!z || !list.isEmpty()) {
                for (OrderRow orderRow : list) {
                    if (orderRow.getActive() && !orderRow.getCompletedToday() && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            return new ShiftCounts(i, i2);
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
}
