package dev.togo.rider.offlinemap;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/** 18470: نقل MapSheet$snapToLineBoundary$$inlined$sortedBy$1
 * حرفيًا (مقارن sortedBy على العنصر [0] عبر compareValues).
 * الغلاف بنفس الاسم public final يرث هذا السورس. */
public final class MapSheet$snapToLineBoundary$$inlined$sortedBy$1
        implements Comparator {
    public MapSheet$snapToLineBoundary$$inlined$sortedBy$1() {
    }

    @Override
    public final int compare(Object a, Object b) {
        return ComparisonsKt.compareValues(
                Integer.valueOf(((int[]) a)[0]),
                Integer.valueOf(((int[]) b)[0]));
    }
}
