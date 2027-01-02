package dev.togo.rider.offlinemap;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/**
 * 18448: نقل enum ShiftState من smali إلى سورس Java مترجم بنفس
 * الاسم الكامل وترتيب الثوابت حرفيًا من clinit الأصلي (NEXT/
 * ACTIVE/BREAK/BLOCKED/NONE — الترتيب بيحكم ordinal في
 * WhenMappings عند HomeOverlay/MainActivity) ونفس values/valueOf
 * وgetEntries و$ENTRIES. ملف smali اتحذف والكلاس بييجي من
 * classes5.dex؛ $ENTRIES مش synthetic في السورس (فرق ميتاداتا بس).
 * الملف ساكن في stubs/ لأن ده مكان ملفات الـenums المنقولة في
 * ريبو CI (18445)، لكنه سورس حقيقي وبيتdex صراحةً في خطوة d8.
 */
public enum ShiftState {
    NEXT, ACTIVE, BREAK, BLOCKED, NONE;

    private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
