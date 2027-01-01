package dev.togo.rider.offlinemap.nav;
/** Stub تجميع فقط: الكلاسات الحقيقية غلافات smali ترث سورس 18441. */
public class TurnIcon {
    public enum Kind { ARROW, PIN, ROUNDABOUT, UTURN }
    public static class Shape extends dev.togo.rider.source18419.TurnShapeSource {
        public Shape(dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind, java.util.List leg, java.util.List arm, java.util.List head, kotlin.Triple circle, java.util.List pin) { super(kind, leg, arm, head, circle, pin); }
        public Shape(dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind, java.util.List leg, java.util.List arm, java.util.List head, kotlin.Triple circle, java.util.List pin, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(kind, leg, arm, head, circle, pin);
        }
    }
}
