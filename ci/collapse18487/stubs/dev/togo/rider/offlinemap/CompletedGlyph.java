package dev.togo.rider.offlinemap;

/** 18461: enum سورس بنفس الاسم الكامل في classes5 (عنقود C7 قائمة
 * التنقل) بترتيب clinit الأصلي CUP/MEDAL وgetEntries؛ ملف smali
 * اتحذف. نقل حرفي بلا تغيير. */
public enum CompletedGlyph {
    CUP, MEDAL;

    private static final kotlin.enums.EnumEntries $ENTRIES =
        kotlin.enums.EnumEntriesKt.enumEntries(values());
    public static kotlin.enums.EnumEntries getEntries() {
        return $ENTRIES;
    }
}
