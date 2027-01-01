package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.DownloadGuardSource;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/** Stub تجميع فقط: الغلاف الحقيقي smali يرث DownloadGuardSource
 * (18449) وبيحتفظ بـINSTANCE والكونستركتور الخاص. Failure enum
 * سورس حقيقي بنفس الاسم الكامل DownloadGuard$Failure وترتيب
 * clinit الأصلي OVERSIZE/RANGE_MISMATCH/NETWORK/SIZE/SHA/STORE،
 * وبيتdex صراحةً في خطوة d8 وملف smali بتاعه اتحذف؛ $ENTRIES
 * مش synthetic (فرق ميتاداتا بس). */
public class DownloadGuard extends DownloadGuardSource {
    public static final DownloadGuard INSTANCE = new DownloadGuard();
    private DownloadGuard() { super(); }
    public enum Failure {
        OVERSIZE, RANGE_MISMATCH, NETWORK, SIZE, SHA, STORE;
        private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static EnumEntries getEntries() { return $ENTRIES; }
    }
}
