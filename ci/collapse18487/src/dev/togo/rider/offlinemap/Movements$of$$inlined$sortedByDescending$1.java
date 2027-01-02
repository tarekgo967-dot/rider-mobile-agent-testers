package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.Movements;
import dev.togo.rider.source18419.*;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
@dalvik.annotation.SourceDebugExtension("SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 Movements.kt\ndev/togo/rider/offlinemap/Movements\n*L\n1#1,121:1\n99#2:122\n*E\n")
@kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48, d1 = {"\000\n\n\000\n\002\020\010\n\002\010\007\020\000\032\0020\001\"\004\010\000\020\0022\016\020\003\032\n \004*\004\030\001H\002H\0022\016\020\005\032\n \004*\004\030\001H\002H\002H\n\u00a2\006\004\010\006\020\007\u00a8\006\010"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"})
public final class Movements$of$$inlined$sortedByDescending$1 implements Comparator {

    public Movements$of$$inlined$sortedByDescending$1() {
    }

    public final int compare(Object a0, Object a1) {
        Comparable second = (Comparable)
                ((Movements.Entry) a1).getDateKey();
        Comparable first = (Comparable)
                ((Movements.Entry) a0).getDateKey();
        return ComparisonsKt.compareValues(second, first);
    }
}
