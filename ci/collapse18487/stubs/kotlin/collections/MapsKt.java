package kotlin.collections;
import java.util.Collections;
import java.util.Map;
/** Stub تجميع فقط. */
public class MapsKt {
    public static Map emptyMap() { return Collections.emptyMap(); }
    public static Map mapOf(kotlin.Pair[] pairs) {
        Map out = new java.util.LinkedHashMap();
        for (kotlin.Pair p : pairs) out.put(p.getFirst(), p.getSecond());
        return out; }

    public static int mapCapacity(int n) { return n; }

}
