package dev.togo.rider.offlinemap;

/** 18461: enum سورس بنفس الاسم الكامل في classes5 (عنقود C7 قائمة
 * التنقل) بترتيب clinit الأصلي SOLID/HAIRLINE ونفس thicknessDp
 * وcolor وgetEntries؛ ملف smali اتحذف. نقل حرفي بلا تغيير. */
public enum SeparatorStyle {
    SOLID(1.0f, -1775378),
    HAIRLINE(0.5f, -1183500);

    private final float thicknessDp;
    private final int color;

    SeparatorStyle(float thicknessDp, int color) {
        this.thicknessDp = thicknessDp;
        this.color = color;
    }

    public final float getThicknessDp() {
        return thicknessDp;
    }

    public final int getColor() {
        return color;
    }

    private static final kotlin.enums.EnumEntries $ENTRIES =
        kotlin.enums.EnumEntriesKt.enumEntries(values());
    public static kotlin.enums.EnumEntries getEntries() {
        return $ENTRIES;
    }
}
