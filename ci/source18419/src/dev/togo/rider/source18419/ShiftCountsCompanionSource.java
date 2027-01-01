package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.OrderRow;
import dev.togo.rider.offlinemap.ShiftCounts;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18448: نقل ShiftCounts$Companion كاملة من smali إلى سورس Java
 * مترجم، تكافؤ حرفي: of تعدّ completedToday في doneToday وactive
 * وغير المكتمل اليوم في activeInShift بنفس فحوص Intrinsics
 * وthrowCountOverflow وترجع ShiftCounts بنفس الترتيب.
 * ShiftCounts$Companion في smali غلاف يرث هذا الكلاس وبيحتفظ
 * بالكونستركتورين (الخاص والـsynthetic بعلامة
 * DefaultConstructorMarker)؛ حقل Companion وclinit في غلاف
 * ShiftCounts زي ما هما من 18440.
 */
public class ShiftCountsCompanionSource {
    protected ShiftCountsCompanionSource() {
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
}
