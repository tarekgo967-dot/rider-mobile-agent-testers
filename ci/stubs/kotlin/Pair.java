package kotlin;
/** Stub تجميع فقط. */
public class Pair {
    private final Object first; private final Object second;
    public Pair(Object first, Object second) { this.first = first; this.second = second; }
    public Object getFirst() { return first; }
    public Object getSecond() { return second; }
    public Object component1() { return first; }
    public Object component2() { return second; }
    @Override public String toString() { return "(" + first + ", " + second + ")"; }
}
