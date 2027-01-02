package kotlin;
/** Stub تجميع فقط (18484: generic كما kotlin الحقيقي). */
public class Pair<A, B> {
    private final A first; private final B second;
    public Pair(A first, B second) { this.first = first; this.second = second; }
    public A getFirst() { return first; }
    public B getSecond() { return second; }
    public A component1() { return first; }
    public B component2() { return second; }
    @Override public String toString() { return "(" + first + ", " + second + ")"; }
}
