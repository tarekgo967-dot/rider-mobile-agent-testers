package kotlin.enums;
/** Stub تجميع فقط: توقيع Kotlin الحقيقي enumEntries. */
public class EnumEntriesKt {
    public static EnumEntries enumEntries(Enum[] entries) {
        final java.util.List list = java.util.Arrays.asList(entries);
        return new EnumEntries() {
            public int size() { return list.size(); }
            public boolean isEmpty() { return list.isEmpty(); }
            public boolean contains(Object o) { return list.contains(o); }
            public java.util.Iterator iterator() { return list.iterator(); }
            public Object[] toArray() { return list.toArray(); }
            public Object[] toArray(Object[] a) { return list.toArray(a); }
            public boolean add(Object o) { throw new UnsupportedOperationException(); }
            public boolean remove(Object o) { throw new UnsupportedOperationException(); }
            public boolean containsAll(java.util.Collection c) { return list.containsAll(c); }
            public boolean addAll(java.util.Collection c) { throw new UnsupportedOperationException(); }
            public boolean addAll(int i, java.util.Collection c) { throw new UnsupportedOperationException(); }
            public boolean removeAll(java.util.Collection c) { throw new UnsupportedOperationException(); }
            public boolean retainAll(java.util.Collection c) { throw new UnsupportedOperationException(); }
            public void clear() { throw new UnsupportedOperationException(); }
            public Object get(int i) { return list.get(i); }
            public Object set(int i, Object o) { throw new UnsupportedOperationException(); }
            public void add(int i, Object o) { throw new UnsupportedOperationException(); }
            public Object remove(int i) { throw new UnsupportedOperationException(); }
            public int indexOf(Object o) { return list.indexOf(o); }
            public int lastIndexOf(Object o) { return list.lastIndexOf(o); }
            public java.util.ListIterator listIterator() { return list.listIterator(); }
            public java.util.ListIterator listIterator(int i) { return list.listIterator(i); }
            public java.util.List subList(int a, int b) { return list.subList(a, b); }
        };
    }
}
