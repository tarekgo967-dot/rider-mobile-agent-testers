package kotlin;
/** Stub تجميع فقط. */
public class Triple {
    private final Object first; private final Object second; private final Object third;
    public Triple(Object first, Object second, Object third) {
        this.first = first; this.second = second; this.third = third; }
    public Object getFirst() { return first; }
    public Object getSecond() { return second; }
    public Object getThird() { return third; }
    @Override public String toString() { return "(" + first + ", " + second + ", " + third + ")"; }
    public Object component1() { return first; }
    public Object component2() { return second; }
    public Object component3() { return third; }
}
