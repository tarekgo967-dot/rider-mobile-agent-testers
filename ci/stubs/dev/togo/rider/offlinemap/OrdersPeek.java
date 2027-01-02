package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث OrdersPeekSource
 * وبيحتفظ بـCompanion؛ Row غلاف سورس 18440. */
public class OrdersPeek extends dev.togo.rider.source18419.OrdersPeekSource {
    public static final Companion Companion = new Companion();
    public OrdersPeek(android.content.Context context) { super(context); }
    public static class Companion
            extends dev.togo.rider.source18419.OrdersPeekCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super();
        }
    }
    public static class Row extends dev.togo.rider.source18419.OrdersPeekRowSource {
        public Row(String id, Integer number, String name, String time, String distance, String phone, boolean noLocation, java.util.List notes, boolean returnPoint) { super(id, number, name, time, distance, phone, noLocation, notes, returnPoint); }
        public Row(String id, Integer number, String name, String time, String distance, String phone, boolean noLocation, java.util.List notes, boolean returnPoint, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(id, number, name, time, distance, phone, noLocation, notes, returnPoint, mask, marker);
        }
    }
}
