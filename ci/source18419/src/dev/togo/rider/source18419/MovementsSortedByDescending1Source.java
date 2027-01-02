package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.Movements;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/** 18482: نقل Movements$of$$inlined$sortedByDescending$1
 * حرفيًا من smali؛ الغلاف بنفس الاسم يرث هذا السورس.
 * ترتيب المقارنة كما smali: compareValues(الثاني، الأول)
 * على dateKey (تنازلي). */
public class MovementsSortedByDescending1Source
        implements Comparator {
    protected MovementsSortedByDescending1Source() {
    }

    public final int compare(Object a0, Object a1) {
        Comparable second = (Comparable)
                ((Movements$Entry) a1).getDateKey();
        Comparable first = (Comparable)
                ((Movements$Entry) a0).getDateKey();
        return ComparisonsKt.compareValues(second, first);
    }
}
