package kotlin.collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/** Stub تجميع فقط. */
public class CollectionsKt {
    public static double[] toDoubleArray(java.util.Collection c) {
        double[] out = new double[c.size()]; int i = 0;
        for (Object o : c) out[i++] = ((Number) o).doubleValue();
        return out; }
    public static int[] toIntArray(java.util.Collection c) {
        int[] out = new int[c.size()]; int i = 0;
        for (Object o : c) out[i++] = ((Number) o).intValue();
        return out; }
    public static Object firstOrNull(List l) { return l.isEmpty() ? null : l.get(0); }
    public static Object firstOrNull(Iterable iterable) {
        java.util.Iterator it = iterable.iterator();
        return it.hasNext() ? it.next() : null; }
    public static List toList(Iterable iterable) {
        List out = new ArrayList();
        for (Object item : iterable) out.add(item);
        return out; }
    public static List drop(Iterable iterable, int n) {
        List out = new ArrayList();
        int i = 0;
        for (Object item : iterable) { if (i++ >= n) out.add(item); }
        return out;
    }
    public static List emptyList() { return Collections.emptyList(); }
    public static List listOf(Object item) { return Collections.singletonList(item); }
    public static List listOfNotNull(Object[] items) {
        List out = new ArrayList();
        for (Object item : items) if (item != null) out.add(item);
        return out;
    }
    public static List take(Iterable iterable, int n) {
        List out = new ArrayList();
        for (Object item : iterable) {
            if (out.size() >= n) break;
            out.add(item);
        }
        return out;
    }
    public static int collectionSizeOrDefault(Iterable iterable, int def) {
        return iterable instanceof java.util.Collection
            ? ((java.util.Collection) iterable).size() : def;
    }
    public static String joinToString$default(Iterable iterable,
            CharSequence separator, CharSequence prefix, CharSequence postfix,
            int limit, CharSequence truncated,
            kotlin.jvm.functions.Function1 transform, int mask, Object marker) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Object item : iterable) {
            if (!first) sb.append(separator);
            first = false;
            sb.append(transform != null ? transform.invoke(item) : item);
        }
        return sb.toString();
    }
    public static Object getOrNull(List list, int index) {
        return index >= 0 && index < list.size() ? list.get(index) : null; }
    public static void throwIndexOverflow() {
        throw new ArithmeticException("Index overflow has happened."); }
    public static void throwCountOverflow() { throw new ArithmeticException("Count overflow has happened."); }
    public static List sortedWith(Iterable iterable, Comparator comparator) {
        List out = new ArrayList();
        for (Object item : iterable) out.add(item);
        Collections.sort(out, comparator);
        return out;
    }

    public static List listOf(Object[] items) {
        return java.util.Arrays.asList(items); }
    public static List sorted(Iterable iterable) {
        List out = new ArrayList();
        for (Object item : iterable) out.add(item);
        Collections.sort(out);
        return out; }
    public static Object first(List list) { return list.get(0); }
    public static Object last(List list) { return list.get(list.size() - 1); }
    public static boolean addAll(java.util.Collection c, Iterable elements) {
        boolean changed = false;
        for (Object e : elements) changed |= c.add(e);
        return changed; }
    // 18474 stub تجميع
    public static Object lastOrNull(List l) {
        return l.isEmpty() ? null : l.get(l.size() - 1);
    }
    // 18475 stub تجميع
    public static java.util.Set toSet(Iterable iterable) {
        java.util.Set out = new java.util.LinkedHashSet();
        for (Object item : iterable) out.add(item);
        return out;
    }
    public static List plus(java.util.Collection collection,
            Object element) {
        List out = new ArrayList(collection);
        out.add(element);
        return out;
    }
    public static List plus(java.util.Collection collection,
            Iterable elements) {
        List out = new ArrayList(collection);
        for (Object item : elements) out.add(item);
        return out;
    }

    public static java.util.List createListBuilder() { return new java.util.ArrayList(); }
    public static java.util.List build(java.util.List l) { return l; }

}
