package kotlin.ranges;
/** Stub تجميع فقط. */
public class RangesKt {
    public static double coerceAtLeast(double v, double min) { return Math.max(v, min); }
    public static long coerceAtLeast(long v, long min) { return Math.max(v, min); }
    public static int coerceIn(int v, int min, int max) { return Math.max(min, Math.min(max, v)); }
}
