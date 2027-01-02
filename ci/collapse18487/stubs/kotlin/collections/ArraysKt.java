package kotlin.collections;
/** Stub تجميع فقط. */
public class ArraysKt {
    public static int first(int[] a) { return a[0]; }
    public static byte[] copyOfRange(byte[] a, int from, int to) {
        return java.util.Arrays.copyOfRange(a, from, to); }
    public static Double getOrNull(double[] a, int index) {
        return index >= 0 && index < a.length ? Double.valueOf(a[index]) : null; }
    public static double last(double[] a) { return a[a.length - 1]; }
    public static String joinToString$default(byte[] array,
            CharSequence separator, CharSequence prefix, CharSequence postfix,
            int limit, CharSequence truncated,
            kotlin.jvm.functions.Function1 transform, int mask, Object marker) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            if (i > 0) sb.append(separator);
            sb.append(transform != null
                ? transform.invoke(Byte.valueOf(array[i]))
                : Byte.valueOf(array[i]));
        }
        return sb.toString();
    }

    public static double first(double[] a) { return a[0]; }
    public static java.util.List toList(Object[] a) {
        return java.util.Arrays.asList(a); }
    public static Byte getOrNull(byte[] a, int index) {
        return index >= 0 && index < a.length ? Byte.valueOf(a[index]) : null; }
    public static String joinToString$default(double[] array,
            CharSequence separator, CharSequence prefix, CharSequence postfix,
            int limit, CharSequence truncated,
            kotlin.jvm.functions.Function1 transform, int mask, Object marker) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            if (i > 0) sb.append(separator);
            sb.append(transform != null
                ? transform.invoke(Double.valueOf(array[i]))
                : Double.valueOf(array[i]));
        }
        return sb.toString();
    }

    public static String joinToString$default(int[] a, CharSequence sep, CharSequence pre, CharSequence post, int limit, CharSequence trunc, kotlin.jvm.functions.Function1 tr, int mask, Object marker) { return ""; }

}
