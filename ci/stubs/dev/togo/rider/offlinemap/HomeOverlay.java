package dev.togo.rider.offlinemap;
import android.content.Context;
/** Stub تجميع فقط: الغلاف الحقيقي smali يرث HomeOverlaySource
 * (18469) وبيحتفظ بـCompanion/clinit والثوابت و6 لامبدات $r8
 * ذات شرطة؛ Companion/ProgressBar غلافان يرثان سورسهما وStrip
 * enum سورس حقيقي بنفس الاسم الكامل وترتيب FAILED/AUTH
 * (يُdex صراحة في خطوة d8، نمط WalletPage$Period). */
public final class HomeOverlay
        extends dev.togo.rider.source18419.HomeOverlaySource {
    public static final int CIRCLE = 44;
    public static final int ICON_CIRCLE_DP = 36;
    public static final int PILL_DP = 167;
    public static final int PILL_H_DP = 48;
    public static final int PILL_MIN_DP = 96;
    public static final int SHEET_APPROX = 190;
    public static final int TOP = 48;
    public static final Companion Companion = new Companion(null);
    public HomeOverlay(Context context) { super(context); }
    public static final class Companion
            extends dev.togo.rider.source18419.HomeOverlayCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super();
        }
    }
    public static final class ProgressBar
            extends dev.togo.rider.source18419.HomeOverlayProgressBarSource {
        public ProgressBar(Context context) { super(context); }
    }
    public enum Strip {
        FAILED, AUTH;
        private static final kotlin.enums.EnumEntries $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
        public static kotlin.enums.EnumEntries getEntries() {
            return $ENTRIES;
        }
    }
}
