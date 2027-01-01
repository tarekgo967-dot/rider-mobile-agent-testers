package kotlin.collections;
/** Stub تجميع فقط. */
public class ArraysKt {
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
}
