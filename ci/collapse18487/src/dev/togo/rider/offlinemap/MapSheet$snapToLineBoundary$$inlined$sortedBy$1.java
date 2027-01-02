package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MapSheet$snapToLineBoundary$$inlined$sortedBy$1 implements Comparator {

    public MapSheet$snapToLineBoundary$$inlined$sortedBy$1() {
    }

    @Override
    public final int compare(Object a, Object b) {
        return ComparisonsKt.compareValues(
                Integer.valueOf(((int[]) a)[0]),
                Integer.valueOf(((int[]) b)[0]));
    }
}
