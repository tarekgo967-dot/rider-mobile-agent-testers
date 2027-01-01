package kotlin.comparisons;
/** Stub تجميع فقط: توقيع Kotlin الحقيقي. */
public class ComparisonsKt {
    public static int compareValues(Comparable a, Comparable b) {
        if (a == b) return 0;
        if (a == null) return -1;
        if (b == null) return 1;
        return a.compareTo(b);
    }
}
