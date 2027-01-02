package kotlin.collections;
import java.util.Iterator;
/** Stub تجميع فقط. */
public abstract class IntIterator implements Iterator {
    public abstract int nextInt();
    public Object next() { return Integer.valueOf(nextInt()); }
    public void remove() { throw new UnsupportedOperationException(); }
}
