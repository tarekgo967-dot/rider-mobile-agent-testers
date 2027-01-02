import dev.togo.rider.offlinemap.MainActivity$startMap$17;
import dev.togo.rider.offlinemap.MainActivity$startMap$18;
import dev.togo.rider.offlinemap.MainActivity$startMap$19;
import dev.togo.rider.offlinemap.MainActivity$startMap$20;
import dev.togo.rider.offlinemap.MainActivity$startMap$21;
import dev.togo.rider.offlinemap.MainActivity$startMap$22;
import dev.togo.rider.offlinemap.MainActivity$startMap$23$1$1$1;
import dev.togo.rider.offlinemap.MainActivity$startMap$23$2;
import dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$1;
import dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$2;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$1;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$10;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$14;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$15;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$16;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$17;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$18;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$2;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$3;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$4;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$5;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$6;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$7;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$8;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$9;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$17;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$18;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$19;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$20;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$21;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$22;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$23$1$1$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$23$2;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$2;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$10;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$14;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$15;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$16;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$17;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$18;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$2;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$3;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$4;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$5;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$6;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$7;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$8;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$24$4$9;
import java.lang.reflect.Modifier;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;

/** اختبار وحدات 18476: النصف الثاني من داخليات startMap
 * ($17..$22 + سلسلة $23 + سلسلة $24$4 = 25 كلاسًا، خام
 * 3,843 سطر smali في tree175؛ الرئيسي 39,001 لا ينقل الآن).
 * قيم ذهبية من smali: وراثة كل غلاف لسورسه، أعلام public
 * final، الكونستركتورات بنفس الوسائط، حقول الالتقاط public
 * في السورس، INSTANCE لـ$23$1$1$1، وتوقيعات invoke.
 * سلوك: arity عبر Lambda.toString (super(0/1/2/4))، التقاط
 * الحقول، وفحوص null قبل أي Log. أجسام Log/Views/الخريطة لا
 * تستدعى؛ السلوك الحي بوابة محاكي. */
public class Units18476Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }

    public static void main(String[] args) throws Exception {
        ok(MainActivity$startMap$17.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$17 extends MainActivityStartMap17Source");
        ok(Modifier.isPublic(MainActivity$startMap$17.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$17.class.getModifiers()), "MainActivity$startMap$17 public final");
        ok(MainActivity$startMap$17.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$17 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$17.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$17 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$17.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$17 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$17.class.getDeclaredMethod("invoke", java.lang.String.class) != null, "MainActivity$startMap$17 invoke(Ljava/lang/String;)");
        ok(MainActivity$startMap$18.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$18 extends MainActivityStartMap18Source");
        ok(Modifier.isPublic(MainActivity$startMap$18.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$18.class.getModifiers()), "MainActivity$startMap$18 public final");
        ok(MainActivity$startMap$18.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$18 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$18.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$18 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$18.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$18 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$18.class.getDeclaredMethod("invoke", java.lang.String.class) != null, "MainActivity$startMap$18 invoke(Ljava/lang/String;)");
        ok(MainActivity$startMap$19.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$19 extends MainActivityStartMap19Source");
        ok(Modifier.isPublic(MainActivity$startMap$19.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$19.class.getModifiers()), "MainActivity$startMap$19 public final");
        ok(MainActivity$startMap$19.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$19 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$19.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$19 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$19.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$19 invoke()");
        ok(MainActivity$startMap$19.class.getMethod("invoke") != null, "MainActivity$startMap$19 invoke()");
        ok(MainActivity$startMap$20.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$20 extends MainActivityStartMap20Source");
        ok(Modifier.isPublic(MainActivity$startMap$20.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$20.class.getModifiers()), "MainActivity$startMap$20 public final");
        ok(MainActivity$startMap$20.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$20 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$20.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$20 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$20.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$20 invoke()");
        ok(MainActivity$startMap$20.class.getMethod("invoke") != null, "MainActivity$startMap$20 invoke()");
        ok(MainActivity$startMap$21.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$21 extends MainActivityStartMap21Source");
        ok(Modifier.isPublic(MainActivity$startMap$21.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$21.class.getModifiers()), "MainActivity$startMap$21 public final");
        ok(MainActivity$startMap$21.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$21 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$21.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$21 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$21.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$21 invoke()");
        ok(MainActivity$startMap$21.class.getMethod("invoke") != null, "MainActivity$startMap$21 invoke()");
        ok(MainActivity$startMap$22.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$22 extends MainActivityStartMap22Source");
        ok(Modifier.isPublic(MainActivity$startMap$22.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$22.class.getModifiers()), "MainActivity$startMap$22 public final");
        ok(MainActivity$startMap$22.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$22 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$22.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$22 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$22.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$22 invoke()");
        ok(MainActivity$startMap$22.class.getMethod("invoke") != null, "MainActivity$startMap$22 invoke()");
        ok(MainActivity$startMap$23$1$1$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$23$1$1$1 extends MainActivityStartMap23111Source");
        ok(Modifier.isPublic(MainActivity$startMap$23$1$1$1.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$23$1$1$1.class.getModifiers()), "MainActivity$startMap$23$1$1$1 public final");
        ok(MainActivity$startMap$23$1$1$1.class.getDeclaredConstructor() != null, "MainActivity$startMap$23$1$1$1 ctor ()");
        ok(MainActivity$startMap$23$1$1$1.INSTANCE != null && MainActivity$startMap$23$1$1$1.INSTANCE.getClass() == MainActivity$startMap$23$1$1$1.class, "MainActivity$startMap$23$1$1$1 INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$23$1$1$1.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$23$1$1$1 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$23$1$1$1.class.getDeclaredMethod("invoke", java.lang.String.class) != null, "MainActivity$startMap$23$1$1$1 invoke(Ljava/lang/String;)");
        ok(MainActivity$startMap$23$2.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$23$2 extends MainActivityStartMap232Source");
        ok(Modifier.isPublic(MainActivity$startMap$23$2.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$23$2.class.getModifiers()), "MainActivity$startMap$23$2 public final");
        ok(MainActivity$startMap$23$2.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, org.maplibre.android.maps.MapView.class) != null, "MainActivity$startMap$23$2 ctor (Ldev/togo/rider/offlinemap/MainActivity;Lorg/maplibre/android/maps/MapView;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$23$2.class.getDeclaredField("$mapView").getModifiers()), "MainActivity$startMap$23$2 field $mapView public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$23$2.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$23$2 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$23$2.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$23$2 invoke()");
        ok(MainActivity$startMap$23$2.class.getMethod("invoke") != null, "MainActivity$startMap$23$2 invoke()");
        ok(MainActivity$startMap$23$controller$1$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$23$controller$1$1 extends MainActivityStartMap23Controller11Source");
        ok(Modifier.isPublic(MainActivity$startMap$23$controller$1$1.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$23$controller$1$1.class.getModifiers()), "MainActivity$startMap$23$controller$1$1 public final");
        ok(MainActivity$startMap$23$controller$1$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$23$controller$1$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$23$controller$1$1 field this$0 public");
        ok(MainActivity$startMap$23$controller$1$1.class.getMethod("invoke") != null, "MainActivity$startMap$23$controller$1$1 invoke()");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$1.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$23$controller$1$1 invoke()");
        ok(MainActivity$startMap$23$controller$1$2.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$23$controller$1$2 extends MainActivityStartMap23Controller12Source");
        ok(Modifier.isPublic(MainActivity$startMap$23$controller$1$2.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$23$controller$1$2.class.getModifiers()), "MainActivity$startMap$23$controller$1$2 public final");
        ok(MainActivity$startMap$23$controller$1$2.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$23$controller$1$2 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$2.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$23$controller$1$2 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$2.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$23$controller$1$2 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$2.class.getDeclaredMethod("invoke", java.lang.String.class) != null, "MainActivity$startMap$23$controller$1$2 invoke(Ljava/lang/String;)");
        ok(MainActivity$startMap$24$4$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$1 extends MainActivityStartMap2441Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$1.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$1.class.getModifiers()), "MainActivity$startMap$24$4$1 public final");
        ok(MainActivity$startMap$24$4$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$24$4$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$1 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$1.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$24$4$1 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$1.class.getDeclaredMethod("invoke", boolean.class) != null, "MainActivity$startMap$24$4$1 invoke(Z)");
        ok(MainActivity$startMap$24$4$10.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$10 extends MainActivityStartMap24410Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$10.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$10.class.getModifiers()), "MainActivity$startMap$24$4$10 public final");
        ok(MainActivity$startMap$24$4$10.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$24$4$10 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$10.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$10 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$10.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$24$4$10 invoke()");
        ok(MainActivity$startMap$24$4$10.class.getMethod("invoke") != null, "MainActivity$startMap$24$4$10 invoke()");
        ok(MainActivity$startMap$24$4$14.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$14 extends MainActivityStartMap24414Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$14.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$14.class.getModifiers()), "MainActivity$startMap$24$4$14 public final");
        ok(MainActivity$startMap$24$4$14.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$24$4$14 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$14.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$14 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$14.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$24$4$14 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$14.class.getDeclaredMethod("invoke", dev.togo.rider.offlinemap.LocationSource.Fix.class) != null, "MainActivity$startMap$24$4$14 invoke(Ldev/togo/rider/offlinemap/LocationSource$Fix;)");
        ok(MainActivity$startMap$24$4$15.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$15 extends MainActivityStartMap24415Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$15.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$15.class.getModifiers()), "MainActivity$startMap$24$4$15 public final");
        ok(MainActivity$startMap$24$4$15.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$24$4$15 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$15.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$15 field this$0 public");
        ok(MainActivity$startMap$24$4$15.class.getMethod("invoke") != null, "MainActivity$startMap$24$4$15 invoke()");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$15.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$24$4$15 invoke()");
        ok(MainActivity$startMap$24$4$16.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$16 extends MainActivityStartMap24416Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$16.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$16.class.getModifiers()), "MainActivity$startMap$24$4$16 public final");
        ok(MainActivity$startMap$24$4$16.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$24$4$16 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$16.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$16 field this$0 public");
        ok(MainActivity$startMap$24$4$16.class.getMethod("invoke") != null, "MainActivity$startMap$24$4$16 invoke()");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$16.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$24$4$16 invoke()");
        ok(MainActivity$startMap$24$4$17.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$17 extends MainActivityStartMap24417Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$17.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$17.class.getModifiers()), "MainActivity$startMap$24$4$17 public final");
        ok(MainActivity$startMap$24$4$17.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.nav.NavSession.class, dev.togo.rider.offlinemap.HomeOverlay.class) != null, "MainActivity$startMap$24$4$17 ctor (Ldev/togo/rider/offlinemap/MainActivity;Ldev/togo/rider/offlinemap/nav/NavSession;Ldev/togo/rider/offlinemap/HomeOverlay;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$17.class.getDeclaredField("$homeOverlay").getModifiers()), "MainActivity$startMap$24$4$17 field $homeOverlay public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$17.class.getDeclaredField("$session").getModifiers()), "MainActivity$startMap$24$4$17 field $session public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$17.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$17 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$17.class.getDeclaredMethod("invoke", java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class) != null, "MainActivity$startMap$24$4$17 invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$17.class.getDeclaredMethod("invoke", dev.togo.rider.offlinemap.routing.BrouterRoute.class, java.util.List.class, dev.togo.rider.offlinemap.nav.NavDestination.class, java.util.List.class) != null, "MainActivity$startMap$24$4$17 invoke(Ldev/togo/rider/offlinemap/routing/BrouterRoute;Ljava/util/List;Ldev/togo/rider/offlinemap/nav/NavDestination;Ljava/util/List;)");
        ok(MainActivity$startMap$24$4$18.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$18 extends MainActivityStartMap24418Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$18.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$18.class.getModifiers()), "MainActivity$startMap$24$4$18 public final");
        ok(MainActivity$startMap$24$4$18.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.nav.NavSession.class, dev.togo.rider.offlinemap.HomeOverlay.class) != null, "MainActivity$startMap$24$4$18 ctor (Ldev/togo/rider/offlinemap/MainActivity;Ldev/togo/rider/offlinemap/nav/NavSession;Ldev/togo/rider/offlinemap/HomeOverlay;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$18.class.getDeclaredField("$homeOverlay").getModifiers()), "MainActivity$startMap$24$4$18 field $homeOverlay public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$18.class.getDeclaredField("$session").getModifiers()), "MainActivity$startMap$24$4$18 field $session public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$18.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$18 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$18.class.getDeclaredMethod("invoke", java.lang.Object.class, java.lang.Object.class) != null, "MainActivity$startMap$24$4$18 invoke(Ljava/lang/Object;Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$18.class.getDeclaredMethod("invoke", java.lang.String.class, java.lang.String.class) != null, "MainActivity$startMap$24$4$18 invoke(Ljava/lang/String;Ljava/lang/String;)");
        ok(MainActivity$startMap$24$4$2.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$2 extends MainActivityStartMap2442Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$2.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$2.class.getModifiers()), "MainActivity$startMap$24$4$2 public final");
        ok(MainActivity$startMap$24$4$2.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$24$4$2 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$2.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$2 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$2.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$24$4$2 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$2.class.getDeclaredMethod("invoke", java.lang.String.class) != null, "MainActivity$startMap$24$4$2 invoke(Ljava/lang/String;)");
        ok(MainActivity$startMap$24$4$3.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$3 extends MainActivityStartMap2443Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$3.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$3.class.getModifiers()), "MainActivity$startMap$24$4$3 public final");
        ok(MainActivity$startMap$24$4$3.class.getDeclaredConstructor(dev.togo.rider.offlinemap.nav.NavSession.class) != null, "MainActivity$startMap$24$4$3 ctor (Ldev/togo/rider/offlinemap/nav/NavSession;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$3.class.getDeclaredField("$session").getModifiers()), "MainActivity$startMap$24$4$3 field $session public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$3.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$24$4$3 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$3.class.getDeclaredMethod("invoke", boolean.class) != null, "MainActivity$startMap$24$4$3 invoke(Z)");
        ok(MainActivity$startMap$24$4$4.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$4 extends MainActivityStartMap2444Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$4.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$4.class.getModifiers()), "MainActivity$startMap$24$4$4 public final");
        ok(MainActivity$startMap$24$4$4.class.getDeclaredConstructor(dev.togo.rider.offlinemap.nav.NavSession.class) != null, "MainActivity$startMap$24$4$4 ctor (Ldev/togo/rider/offlinemap/nav/NavSession;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$4.class.getDeclaredField("$session").getModifiers()), "MainActivity$startMap$24$4$4 field $session public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$4.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$24$4$4 invoke()");
        ok(MainActivity$startMap$24$4$4.class.getMethod("invoke") != null, "MainActivity$startMap$24$4$4 invoke()");
        ok(MainActivity$startMap$24$4$5.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$5 extends MainActivityStartMap2445Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$5.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$5.class.getModifiers()), "MainActivity$startMap$24$4$5 public final");
        ok(MainActivity$startMap$24$4$5.class.getDeclaredConstructor(dev.togo.rider.offlinemap.nav.NavSession.class, android.content.SharedPreferences.class) != null, "MainActivity$startMap$24$4$5 ctor (Ldev/togo/rider/offlinemap/nav/NavSession;Landroid/content/SharedPreferences;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$5.class.getDeclaredField("$session").getModifiers()), "MainActivity$startMap$24$4$5 field $session public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$5.class.getDeclaredField("$voicePrefs").getModifiers()), "MainActivity$startMap$24$4$5 field $voicePrefs public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$5.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$24$4$5 invoke()");
        ok(MainActivity$startMap$24$4$5.class.getMethod("invoke") != null, "MainActivity$startMap$24$4$5 invoke()");
        ok(MainActivity$startMap$24$4$6.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$6 extends MainActivityStartMap2446Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$6.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$6.class.getModifiers()), "MainActivity$startMap$24$4$6 public final");
        ok(MainActivity$startMap$24$4$6.class.getDeclaredConstructor(dev.togo.rider.offlinemap.nav.NavSession.class, dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$24$4$6 ctor (Ldev/togo/rider/offlinemap/nav/NavSession;Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$6.class.getDeclaredField("$session").getModifiers()), "MainActivity$startMap$24$4$6 field $session public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$6.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$6 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$6.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$24$4$6 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$6.class.getDeclaredMethod("invoke", int.class) != null, "MainActivity$startMap$24$4$6 invoke(I)");
        ok(MainActivity$startMap$24$4$7.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$7 extends MainActivityStartMap2447Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$7.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$7.class.getModifiers()), "MainActivity$startMap$24$4$7 public final");
        ok(MainActivity$startMap$24$4$7.class.getDeclaredConstructor(dev.togo.rider.offlinemap.nav.NavSession.class, dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.HomeOverlay.class, org.maplibre.android.maps.MapLibreMap.class) != null, "MainActivity$startMap$24$4$7 ctor (Ldev/togo/rider/offlinemap/nav/NavSession;Ldev/togo/rider/offlinemap/MainActivity;Ldev/togo/rider/offlinemap/HomeOverlay;Lorg/maplibre/android/maps/MapLibreMap;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$7.class.getDeclaredField("$homeOverlay").getModifiers()), "MainActivity$startMap$24$4$7 field $homeOverlay public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$7.class.getDeclaredField("$map").getModifiers()), "MainActivity$startMap$24$4$7 field $map public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$7.class.getDeclaredField("$session").getModifiers()), "MainActivity$startMap$24$4$7 field $session public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$7.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$7 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$7.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$24$4$7 invoke()");
        ok(MainActivity$startMap$24$4$7.class.getMethod("invoke") != null, "MainActivity$startMap$24$4$7 invoke()");
        ok(MainActivity$startMap$24$4$8.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$8 extends MainActivityStartMap2448Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$8.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$8.class.getModifiers()), "MainActivity$startMap$24$4$8 public final");
        ok(MainActivity$startMap$24$4$8.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, org.maplibre.android.maps.MapLibreMap.class) != null, "MainActivity$startMap$24$4$8 ctor (Ldev/togo/rider/offlinemap/MainActivity;Lorg/maplibre/android/maps/MapLibreMap;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$8.class.getDeclaredField("$map").getModifiers()), "MainActivity$startMap$24$4$8 field $map public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$8.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$8 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$8.class.getDeclaredMethod("invoke", double.class, double.class) != null, "MainActivity$startMap$24$4$8 invoke(DD)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$8.class.getDeclaredMethod("invoke", java.lang.Object.class, java.lang.Object.class) != null, "MainActivity$startMap$24$4$8 invoke(Ljava/lang/Object;Ljava/lang/Object;)");
        ok(MainActivity$startMap$24$4$9.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$24$4$9 extends MainActivityStartMap2449Source");
        ok(Modifier.isPublic(MainActivity$startMap$24$4$9.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$24$4$9.class.getModifiers()), "MainActivity$startMap$24$4$9 public final");
        ok(MainActivity$startMap$24$4$9.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, org.maplibre.android.maps.MapLibreMap.class) != null, "MainActivity$startMap$24$4$9 ctor (Ldev/togo/rider/offlinemap/MainActivity;Lorg/maplibre/android/maps/MapLibreMap;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$9.class.getDeclaredField("$map").getModifiers()), "MainActivity$startMap$24$4$9 field $map public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$9.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$24$4$9 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$9.class.getDeclaredMethod("invoke", double.class, double.class) != null, "MainActivity$startMap$24$4$9 invoke(DD)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$9.class.getDeclaredMethod("invoke", java.lang.Object.class, java.lang.Object.class) != null, "MainActivity$startMap$24$4$9 invoke(Ljava/lang/Object;Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$1.class
                .getDeclaredMethod("invoke") != null,
                "controller11 source invoke()Object");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$15.class
                .getDeclaredMethod("invoke") != null,
                "24415 source invoke()Object");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$24$4$16.class
                .getDeclaredMethod("invoke") != null,
                "24416 source invoke()Object");
        ok(new MainActivity$startMap$19(null).toString().endsWith("/0"),
                "startMap19 arity 0");
        ok(new MainActivity$startMap$17(null).toString().endsWith("/1"),
                "startMap17 arity 1");
        ok(new MainActivity$startMap$24$4$18(null, null, null)
                .toString().endsWith("/2"), "24418 arity 2");
        ok(new MainActivity$startMap$24$4$17(null, null, null)
                .toString().endsWith("/4"), "24417 arity 4");
        ok(MainActivity$startMap$23$1$1$1.INSTANCE.toString()
                .endsWith("/1"), "23111 arity 1");
        ok(new MainActivity$startMap$22(null).this$0 == null,
                "startMap22 capture this$0");
        ok(new MainActivity$startMap$24$4$3(null).$session == null,
                "2443 capture $session");
        ok(new MainActivity$startMap$24$4$5(null, null).$voicePrefs
                == null, "2445 capture $voicePrefs");
        boolean threw = false;
        try {
            new MainActivity$startMap$17(null).invoke(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "startMap17 phone null check");
        threw = false;
        try {
            new MainActivity$startMap$18(null).invoke(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "startMap18 phone null check");
        threw = false;
        try {
            MainActivity$startMap$23$1$1$1.INSTANCE.invoke(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "23111 version null check");
        threw = false;
        try {
            new MainActivity$startMap$23$controller$1$2(null)
                    .invoke(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "controller12 words null check");
        threw = false;
        try {
            new MainActivity$startMap$24$4$14(null).invoke(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "24414 fix null check");
        threw = false;
        try {
            new MainActivity$startMap$24$4$17(null, null, null)
                    .invoke(null, null, null, null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "24417 route null check");
        threw = false;
        try {
            new MainActivity$startMap$24$4$18(null, null, null)
                    .invoke(null, "m");
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "24418 code null check");
        System.out.println("Units18476Test OK " + n + " checks");
    }
}
