package kotlin.ranges;
import java.util.Iterator;
import kotlin.collections.IntIterator;
/** Stub تجميع فقط. */
public class IntRange implements Iterable {
    private final int first; private final int last;
    public IntRange(int first, int last) { this.first = first; this.last = last; }
    public Iterator iterator() {
        return new IntIterator() {
            private int cur = first;
            public boolean hasNext() { return cur <= last; }
            public int nextInt() { return cur++; }
        };
    }
    public int getFirst() { return first; }
    public int getLast() { return last; }
}
