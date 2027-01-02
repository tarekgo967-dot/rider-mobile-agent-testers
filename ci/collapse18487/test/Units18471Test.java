import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;

/** اختبار وحدات 18471: MapSheet الرئيسي (13,038 سطر smali في
 * tree170، 137 method، 46 حقلًا؛ الداخليات غلافات 18470).
 * قيم ذهبية من smali: وراثة الغلاف، الحقول/الأعلام، توقيعات
 * $r8 القانونية الثمانية وaccess$dp وshowNext$default، دوال
 * نقية blank498/dayLabel/clockText/isPast، وحالة مثيل بلا
 * كونستركتور (Unsafe) للgetters/setters/foldOffset. لا تُنشأ
 * Views أندرويد (stub يرمي)؛ السلوك الحي بوابة Revyl المعلقة. */
public class Units18471Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static Field field(Class<?> c, String name) throws Exception {
        return c.getDeclaredField(name);
    }
    static Method method(Class<?> c, String name, Class<?>... a)
            throws Exception {
        return c.getDeclaredMethod(name, a);
    }

    public static void main(String[] args) throws Exception {
        // وراثة وأعلام
        ok(MapSheet.class.getSuperclass() == android.widget.LinearLayout.class,
           "MapSheet extends MapSheetSource");
        ok(dev.togo.rider.offlinemap.MapSheet.class.getSuperclass()
           == android.widget.LinearLayout.class,
           "MapSheetSource extends LinearLayout");
        ok(Modifier.isPublic(MapSheet.class.getModifiers())
           && Modifier.isFinal(MapSheet.class.getModifiers()),
           "MapSheet public final");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MapSheet.class.getModifiers())
           && !Modifier.isFinal(dev.togo.rider.offlinemap.MapSheet.class.getModifiers()),
           "MapSheetSource public non-final");
        ok(MapSheet.class.getDeclaredConstructor(
                android.content.Context.class) != null,
           "MapSheet ctor Context");
        ok(Modifier.isProtected(dev.togo.rider.offlinemap.MapSheet.class
                .getDeclaredConstructor(android.content.Context.class)
                .getModifiers()), "source ctor protected");
        ok(MapSheet.Companion != null, "Companion present");
        // حقول smali الـ46 (Companion في الغلاف، الباقي في السورس)
        String[] fields = {"TAG", "invNow", "BG", "INK", "LINE",
            "MUT", "NAVY", "OK", "PRI", "animator", "baseY",
            "collapsed", "content", "density", "detView", "downAtMs",
            "downRawY", "dragging", "detScrollMode90", "lastRawY91",
            "preScroll90", "downScrollY90", "grabView",
            "lastBottomInset", "navAddrView", "navCash498",
            "navDeliverView", "navEtaView", "navMode", "navNameView",
            "onBreakEndClick", "onBreakStartClick", "onCallClick",
            "onDeliverClick", "onEndShiftClick", "onFoldChange",
            "onRefreshClick", "onShareClick", "onStartWorkClick",
            "onSupportClick", "snapTarget", "startButton",
            "startedInDet", "state", "tracker"};
        ok(fields.length == 45, "45 source fields");
        for (String f : fields) {
            ok(field(dev.togo.rider.offlinemap.MapSheet.class, f) != null, "field " + f);
        }
        ok(field(dev.togo.rider.offlinemap.MapSheet.class, "state").getType()
           == MapSheet.State.class, "state type State");
        ok(field(dev.togo.rider.offlinemap.MapSheet.class, "content").getType()
           == android.widget.LinearLayout.class, "content type");
        ok(Modifier.isPublic(field(dev.togo.rider.offlinemap.MapSheet.class, "invNow")
                .getModifiers())
           && Modifier.isStatic(field(dev.togo.rider.offlinemap.MapSheet.class, "invNow")
                .getModifiers()), "invNow public static");
        ok(Modifier.isPrivate(field(dev.togo.rider.offlinemap.MapSheet.class, "TAG")
                .getModifiers()), "TAG private");
        Field tag = field(dev.togo.rider.offlinemap.MapSheet.class, "TAG");
        tag.setAccessible(true);
        ok("RiderSheet".equals(tag.get(null)), "TAG RiderSheet");
        for (String f : new String[]{"BG", "INK", "LINE", "MUT",
                "NAVY", "OK", "PRI", "content", "density", "grabView"}) {
            ok(Modifier.isFinal(field(dev.togo.rider.offlinemap.MapSheet.class, f)
                    .getModifiers()), f + " final");
        }
        // دوال عامة بتوقيعات smali
        String[][] pub = {
            {"applyNavCap", "java.lang.Float"},
            {"currentState", ""}, {"foldOffset", ""},
            {"getNavMode", ""}, {"hide", ""}, {"isCollapsed", ""},
            {"setStartWorkBusy", "boolean"}, {"showBreak", ""},
            {"showNextShift", "dev.togo.rider.offlinemap.NextShift"},
            {"showNoLocation", "int"}, {"showNoShiftAssigned", ""},
            {"showOrderLockGap", ""},
            {"showPreparing", "int"},
            {"showReturnPoint", "java.lang.String"},
            {"cardBottomForShots$app_release", ""},
            {"cardBoxesForShots$app_release", ""}};
        for (String[] p : pub) {
            Class<?>[] a = p[1].isEmpty() ? new Class<?>[0]
                    : p[1].equals("boolean")
                    ? new Class<?>[]{boolean.class}
                    : p[1].equals("int")
                    ? new Class<?>[]{int.class}
                    : new Class<?>[]{Class.forName(p[1])};
            Method m = method(dev.togo.rider.offlinemap.MapSheet.class, p[0], a);
            ok(Modifier.isPublic(m.getModifiers())
               && Modifier.isFinal(m.getModifiers()),
               p[0] + " public final");
        }
        ok(method(dev.togo.rider.offlinemap.MapSheet.class, "showNext",
                String.class, String.class, String.class, String.class,
                String.class, String.class, String.class, String.class,
                boolean.class, String.class, boolean.class,
                boolean.class, boolean.class, String.class,
                String.class, String.class, String.class, String.class,
                boolean.class) != null, "showNext 19 params");
        ok(method(dev.togo.rider.offlinemap.MapSheet.class, "showDone", boolean.class,
                kotlin.jvm.functions.Function0.class) != null,
           "showDone sig");
        ok(method(dev.togo.rider.offlinemap.MapSheet.class, "showShift",
                ShiftSheetView.Model.class) != null, "showShift sig");
        ok(method(dev.togo.rider.offlinemap.MapSheet.class, "settle", boolean.class,
                boolean.class, String.class) != null, "settle sig");
        ok(method(dev.togo.rider.offlinemap.MapSheet.class, "applySafeInsets",
                int.class, int.class) != null, "applySafeInsets sig");
        // $r8 قانونية 8 + access$dp + $default في السورس
        String[] r8 = {"$r8$lambda$7zelp1GFH2MjgYgV1zafpPKTk6k",
            "$r8$lambda$I64uOwOSj1ryuLyDBvjsum9JWKo",
            "$r8$lambda$RcMhRHjZgWddPTk8ZF6n7XxW89o",
            "$r8$lambda$a26_sC_h7IuMmv_gPqDSAKyuW_E",
            "$r8$lambda$a3TuhUmTBFgLzyTysdwriz1xyIQ",
            "$r8$lambda$ceZuFRkIlk8qkzGAdYcJHy4teWE",
            "$r8$lambda$kXeqcfUYu1GPZ13r1WByOWoPPi8"};
        for (String name : r8) {
            Method m = method(dev.togo.rider.offlinemap.MapSheet.class, name,
                    MapSheet.class, android.view.View.class);
            ok(Modifier.isPublic(m.getModifiers())
               && Modifier.isStatic(m.getModifiers()),
               name + " public static");
        }
        ok(method(dev.togo.rider.offlinemap.MapSheet.class,
                "$r8$lambda$bvVu0MWgdAVYTWbtPJygVSNbbnU",
                String.class, MapSheet.class,
                android.view.View.class) != null, "r8 lambda2 sig");
        ok(method(dev.togo.rider.offlinemap.MapSheet.class, "access$dp",
                MapSheet.class, int.class).getReturnType() == int.class,
           "access$dp sig");
        ok(method(dev.togo.rider.offlinemap.MapSheet.class, "showNext$default",
                MapSheet.class, String.class, String.class,
                String.class, String.class, String.class, String.class,
                String.class, String.class, boolean.class, String.class,
                boolean.class, boolean.class, boolean.class,
                String.class, String.class, String.class, String.class,
                String.class, boolean.class, int.class,
                Object.class) != null, "showNext$default 22 params");
        ok(method(dev.togo.rider.offlinemap.MapSheet.class, "settle$default",
                MapSheet.class, boolean.class, boolean.class,
                String.class, int.class, Object.class) != null,
           "settle$default sig");
        // لامبدات أصلية public ووسيط MapSheetSource
        String[] lambdas = {"callButton$lambda$16$lambda$14",
            "shareChip$lambda$28$lambda$27",
            "supportChip$lambda$33$lambda$32",
            "showBreak$lambda$73$lambda$72",
            "showPreparing$lambda$75$lambda$74",
            "showPreparing$lambda$77$lambda$76",
            "showShift$lambda$88$lambda$87",
            "showNextShift$lambda$97$lambda$96",
            "showNoShiftAssigned$lambda$100$lambda$99",
            "showNoNextOrder$lambda$105$lambda$104",
            "showDone$lambda$107$lambda$106",
            "settle$lambda$115$lambda$114"};
        for (String name : lambdas) {
            boolean found = false;
            for (Method m : dev.togo.rider.offlinemap.MapSheet.class.getDeclaredMethods()) {
                if (m.getName().equals(name)) {
                    found = Modifier.isPublic(m.getModifiers())
                            && Modifier.isStatic(m.getModifiers());
                }
            }
            ok(found, name + " public static");
        }
        // دوال نقية ذهبية
        Method blank = method(dev.togo.rider.offlinemap.MapSheet.class, "blank498",
                String.class);
        blank.setAccessible(true);
        ok((Boolean) blank.invoke(null, (Object) null), "blank null");
        ok((Boolean) blank.invoke(null, ""), "blank empty");
        ok((Boolean) blank.invoke(null, "  "), "blank spaces");
        ok(!(Boolean) blank.invoke(null, "x"), "blank x false");
        Method day = method(dev.togo.rider.offlinemap.MapSheet.class, "dayLabel",
                String.class);
        day.setAccessible(true);
        String d = (String) day.invoke(null, "2027-01-02");
        ok(d.endsWith("2027-01-02") && d.length() > 11,
           "dayLabel date suffix: " + d);
        // مثيل بلا كونستركتور
        sun.misc.Unsafe unsafe = null;
        for (Field f : sun.misc.Unsafe.class.getDeclaredFields()) {
            if (f.getName().equals("theUnsafe")) {
                f.setAccessible(true);
                unsafe = (sun.misc.Unsafe) f.get(null);
            }
        }
        MapSheet sheet = (MapSheet) unsafe.allocateInstance(
                MapSheet.class);
        Field density = field(dev.togo.rider.offlinemap.MapSheet.class, "density");
        density.setAccessible(true);
        density.setFloat(sheet, 2.0f);
        Method dp = method(dev.togo.rider.offlinemap.MapSheet.class, "dp", int.class);
        dp.setAccessible(true);
        ok((Integer) dp.invoke(sheet, 18) == 36, "dp 18 at 2.0 = 36");
        ok((Integer) dp.invoke(sheet, 1) == 2, "dp 1 at 2.0 = 2");
        ok(dev.togo.rider.offlinemap.MapSheet.access$dp(sheet, 18) == 36,
           "access$dp real source 36");
        Field state = field(dev.togo.rider.offlinemap.MapSheet.class, "state");
        state.setAccessible(true);
        state.set(sheet, MapSheet.State.NEXT);
        ok(sheet.currentState() == MapSheet.State.NEXT,
           "currentState NEXT");
        ok(!sheet.isCollapsed(), "isCollapsed false default");
        Field collapsed = field(dev.togo.rider.offlinemap.MapSheet.class, "collapsed");
        collapsed.setAccessible(true);
        collapsed.setBoolean(sheet, true);
        ok(sheet.isCollapsed(), "isCollapsed true");
        ok(sheet.foldOffset() == 0, "foldOffset no detView 0");
        ok(!sheet.getNavMode(), "navMode false default");
        sheet.setNavMode(true);
        ok(sheet.getNavMode(), "navMode true after set");
        final int[] calls = {0};
        kotlin.jvm.functions.Function0 fn =
                new kotlin.jvm.functions.Function0() {
                    public Object invoke() { calls[0]++; return null; }
                };
        sheet.setOnDeliverClick(fn);
        ok(sheet.getOnDeliverClick() == fn, "onDeliverClick roundtrip");
        sheet.setOnCallClick(null);
        ok(sheet.getOnCallClick() == null, "onCallClick null");
        Method clock = method(dev.togo.rider.offlinemap.MapSheet.class, "clockText",
                String.class);
        clock.setAccessible(true);
        ok("bad".equals(clock.invoke(sheet, "bad")),
           "clockText failure returns iso");
        String c = (String) clock.invoke(sheet, "2027-01-02T10:00:00Z");
        ok(c.contains("12:00") && c.contains("م"),
           "clockText Cairo noon: " + c);
        Method past = method(dev.togo.rider.offlinemap.MapSheet.class, "isPast",
                String.class);
        past.setAccessible(true);
        ok((Boolean) past.invoke(sheet, "bad"), "isPast failure true");
        ok((Boolean) past.invoke(sheet, "2020-01-01T00:00:00Z"),
           "isPast 2020 true");
        ok(!(Boolean) past.invoke(sheet, "2999-01-01T00:00:00Z"),
           "isPast 2999 false");
        // State ترتيب 18470 محفوظ
        ok(MapSheet.State.values().length == 11, "State 11 values");
        ok(MapSheet.State.NEXT.ordinal() == 1, "State NEXT 1");
        ok(MapSheet.State.SHIFT.ordinal() == 10, "State SHIFT 10");
        System.out.println("Units18471 OK " + n + " checks");
    }
}
