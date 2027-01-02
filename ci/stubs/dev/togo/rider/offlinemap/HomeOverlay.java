package dev.togo.rider.offlinemap;
import android.content.Context;
import android.view.View;
import android.view.WindowInsets;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
/** Stub تجميع فقط: الكلاس الرئيسي الحقيقي باقي smali (9,747 سطرًا،
 * لا ينقل في 18468)؛ Companion/ProgressBar غلافان يرثان سورسهما
 * وStrip enum سورس حقيقي بنفس الاسم الكامل وترتيب FAILED/AUTH
 * (يُdex صراحة في خطوة d8، نمط WalletPage$Period). */
public class HomeOverlay {
    public static final int SHEET_APPROX = 0xbe;
    public static final Companion Companion = new Companion(null);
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
    public void setStateStrip(Strip strip, String text, String action, Function0 fn) {}
    public void setCapsuleError() {}
    public Integer bellCentreX() { return null; }
    public View bellBadgeForShots$app_release() { return null; }
    public void setBellBadge(String text) {}
    public int topInsetPx() { return 0; }
    // وارد داخليات 18468 بتوقيعات smali حرفيًا (تجميع فقط)
    public final Function0 getOnBellClick() { return null; }
    public final Function0 getOnBreakEndClick() { return null; }
    public final Function0 getOnBreakStartClick() { return null; }
    public final Function1 getOnCallClick() { return null; }
    public final Function0 getOnDeliverClick() { return null; }
    public final Function0 getOnEndShift() { return null; }
    public final Function0 getOnMenuClick() { return null; }
    public final Function1 getOnPeekCall() { return null; }
    public final Function1 getOnPeekNumber() { return null; }
    public final Function1 getOnPeekRow() { return null; }
    public final Function1 getOnPeekWhatsApp() { return null; }
    public final Function0 getOnRefreshClick() { return null; }
    public final Function0 getOnShareClick() { return null; }
    public final Function0 getOnStartNavClick() { return null; }
    public final Function0 getOnStartWork() { return null; }
    public final Function0 getOnSupportClick() { return null; }
    public final void closePeek() {}
    public final MapSheet.State sheetState() { return null; }
    public final void renderShiftNow() {}
    public boolean postDelayed(Runnable action, long delayMillis) {
        return false;
    }
    public static final void access$placeLocate(HomeOverlay self) {}
    public static final void access$updateLocate(HomeOverlay self) {}
    public static final MapSheet access$getSheet$p(HomeOverlay self) {
        return null;
    }
    public static final OrdersPeek access$getPeek$p(HomeOverlay self) {
        return null;
    }
    public static void $r8$lambda$lC0Tu3dVotxZfbKzOtSETGUdMx8(
            Strip strip, String text, Function0 onAction, View view) {}
    public static void $r8$lambda$cObVgxCNAd0vguaZR_I410vJYa4(View view) {}
    public static void $r8$lambda$zIPnDQNIXkSmOIWbNXGe57eoeNw(
            HomeOverlay self) {}
    public static void $r8$lambda$Wmw3jrptAAqi6CmTIICXUUfotCE(
            HomeOverlay self) {}
    public static void $r8$lambda$6xxi_WMsjqpYuiRaMrz1XVkOM3E(
            HomeOverlay self, View view) {}
    public static void $r8$lambda$CGM_y6W92kSdpzR_gglESMHt6Uo(
            HomeOverlay self, View view) {}
    public static void $r8$lambda$6hbZoekHZN4BURZvXy3fkvQUiqU(
            HomeOverlay self, View view, int left, int top, int right,
            int bottom, int oldLeft, int oldTop, int oldRight,
            int oldBottom) {}
    public static void $r8$lambda$oIRKqOp5NimPGGwJqZGpbFQzI5E(
            Function0 fn, View view) {}
}
