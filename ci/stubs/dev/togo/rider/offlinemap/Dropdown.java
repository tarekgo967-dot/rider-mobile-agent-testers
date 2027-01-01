package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث DropdownSource
 * وبيحتفظ بـCompanion وclinit؛ Pointer enum سورس بنفس الاسم
 * الكامل في classes5 (18456) بترتيب clinit الأصلي
 * TRAPEZOID/DIAMOND/NONE، وCardOutline غلاف smali يرث
 * DropdownSource.CardOutline. */
public class Dropdown extends dev.togo.rider.source18419.DropdownSource {
    public static final Companion Companion = new Companion();
    public Dropdown(android.content.Context context) { super(context); }
    public enum Pointer {
        TRAPEZOID, DIAMOND, NONE;
        private static final kotlin.enums.EnumEntries $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
        public static kotlin.enums.EnumEntries getEntries() {
            return $ENTRIES;
        }
    }
    public static class Companion
            extends dev.togo.rider.source18419.DropdownCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super();
        }
    }
    public static class CardOutline
            extends dev.togo.rider.source18419.DropdownSource.CardOutline {
        public CardOutline(int radiusPx) { super(radiusPx); }
    }
}
