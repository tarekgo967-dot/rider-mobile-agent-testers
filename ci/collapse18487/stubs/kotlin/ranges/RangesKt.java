package kotlin.ranges;
/** Stub تجميع فقط. */
public class RangesKt {
    public static int coerceAtLeast(int v, int min) { return Math.max(v, min); }
    public static double coerceAtLeast(double v, double min) { return Math.max(v, min); }
    public static long coerceAtLeast(long v, long min) { return Math.max(v, min); }
    public static int coerceIn(int v, int min, int max) { return Math.max(min, Math.min(max, v)); }
    public static long coerceIn(long v, long min, long max) { return Math.max(min, Math.min(max, v)); }
    public static float coerceIn(float v, float min, float max) { return Math.max(min, Math.min(max, v)); }
    public static float coerceAtLeast(float v, float min) { return Math.max(v, min); }
    public static IntRange until(int from, int to) { return new IntRange(from, to - 1); }

    public static double coerceIn(double v, double min, double max) {
        return Math.max(min, Math.min(max, v)); }
    public static int coerceAtMost(int v, int max) { return Math.min(v, max); }
    public static double coerceAtMost(double v, double max) {
        return Math.min(v, max); }
}
