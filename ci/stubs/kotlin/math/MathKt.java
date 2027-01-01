package kotlin.math;
/** Stub تجميع فقط: توقيع Kotlin الحقيقي roundToInt. */
public class MathKt {
    public static int roundToInt(float value) {
        if (Float.isNaN(value)) throw new IllegalArgumentException("Cannot round NaN value.");
        float r = (float) Math.rint(value);
        if (r > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if (r < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        return (int) r;
    }
    public static int roundToInt(double value) {
        if (Double.isNaN(value)) throw new IllegalArgumentException("Cannot round NaN value.");
        double r = Math.rint(value);
        if (r > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if (r < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        return (int) r;
    }
}
