package dev.togo.rider.offlinemap.nav;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث TurnIconSource
 * (18457) وبيحتفظ بـINSTANCE وclinit؛ Kind enum سورس بنفس الاسم
 * الكامل في classes5 بترتيب clinit الأصلي
 * ARROW/ROUNDABOUT/UTURN/PIN، وShape غلاف سورس 18441. */
public class TurnIcon extends dev.togo.rider.source18419.TurnIconSource {
    public static final TurnIcon INSTANCE = new TurnIcon();
    public TurnIcon() { super(); }
    public enum Kind {
        ARROW, ROUNDABOUT, UTURN, PIN;
        private static final kotlin.enums.EnumEntries $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
        public static kotlin.enums.EnumEntries getEntries() {
            return $ENTRIES;
        }
    }
    public static class Shape extends dev.togo.rider.source18419.TurnShapeSource {
        public Shape(dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind, java.util.List leg, java.util.List arm, java.util.List head, kotlin.Triple circle, java.util.List pin) { super(kind, leg, arm, head, circle, pin); }
        public Shape(dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind, java.util.List leg, java.util.List arm, java.util.List head, kotlin.Triple circle, java.util.List pin, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(kind, leg, arm, head, circle, pin, mask, marker);
        }
    }
}
