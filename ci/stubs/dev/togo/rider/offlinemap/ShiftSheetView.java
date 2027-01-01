package dev.togo.rider.offlinemap;
import android.content.Context;
import dev.togo.rider.source18419.ShiftSheetModelSource;
import dev.togo.rider.source18419.ShiftSheetViewSource;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/** Stub تجميع فقط: الغلاف الحقيقي smali يرث ShiftSheetViewSource
 * (18448) وModel غلاف smali يرث سورس 18440. Phase enum سورس حقيقي
 * بنفس الاسم الكامل ShiftSheetView$Phase وترتيب BEFORE/LATE/RUNNING
 * من clinit الأصلي، وبيتdex صراحةً في خطوة d8 وملف smali بتاعه
 * اتحذف؛ $ENTRIES مش synthetic (فرق ميتاداتا بس). */
public class ShiftSheetView extends ShiftSheetViewSource {
    public ShiftSheetView(Context context) { super(context); }
    public enum Phase {
        BEFORE, LATE, RUNNING;
        private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static EnumEntries getEntries() { return $ENTRIES; }
    }
    public static class Model extends ShiftSheetModelSource {
        public Model(Phase phase, String status, String appointment) { super(phase, status, appointment); }
    }
}
