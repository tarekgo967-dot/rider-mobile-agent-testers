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
    // 18482 stub تجميع: $r8/access$ بتوقيعات smali
    public static void $r8$lambda$duSU1wetJya_bsMKsXtzzdVNimU(dev.togo.rider.offlinemap.HomeOverlay a0, android.view.View a1) {  }
    public static boolean $r8$lambda$kRR7spwmG0stcaYiaiRrzMReClg(dev.togo.rider.offlinemap.HomeOverlay a0, android.view.View a1) { return false; }
    public static void access$r8$lambda$lm_jjughl1ptGaRVY0jpeHjt_U8(dev.togo.rider.offlinemap.HomeOverlay a0) {  }
    public static void access$r8$lambda$CghefwAMPKDk_wnnW655_UThToI(dev.togo.rider.offlinemap.HomeOverlay a0, android.view.View a1) {  }
    public static void access$r8$lambda$9_vf0WRciDH_15BO48jjWFhGbEg(dev.togo.rider.offlinemap.HomeOverlay a0, android.view.View a1) {  }
    public static android.view.WindowInsets access$r8$lambda$DxgvhML_LMNjP1a5LAWV6fOupTc(dev.togo.rider.offlinemap.HomeOverlay a0, android.view.View a1, android.view.WindowInsets a2) { return null; }
    public static void access$r8$lambda$ig5z47_LgRmTk44S1iIvlZnbFaI(dev.togo.rider.offlinemap.HomeOverlay a0) {  }
    public static void access$r8$lambda$fx9fLRoE_blUXDhvlUq7KLOTsiI(dev.togo.rider.offlinemap.HomeOverlay a0, android.view.View a1) {  }
}
