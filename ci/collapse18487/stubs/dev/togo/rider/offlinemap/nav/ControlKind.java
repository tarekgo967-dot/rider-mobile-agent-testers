package dev.togo.rider.offlinemap.nav;
/** 18457: نقل enum ControlKind (package-private أصلًا) من smali
 * إلى سورس Java مترجم بنفس الاسم الكامل وترتيب clinit الأصلي
 * MUTE/SPEED/FOLLOW/OVERVIEW/RECENTER ونفس values/valueOf
 * وgetEntries؛ ملف smali اتحذف والكلاس بييجي من classes5.dex
 * (بيتdex صراحة في CI)، والملف ساكن في stubs/ لأن ده مكان
 * إنشاء الـstub في ريبو CI لكنه سورس حقيقي مش stub تجميع.
 * 18463: رُفع إلى public (علم وصول فقط) لأن سورس
 * ControlView في باكدج source18419؛ الاسم والترتيب كما هما. */
public enum ControlKind {
    MUTE, SPEED, FOLLOW, OVERVIEW, RECENTER;
    private static final kotlin.enums.EnumEntries $ENTRIES =
        kotlin.enums.EnumEntriesKt.enumEntries(values());
    public static kotlin.enums.EnumEntries getEntries() {
        return $ENTRIES;
    }
}
