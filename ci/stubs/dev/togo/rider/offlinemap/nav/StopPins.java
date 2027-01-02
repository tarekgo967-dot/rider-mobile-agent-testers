package dev.togo.rider.offlinemap.nav;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث StopPinsSource
 * (18457) وبيحتفظ بـINSTANCE وclinit؛ Stop غلاف سورس 18441. */
public class StopPins extends dev.togo.rider.source18419.StopPinsSource {
    public static final StopPins INSTANCE = new StopPins();
    public StopPins() { super(); }
    public static class Stop extends dev.togo.rider.source18419.StopPinSource {
        public Stop(String id, double lat, double lng, String zoneHex) { super(id, lat, lng, zoneHex); }
        public Stop(String id, double lat, double lng, String zoneHex, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(id, lat, lng, zoneHex, mask, marker);
        }
    }
}
