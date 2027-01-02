package dev.togo.rider.offlinemap;
import android.content.Context;
import android.widget.LinearLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
/** Stub تجميع فقط: الكلاس الحقيقي باقي smali (عملاق لاحق)؛
 * 18469 وارد HomeOverlay الرئيسي بتوقيعات smali حرفيًا. */
public class MapSheet extends LinearLayout {
    public static String invNow;
    public enum State {
        BREAK, DONE, LOCK_GAP, NEXT, NONE, NO_LOCATION, NO_NEXT_ORDER,
        NO_SHIFT, PREPARING, RETURN_POINT, SHIFT
    }
    public MapSheet(Context context) { super(context); }
    public final boolean isCollapsed() { return false; }
    public final int foldOffset() { return 0; }
    public final State currentState() { return State.NONE; }
    public final String cardBoxesForShots$app_release() { return ""; }
    public final void applyNavCap(Float floorPx) {}
    public final void applySafeInsets(int bottom, int side) {}
    public final void hide() {}
    public final void setNavMode(boolean on) {}
    public final void setStartWorkBusy(boolean busy) {}
    public final void settle(boolean a, boolean b, String source) {}
    public final void showBreak() {}
    public final void showDone(boolean z, Function0 fn) {}
    public final void showNextShift(NextShift model) {}
    public final void showNoLocation(int left) {}
    public final void showNoNextOrder(boolean gate, Function0 fn) {}
    public final void showNoShiftAssigned() {}
    public final void showOrderLockGap() {}
    public final void showPreparing(int count) {}
    public final void showReturnPoint(String eta) {}
    public final void showShift(ShiftSheetView.Model model) {}
    public final void setOnBreakEndClick(Function0 fn) {}
    public final void setOnBreakStartClick(Function0 fn) {}
    public final void setOnCallClick(Function1 fn) {}
    public final void setOnDeliverClick(Function0 fn) {}
    public final void setOnEndShiftClick(Function0 fn) {}
    public final void setOnFoldChange(Function0 fn) {}
    public final void setOnRefreshClick(Function0 fn) {}
    public final void setOnShareClick(Function0 fn) {}
    public final void setOnStartWorkClick(Function0 fn) {}
    public final void setOnSupportClick(Function0 fn) {}
    public static void showNext$default(MapSheet sheet, String name,
            String eta, String phone, String address, String building,
            String apartment, String invoice, String dueText, boolean cash,
            String orderDetails, boolean near, boolean busy,
            boolean pickup, String holdStatus, String waitUntil,
            String waitReason, String notBefore, String adminNote,
            boolean z, int mask, Object marker) {}
}
