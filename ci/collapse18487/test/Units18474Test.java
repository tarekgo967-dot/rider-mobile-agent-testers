import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$Companion;
import dev.togo.rider.offlinemap.MainActivity$RiderAttribution;
import dev.togo.rider.offlinemap.MainActivity$WhenMappings;
import dev.togo.rider.offlinemap.MainActivity$destSheet$2;
import dev.togo.rider.offlinemap.MainActivity$installBackStack$1;
import dev.togo.rider.offlinemap.MainActivity$jwtTick$1;
import dev.togo.rider.offlinemap.MainActivity$jwtTick$1$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.MainActivity$jwtTick$1$$ExternalSyntheticLambda1;
import dev.togo.rider.offlinemap.MainActivity$legsSignature$1;
import dev.togo.rider.offlinemap.MainActivity$loadOrders$2$9$2;
import dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1;
import dev.togo.rider.offlinemap.MainActivity$navTick$1;
import dev.togo.rider.offlinemap.MainActivity$onAuthExpired$2;
import dev.togo.rider.offlinemap.MainActivity$onCreate$4;
import dev.togo.rider.offlinemap.MainActivity$onRequestPermissionsResult$3;
import dev.togo.rider.offlinemap.MainActivity$pickImage$1;
import dev.togo.rider.offlinemap.MainActivity$pushPhoto$1;
import dev.togo.rider.offlinemap.MainActivity$ratingPage$1;
import dev.togo.rider.offlinemap.MainActivity$readPollTick$1;
import dev.togo.rider.offlinemap.MainActivity$renderStops$1;
import dev.togo.rider.offlinemap.MainActivity$renderStops$2;
import dev.togo.rider.offlinemap.MainActivity$sessionGone$outcome$1;
import dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$outcome$1;
import dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$page$1$1;
import dev.togo.rider.offlinemap.MapSheetOrder;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$Companion;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$destSheet$2;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$installBackStack$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$jwtTick$1$$ExternalSyntheticLambda0;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$jwtTick$1$$ExternalSyntheticLambda1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$jwtTick$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$legsSignature$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$loadOrders$2$9$2;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$navTick$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$onAuthExpired$2;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$onCreate$4;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$onRequestPermissionsResult$3;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$pickImage$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$pushPhoto$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$ratingPage$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$readPollTick$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$renderStops$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$renderStops$2;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$RiderAttribution;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$sessionGone$outcome$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$outcome$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$page$1$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$WhenMappings;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.io.File;
import java.lang.reflect.*;

/** اختبار وحدات 18474: مجموعات MainActivity الصغيرة المتبقية
 * (jwtTick/renderStops/legsSignature/mapKeptBytes/navTick/
 * readPollTick + onCreate/installBackStack/showLoginIfNeeded/
 * sessionGone/onAuthExpired/onRequestPermissionsResult +
 * destSheet/loadOrders/pickImage/pushPhoto/ratingPage/Companion/
 * RiderAttribution/WhenMappings = 24 كلاسًا، خام 3,387 سطر
 * smali في tree173؛ startMap والرئيسي لا ينقلان الآن). قيم
 * ذهبية من smali: وراثة كل غلاف لسورسه، أعلام public final،
 * الكونستركتورات بنفس الوسائط، حقول الالتقاط public في السورس،
 * INSTANCE، وتوقيعات invoke/run/$r8. سلوك: WhenMappings
 * بقيمه الأحد عشر، legsSignature، mapKeptBytes، renderStops$2
 * بلا home يرجع false، Companion synthetic، وفحوص null.
 * أجسام Log/Views لا تستدعى؛ السلوك الحي بوابة محاكي. */
public class Units18474Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }

    public static void main(String[] args) throws Exception {
        ok(MainActivity$jwtTick$1$$ExternalSyntheticLambda0.class.getSuperclass() == java.lang.Object.class, "MainActivity$jwtTick$1$$ExternalSyntheticLambda0 extends MainActivityJwtTick1ExternalSyntheticLambda0Source");
        ok(Modifier.isPublic(MainActivity$jwtTick$1$$ExternalSyntheticLambda0.class.getModifiers()) && Modifier.isFinal(MainActivity$jwtTick$1$$ExternalSyntheticLambda0.class.getModifiers()), "MainActivity$jwtTick$1$$ExternalSyntheticLambda0 public final");
        ok(MainActivity$jwtTick$1$$ExternalSyntheticLambda0.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$jwtTick$1$$ExternalSyntheticLambda0 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$jwtTick$1$$ExternalSyntheticLambda0.class.getDeclaredField("f$0").getModifiers()), "MainActivity$jwtTick$1$$ExternalSyntheticLambda0 field f$0 public");
        ok(MainActivity$jwtTick$1$$ExternalSyntheticLambda0.class.getMethod("run") != null, "MainActivity$jwtTick$1$$ExternalSyntheticLambda0 run()");
        ok(MainActivity$jwtTick$1$$ExternalSyntheticLambda1.class.getSuperclass() == java.lang.Object.class, "MainActivity$jwtTick$1$$ExternalSyntheticLambda1 extends MainActivityJwtTick1ExternalSyntheticLambda1Source");
        ok(Modifier.isPublic(MainActivity$jwtTick$1$$ExternalSyntheticLambda1.class.getModifiers()) && Modifier.isFinal(MainActivity$jwtTick$1$$ExternalSyntheticLambda1.class.getModifiers()), "MainActivity$jwtTick$1$$ExternalSyntheticLambda1 public final");
        ok(MainActivity$jwtTick$1$$ExternalSyntheticLambda1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$jwtTick$1$$ExternalSyntheticLambda1 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$jwtTick$1$$ExternalSyntheticLambda1.class.getDeclaredField("f$0").getModifiers()), "MainActivity$jwtTick$1$$ExternalSyntheticLambda1 field f$0 public");
        ok(MainActivity$jwtTick$1$$ExternalSyntheticLambda1.class.getMethod("run") != null, "MainActivity$jwtTick$1$$ExternalSyntheticLambda1 run()");
        ok(MainActivity$jwtTick$1.class.getSuperclass() == java.lang.Object.class, "MainActivity$jwtTick$1 extends MainActivityJwtTick1Source");
        ok(Modifier.isPublic(MainActivity$jwtTick$1.class.getModifiers()) && Modifier.isFinal(MainActivity$jwtTick$1.class.getModifiers()), "MainActivity$jwtTick$1 public final");
        ok(MainActivity$jwtTick$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$jwtTick$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$jwtTick$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$jwtTick$1 field this$0 public");
        ok(MainActivity$jwtTick$1.class.getDeclaredMethod("$r8$lambda$i1AwvcD3S7KeazSt19BCld9M4PI", MainActivity.class) != null, "MainActivity$jwtTick$1 $r8$lambda$i1AwvcD3S7KeazSt19BCld9M4PI");
        ok(MainActivity$jwtTick$1.class.getDeclaredMethod("$r8$lambda$wF8ls0hjB7iYuOytY7QxaOvK6vI", MainActivity.class) != null, "MainActivity$jwtTick$1 $r8$lambda$wF8ls0hjB7iYuOytY7QxaOvK6vI");
        ok(dev.togo.rider.offlinemap.MainActivity$jwtTick$1.class.getDeclaredMethod("run") != null, "MainActivity$jwtTick$1 run()");
        ok(MainActivity$renderStops$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$renderStops$1 extends MainActivityRenderStops1Source");
        ok(Modifier.isPublic(MainActivity$renderStops$1.class.getModifiers()) && Modifier.isFinal(MainActivity$renderStops$1.class.getModifiers()), "MainActivity$renderStops$1 public final");
        ok(MainActivity$renderStops$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$renderStops$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$renderStops$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$renderStops$1 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$renderStops$1.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$renderStops$1 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$renderStops$1.class.getDeclaredMethod("invoke", java.lang.String.class) != null, "MainActivity$renderStops$1 invoke(Ljava/lang/String;)");
        ok(MainActivity$renderStops$2.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$renderStops$2 extends MainActivityRenderStops2Source");
        ok(Modifier.isPublic(MainActivity$renderStops$2.class.getModifiers()) && Modifier.isFinal(MainActivity$renderStops$2.class.getModifiers()), "MainActivity$renderStops$2 public final");
        ok(MainActivity$renderStops$2.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$renderStops$2 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$renderStops$2.class.getDeclaredField("this$0").getModifiers()), "MainActivity$renderStops$2 field this$0 public");
        ok(MainActivity$renderStops$2.class.getMethod("invoke") != null, "MainActivity$renderStops$2 invoke()");
        ok(dev.togo.rider.offlinemap.MainActivity$renderStops$2.class.getDeclaredMethod("invoke") != null, "MainActivity$renderStops$2 invoke()");
        ok(MainActivity$legsSignature$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$legsSignature$1 extends MainActivityLegsSignature1Source");
        ok(Modifier.isPublic(MainActivity$legsSignature$1.class.getModifiers()) && Modifier.isFinal(MainActivity$legsSignature$1.class.getModifiers()), "MainActivity$legsSignature$1 public final");
        ok(MainActivity$legsSignature$1.class.getDeclaredConstructor() != null, "MainActivity$legsSignature$1 ctor ()");
        ok(MainActivity$legsSignature$1.INSTANCE != null && MainActivity$legsSignature$1.INSTANCE.getClass() == MainActivity$legsSignature$1.class, "MainActivity$legsSignature$1 INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$legsSignature$1.class.getDeclaredMethod("invoke", dev.togo.rider.offlinemap.OrdersPage.Order.class) != null, "MainActivity$legsSignature$1 invoke(Ldev/togo/rider/offlinemap/OrdersPage$Order;)");
        ok(dev.togo.rider.offlinemap.MainActivity$legsSignature$1.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$legsSignature$1 invoke(Ljava/lang/Object;)");
        ok(MainActivity$mapKeptBytes$1$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$mapKeptBytes$1$1 extends MainActivityMapKeptBytes11Source");
        ok(Modifier.isPublic(MainActivity$mapKeptBytes$1$1.class.getModifiers()) && Modifier.isFinal(MainActivity$mapKeptBytes$1$1.class.getModifiers()), "MainActivity$mapKeptBytes$1$1 public final");
        ok(MainActivity$mapKeptBytes$1$1.class.getDeclaredConstructor() != null, "MainActivity$mapKeptBytes$1$1 ctor ()");
        ok(MainActivity$mapKeptBytes$1$1.INSTANCE != null && MainActivity$mapKeptBytes$1$1.INSTANCE.getClass() == MainActivity$mapKeptBytes$1$1.class, "MainActivity$mapKeptBytes$1$1 INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1.class.getDeclaredMethod("invoke", java.io.File.class) != null, "MainActivity$mapKeptBytes$1$1 invoke(Ljava/io/File;)");
        ok(dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$mapKeptBytes$1$1 invoke(Ljava/lang/Object;)");
        ok(MainActivity$navTick$1.class.getSuperclass() == java.lang.Object.class, "MainActivity$navTick$1 extends MainActivityNavTick1Source");
        ok(Modifier.isPublic(MainActivity$navTick$1.class.getModifiers()) && Modifier.isFinal(MainActivity$navTick$1.class.getModifiers()), "MainActivity$navTick$1 public final");
        ok(MainActivity$navTick$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$navTick$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$navTick$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$navTick$1 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$navTick$1.class.getDeclaredMethod("run") != null, "MainActivity$navTick$1 run()");
        ok(MainActivity$readPollTick$1.class.getSuperclass() == java.lang.Object.class, "MainActivity$readPollTick$1 extends MainActivityReadPollTick1Source");
        ok(Modifier.isPublic(MainActivity$readPollTick$1.class.getModifiers()) && Modifier.isFinal(MainActivity$readPollTick$1.class.getModifiers()), "MainActivity$readPollTick$1 public final");
        ok(MainActivity$readPollTick$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$readPollTick$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$readPollTick$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$readPollTick$1 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$readPollTick$1.class.getDeclaredMethod("run") != null, "MainActivity$readPollTick$1 run()");
        ok(MainActivity$onCreate$4.class.getSuperclass() == java.lang.Object.class, "MainActivity$onCreate$4 extends MainActivityOnCreate4Source");
        ok(Modifier.isPublic(MainActivity$onCreate$4.class.getModifiers()) && Modifier.isFinal(MainActivity$onCreate$4.class.getModifiers()), "MainActivity$onCreate$4 public final");
        ok(MainActivity$onCreate$4.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$onCreate$4 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$onCreate$4.class.getDeclaredField("this$0").getModifiers()), "MainActivity$onCreate$4 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$onCreate$4.class.getDeclaredMethod("run") != null, "MainActivity$onCreate$4 run()");
        ok(dev.togo.rider.offlinemap.MainActivity$onCreate$4.class.getDeclaredMethod("run$orig110") != null, "MainActivity$onCreate$4 run$orig110()");
        ok(MainActivity$installBackStack$1.class.getSuperclass() == androidx.activity.OnBackPressedCallback.class, "MainActivity$installBackStack$1 extends MainActivityInstallBackStack1Source");
        ok(Modifier.isPublic(MainActivity$installBackStack$1.class.getModifiers()) && Modifier.isFinal(MainActivity$installBackStack$1.class.getModifiers()), "MainActivity$installBackStack$1 public final");
        ok(MainActivity$installBackStack$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$installBackStack$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$installBackStack$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$installBackStack$1 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$installBackStack$1.class.getDeclaredMethod("handleOnBackPressed") != null, "MainActivity$installBackStack$1 handleOnBackPressed()");
        ok(MainActivity$showLoginIfNeeded$outcome$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$showLoginIfNeeded$outcome$1 extends MainActivityShowLoginIfNeededOutcome1Source");
        ok(Modifier.isPublic(MainActivity$showLoginIfNeeded$outcome$1.class.getModifiers()) && Modifier.isFinal(MainActivity$showLoginIfNeeded$outcome$1.class.getModifiers()), "MainActivity$showLoginIfNeeded$outcome$1 public final");
        ok(MainActivity$showLoginIfNeeded$outcome$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$showLoginIfNeeded$outcome$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$outcome$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$showLoginIfNeeded$outcome$1 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$outcome$1.class.getDeclaredMethod("invoke") != null, "MainActivity$showLoginIfNeeded$outcome$1 invoke()");
        ok(MainActivity$showLoginIfNeeded$outcome$1.class.getMethod("invoke") != null, "MainActivity$showLoginIfNeeded$outcome$1 invoke()");
        ok(MainActivity$showLoginIfNeeded$page$1$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$showLoginIfNeeded$page$1$1 extends MainActivityShowLoginIfNeededPage11Source");
        ok(Modifier.isPublic(MainActivity$showLoginIfNeeded$page$1$1.class.getModifiers()) && Modifier.isFinal(MainActivity$showLoginIfNeeded$page$1$1.class.getModifiers()), "MainActivity$showLoginIfNeeded$page$1$1 public final");
        ok(MainActivity$showLoginIfNeeded$page$1$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.LoginPage.class) != null, "MainActivity$showLoginIfNeeded$page$1$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;Ldev/togo/rider/offlinemap/LoginPage;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$page$1$1.class.getDeclaredField("$it").getModifiers()), "MainActivity$showLoginIfNeeded$page$1$1 field $it public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$page$1$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$showLoginIfNeeded$page$1$1 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$page$1$1.class.getDeclaredMethod("invoke", java.lang.Object.class, java.lang.Object.class) != null, "MainActivity$showLoginIfNeeded$page$1$1 invoke(Ljava/lang/Object;Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$page$1$1.class.getDeclaredMethod("invoke", java.lang.String.class, java.lang.String.class) != null, "MainActivity$showLoginIfNeeded$page$1$1 invoke(Ljava/lang/String;Ljava/lang/String;)");
        ok(MainActivity$sessionGone$outcome$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$sessionGone$outcome$1 extends MainActivitySessionGoneOutcome1Source");
        ok(Modifier.isPublic(MainActivity$sessionGone$outcome$1.class.getModifiers()) && Modifier.isFinal(MainActivity$sessionGone$outcome$1.class.getModifiers()), "MainActivity$sessionGone$outcome$1 public final");
        ok(MainActivity$sessionGone$outcome$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$sessionGone$outcome$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$sessionGone$outcome$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$sessionGone$outcome$1 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$sessionGone$outcome$1.class.getDeclaredMethod("invoke") != null, "MainActivity$sessionGone$outcome$1 invoke()");
        ok(MainActivity$sessionGone$outcome$1.class.getMethod("invoke") != null, "MainActivity$sessionGone$outcome$1 invoke()");
        ok(MainActivity$onAuthExpired$2.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$onAuthExpired$2 extends MainActivityOnAuthExpired2Source");
        ok(Modifier.isPublic(MainActivity$onAuthExpired$2.class.getModifiers()) && Modifier.isFinal(MainActivity$onAuthExpired$2.class.getModifiers()), "MainActivity$onAuthExpired$2 public final");
        ok(MainActivity$onAuthExpired$2.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$onAuthExpired$2 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$onAuthExpired$2.class.getDeclaredField("this$0").getModifiers()), "MainActivity$onAuthExpired$2 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$onAuthExpired$2.class.getDeclaredMethod("invoke") != null, "MainActivity$onAuthExpired$2 invoke()");
        ok(MainActivity$onAuthExpired$2.class.getMethod("invoke") != null, "MainActivity$onAuthExpired$2 invoke()");
        ok(MainActivity$onRequestPermissionsResult$3.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$onRequestPermissionsResult$3 extends MainActivityOnRequestPermissionsResult3Source");
        ok(Modifier.isPublic(MainActivity$onRequestPermissionsResult$3.class.getModifiers()) && Modifier.isFinal(MainActivity$onRequestPermissionsResult$3.class.getModifiers()), "MainActivity$onRequestPermissionsResult$3 public final");
        ok(MainActivity$onRequestPermissionsResult$3.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$onRequestPermissionsResult$3 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$onRequestPermissionsResult$3.class.getDeclaredField("this$0").getModifiers()), "MainActivity$onRequestPermissionsResult$3 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$onRequestPermissionsResult$3.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$onRequestPermissionsResult$3 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$onRequestPermissionsResult$3.class.getDeclaredMethod("invoke", dev.togo.rider.offlinemap.LocationSource.Fix.class) != null, "MainActivity$onRequestPermissionsResult$3 invoke(Ldev/togo/rider/offlinemap/LocationSource$Fix;)");
        ok(MainActivity$destSheet$2.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$destSheet$2 extends MainActivityDestSheet2Source");
        ok(Modifier.isPublic(MainActivity$destSheet$2.class.getModifiers()) && Modifier.isFinal(MainActivity$destSheet$2.class.getModifiers()), "MainActivity$destSheet$2 public final");
        ok(MainActivity$destSheet$2.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$destSheet$2 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$destSheet$2.class.getDeclaredField("this$0").getModifiers()), "MainActivity$destSheet$2 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$destSheet$2.class.getDeclaredMethod("invoke", java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class) != null, "MainActivity$destSheet$2 invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$destSheet$2.class.getDeclaredMethod("invoke", double.class, double.class, java.lang.String.class, java.lang.String.class) != null, "MainActivity$destSheet$2 invoke(DDLjava/lang/String;Ljava/lang/String;)");
        ok(MainActivity$loadOrders$2$9$2.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$loadOrders$2$9$2 extends MainActivityLoadOrders292Source");
        ok(Modifier.isPublic(MainActivity$loadOrders$2$9$2.class.getModifiers()) && Modifier.isFinal(MainActivity$loadOrders$2$9$2.class.getModifiers()), "MainActivity$loadOrders$2$9$2 public final");
        ok(MainActivity$loadOrders$2$9$2.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$loadOrders$2$9$2 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$loadOrders$2$9$2.class.getDeclaredField("this$0").getModifiers()), "MainActivity$loadOrders$2$9$2 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$loadOrders$2$9$2.class.getDeclaredMethod("invoke") != null, "MainActivity$loadOrders$2$9$2 invoke()");
        ok(MainActivity$loadOrders$2$9$2.class.getMethod("invoke") != null, "MainActivity$loadOrders$2$9$2 invoke()");
        ok(MainActivity$pickImage$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$pickImage$1 extends MainActivityPickImage1Source");
        ok(Modifier.isPublic(MainActivity$pickImage$1.class.getModifiers()) && Modifier.isFinal(MainActivity$pickImage$1.class.getModifiers()), "MainActivity$pickImage$1 public final");
        ok(MainActivity$pickImage$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.SettingsPage.class, dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$pickImage$1 ctor (Ldev/togo/rider/offlinemap/SettingsPage;Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$pickImage$1.class.getDeclaredField("$it").getModifiers()), "MainActivity$pickImage$1 field $it public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$pickImage$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$pickImage$1 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$pickImage$1.class.getDeclaredMethod("invoke") != null, "MainActivity$pickImage$1 invoke()");
        ok(MainActivity$pickImage$1.class.getMethod("invoke") != null, "MainActivity$pickImage$1 invoke()");
        ok(MainActivity$pushPhoto$1.class.getSuperclass() == java.lang.Object.class, "MainActivity$pushPhoto$1 extends MainActivityPushPhoto1Source");
        ok(Modifier.isPublic(MainActivity$pushPhoto$1.class.getModifiers()) && Modifier.isFinal(MainActivity$pushPhoto$1.class.getModifiers()), "MainActivity$pushPhoto$1 public final");
        ok(MainActivity$pushPhoto$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class) != null, "MainActivity$pushPhoto$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;Ljava/lang/String;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$pushPhoto$1.class.getDeclaredField("$path").getModifiers()), "MainActivity$pushPhoto$1 field $path public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$pushPhoto$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$pushPhoto$1 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$pushPhoto$1.class.getDeclaredMethod("run") != null, "MainActivity$pushPhoto$1 run()");
        ok(dev.togo.rider.offlinemap.MainActivity$pushPhoto$1.class.getDeclaredMethod("run$orig111") != null, "MainActivity$pushPhoto$1 run$orig111()");
        ok(MainActivity$ratingPage$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$ratingPage$1 extends MainActivityRatingPage1Source");
        ok(Modifier.isPublic(MainActivity$ratingPage$1.class.getModifiers()) && Modifier.isFinal(MainActivity$ratingPage$1.class.getModifiers()), "MainActivity$ratingPage$1 public final");
        ok(MainActivity$ratingPage$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.RatingPage.class) != null, "MainActivity$ratingPage$1 ctor (Ldev/togo/rider/offlinemap/RatingPage;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$ratingPage$1.class.getDeclaredField("$it").getModifiers()), "MainActivity$ratingPage$1 field $it public");
        ok(dev.togo.rider.offlinemap.MainActivity$ratingPage$1.class.getDeclaredMethod("invoke") != null, "MainActivity$ratingPage$1 invoke()");
        ok(MainActivity$ratingPage$1.class.getMethod("invoke") != null, "MainActivity$ratingPage$1 invoke()");
        ok(MainActivity$Companion.class.getSuperclass() == java.lang.Object.class, "MainActivity$Companion extends MainActivityCompanionSource");
        ok(Modifier.isPublic(MainActivity$Companion.class.getModifiers()) && Modifier.isFinal(MainActivity$Companion.class.getModifiers()), "MainActivity$Companion public final");
        ok(MainActivity$Companion.class.getDeclaredConstructor() != null, "MainActivity$Companion ctor ()");
        ok(MainActivity$Companion.class.getDeclaredConstructor(kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "MainActivity$Companion ctor (Lkotlin/jvm/internal/DefaultConstructorMarker;)");
        ok(MainActivity$RiderAttribution.class.getSuperclass() == org.maplibre.android.maps.AttributionDialogManager.class, "MainActivity$RiderAttribution extends MainActivityRiderAttributionSource");
        ok(Modifier.isPublic(MainActivity$RiderAttribution.class.getModifiers()) && Modifier.isFinal(MainActivity$RiderAttribution.class.getModifiers()), "MainActivity$RiderAttribution public final");
        ok(MainActivity$RiderAttribution.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, android.content.Context.class, org.maplibre.android.maps.MapLibreMap.class) != null, "MainActivity$RiderAttribution ctor (Ldev/togo/rider/offlinemap/MainActivity;Landroid/content/Context;Lorg/maplibre/android/maps/MapLibreMap;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$RiderAttribution.class.getDeclaredField("this$0").getModifiers()), "MainActivity$RiderAttribution field this$0 public");
        ok(MainActivity$WhenMappings.class.getSuperclass() == java.lang.Object.class, "MainActivity$WhenMappings extends MainActivityWhenMappingsSource");
        ok(Modifier.isPublic(MainActivity$WhenMappings.class.getModifiers()) && Modifier.isFinal(MainActivity$WhenMappings.class.getModifiers()), "MainActivity$WhenMappings public final");
        ok(MainActivity$WhenMappings.class.getDeclaredConstructor() != null, "MainActivity$WhenMappings ctor ()");
        int[] map = dev.togo.rider.offlinemap.MainActivity$WhenMappings.$EnumSwitchMapping$0;
        ok(map.length == MapSheetOrder.Card.values().length,
                "WhenMappings length");
        ok(map[MapSheetOrder.Card.BREAK.ordinal()] == 1, "WhenMappings BREAK=1");
        ok(map[MapSheetOrder.Card.NO_SHIFT_ASSIGNED.ordinal()] == 2,
                "WhenMappings NO_SHIFT_ASSIGNED=2");
        ok(map[MapSheetOrder.Card.NONE.ordinal()] == 3, "WhenMappings NONE=3");
        ok(map[MapSheetOrder.Card.PREPARING.ordinal()] == 4,
                "WhenMappings PREPARING=4");
        ok(map[MapSheetOrder.Card.NO_LOCATION.ordinal()] == 5,
                "WhenMappings NO_LOCATION=5");
        ok(map[MapSheetOrder.Card.ORDER_LOCK_GAP.ordinal()] == 6,
                "WhenMappings ORDER_LOCK_GAP=6");
        ok(map[MapSheetOrder.Card.RETURN_POINT.ordinal()] == 7,
                "WhenMappings RETURN_POINT=7");
        ok(map[MapSheetOrder.Card.DONE.ordinal()] == 8, "WhenMappings DONE=8");
        ok(map[MapSheetOrder.Card.NO_NEXT_ORDER.ordinal()] == 9,
                "WhenMappings NO_NEXT_ORDER=9");
        ok(map[MapSheetOrder.Card.SHIFT.ordinal()] == 10, "WhenMappings SHIFT=10");
        ok(map[MapSheetOrder.Card.NEXT_STOP.ordinal()] == 11,
                "WhenMappings NEXT_STOP=11");
        ok(MainActivity$WhenMappings.$EnumSwitchMapping$0 == map,
                "WhenMappings inherited field");
        OrdersPage.Order order = new OrdersPage.Order("id1", "n", "r", "z",
                "a", "d", "f", false, "k", 30.5, 31.25, null, null, null,
                null, null, null, null, null, null, null, false, null, null);
        ok("id1@30.5,31.25".equals(
                MainActivity$legsSignature$1.INSTANCE.invoke(order).toString()),
                "legsSignature value");
        ok(MainActivity$mapKeptBytes$1$1.INSTANCE.invoke(new File("."))
                == Boolean.FALSE, "mapKeptBytes dir false");
        ok(new MainActivity$renderStops$2(null).invoke() == Boolean.FALSE,
                "renderStops2 no home false");
        ok(new MainActivity$Companion(null) != null, "Companion synthetic ctor");
        ok(Modifier.isPrivate(MainActivity$Companion.class
                .getDeclaredConstructor().getModifiers()),
                "Companion private ctor");
        boolean threw = false;
        try {
            new MainActivity$destSheet$2(null).invoke(0.0, 0.0, null, "s");
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "destSheet label null check");
        threw = false;
        try {
            new MainActivity$showLoginIfNeeded$page$1$1(null, null)
                    .invoke(null, "pw");
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "showLogin page id null check");
        threw = false;
        try {
            new MainActivity$onRequestPermissionsResult$3(null).invoke(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "onRequestPermissionsResult fix null check");
        threw = false;
        try {
            dev.togo.rider.offlinemap.MainActivity$jwtTick$1.run$lambda$1$lambda$0(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "jwtTick lambda0 null check");
        Method show = dev.togo.rider.offlinemap.MainActivity$RiderAttribution.class
                .getDeclaredMethod("showAttributionDialog", String[].class);
        ok(Modifier.isProtected(show.getModifiers()),
                "RiderAttribution showAttributionDialog protected");
        System.out.println("Units18474Test OK " + n + " checks");
    }
}
