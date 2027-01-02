package dev.togo.rider.offlinemap;
import android.content.Context;
import android.widget.LinearLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
/** Stub تجميع فقط: الكلاس الحقيقي باقي smali (عملاق لاحق)؛
 * 18469 وارد HomeOverlay الرئيسي بتوقيعات smali حرفيًا. */
public class MapSheet extends LinearLayout {
    public static String invNow;
    public static int r8Calls;
    public static MapSheet r8LastSheet;
    public static android.view.View r8LastView;
    public static String r8LastString;
    /** 18470: enum حقيقي بنفس الاسم الكامل وترتيب smali
     * NONE/NEXT/BREAK/PREPARING/DONE/NO_NEXT_ORDER/NO_SHIFT/
     * NO_LOCATION/LOCK_GAP/RETURN_POINT/SHIFT (الترتيب الأبجدي
     * السابق في stub كان خطأ تجميع فقط)؛ يُdex صراحة في d8
     * وsmali محذوف بلا غلاف. */
    public enum State {
        NONE, NEXT, BREAK, PREPARING, DONE, NO_NEXT_ORDER, NO_SHIFT,
        NO_LOCATION, LOCK_GAP, RETURN_POINT, SHIFT;
        private static final kotlin.enums.EnumEntries $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
        public static kotlin.enums.EnumEntries getEntries() {
            return $ENTRIES;
        }
    }
    public static final Companion Companion = new Companion(null);
    public static final class Companion
            extends dev.togo.rider.source18419.MapSheetCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker m) {
            super();
        }
    }
    public static final class TrimTopText extends
            dev.togo.rider.source18419.MapSheetTrimTopTextSource {
        public TrimTopText(Context context) { super(context); }
    }
    public static final class PhoneClick extends
            dev.togo.rider.source18419.MapSheetPhoneClickSource {
        public PhoneClick(Context ctx, String num) { super(ctx, num); }
    }
    public static final class PhoneSpan extends
            dev.togo.rider.source18419.MapSheetPhoneSpanSource {
        public PhoneSpan(Context ctx, String num, boolean isPhone) {
            super(ctx, num, isPhone);
        }
    }
    public static final class NoteMovement extends
            dev.togo.rider.source18419.MapSheetNoteMovementSource {
        public NoteMovement() { super(); }
    }
    public static int access$dp(MapSheet sheet, int v) { return v * 2; }
    public static void $r8$lambda$7zelp1GFH2MjgYgV1zafpPKTk6k(MapSheet sheet, android.view.View view) {
        r8Calls++; r8LastSheet = sheet; r8LastView = view;
    }
    public static void $r8$lambda$I64uOwOSj1ryuLyDBvjsum9JWKo(MapSheet sheet, android.view.View view) {
        r8Calls++; r8LastSheet = sheet; r8LastView = view;
    }
    public static void $r8$lambda$kXeqcfUYu1GPZ13r1WByOWoPPi8(MapSheet sheet, android.view.View view) {
        r8Calls++; r8LastSheet = sheet; r8LastView = view;
    }
    public static void $r8$lambda$a26_sC_h7IuMmv_gPqDSAKyuW_E(MapSheet sheet, android.view.View view) {
        r8Calls++; r8LastSheet = sheet; r8LastView = view;
    }
    public static void $r8$lambda$RcMhRHjZgWddPTk8ZF6n7XxW89o(MapSheet sheet, android.view.View view) {
        r8Calls++; r8LastSheet = sheet; r8LastView = view;
    }
    public static void $r8$lambda$ceZuFRkIlk8qkzGAdYcJHy4teWE(MapSheet sheet, android.view.View view) {
        r8Calls++; r8LastSheet = sheet; r8LastView = view;
    }
    public static void $r8$lambda$a3TuhUmTBFgLzyTysdwriz1xyIQ(MapSheet sheet, android.view.View view) {
        r8Calls++; r8LastSheet = sheet; r8LastView = view;
    }
    public static void $r8$lambda$bvVu0MWgdAVYTWbtPJygVSNbbnU(
            String s, MapSheet sheet, android.view.View view) {
        r8Calls++; r8LastString = s; r8LastSheet = sheet;
        r8LastView = view;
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
