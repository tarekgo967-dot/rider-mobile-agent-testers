package dev.togo.rider.offlinemap;
/** 18455: enum سورس بنفس الاسم الكامل في classes5
 * بترتيب clinit الأصلي MINIMAL/HERO/STRUCTURED
 * وgetEntries؛ ملف smali اتحذف. */
public enum ProfileStyle {
    MINIMAL, HERO, STRUCTURED;
    private static final kotlin.enums.EnumEntries $ENTRIES =
        kotlin.enums.EnumEntriesKt.enumEntries(values());
    public static kotlin.enums.EnumEntries getEntries() {
        return $ENTRIES;
    }
}
