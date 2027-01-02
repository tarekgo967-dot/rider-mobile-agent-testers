package dev.togo.rider.offlinemap;
import android.content.Context;
/** Stub تجميع فقط: الغلاف الحقيقي smali يرث MapSheetSource
 * (18471) ويحتفظ بـCompanion/clinit وكونستركتور و7 لامبدات
 * $r8 ذات شرطة؛ State enum حقيقي بنفس الاسم الكامل وترتيب
 * smali (يُdex صراحة) والداخليات غلافات ترث سورسات 18470.
 * $r8/access$dp المخفية بعدادات اختبار 18470 تجميع فقط:
 * استدعاءات اللامبدات في classes5 تحل في dex للسورس الموروث. */
public final class MapSheet
        extends dev.togo.rider.source18419.MapSheetSource {
    public static int r8Calls;
    public static MapSheet r8LastSheet;
    public static android.view.View r8LastView;
    public static String r8LastString;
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
    public static void $r8$lambda$RcMhRHjZgWddPTk8ZF6n7XxW89o(MapSheet sheet, android.view.View view) {
        r8Calls++; r8LastSheet = sheet; r8LastView = view;
    }
    public static void $r8$lambda$a26_sC_h7IuMmv_gPqDSAKyuW_E(MapSheet sheet, android.view.View view) {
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
    public static void $r8$lambda$ceZuFRkIlk8qkzGAdYcJHy4teWE(MapSheet sheet, android.view.View view) {
        r8Calls++; r8LastSheet = sheet; r8LastView = view;
    }
    public static void $r8$lambda$kXeqcfUYu1GPZ13r1WByOWoPPi8(MapSheet sheet, android.view.View view) {
        r8Calls++; r8LastSheet = sheet; r8LastView = view;
    }
    public MapSheet(Context context) { super(context); }
    // 18482 stub تجميع: $r8/access$ بتوقيعات smali
    public static void access$r8$lambda$dFkY4w_Z2QEfpYNbF_7K0xnW9uk(dev.togo.rider.offlinemap.MapSheet a0, android.view.View a1) {  }
    public static void access$r8$lambda$vlndvR_4GriLnVZj9__KeToKI9U(dev.togo.rider.offlinemap.MapSheet a0, android.view.View a1) {  }
    public static void access$r8$lambda$itXfU_jXhiorid_S7wnmzvBfNKU(dev.togo.rider.offlinemap.MapSheet a0, android.view.View a1) {  }
    public static void access$r8$lambda$3lE7_9r_pNU0_tuRUoDOZnlWEQc(dev.togo.rider.offlinemap.MapSheet a0, android.view.View a1) {  }
    public static void access$r8$lambda$Xp_c4NvO7J5_lr1KdGItfuTlwHg(kotlin.jvm.functions.Function0 a0, android.view.View a1) {  }
    public static void access$r8$lambda$MfJrrLDQVcGJEu9ruQfe_rZOhn0(dev.togo.rider.offlinemap.MapSheet a0, android.view.View a1) {  }
    public static void access$r8$lambda$qM__fatRwubgy0qvmQnF_0tQoQA(dev.togo.rider.offlinemap.MapSheet a0, android.animation.ValueAnimator a1) {  }
}
