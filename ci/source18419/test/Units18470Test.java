import dev.togo.rider.offlinemap.MapSheet;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda1;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda10;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda11;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda12;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda13;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda14;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda2;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda3;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda4;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda5;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda6;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda7;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda8;
import dev.togo.rider.offlinemap.MapSheet$$ExternalSyntheticLambda9;
import dev.togo.rider.offlinemap.MapSheet$showNext$detScroll$1$2;
import dev.togo.rider.offlinemap.MapSheet$snapToLineBoundary$$inlined$sortedBy$1;
import dev.togo.rider.offlinemap.MapSheet$snapToLineBoundary$3;
import dev.togo.rider.source18419.MapSheetCompanionSource;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda0Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda10Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda11Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda12Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda13Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda14Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda1Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda2Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda3Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda4Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda5Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda6Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda7Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda8Source;
import dev.togo.rider.source18419.MapSheetExternalSyntheticLambda9Source;
import dev.togo.rider.source18419.MapSheetNoteMovementSource;
import dev.togo.rider.source18419.MapSheetPhoneClickSource;
import dev.togo.rider.source18419.MapSheetPhoneSpanSource;
import dev.togo.rider.source18419.MapSheetShowNextDetScroll12Source;
import dev.togo.rider.source18419.MapSheetSnapToLineBoundary3Source;
import dev.togo.rider.source18419.MapSheetSnapToLineBoundaryInlinedSortedBy1Source;
import dev.togo.rider.source18419.MapSheetTrimTopTextSource;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;

/** اختبار وحدات 18470: داخليات MapSheet ‏24 (خام 1,651 سطر
 * smali في tree169؛ الرئيسي 13,038 باقي smali لا يُلمس).
 * قيم ذهبية من smali: وراثة 23 غلافًا، ترتيب State الأحد
 * عشر، تفويض 8 لامبدات $r8 قانونية، 7 ذات شرطة جسمها في
 * الغلاف، مفتاح snap «a-b/B»، مقارن sortedBy على [0]،
 * أعلام الحقول/الدوال. لا تُنشأ Views أندرويد (stub يرمي)؛
 * السلوك الحي بوابة Revyl. */
public class Units18470Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static Field field(Class<?> c, String name) throws Exception {
        return c.getDeclaredField(name);
    }

    public static void main(String[] args) throws Exception {
        Class<?>[][] pairs = {
            {MapSheet$$ExternalSyntheticLambda0.class, MapSheetExternalSyntheticLambda0Source.class},
            {MapSheet$$ExternalSyntheticLambda1.class, MapSheetExternalSyntheticLambda1Source.class},
            {MapSheet$$ExternalSyntheticLambda2.class, MapSheetExternalSyntheticLambda2Source.class},
            {MapSheet$$ExternalSyntheticLambda3.class, MapSheetExternalSyntheticLambda3Source.class},
            {MapSheet$$ExternalSyntheticLambda4.class, MapSheetExternalSyntheticLambda4Source.class},
            {MapSheet$$ExternalSyntheticLambda5.class, MapSheetExternalSyntheticLambda5Source.class},
            {MapSheet$$ExternalSyntheticLambda6.class, MapSheetExternalSyntheticLambda6Source.class},
            {MapSheet$$ExternalSyntheticLambda7.class, MapSheetExternalSyntheticLambda7Source.class},
            {MapSheet$$ExternalSyntheticLambda8.class, MapSheetExternalSyntheticLambda8Source.class},
            {MapSheet$$ExternalSyntheticLambda9.class, MapSheetExternalSyntheticLambda9Source.class},
            {MapSheet$$ExternalSyntheticLambda10.class, MapSheetExternalSyntheticLambda10Source.class},
            {MapSheet$$ExternalSyntheticLambda11.class, MapSheetExternalSyntheticLambda11Source.class},
            {MapSheet$$ExternalSyntheticLambda12.class, MapSheetExternalSyntheticLambda12Source.class},
            {MapSheet$$ExternalSyntheticLambda13.class, MapSheetExternalSyntheticLambda13Source.class},
            {MapSheet$$ExternalSyntheticLambda14.class, MapSheetExternalSyntheticLambda14Source.class},
            {MapSheet.Companion.class, MapSheetCompanionSource.class},
            {MapSheet.TrimTopText.class, MapSheetTrimTopTextSource.class},
            {MapSheet.PhoneClick.class, MapSheetPhoneClickSource.class},
            {MapSheet.PhoneSpan.class, MapSheetPhoneSpanSource.class},
            {MapSheet.NoteMovement.class, MapSheetNoteMovementSource.class},
            {MapSheet$showNext$detScroll$1$2.class, MapSheetShowNextDetScroll12Source.class},
            {MapSheet$snapToLineBoundary$3.class, MapSheetSnapToLineBoundary3Source.class},
            {MapSheet$snapToLineBoundary$$inlined$sortedBy$1.class, MapSheetSnapToLineBoundaryInlinedSortedBy1Source.class},
        };
        ok(pairs.length == 23, "23 wrappers");
        for (Class<?>[] p : pairs) {
            ok(p[0].getSuperclass() == p[1],
               p[0].getSimpleName() + " extends source");
            ok(Modifier.isPublic(p[0].getModifiers())
               && Modifier.isFinal(p[0].getModifiers()),
               p[0].getSimpleName() + " public final");
            ok(Modifier.isPublic(p[1].getModifiers()),
               p[1].getSimpleName() + " source public");
        }
        // State enum: ترتيب smali حرفيًا
        ok(MapSheet.State.NONE.ordinal() == 0, "State NONE 0");
        ok(MapSheet.State.NEXT.ordinal() == 1, "State NEXT 1");
        ok(MapSheet.State.BREAK.ordinal() == 2, "State BREAK 2");
        ok(MapSheet.State.PREPARING.ordinal() == 3, "State PREPARING 3");
        ok(MapSheet.State.DONE.ordinal() == 4, "State DONE 4");
        ok(MapSheet.State.NO_NEXT_ORDER.ordinal() == 5, "State NO_NEXT_ORDER 5");
        ok(MapSheet.State.NO_SHIFT.ordinal() == 6, "State NO_SHIFT 6");
        ok(MapSheet.State.NO_LOCATION.ordinal() == 7, "State NO_LOCATION 7");
        ok(MapSheet.State.LOCK_GAP.ordinal() == 8, "State LOCK_GAP 8");
        ok(MapSheet.State.RETURN_POINT.ordinal() == 9, "State RETURN_POINT 9");
        ok(MapSheet.State.SHIFT.ordinal() == 10, "State SHIFT 10");
        ok(MapSheet.State.values().length == 11, "State 11 values");
        ok(MapSheet.State.valueOf("LOCK_GAP")
           == MapSheet.State.LOCK_GAP, "State valueOf");
        ok(MapSheet.State.getEntries().size() == 11,
           "State getEntries size");
        ok(MapSheet.State.getEntries().get(0) == MapSheet.State.NONE,
           "State entries[0] NONE");
        ok(MapSheet.State.getEntries().get(10) == MapSheet.State.SHIFT,
           "State entries[10] SHIFT");
        ok(MapSheet.State.class.isEnum(), "State is enum");
        // Companion: كونستركتوران كما الأصل
        ok(MapSheet.Companion.class.getDeclaredConstructors().length == 2,
           "Companion 2 ctors");
        ok(Modifier.isPrivate(MapSheet.Companion.class
                .getDeclaredConstructor().getModifiers()),
           "Companion private ctor");
        ok(new MapSheet.Companion(null) != null, "Companion marker ctor");
        ok(MapSheet.Companion != null, "Companion instance present");
        // لامبدات قانونية: تفويض $r8
        MapSheet.r8Calls = 0;
        new MapSheet$$ExternalSyntheticLambda1(null).onClick(null);
        ok(MapSheet.r8Calls == 1, "lambda1 delegates $r8");
        MapSheet.r8Calls = 0;
        new MapSheet$$ExternalSyntheticLambda3(null).onClick(null);
        ok(MapSheet.r8Calls == 1, "lambda3 delegates $r8");
        MapSheet.r8Calls = 0;
        new MapSheet$$ExternalSyntheticLambda4(null).onClick(null);
        ok(MapSheet.r8Calls == 1, "lambda4 delegates $r8");
        MapSheet.r8Calls = 0;
        new MapSheet$$ExternalSyntheticLambda5(null).onClick(null);
        ok(MapSheet.r8Calls == 1, "lambda5 delegates $r8");
        MapSheet.r8Calls = 0;
        new MapSheet$$ExternalSyntheticLambda10(null).onClick(null);
        ok(MapSheet.r8Calls == 1, "lambda10 delegates $r8");
        MapSheet.r8Calls = 0;
        new MapSheet$$ExternalSyntheticLambda12(null).onClick(null);
        ok(MapSheet.r8Calls == 1, "lambda12 delegates $r8");
        MapSheet.r8Calls = 0;
        new MapSheet$$ExternalSyntheticLambda13(null).onClick(null);
        ok(MapSheet.r8Calls == 1, "lambda13 delegates $r8");
        MapSheet.r8Calls = 0;
        MapSheet$$ExternalSyntheticLambda2 l2 =
                new MapSheet$$ExternalSyntheticLambda2("0123", null);
        l2.onClick(null);
        ok(MapSheet.r8Calls == 1
           && "0123".equals(MapSheet.r8LastString),
           "lambda2 delegates with f$0 string");
        ok("0123".equals(l2.f$0) && l2.f$1 == null, "lambda2 fields");
        ok(Modifier.isPublic(field(
                MapSheetExternalSyntheticLambda2Source.class, "f$0")
                .getModifiers()), "lambda2 f$0 public");
        ok(Modifier.isFinal(field(
                MapSheetExternalSyntheticLambda2Source.class, "f$1")
                .getModifiers()), "lambda2 f$1 final");
        // لامبدات شرطة: السورس بلا واجهة والغلاف ينفذها
        ok(!android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheetExternalSyntheticLambda0Source.class),
           "lambda0 source no iface (hyphen body in wrapper)");
        ok(android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheet$$ExternalSyntheticLambda0.class),
           "lambda0 wrapper implements OnClickListener");
        ok(!android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheetExternalSyntheticLambda6Source.class),
           "lambda6 source no iface (hyphen body in wrapper)");
        ok(android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheet$$ExternalSyntheticLambda6.class),
           "lambda6 wrapper implements OnClickListener");
        ok(!android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheetExternalSyntheticLambda8Source.class),
           "lambda8 source no iface (hyphen body in wrapper)");
        ok(android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheet$$ExternalSyntheticLambda8.class),
           "lambda8 wrapper implements OnClickListener");
        ok(!android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheetExternalSyntheticLambda11Source.class),
           "lambda11 source no iface (hyphen body in wrapper)");
        ok(android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheet$$ExternalSyntheticLambda11.class),
           "lambda11 wrapper implements OnClickListener");
        ok(!android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheetExternalSyntheticLambda14Source.class),
           "lambda14 source no iface (hyphen body in wrapper)");
        ok(android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheet$$ExternalSyntheticLambda14.class),
           "lambda14 wrapper implements OnClickListener");
        ok(!android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheetExternalSyntheticLambda7Source.class),
           "lambda7 source no iface");
        ok(android.view.View.OnClickListener.class.isAssignableFrom(
                MapSheet$$ExternalSyntheticLambda7.class),
           "lambda7 wrapper OnClickListener");
        ok(field(MapSheetExternalSyntheticLambda7Source.class, "f$0")
                .getType() == kotlin.jvm.functions.Function0.class,
           "lambda7 f$0 Function0");
        ok(!android.animation.ValueAnimator.AnimatorUpdateListener.class
                .isAssignableFrom(
                        MapSheetExternalSyntheticLambda9Source.class),
           "lambda9 source no iface");
        ok(android.animation.ValueAnimator.AnimatorUpdateListener.class
                .isAssignableFrom(MapSheet$$ExternalSyntheticLambda9.class),
           "lambda9 wrapper AnimatorUpdateListener");
        // f$0 نوعه MapSheet في الباقي
        for (int i : new int[]{0, 1, 3, 4, 5, 6, 8, 9, 10, 11, 12, 13, 14}) {
            Class<?> src = Class.forName(
                    "dev.togo.rider.source18419."
                    + "MapSheetExternalSyntheticLambda" + i + "Source");
            ok(field(src, "f$0").getType() == MapSheet.class,
               "lambda" + i + " f$0 MapSheet");
            ok(Modifier.isPublic(field(src, "f$0").getModifiers())
               && Modifier.isFinal(field(src, "f$0").getModifiers()),
               "lambda" + i + " f$0 public final");
        }
        // TrimTopText: وراثة وأعلام
        ok(MapSheetTrimTopTextSource.class.getSuperclass()
           == android.widget.TextView.class, "TrimTopText extends TextView");
        ok(Modifier.isPrivate(field(MapSheetTrimTopTextSource.class,
                "trimTop").getModifiers()), "trimTop private");
        ok(Modifier.isPublic(MapSheetTrimTopTextSource.class
                .getDeclaredMethod("getTrimTop").getModifiers())
           && Modifier.isFinal(MapSheetTrimTopTextSource.class
                .getDeclaredMethod("getTrimTop").getModifiers()),
           "getTrimTop public final");
        ok(Modifier.isPublic(MapSheetTrimTopTextSource.class
                .getDeclaredMethod("setTrimTop", int.class)
                .getModifiers()), "setTrimTop public");
        ok(Modifier.isProtected(MapSheetTrimTopTextSource.class
                .getDeclaredMethod("onDraw", android.graphics.Canvas.class)
                .getModifiers()), "onDraw protected");
        ok(Modifier.isProtected(MapSheetTrimTopTextSource.class
                .getDeclaredMethod("onMeasure", int.class, int.class)
                .getModifiers()), "onMeasure protected");
        // PhoneClick: حقول وسلوك null
        MapSheet.PhoneClick pc = new MapSheet.PhoneClick(null, "0100");
        Field pcNum = field(MapSheetPhoneClickSource.class, "num");
        pcNum.setAccessible(true);
        ok("0100".equals(pcNum.get(pc)), "PhoneClick num field");
        ok(Modifier.isPrivate(field(MapSheetPhoneClickSource.class, "ctx")
                .getModifiers()), "PhoneClick ctx private final");
        boolean npe = false;
        try { pc.onClick(null); } catch (NullPointerException e) {
            npe = true;
        }
        ok(npe, "PhoneClick onClick null ctx NPE (copy path)");
        // PhoneSpan: أعلام ودوال
        ok(MapSheetPhoneSpanSource.class.getSuperclass()
           == android.text.style.ClickableSpan.class,
           "PhoneSpan extends ClickableSpan");
        ok(Modifier.isPublic(field(MapSheetPhoneSpanSource.class, "isPhone")
                .getModifiers())
           && Modifier.isFinal(field(MapSheetPhoneSpanSource.class, "isPhone")
                .getModifiers()), "isPhone public final");
        ok(field(MapSheetPhoneSpanSource.class, "isPhone").getType()
           == boolean.class, "isPhone boolean");
        ok(Modifier.isPublic(MapSheetPhoneSpanSource.class
                .getDeclaredMethod("copyNumber").getModifiers()),
           "copyNumber public");
        ok(Modifier.isPublic(MapSheetPhoneSpanSource.class
                .getDeclaredMethod("onClick", android.view.View.class)
                .getModifiers()), "PhoneSpan onClick public");
        ok(Modifier.isPublic(MapSheetPhoneSpanSource.class
                .getDeclaredMethod("updateDrawState",
                        android.text.TextPaint.class).getModifiers()),
           "updateDrawState public");
        // NoteMovement: أعلام
        ok(MapSheetNoteMovementSource.class.getSuperclass()
           == android.text.method.LinkMovementMethod.class,
           "NoteMovement extends LinkMovementMethod");
        ok(field(MapSheetNoteMovementSource.class, "downTime").getType()
           == long.class, "downTime long");
        ok(field(MapSheetNoteMovementSource.class, "downSpan").getType()
           == MapSheet.PhoneSpan.class, "downSpan PhoneSpan wrapper type");
        ok(Modifier.isPrivate(MapSheetNoteMovementSource.class
                .getDeclaredMethod("spanAt", android.widget.TextView.class,
                        android.text.Spannable.class,
                        android.view.MotionEvent.class).getModifiers()),
           "spanAt private");
        ok(Modifier.isPublic(MapSheetNoteMovementSource.class
                .getDeclaredMethod("onTouchEvent",
                        android.widget.TextView.class,
                        android.text.Spannable.class,
                        android.view.MotionEvent.class).getModifiers()),
           "onTouchEvent public");
        // detScroll: this$0 وaccess$dp
        ok(MapSheetShowNextDetScroll12Source.class.getSuperclass()
           == android.view.ViewOutlineProvider.class,
           "detScroll extends ViewOutlineProvider");
        ok(field(MapSheetShowNextDetScroll12Source.class, "this$0")
                .getType() == MapSheet.class, "detScroll this$0 MapSheet");
        ok(Modifier.isPublic(field(MapSheetShowNextDetScroll12Source.class,
                "this$0").getModifiers()), "detScroll this$0 public");
        ok(MapSheet.access$dp(null, 18) == 36, "access$dp stub golden");
        // snap$3: سلوك ذهبي
        MapSheet$snapToLineBoundary$3 snap =
                MapSheet$snapToLineBoundary$3.INSTANCE;
        ok(snap != null, "snap INSTANCE present");
        ok("3-7B".contentEquals(snap.invoke(new int[]{3, 7, 1})),
           "snap key B");
        ok("3-7".contentEquals(snap.invoke(new int[]{3, 7, 0})),
           "snap key no B");
        ok("0-0".contentEquals(snap.invoke(new int[]{0, 0, 2})),
           "snap key zeros");
        ok("-5-9B".contentEquals(snap.invoke(new int[]{-5, 9, 1})),
           "snap key negative");
        ok("3-7B".equals(snap.invoke((Object) new int[]{3, 7, 1})),
           "snap bridge invoke");
        npe = false;
        try { snap.invoke((int[]) null); }
        catch (NullPointerException e) { npe = true; }
        ok(npe, "snap invoke null NPE checkNotNullParameter");
        ok(MapSheetSnapToLineBoundary3Source.class.getSuperclass()
           == kotlin.jvm.internal.Lambda.class, "snap extends Lambda");
        ok(kotlin.jvm.functions.Function1.class.isAssignableFrom(
                MapSheetSnapToLineBoundary3Source.class),
           "snap implements Function1");
        // sortedBy comparator: سلوك ذهبي
        MapSheet$snapToLineBoundary$$inlined$sortedBy$1 cmp =
                new MapSheet$snapToLineBoundary$$inlined$sortedBy$1();
        ok(cmp.compare(new int[]{1, 9}, new int[]{2, 0}) < 0,
           "cmp 1<2 on [0]");
        ok(cmp.compare(new int[]{2, 0}, new int[]{1, 9}) > 0,
           "cmp 2>1 on [0]");
        ok(cmp.compare(new int[]{5, 1}, new int[]{5, 2}) == 0,
           "cmp equal [0] ignores [1]");
        ok(java.util.Comparator.class.isAssignableFrom(
                MapSheetSnapToLineBoundaryInlinedSortedBy1Source.class),
           "sortedBy implements Comparator");
        System.out.println("Units18470 OK " + n + " checks");
    }
}
