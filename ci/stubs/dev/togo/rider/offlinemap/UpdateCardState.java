package dev.togo.rider.offlinemap;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/**
 * 18449: نقل enum UpdateCardState من smali إلى سورس Java مترجم
 * بنفس الاسم الكامل وترتيب الثوابت حرفيًا من clinit الأصلي
 * (HIDDEN/AVAILABLE/DOWNLOADING/READY/INSTALLING/DOWNLOAD_FAILED/
 * INSTALL_FAILED/OFFLINE/NO_SPACE/PERMISSION_DENIED/METERED/
 * UNSUPPORTED — الترتيب بيحكم ordinal في WhenMappings؛ الـstub
 * القديم كان بترتيب مختلف واتصحح هنا) ونفس values/valueOf
 * وgetEntries و$ENTRIES. ملف smali اتحذف والكلاس بييجي من
 * classes5.dex؛ $ENTRIES مش synthetic في السورس (فرق ميتاداتا
 * بس). الملف ساكن في stubs/ لأن ده مكان ملفات الـenums
 * المنقولة في ريبو CI، لكنه سورس حقيقي وبيتdex صراحةً في d8.
 * jadx فشل في استعادة الـenum فأُعيد بناؤها من smali.
 */
public enum UpdateCardState {
    HIDDEN, AVAILABLE, DOWNLOADING, READY, INSTALLING, DOWNLOAD_FAILED,
    INSTALL_FAILED, OFFLINE, NO_SPACE, PERMISSION_DENIED, METERED, UNSUPPORTED;

    private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
