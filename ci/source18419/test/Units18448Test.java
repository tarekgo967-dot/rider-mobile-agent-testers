import dev.togo.rider.source18419.ShiftAlarmReceiverSource;
import dev.togo.rider.source18419.ShiftAlarmSource;
import dev.togo.rider.source18419.ShiftCardSource;
import dev.togo.rider.source18419.ShiftCountsCompanionSource;
import dev.togo.rider.source18419.ShiftGateSource;
import dev.togo.rider.source18419.ShiftSheetViewSource;
import dev.togo.rider.offlinemap.OrderRow;
import dev.togo.rider.offlinemap.ShiftAlarm;
import dev.togo.rider.offlinemap.ShiftAlarmReceiver;
import dev.togo.rider.offlinemap.ShiftCard;
import dev.togo.rider.offlinemap.ShiftCounts;
import dev.togo.rider.offlinemap.ShiftGate;
import dev.togo.rider.offlinemap.ShiftSheetView;
import dev.togo.rider.offlinemap.ShiftState;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/** اختبار وحدات 18448: عنقود Shift (ShiftCard+ShiftSheetView+
 * ShiftAlarm+Receiver+Gate+State+Counts$Companion+Phase).
 * قيم ذهبية من smali بمدخلات ثابتة؛ رسم الـView والمنبه فعليًا
 * لا يثبت هنا (بوابة Revyl). */
public class Units18448Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }
    static long cairo(int hour, int minute) {
        Calendar c = Calendar.getInstance(TimeZone.getTimeZone("Africa/Cairo"), Locale.US);
        c.set(2027, 0, 1, hour, minute, 0);
        c.set(Calendar.MILLISECOND, 0);
        return c.getTimeInMillis();
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات
        ok(ShiftCard.class.getSuperclass() == ShiftCardSource.class, "ShiftCard wrapper");
        ok(ShiftSheetView.class.getSuperclass() == ShiftSheetViewSource.class, "ShiftSheetView wrapper");
        ok(ShiftAlarm.class.getSuperclass() == ShiftAlarmSource.class, "ShiftAlarm wrapper");
        ok(ShiftAlarmReceiver.class.getSuperclass() == ShiftAlarmReceiverSource.class, "Receiver wrapper");
        ok(ShiftGate.class.getSuperclass() == ShiftGateSource.class, "ShiftGate wrapper");
        ok(ShiftCounts.Companion.class.getSuperclass() == ShiftCountsCompanionSource.class, "Counts Companion wrapper");
        ok(ShiftAlarm.INSTANCE != null && ShiftGate.INSTANCE != null && ShiftCounts.Companion != null, "INSTANCE/Companion fields");
        ok(Modifier.isPrivate(ShiftAlarm.class.getDeclaredConstructor().getModifiers()), "ShiftAlarm private ctor");
        ok(Modifier.isPrivate(ShiftGate.class.getDeclaredConstructor().getModifiers()), "ShiftGate private ctor");
        ok(Modifier.isPublic(ShiftAlarmReceiver.class.getDeclaredConstructor().getModifiers()), "Receiver public ctor");
        ok(Modifier.isPrivate(ShiftCounts.Companion.class.getDeclaredConstructor().getModifiers()), "Companion private ctor");

        // توقيعات مكشوفة حرفية
        ok(ShiftCard.class.getMethod("render", ShiftCard.Model.class) != null, "ShiftCard.render");
        ok(ShiftCard.class.getMethod("noPlan") != null
           && ShiftCard.class.getMethod("beforeStart", int.class, String.class, String.class, int.class) != null
           && ShiftCard.class.getMethod("lateUnstarted", int.class) != null
           && ShiftCard.class.getMethod("inWindow", String.class) != null
           && ShiftCard.class.getMethod("inWindowWithOrders", String.class, java.util.List.class, int.class) != null
           && ShiftCard.class.getMethod("lateAssignment", String.class) != null
           && ShiftCard.class.getMethod("prepUnknown", String.class) != null
           && ShiftCard.class.getMethod("extensionPending", String.class) != null
           && ShiftCard.class.getMethod("extensionApproved", String.class) != null
           && ShiftCard.class.getMethod("extensionRejected", String.class) != null
           && ShiftCard.class.getMethod("startText", int.class, String.class) != null, "ShiftCard sigs");
        ok(ShiftSheetView.class.getMethod("render", ShiftSheetView.Model.class) != null
           && ShiftSheetView.class.getMethod("tick") != null
           && ShiftSheetView.class.getMethod("hide") != null
           && ShiftSheetView.class.getMethod("specHeight").getReturnType() == int.class
           && ShiftSheetView.class.getMethod("getOnStartWorkClick") != null
           && ShiftSheetView.class.getMethod("setOnStartWorkClick", Function0.class) != null, "ShiftSheetView sigs");
        ok(ShiftAlarm.class.getMethod("apply", android.content.Context.class,
               dev.togo.rider.offlinemap.ShiftAlarmPlan.Plan.class, String.class).getReturnType() == int.class
           && ShiftAlarm.class.getMethod("canNotify", android.content.Context.class).getReturnType() == boolean.class
           && ShiftAlarm.class.getMethod("cancelAll", android.content.Context.class, String.class) != null
           && ShiftAlarm.class.getMethod("ensureChannel", android.content.Context.class) != null
           && ShiftAlarm.class.getMethod("ensureExactPermission", android.app.Activity.class) != null
           && ShiftAlarm.class.getMethod("fromState", android.content.Context.class, org.json.JSONObject.class, String.class) != null
           && ShiftAlarm.class.getMethod("scheduleTest", android.content.Context.class, String.class) != null, "ShiftAlarm sigs");
        ok(ShiftAlarmReceiver.class.getMethod("onReceive", android.content.Context.class, android.content.Intent.class) != null
           && ShiftAlarmReceiver.class.getMethod("onReceive$orig111", android.content.Context.class, android.content.Intent.class) != null, "Receiver sigs");
        ok(ShiftGate.class.getMethod("blocked", long.class, String.class, boolean.class, boolean.class).getReturnType() == boolean.class
           && ShiftGate.class.getMethod("cairoMinutes", long.class).getReturnType() == int.class
           && ShiftGate.class.getMethod("message", String.class) != null
           && ShiftGate.class.getMethod("shiftMinutes", String.class).getReturnType() == int.class
           && ShiftGate.class.getMethod("startText", android.content.Context.class) != null
           && ShiftGate.class.getMethod("storeStart", android.content.Context.class, String.class) != null, "ShiftGate sigs");
        ok(ShiftCounts.Companion.class.getMethod("of", java.util.List.class).getReturnType() == ShiftCounts.class, "Counts.of sig");

        // ثوابت مكشوفة
        eq(ShiftAlarm.ACTION_FIRE, "dev.togo.rider.offlinemap.SHIFT_ALARM", "ACTION_FIRE");
        eq(ShiftAlarmSource.ACTION_FIRE, ShiftAlarm.ACTION_FIRE, "ACTION_FIRE source same");
        eq(ShiftAlarm.CHANNEL_ID, "shift2", "CHANNEL_ID");
        eq(ShiftGate.DEFAULT_START, "10:00", "DEFAULT_START");
        eq(ShiftGateSource.DEFAULT_START, "10:00", "DEFAULT_START source");

        // enums: ترتيب وordinal وentries
        eq(Arrays.toString(ShiftState.values()), "[NEXT, ACTIVE, BREAK, BLOCKED, NONE]", "ShiftState order");
        ok(ShiftState.NEXT.ordinal() == 0 && ShiftState.NONE.ordinal() == 4, "ShiftState ordinals");
        ok(ShiftState.getEntries().size() == 5 && ShiftState.getEntries().get(1) == ShiftState.ACTIVE, "ShiftState entries");
        ok(ShiftState.valueOf("BREAK") == ShiftState.BREAK, "ShiftState valueOf");
        eq(Arrays.toString(ShiftSheetView.Phase.values()), "[BEFORE, LATE, RUNNING]", "Phase order");
        ok(ShiftSheetView.Phase.BEFORE.ordinal() == 0 && ShiftSheetView.Phase.RUNNING.ordinal() == 2, "Phase ordinals");
        ok(ShiftSheetView.Phase.getEntries().size() == 3, "Phase entries");

        // ShiftGate الذهبية
        ShiftGate gate = ShiftGate.INSTANCE;
        ok(gate.shiftMinutes(null) == 600, "shiftMinutes null");
        ok(gate.shiftMinutes("") == 600, "shiftMinutes empty");
        ok(gate.shiftMinutes("   ") == 600, "shiftMinutes blank");
        ok(gate.shiftMinutes("10:00") == 600, "shiftMinutes 10:00");
        ok(gate.shiftMinutes("09:30") == 570, "shiftMinutes 09:30");
        ok(gate.shiftMinutes("23:59") == 1439, "shiftMinutes 23:59");
        ok(gate.shiftMinutes("7") == 420, "shiftMinutes hour only");
        ok(gate.shiftMinutes("x:y") == 600, "shiftMinutes bad parts defaults");
        ok(gate.shiftMinutes(":45") == 645, "shiftMinutes empty hour default 10");
        eq(gate.message(null), "لا يمكن بدء العمل قبل بداية المناوبة الساعة 10:00", "message null");
        eq(gate.message(""), "لا يمكن بدء العمل قبل بداية المناوبة الساعة 10:00", "message empty");
        eq(gate.message("09:30"), "لا يمكن بدء العمل قبل بداية المناوبة الساعة 09:30", "message 09:30");
        ok(gate.cairoMinutes(cairo(0, 0)) == 0, "cairoMinutes midnight");
        ok(gate.cairoMinutes(cairo(9, 30)) == 570, "cairoMinutes 09:30");
        ok(gate.cairoMinutes(cairo(23, 59)) == 1439, "cairoMinutes 23:59");
        ok(gate.blocked(cairo(9, 59), "10:00", false, false), "blocked before start");
        ok(!gate.blocked(cairo(10, 0), "10:00", false, false), "not blocked at start");
        ok(!gate.blocked(cairo(11, 0), "10:00", false, false), "not blocked after start");
        ok(!gate.blocked(cairo(9, 0), "10:00", true, false), "adminWork not blocked");
        ok(!gate.blocked(cairo(9, 0), "10:00", false, true), "alreadyWorking not blocked");
        ok(!gate.blocked(cairo(9, 0), null, false, false), "null start not blocked");
        ok(!gate.blocked(cairo(9, 0), "  ", false, false), "blank start not blocked");
        ok(!gate.blocked(cairo(9, 0), "9:00", false, false), "bad format not blocked");
        ok(gate.blocked(cairo(9, 0), "09:30", false, false), "blocked 09:30 start");

        // ShiftCounts.Companion.of الذهبية
        ShiftCounts c1 = ShiftCounts.Companion.of(Arrays.asList(
            new OrderRow(true, true), new OrderRow(true, false),
            new OrderRow(false, true), new OrderRow(false, false)));
        ok(c1.getDoneToday() == 2 && c1.getActiveInShift() == 1, "counts mixed");
        ShiftCounts c2 = ShiftCounts.Companion.of(Collections.emptyList());
        ok(c2.getDoneToday() == 0 && c2.getActiveInShift() == 0, "counts empty");
        ShiftCounts c3 = ShiftCounts.Companion.of(Arrays.asList(
            new OrderRow(false, true), new OrderRow(false, true)));
        ok(c3.getDoneToday() == 0 && c3.getActiveInShift() == 2, "counts active only");

        // ShiftCard startText/minutesWord الذهبية (بلا Context)
        sun.misc.Unsafe unsafe = null;
        for (Field f : sun.misc.Unsafe.class.getDeclaredFields()) {
            if (f.getName().equals("theUnsafe")) { f.setAccessible(true); unsafe = (sun.misc.Unsafe) f.get(null); }
        }
        ShiftCardSource card = (ShiftCardSource) unsafe.allocateInstance(ShiftCardSource.class);
        Method mw = ShiftCardSource.class.getDeclaredMethod("minutesWord", int.class);
        mw.setAccessible(true);
        eq(mw.invoke(card, 1), "دقيقة", "minutesWord 1");
        eq(mw.invoke(card, 2), "دقيقتين", "minutesWord 2");
        eq(mw.invoke(card, 5), "5 دقائق", "minutesWord 5");
        eq(mw.invoke(card, 10), "10 دقائق", "minutesWord 10");
        eq(mw.invoke(card, 11), "11 دقيقة", "minutesWord 11");
        eq(mw.invoke(card, 59), "59 دقيقة", "minutesWord 59");
        eq(card.startText(0, "10:00"), "تبدأ المناوبة الآن", "startText 0");
        eq(card.startText(-5, "10:00"), "تبدأ المناوبة الآن", "startText negative");
        eq(card.startText(1, "10:00"), "تبدأ المناوبة بعد دقيقة", "startText 1");
        eq(card.startText(45, "10:00"), "تبدأ المناوبة بعد 45 دقيقة", "startText 45");
        eq(card.startText(60, "10:00"), "تبدأ المناوبة بعد ساعة", "startText 60");
        eq(card.startText(61, "10:00"), "تبدأ المناوبة بعد ساعة ودقيقة", "startText 61");
        eq(card.startText(90, "10:00"), "تبدأ المناوبة بعد ساعة و30 دقيقة", "startText 90");
        eq(card.startText(119, "10:00"), "تبدأ المناوبة بعد ساعة و59 دقيقة", "startText 119");
        eq(card.startText(120, "10:00"), "تبدأ المناوبة الساعة 10:00", "startText 120");
        eq(card.startText(180, "10:00"), "تبدأ المناوبة الساعة 10:00", "startText 180");

        // ماسكات Model/Badge الـsynthetic
        ShiftCard.Model m1 = new ShiftCard.Model("t", 0, null, null, null, null, false, 60, null);
        eq(m1.getFooter(), "يعمل المنبّه والتطبيق مفتوح فقط.", "Model mask60 footer default");
        ok(m1.getSubtitle() == null && m1.getBadge() == null && m1.getOrders() == null, "Model mask60 nulls");
        ShiftCard.Model m2 = new ShiftCard.Model("t", 0, "s", null, null, "f", true, 0, null);
        ok(m2.getTitleColor() == 0 && "s".equals(m2.getSubtitle()) && "f".equals(m2.getFooter()) && m2.getCentred(), "Model mask0 keeps");
        ShiftCard.Model m3 = new ShiftCard.Model("t", 0, null, null, null, null, false, 122, null);
        ok(m3.getTitleColor() == -15656921, "Model mask122 titleColor default");
        ShiftCard.Badge b1 = new ShiftCard.Badge("x", 1, 2, 3, true, 16, null);
        ok(!b1.getPill(), "Badge mask16 pill default false");
        ShiftCard.Badge b2 = new ShiftCard.Badge("x", 1, 2, 3, true);
        ok(b2.getPill() && b2.getBg() == 1 && b2.getFg() == 2 && b2.getBorder() == 3, "Badge fields");

        // لامبدا زر بدء العمل تفوّض للفعل
        ShiftSheetViewSource sheet = (ShiftSheetViewSource) unsafe.allocateInstance(ShiftSheetViewSource.class);
        final boolean[] hit = {false};
        sheet.setOnStartWorkClick(new Function0() {
            public Object invoke() { hit[0] = true; return Unit.INSTANCE; }
        });
        ok(sheet.getOnStartWorkClick() != null, "onStartWorkClick set");
        ShiftSheetViewSource.startButton$lambda$7$lambda$6(sheet, null);
        ok(hit[0], "startButton lambda invokes action");
        sheet.setOnStartWorkClick(null);
        ShiftSheetViewSource.startButton$lambda$7$lambda$6(sheet, null);
        ok(true, "startButton lambda null action safe");

        System.out.println("Units18448Test OK " + n + " checks");
    }
}
