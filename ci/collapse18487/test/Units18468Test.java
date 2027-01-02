import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;
import java.util.*;

/** اختبار وحدات 18468: داخليات HomeOverlay (42 ملفًا خام 3,539
 * سطرًا؛ الرئيسي 9,747 لا ينقل). قيم ذهبية من smali tree167:
 * وراثة 39 غلافًا + Companion/ProgressBar المتداخلين، Strip
 * enum بترتيب FAILED=0/AUTH=1، أعلام وكونستركتورات وحقول،
 * 8 لامبدات شرطة $r8 جسمها في غلاف smali (واجهتها على الغلاف)،
 * وسلوك setHeldReturns وخطّيي Typeface عند الفشل. */
public class Units18468Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }

    public static void main(String[] args) throws Exception {
        Class<?>[][] pairs = {
            {HomeOverlay$$ExternalSyntheticLambda0.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda0.class},
            {HomeOverlay$$ExternalSyntheticLambda1.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda1.class},
            {HomeOverlay$$ExternalSyntheticLambda2.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda2.class},
            {HomeOverlay$$ExternalSyntheticLambda3.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda3.class},
            {HomeOverlay$$ExternalSyntheticLambda4.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda4.class},
            {HomeOverlay$$ExternalSyntheticLambda5.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda5.class},
            {HomeOverlay$$ExternalSyntheticLambda6.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda6.class},
            {HomeOverlay$$ExternalSyntheticLambda7.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda7.class},
            {HomeOverlay$$ExternalSyntheticLambda8.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda8.class},
            {HomeOverlay$$ExternalSyntheticLambda10.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda10.class},
            {HomeOverlay$$ExternalSyntheticLambda11.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda11.class},
            {HomeOverlay$$ExternalSyntheticLambda12.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda12.class},
            {HomeOverlay$$ExternalSyntheticLambda13.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda13.class},
            {HomeOverlay$$ExternalSyntheticLambda14.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda14.class},
            {HomeOverlay$$ExternalSyntheticLambda15.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda15.class},
            {HomeOverlay$$ExternalSyntheticLambda16.class, dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda16.class},
            {HomeOverlay$3.class, dev.togo.rider.offlinemap.HomeOverlay$3.class},
            {HomeOverlay$5.class, dev.togo.rider.offlinemap.HomeOverlay$5.class},
            {HomeOverlay$buildTopRow$bellBox$1$1.class, dev.togo.rider.offlinemap.HomeOverlay$buildTopRow$bellBox$1$1.class},
            {HomeOverlay$buildTopRow$menuBtn$1.class, dev.togo.rider.offlinemap.HomeOverlay$buildTopRow$menuBtn$1.class},
            {HomeOverlay$buildTopRow$refresh$1.class, dev.togo.rider.offlinemap.HomeOverlay$buildTopRow$refresh$1.class},
            {HomeOverlay$clockTick$1.class, dev.togo.rider.offlinemap.HomeOverlay$clockTick$1.class},
            {HomeOverlay$peek$1$1.class, dev.togo.rider.offlinemap.HomeOverlay$peek$1$1.class},
            {HomeOverlay$peek$1$2.class, dev.togo.rider.offlinemap.HomeOverlay$peek$1$2.class},
            {HomeOverlay$peek$1$3.class, dev.togo.rider.offlinemap.HomeOverlay$peek$1$3.class},
            {HomeOverlay$peek$1$4.class, dev.togo.rider.offlinemap.HomeOverlay$peek$1$4.class},
            {HomeOverlay$sheet$1$1.class, dev.togo.rider.offlinemap.HomeOverlay$sheet$1$1.class},
            {HomeOverlay$sheet$1$2.class, dev.togo.rider.offlinemap.HomeOverlay$sheet$1$2.class},
            {HomeOverlay$sheet$1$3.class, dev.togo.rider.offlinemap.HomeOverlay$sheet$1$3.class},
            {HomeOverlay$sheet$1$4.class, dev.togo.rider.offlinemap.HomeOverlay$sheet$1$4.class},
            {HomeOverlay$sheet$1$5.class, dev.togo.rider.offlinemap.HomeOverlay$sheet$1$5.class},
            {HomeOverlay$sheet$1$6.class, dev.togo.rider.offlinemap.HomeOverlay$sheet$1$6.class},
            {HomeOverlay$sheet$1$7.class, dev.togo.rider.offlinemap.HomeOverlay$sheet$1$7.class},
            {HomeOverlay$sheet$1$8.class, dev.togo.rider.offlinemap.HomeOverlay$sheet$1$8.class},
            {HomeOverlay$sheet$1$9.class, dev.togo.rider.offlinemap.HomeOverlay$sheet$1$9.class},
            {HomeOverlay$showNoNextOrder$1.class, dev.togo.rider.offlinemap.HomeOverlay$showNoNextOrder$1.class},
            {HomeOverlay$alexandria900$2.class, dev.togo.rider.offlinemap.HomeOverlay$alexandria900$2.class},
            {HomeOverlay$ordersArabic500$2.class, dev.togo.rider.offlinemap.HomeOverlay$ordersArabic500$2.class},
            {HomeOverlay$setHeldReturns$1.class, dev.togo.rider.offlinemap.HomeOverlay$setHeldReturns$1.class}};
        ok(pairs.length == 39, "39 wrappers");
        for (Class<?>[] p : pairs) {
            ok(p[0].getSuperclass() == p[1],
               "wrapper extends source " + p[0].getSimpleName());
            ok(Modifier.isPublic(p[0].getModifiers())
               && Modifier.isFinal(p[0].getModifiers()),
               "wrapper public final " + p[0].getSimpleName());
            for (Constructor<?> c : p[0].getDeclaredConstructors()) {
                ok(Modifier.isPublic(c.getModifiers()),
                   "wrapper ctor public " + p[0].getSimpleName());
            }
        }
        // Companion/ProgressBar متداخلان
        ok(HomeOverlay.Companion.class.getSuperclass()
           == java.lang.Object.class, "Companion wrapper");
        ok(Modifier.isPublic(HomeOverlay.Companion.class.getModifiers())
           && Modifier.isFinal(HomeOverlay.Companion.class.getModifiers()),
           "Companion public final");
        Constructor<?> compPriv =
            HomeOverlay.Companion.class.getDeclaredConstructor();
        ok(Modifier.isPrivate(compPriv.getModifiers()),
           "Companion ctor private");
        Constructor<?> compSyn = HomeOverlay.Companion.class
            .getDeclaredConstructor(
                kotlin.jvm.internal.DefaultConstructorMarker.class);
        ok(Modifier.isPublic(compSyn.getModifiers()),
           "Companion ctor marker public");
        ok(HomeOverlay.ProgressBar.class.getSuperclass()
           == android.view.View.class, "ProgressBar wrapper");
        ok(dev.togo.rider.offlinemap.HomeOverlay.ProgressBar.class.getSuperclass()
           == android.view.View.class, "ProgressBar source extends View");
        Field paint = dev.togo.rider.offlinemap.HomeOverlay.ProgressBar.class
            .getDeclaredField("paint");
        ok(Modifier.isPrivate(paint.getModifiers())
           && Modifier.isFinal(paint.getModifiers())
           && paint.getType() == android.graphics.Paint.class,
           "ProgressBar paint private final");
        Field progress = dev.togo.rider.offlinemap.HomeOverlay.ProgressBar.class
            .getDeclaredField("progress");
        ok(Modifier.isPrivate(progress.getModifiers())
           && progress.getType() == int.class, "ProgressBar progress");
        Method getP = dev.togo.rider.offlinemap.HomeOverlay.ProgressBar.class
            .getDeclaredMethod("getProgress");
        ok(Modifier.isPublic(getP.getModifiers())
           && Modifier.isFinal(getP.getModifiers()), "getProgress flags");
        Method setP = dev.togo.rider.offlinemap.HomeOverlay.ProgressBar.class
            .getDeclaredMethod("setProgress", int.class);
        ok(Modifier.isPublic(setP.getModifiers())
           && Modifier.isFinal(setP.getModifiers()), "setProgress flags");
        Method onDraw = dev.togo.rider.offlinemap.HomeOverlay.ProgressBar.class
            .getDeclaredMethod("onDraw", android.graphics.Canvas.class);
        ok(Modifier.isProtected(onDraw.getModifiers()), "onDraw protected");
        // Strip enum: ترتيب وordinal وvalues/valueOf/getEntries
        ok(HomeOverlay.Strip.FAILED.ordinal() == 0, "Strip FAILED 0");
        ok(HomeOverlay.Strip.AUTH.ordinal() == 1, "Strip AUTH 1");
        ok(HomeOverlay.Strip.values().length == 2, "Strip values 2");
        ok(HomeOverlay.Strip.valueOf("AUTH") == HomeOverlay.Strip.AUTH,
           "Strip valueOf AUTH");
        ok(HomeOverlay.Strip.getEntries() != null, "Strip getEntries");
        ok(Modifier.isFinal(HomeOverlay.Strip.class.getModifiers()),
           "Strip final");
        // 8 لامبدات شرطة: الواجهة على الغلاف لا السورس
        Class<?>[] hyphenWrappers = {
            HomeOverlay$$ExternalSyntheticLambda0.class,
            HomeOverlay$$ExternalSyntheticLambda1.class,
            HomeOverlay$$ExternalSyntheticLambda6.class,
            HomeOverlay$$ExternalSyntheticLambda7.class,
            HomeOverlay$$ExternalSyntheticLambda10.class,
            HomeOverlay$$ExternalSyntheticLambda12.class,
            HomeOverlay$$ExternalSyntheticLambda14.class,
            HomeOverlay$$ExternalSyntheticLambda16.class};
        for (Class<?> w : hyphenWrappers) {
            ok(w.getInterfaces().length == 1,
               "hyphen wrapper interface " + w.getSimpleName());
            ok(w.getSuperclass().getInterfaces().length == 1,
               "hyphen source interface (18482) " + w.getSimpleName());
            Field f0 = w.getSuperclass().getDeclaredField("f$0");
            ok(Modifier.isPublic(f0.getModifiers())
               && Modifier.isFinal(f0.getModifiers())
               && f0.getType() == HomeOverlay.class,
               "hyphen f$0 " + w.getSimpleName());
        }
        ok(Runnable.class.isAssignableFrom(
               HomeOverlay$$ExternalSyntheticLambda0.class),
           "lambda0 Runnable");
        ok(android.view.View.OnLongClickListener.class.isAssignableFrom(
               HomeOverlay$$ExternalSyntheticLambda16.class),
           "lambda16 OnLongClickListener");
        ok(android.view.View.OnApplyWindowInsetsListener.class
               .isAssignableFrom(
                   HomeOverlay$$ExternalSyntheticLambda14.class),
           "lambda14 OnApplyWindowInsetsListener");
        // لامبدات قانونية: السورس ينفذ الواجهة ويفوّض $r8 (stub لا-op)
        HomeOverlay$$ExternalSyntheticLambda4 l4 =
            new HomeOverlay$$ExternalSyntheticLambda4(null);
        ok(l4.f$0 == null, "lambda4 f$0 null");
        // 18469: الرئيسي صار سورسًا فالتفويض حقيقي وcheckNotNull
        // الأصلي في hideMapSheet$lambda$11 يرمي عند null (كان stub
        // لا-op في 18468).
        boolean npe = false;
        try { l4.run(); } catch (NullPointerException e) { npe = true; }
        ok(npe, "lambda4 run delegates to real source checkNotNull");
        HomeOverlay$$ExternalSyntheticLambda2 l2 =
            new HomeOverlay$$ExternalSyntheticLambda2(
                HomeOverlay.Strip.AUTH, "x", null);
        ok(l2.f$0 == HomeOverlay.Strip.AUTH && "x".equals(l2.f$1)
           && l2.f$2 == null, "lambda2 fields");
        l2.onClick(null);
        ok(true, "lambda2 onClick delegates");
        HomeOverlay$$ExternalSyntheticLambda3 l3 =
            new HomeOverlay$$ExternalSyntheticLambda3(null);
        ok(l3.f$0 == null, "lambda3 f$0 View null");
        HomeOverlay$$ExternalSyntheticLambda15 l15 =
            new HomeOverlay$$ExternalSyntheticLambda15(null);
        ok(l15.f$0 == null, "lambda15 f$0 Function0 null");
        // داخليات Function0/1: this$0 وinvoke/bridge
        HomeOverlay$sheet$1$1 sheet1 = new HomeOverlay$sheet$1$1(null);
        ok(sheet1.this$0 == null, "sheet1 this$0 null");
        ok(sheet1 instanceof kotlin.jvm.functions.Function0,
           "sheet1 Function0");
        HomeOverlay$peek$1$1 peek1 = new HomeOverlay$peek$1$1(null);
        ok(peek1.this$0 == null, "peek1 this$0 null");
        ok(peek1 instanceof kotlin.jvm.functions.Function1,
           "peek1 Function1");
        Method bridge = dev.togo.rider.offlinemap.HomeOverlay$sheet$1$1.class
            .getDeclaredMethod("invoke");
        ok(bridge.getReturnType() == Object.class, "sheet1 bridge");
        HomeOverlay$clockTick$1 clock = new HomeOverlay$clockTick$1(null);
        ok(clock.this$0 == null && clock instanceof Runnable,
           "clockTick Runnable this$0 null");
        Method run = dev.togo.rider.offlinemap.HomeOverlay$clockTick$1.class
            .getDeclaredMethod("run");
        ok(Modifier.isPublic(run.getModifiers())
           && !Modifier.isFinal(run.getModifiers()), "clockTick run flags");
        // خطّا Typeface: فشل السياق يرجع null (runCatching مكافئ)
        HomeOverlay$alexandria900$2 alex =
            new HomeOverlay$alexandria900$2(null, null);
        ok(alex.this$0 == null && alex.$context == null,
           "alexandria fields null");
        ok(alex.invoke() == null, "alexandria failure null");
        HomeOverlay$ordersArabic500$2 arab =
            new HomeOverlay$ordersArabic500$2(null, null);
        ok(arab.invoke() == null, "ordersArabic failure null");
        // setHeldReturns: INSTANCE وسلوك الوصل والفراغ
        ok(HomeOverlay$setHeldReturns$1.INSTANCE != null,
           "setHeldReturns INSTANCE");
        HomeOverlay$setHeldReturns$1 held =
            HomeOverlay$setHeldReturns$1.INSTANCE;
        ok("a \u00b7 b".equals(held.invoke(
               new kotlin.Pair("a", "b")).toString()),
           "held join both");
        ok("a".equals(held.invoke(
               new kotlin.Pair("a", "  ")).toString()),
           "held blank second dropped");
        ok("b".equals(held.invoke(
               new kotlin.Pair(null, "b")).toString()),
           "held null first dropped");
        ok("".equals(held.invoke(
               new kotlin.Pair("", null)).toString()),
           "held both empty");
        ok("a \u00b7 b".equals(held.invoke(
               (Object) new kotlin.Pair("a", "b")).toString()),
           "held bridge");
        System.out.println("Units18468Test OK " + n + " checks");
    }
}
