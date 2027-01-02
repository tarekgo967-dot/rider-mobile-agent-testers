package kotlin;
import kotlin.jvm.functions.Function0;
/** Stub تجميع فقط: الحقيقي في classes.dex الأصلي. */
public class LazyKt {
    public static Lazy lazy(final Function0 initializer) {
        return new Lazy() {
            private Object value;
            private boolean done;
            public Object getValue() {
                if (!done) { value = initializer.invoke(); done = true; }
                return value;
            }
        };
    }
}
