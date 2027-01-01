package kotlin.collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/** Stub تجميع فقط. */
public class CollectionsKt {
    public static Object firstOrNull(List l) { return l.isEmpty() ? null : l.get(0); }
    public static List drop(Iterable iterable, int n) {
        List out = new ArrayList();
        int i = 0;
        for (Object item : iterable) { if (i++ >= n) out.add(item); }
        return out;
    }
    public static List emptyList() { return Collections.emptyList(); }
    public static List sortedWith(Iterable iterable, Comparator comparator) {
        List out = new ArrayList();
        for (Object item : iterable) out.add(item);
        Collections.sort(out, comparator);
        return out;
    }
}
