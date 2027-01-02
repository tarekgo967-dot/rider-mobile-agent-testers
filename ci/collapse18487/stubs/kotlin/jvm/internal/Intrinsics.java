package kotlin.jvm.internal;
/** Stub تجميع فقط. */
public class Intrinsics {
    public static void checkNotNullParameter(Object o, String n) { if (o == null) throw new NullPointerException(n); }
    public static void checkNotNullExpressionValue(Object o, String n) { if (o == null) throw new NullPointerException(n); }
    public static void checkNotNull(Object o) { if (o == null) throw new NullPointerException(); }
    public static void checkNotNull(Object o, String m) { if (o == null) throw new NullPointerException(m); }
    public static void throwUninitializedPropertyAccessException(String n) { throw new NullPointerException(n); }
    public static boolean areEqual(Object a, Object b) { return a == null ? b == null : a.equals(b); }
}
