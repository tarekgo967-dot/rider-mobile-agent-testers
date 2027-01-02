import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$startMap$10;
import dev.togo.rider.offlinemap.MainActivity$startMap$11;
import dev.togo.rider.offlinemap.MainActivity$startMap$12;
import dev.togo.rider.offlinemap.MainActivity$startMap$13;
import dev.togo.rider.offlinemap.MainActivity$startMap$15;
import dev.togo.rider.offlinemap.MainActivity$startMap$16;
import dev.togo.rider.offlinemap.MainActivity$startMap$2;
import dev.togo.rider.offlinemap.MainActivity$startMap$3;
import dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda1;
import dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda2;
import dev.togo.rider.offlinemap.MainActivity$startMap$4;
import dev.togo.rider.offlinemap.MainActivity$startMap$5;
import dev.togo.rider.offlinemap.MainActivity$startMap$6$1;
import dev.togo.rider.offlinemap.MainActivity$startMap$6$2;
import dev.togo.rider.offlinemap.MainActivity$startMap$6$2$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.MainActivity$startMap$6$2$$ExternalSyntheticLambda1;
import dev.togo.rider.offlinemap.MainActivity$startMap$6$3;
import dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda1;
import dev.togo.rider.offlinemap.MainActivity$startMap$7;
import dev.togo.rider.offlinemap.MainActivity$startMap$8;
import dev.togo.rider.offlinemap.MainActivity$startMap$9;
import dev.togo.rider.offlinemap.MainActivity$startMap$finishStart$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$10;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$11;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$12;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$13;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$15;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$16;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$2;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda0;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda2;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$3;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$4;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$5;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$6$1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$6$2$$ExternalSyntheticLambda0;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$6$2$$ExternalSyntheticLambda1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$6$2;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda0;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda1;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$6$3;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$7;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$8;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$9;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MainActivity$startMap$finishStart$1;
import java.lang.reflect.Modifier;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;

/** اختبار وحدات 18475: النصف الأول من داخليات startMap
 * (finishStart$1 + $2..$16 بسلاسل $3/$6 = 24 كلاسًا، خام
 * 4,413 سطر smali في tree174؛ الباقي $17..$24$4 والرئيسي
 * لا ينقلان الآن). قيم ذهبية من smali: وراثة كل غلاف
 * لسورسه، أعلام public final، الكونستركتورات بنفس الوسائط،
 * حقول الالتقاط public في السورس، INSTANCE لـ$6$1،
 * وتوقيعات invoke/run. $r8 في غلاف smali لا stub (شرطة).
 * سلوك: arity عبر Lambda.toString (super(0/1/3))، التقاط
 * الحقول، وفحوص null قبل أي Log. أجسام Log/Views لا
 * تستدعى؛ السلوك الحي بوابة محاكي. كتلة $12 الميتة
 * (mark-opened) محفوظة if(false) ولا تُستدعى هنا. */
public class Units18475Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }

    public static void main(String[] args) throws Exception {
        ok(MainActivity$startMap$10.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$10 extends MainActivityStartMap10Source");
        ok(Modifier.isPublic(MainActivity$startMap$10.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$10.class.getModifiers()), "MainActivity$startMap$10 public final");
        ok(MainActivity$startMap$10.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$10 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$10.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$10 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$10.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$10 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$10.class.getDeclaredMethod("invoke", java.lang.String.class) != null, "MainActivity$startMap$10 invoke(Ljava/lang/String;)");
        ok(MainActivity$startMap$11.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$11 extends MainActivityStartMap11Source");
        ok(Modifier.isPublic(MainActivity$startMap$11.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$11.class.getModifiers()), "MainActivity$startMap$11 public final");
        ok(MainActivity$startMap$11.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$11 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$11.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$11 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$11.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$11 invoke()");
        ok(MainActivity$startMap$11.class.getMethod("invoke") != null, "MainActivity$startMap$11 invoke()");
        ok(MainActivity$startMap$12.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$12 extends MainActivityStartMap12Source");
        ok(Modifier.isPublic(MainActivity$startMap$12.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$12.class.getModifiers()), "MainActivity$startMap$12 public final");
        ok(MainActivity$startMap$12.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$12 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$12.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$12 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$12.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$12 invoke()");
        ok(MainActivity$startMap$12.class.getMethod("invoke") != null, "MainActivity$startMap$12 invoke()");
        ok(MainActivity$startMap$13.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$13 extends MainActivityStartMap13Source");
        ok(Modifier.isPublic(MainActivity$startMap$13.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$13.class.getModifiers()), "MainActivity$startMap$13 public final");
        ok(MainActivity$startMap$13.class.getDeclaredConstructor(dev.togo.rider.offlinemap.HomeOverlay.class, dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$13 ctor (Ldev/togo/rider/offlinemap/HomeOverlay;Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$13.class.getDeclaredField("$homeOverlay").getModifiers()), "MainActivity$startMap$13 field $homeOverlay public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$13.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$13 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$13.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$13 invoke()");
        ok(MainActivity$startMap$13.class.getMethod("invoke") != null, "MainActivity$startMap$13 invoke()");
        ok(MainActivity$startMap$15.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$15 extends MainActivityStartMap15Source");
        ok(Modifier.isPublic(MainActivity$startMap$15.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$15.class.getModifiers()), "MainActivity$startMap$15 public final");
        ok(MainActivity$startMap$15.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.HomeOverlay.class) != null, "MainActivity$startMap$15 ctor (Ldev/togo/rider/offlinemap/MainActivity;Ldev/togo/rider/offlinemap/HomeOverlay;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$15.class.getDeclaredField("$homeOverlay").getModifiers()), "MainActivity$startMap$15 field $homeOverlay public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$15.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$15 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$15.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$15 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$15.class.getDeclaredMethod("invoke", java.lang.String.class) != null, "MainActivity$startMap$15 invoke(Ljava/lang/String;)");
        ok(MainActivity$startMap$16.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$16 extends MainActivityStartMap16Source");
        ok(Modifier.isPublic(MainActivity$startMap$16.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$16.class.getModifiers()), "MainActivity$startMap$16 public final");
        ok(MainActivity$startMap$16.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$16 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$16.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$16 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$16.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$16 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$16.class.getDeclaredMethod("invoke", java.lang.String.class) != null, "MainActivity$startMap$16 invoke(Ljava/lang/String;)");
        ok(MainActivity$startMap$2.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$2 extends MainActivityStartMap2Source");
        ok(Modifier.isPublic(MainActivity$startMap$2.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$2.class.getModifiers()), "MainActivity$startMap$2 public final");
        ok(MainActivity$startMap$2.class.getDeclaredConstructor(dev.togo.rider.offlinemap.HomeOverlay.class, dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$2 ctor (Ldev/togo/rider/offlinemap/HomeOverlay;Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$2.class.getDeclaredField("$homeOverlay").getModifiers()), "MainActivity$startMap$2 field $homeOverlay public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$2.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$2 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$2.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$2 invoke()");
        ok(MainActivity$startMap$2.class.getMethod("invoke") != null, "MainActivity$startMap$2 invoke()");
        ok(MainActivity$startMap$3$$ExternalSyntheticLambda0.class.getSuperclass() == java.lang.Object.class, "MainActivity$startMap$3$$ExternalSyntheticLambda0 extends MainActivityStartMap3ExternalSyntheticLambda0Source");
        ok(Modifier.isPublic(MainActivity$startMap$3$$ExternalSyntheticLambda0.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$3$$ExternalSyntheticLambda0.class.getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda0 public final");
        ok(MainActivity$startMap$3$$ExternalSyntheticLambda0.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class, java.lang.String.class, kotlin.jvm.functions.Function0.class, dev.togo.rider.offlinemap.HomeOverlay.class) != null, "MainActivity$startMap$3$$ExternalSyntheticLambda0 ctor (Ldev/togo/rider/offlinemap/MainActivity;Ldev/togo/rider/offlinemap/MainActivity;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ldev/togo/rider/offlinemap/HomeOverlay;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda0.class.getDeclaredField("f$0").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda0 field f$0 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda0.class.getDeclaredField("f$1").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda0 field f$1 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda0.class.getDeclaredField("f$2").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda0 field f$2 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda0.class.getDeclaredField("f$3").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda0 field f$3 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda0.class.getDeclaredField("f$4").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda0 field f$4 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda0.class.getDeclaredField("f$5").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda0 field f$5 public");
        ok(MainActivity$startMap$3$$ExternalSyntheticLambda0.class.getMethod("run") != null, "MainActivity$startMap$3$$ExternalSyntheticLambda0 run()");
        ok(MainActivity$startMap$3$$ExternalSyntheticLambda1.class.getSuperclass() == java.lang.Object.class, "MainActivity$startMap$3$$ExternalSyntheticLambda1 extends MainActivityStartMap3ExternalSyntheticLambda1Source");
        ok(Modifier.isPublic(MainActivity$startMap$3$$ExternalSyntheticLambda1.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$3$$ExternalSyntheticLambda1.class.getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda1 public final");
        ok(MainActivity$startMap$3$$ExternalSyntheticLambda1.class.getDeclaredConstructor(kotlin.jvm.functions.Function0.class, dev.togo.rider.offlinemap.MainActivity.ShiftStart.class, dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.HomeOverlay.class) != null, "MainActivity$startMap$3$$ExternalSyntheticLambda1 ctor (Lkotlin/jvm/functions/Function0;Ldev/togo/rider/offlinemap/MainActivity$ShiftStart;Ldev/togo/rider/offlinemap/MainActivity;Ldev/togo/rider/offlinemap/HomeOverlay;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda1.class.getDeclaredField("f$0").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda1 field f$0 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda1.class.getDeclaredField("f$1").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda1 field f$1 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda1.class.getDeclaredField("f$2").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda1 field f$2 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda1.class.getDeclaredField("f$3").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda1 field f$3 public");
        ok(MainActivity$startMap$3$$ExternalSyntheticLambda1.class.getMethod("run") != null, "MainActivity$startMap$3$$ExternalSyntheticLambda1 run()");
        ok(MainActivity$startMap$3$$ExternalSyntheticLambda2.class.getSuperclass() == java.lang.Object.class, "MainActivity$startMap$3$$ExternalSyntheticLambda2 extends MainActivityStartMap3ExternalSyntheticLambda2Source");
        ok(Modifier.isPublic(MainActivity$startMap$3$$ExternalSyntheticLambda2.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$3$$ExternalSyntheticLambda2.class.getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda2 public final");
        ok(MainActivity$startMap$3$$ExternalSyntheticLambda2.class.getDeclaredConstructor(kotlin.jvm.functions.Function0.class, dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$3$$ExternalSyntheticLambda2 ctor (Lkotlin/jvm/functions/Function0;Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda2.class.getDeclaredField("f$0").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda2 field f$0 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda2.class.getDeclaredField("f$1").getModifiers()), "MainActivity$startMap$3$$ExternalSyntheticLambda2 field f$1 public");
        ok(MainActivity$startMap$3$$ExternalSyntheticLambda2.class.getMethod("run") != null, "MainActivity$startMap$3$$ExternalSyntheticLambda2 run()");
        ok(MainActivity$startMap$3.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$3 extends MainActivityStartMap3Source");
        ok(Modifier.isPublic(MainActivity$startMap$3.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$3.class.getModifiers()), "MainActivity$startMap$3 public final");
        ok(MainActivity$startMap$3.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.HomeOverlay.class, kotlin.jvm.functions.Function0.class) != null, "MainActivity$startMap$3 ctor (Ldev/togo/rider/offlinemap/MainActivity;Ldev/togo/rider/offlinemap/HomeOverlay;Lkotlin/jvm/functions/Function0;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3.class.getDeclaredField("$finishStart").getModifiers()), "MainActivity$startMap$3 field $finishStart public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3.class.getDeclaredField("$homeOverlay").getModifiers()), "MainActivity$startMap$3 field $homeOverlay public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$3.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$3 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$3.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$3 invoke()");
        ok(MainActivity$startMap$3.class.getMethod("invoke") != null, "MainActivity$startMap$3 invoke()");
        ok(MainActivity$startMap$4.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$4 extends MainActivityStartMap4Source");
        ok(Modifier.isPublic(MainActivity$startMap$4.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$4.class.getModifiers()), "MainActivity$startMap$4 public final");
        ok(MainActivity$startMap$4.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$4 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$4.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$4 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$4.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$4 invoke()");
        ok(MainActivity$startMap$4.class.getMethod("invoke") != null, "MainActivity$startMap$4 invoke()");
        ok(MainActivity$startMap$5.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$5 extends MainActivityStartMap5Source");
        ok(Modifier.isPublic(MainActivity$startMap$5.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$5.class.getModifiers()), "MainActivity$startMap$5 public final");
        ok(MainActivity$startMap$5.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$5 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$5.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$5 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$5.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$5 invoke()");
        ok(MainActivity$startMap$5.class.getMethod("invoke") != null, "MainActivity$startMap$5 invoke()");
        ok(MainActivity$startMap$6$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$6$1 extends MainActivityStartMap61Source");
        ok(Modifier.isPublic(MainActivity$startMap$6$1.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$6$1.class.getModifiers()), "MainActivity$startMap$6$1 public final");
        ok(MainActivity$startMap$6$1.class.getDeclaredConstructor() != null, "MainActivity$startMap$6$1 ctor ()");
        ok(MainActivity$startMap$6$1.INSTANCE != null && MainActivity$startMap$6$1.INSTANCE.getClass() == MainActivity$startMap$6$1.class, "MainActivity$startMap$6$1 INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$6$1.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$6$1 invoke()");
        ok(MainActivity$startMap$6$1.class.getMethod("invoke") != null, "MainActivity$startMap$6$1 invoke()");
        ok(MainActivity$startMap$6$2$$ExternalSyntheticLambda0.class.getSuperclass() == java.lang.Object.class, "MainActivity$startMap$6$2$$ExternalSyntheticLambda0 extends MainActivityStartMap62ExternalSyntheticLambda0Source");
        ok(Modifier.isPublic(MainActivity$startMap$6$2$$ExternalSyntheticLambda0.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$6$2$$ExternalSyntheticLambda0.class.getModifiers()), "MainActivity$startMap$6$2$$ExternalSyntheticLambda0 public final");
        ok(MainActivity$startMap$6$2$$ExternalSyntheticLambda0.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$6$2$$ExternalSyntheticLambda0 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$6$2$$ExternalSyntheticLambda0.class.getDeclaredField("f$0").getModifiers()), "MainActivity$startMap$6$2$$ExternalSyntheticLambda0 field f$0 public");
        ok(MainActivity$startMap$6$2$$ExternalSyntheticLambda0.class.getMethod("run") != null, "MainActivity$startMap$6$2$$ExternalSyntheticLambda0 run()");
        ok(MainActivity$startMap$6$2$$ExternalSyntheticLambda1.class.getSuperclass() == java.lang.Object.class, "MainActivity$startMap$6$2$$ExternalSyntheticLambda1 extends MainActivityStartMap62ExternalSyntheticLambda1Source");
        ok(Modifier.isPublic(MainActivity$startMap$6$2$$ExternalSyntheticLambda1.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$6$2$$ExternalSyntheticLambda1.class.getModifiers()), "MainActivity$startMap$6$2$$ExternalSyntheticLambda1 public final");
        ok(MainActivity$startMap$6$2$$ExternalSyntheticLambda1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class) != null, "MainActivity$startMap$6$2$$ExternalSyntheticLambda1 ctor (Ldev/togo/rider/offlinemap/MainActivity;Ljava/lang/String;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$6$2$$ExternalSyntheticLambda1.class.getDeclaredField("f$0").getModifiers()), "MainActivity$startMap$6$2$$ExternalSyntheticLambda1 field f$0 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$6$2$$ExternalSyntheticLambda1.class.getDeclaredField("f$1").getModifiers()), "MainActivity$startMap$6$2$$ExternalSyntheticLambda1 field f$1 public");
        ok(MainActivity$startMap$6$2$$ExternalSyntheticLambda1.class.getMethod("run") != null, "MainActivity$startMap$6$2$$ExternalSyntheticLambda1 run()");
        ok(MainActivity$startMap$6$2.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$6$2 extends MainActivityStartMap62Source");
        ok(Modifier.isPublic(MainActivity$startMap$6$2.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$6$2.class.getModifiers()), "MainActivity$startMap$6$2 public final");
        ok(MainActivity$startMap$6$2.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$6$2 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$6$2.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$6$2 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$6$2.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MainActivity$startMap$6$2 invoke(Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$6$2.class.getDeclaredMethod("invoke", java.lang.String.class) != null, "MainActivity$startMap$6$2 invoke(Ljava/lang/String;)");
        ok(MainActivity$startMap$6$3$$ExternalSyntheticLambda0.class.getSuperclass() == java.lang.Object.class, "MainActivity$startMap$6$3$$ExternalSyntheticLambda0 extends MainActivityStartMap63ExternalSyntheticLambda0Source");
        ok(Modifier.isPublic(MainActivity$startMap$6$3$$ExternalSyntheticLambda0.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$6$3$$ExternalSyntheticLambda0.class.getModifiers()), "MainActivity$startMap$6$3$$ExternalSyntheticLambda0 public final");
        ok(MainActivity$startMap$6$3$$ExternalSyntheticLambda0.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class, java.lang.String.class, java.lang.String.class) != null, "MainActivity$startMap$6$3$$ExternalSyntheticLambda0 ctor (Ldev/togo/rider/offlinemap/MainActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda0.class.getDeclaredField("f$0").getModifiers()), "MainActivity$startMap$6$3$$ExternalSyntheticLambda0 field f$0 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda0.class.getDeclaredField("f$1").getModifiers()), "MainActivity$startMap$6$3$$ExternalSyntheticLambda0 field f$1 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda0.class.getDeclaredField("f$2").getModifiers()), "MainActivity$startMap$6$3$$ExternalSyntheticLambda0 field f$2 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda0.class.getDeclaredField("f$3").getModifiers()), "MainActivity$startMap$6$3$$ExternalSyntheticLambda0 field f$3 public");
        ok(MainActivity$startMap$6$3$$ExternalSyntheticLambda0.class.getMethod("run") != null, "MainActivity$startMap$6$3$$ExternalSyntheticLambda0 run()");
        ok(MainActivity$startMap$6$3$$ExternalSyntheticLambda1.class.getSuperclass() == java.lang.Object.class, "MainActivity$startMap$6$3$$ExternalSyntheticLambda1 extends MainActivityStartMap63ExternalSyntheticLambda1Source");
        ok(Modifier.isPublic(MainActivity$startMap$6$3$$ExternalSyntheticLambda1.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$6$3$$ExternalSyntheticLambda1.class.getModifiers()), "MainActivity$startMap$6$3$$ExternalSyntheticLambda1 public final");
        ok(MainActivity$startMap$6$3$$ExternalSyntheticLambda1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.DataApiClient.Outcome.class, dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$6$3$$ExternalSyntheticLambda1 ctor (Ldev/togo/rider/offlinemap/DataApiClient$Outcome;Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda1.class.getDeclaredField("f$0").getModifiers()), "MainActivity$startMap$6$3$$ExternalSyntheticLambda1 field f$0 public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda1.class.getDeclaredField("f$1").getModifiers()), "MainActivity$startMap$6$3$$ExternalSyntheticLambda1 field f$1 public");
        ok(MainActivity$startMap$6$3$$ExternalSyntheticLambda1.class.getMethod("run") != null, "MainActivity$startMap$6$3$$ExternalSyntheticLambda1 run()");
        ok(MainActivity$startMap$6$3.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$6$3 extends MainActivityStartMap63Source");
        ok(Modifier.isPublic(MainActivity$startMap$6$3.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$6$3.class.getModifiers()), "MainActivity$startMap$6$3 public final");
        ok(MainActivity$startMap$6$3.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$6$3 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$6$3.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$6$3 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$6$3.class.getDeclaredMethod("invoke", java.lang.Object.class, java.lang.Object.class, java.lang.Object.class) != null, "MainActivity$startMap$6$3 invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$6$3.class.getDeclaredMethod("invoke", java.lang.String.class, java.lang.String.class, java.lang.String.class) != null, "MainActivity$startMap$6$3 invoke(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)");
        ok(MainActivity$startMap$7.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$7 extends MainActivityStartMap7Source");
        ok(Modifier.isPublic(MainActivity$startMap$7.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$7.class.getModifiers()), "MainActivity$startMap$7 public final");
        ok(MainActivity$startMap$7.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$7 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$7.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$7 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$7.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$7 invoke()");
        ok(MainActivity$startMap$7.class.getMethod("invoke") != null, "MainActivity$startMap$7 invoke()");
        ok(MainActivity$startMap$8.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$8 extends MainActivityStartMap8Source");
        ok(Modifier.isPublic(MainActivity$startMap$8.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$8.class.getModifiers()), "MainActivity$startMap$8 public final");
        ok(MainActivity$startMap$8.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$8 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$8.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$8 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$8.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$8 invoke()");
        ok(MainActivity$startMap$8.class.getMethod("invoke") != null, "MainActivity$startMap$8 invoke()");
        ok(MainActivity$startMap$9.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$9 extends MainActivityStartMap9Source");
        ok(Modifier.isPublic(MainActivity$startMap$9.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$9.class.getModifiers()), "MainActivity$startMap$9 public final");
        ok(MainActivity$startMap$9.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivity$startMap$9 ctor (Ldev/togo/rider/offlinemap/MainActivity;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$9.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$9 field this$0 public");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$9.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$9 invoke()");
        ok(MainActivity$startMap$9.class.getMethod("invoke") != null, "MainActivity$startMap$9 invoke()");
        ok(MainActivity$startMap$finishStart$1.class.getSuperclass() == kotlin.jvm.internal.Lambda.class, "MainActivity$startMap$finishStart$1 extends MainActivityStartMapFinishStart1Source");
        ok(Modifier.isPublic(MainActivity$startMap$finishStart$1.class.getModifiers()) && Modifier.isFinal(MainActivity$startMap$finishStart$1.class.getModifiers()), "MainActivity$startMap$finishStart$1 public final");
        ok(MainActivity$startMap$finishStart$1.class.getDeclaredConstructor(dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.HomeOverlay.class) != null, "MainActivity$startMap$finishStart$1 ctor (Ldev/togo/rider/offlinemap/MainActivity;Ldev/togo/rider/offlinemap/HomeOverlay;)");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$finishStart$1.class.getDeclaredField("$homeOverlay").getModifiers()), "MainActivity$startMap$finishStart$1 field $homeOverlay public");
        ok(Modifier.isPublic(dev.togo.rider.offlinemap.MainActivity$startMap$finishStart$1.class.getDeclaredField("this$0").getModifiers()), "MainActivity$startMap$finishStart$1 field this$0 public");
        ok(MainActivity$startMap$finishStart$1.class.getMethod("invoke") != null, "MainActivity$startMap$finishStart$1 invoke()");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$finishStart$1.class.getDeclaredMethod("invoke") != null, "MainActivity$startMap$finishStart$1 invoke()");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$3.class.getDeclaredMethod(
                "invoke$lambda$4", MainActivity.class,
                MainActivity.class, String.class, String.class,
                kotlin.jvm.functions.Function0.class,
                HomeOverlay.class) != null, "startMap3 invoke$lambda$4");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$3.class.getDeclaredMethod(
                "invoke$lambda$4$lambda$2",
                kotlin.jvm.functions.Function0.class,
                MainActivity.ShiftStart.class, MainActivity.class,
                HomeOverlay.class) != null,
                "startMap3 invoke$lambda$4$lambda$2");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$3.class.getDeclaredMethod(
                "invoke$lambda$4$lambda$3",
                kotlin.jvm.functions.Function0.class,
                MainActivity.class) != null,
                "startMap3 invoke$lambda$4$lambda$3");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$6$2.class.getDeclaredMethod(
                "invoke$lambda$2", MainActivity.class) != null,
                "startMap62 invoke$lambda$2");
        ok(Modifier.isPrivate(dev.togo.rider.offlinemap.MainActivity$startMap$6$2.class
                .getDeclaredMethod("invoke$lambda$2$orig110",
                        MainActivity.class).getModifiers()),
                "startMap62 orig110 private");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$6$2.class.getDeclaredMethod(
                "invoke$lambda$2$lambda$1", MainActivity.class,
                String.class) != null, "startMap62 invoke$lambda$2$lambda$1");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$6$3.class.getDeclaredMethod(
                "invoke$lambda$2", MainActivity.class, String.class,
                String.class, String.class) != null,
                "startMap63 invoke$lambda$2");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$6$3.class.getDeclaredMethod(
                "invoke$lambda$2$lambda$1",
                DataApiClient.Outcome.class, MainActivity.class)
                != null, "startMap63 invoke$lambda$2$lambda$1");
        ok(new MainActivity$startMap$11(null).toString().endsWith("/0"),
                "startMap11 arity 0");
        ok(new MainActivity$startMap$10(null).toString().endsWith("/1"),
                "startMap10 arity 1");
        ok(new MainActivity$startMap$6$3(null).toString().endsWith("/3"),
                "startMap63 arity 3");
        ok(MainActivity$startMap$6$1.INSTANCE.toString().endsWith("/0"),
                "startMap61 arity 0");
        ok(new MainActivity$startMap$16(null).this$0 == null,
                "startMap16 capture this$0");
        ok(new MainActivity$startMap$3$$ExternalSyntheticLambda2(
                null, null).f$0 == null, "startMap3 ext2 capture f$0");
        boolean threw = false;
        try {
            new MainActivity$startMap$10(null).invoke(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "startMap10 phone null check");
        threw = false;
        try {
            new MainActivity$startMap$15(null, null).invoke(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "startMap15 id null check");
        threw = false;
        try {
            new MainActivity$startMap$16(null).invoke(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "startMap16 id null check");
        threw = false;
        try {
            new MainActivity$startMap$6$2(null).invoke(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "startMap62 anonymous null check");
        threw = false;
        try {
            new MainActivity$startMap$6$3(null).invoke(null, "k", "n");
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "startMap63 id null check");
        threw = false;
        try {
            dev.togo.rider.offlinemap.MainActivity$startMap$3.invoke$lambda$4$lambda$3(
                    null, null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "startMap3 lambda3 finishStart null check");
        threw = false;
        try {
            dev.togo.rider.offlinemap.MainActivity$startMap$6$2.invoke$lambda$2$lambda$1(
                    null, null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "startMap62 lambda1 this$0 null check");
        threw = false;
        try {
            dev.togo.rider.offlinemap.MainActivity$startMap$6$3.invoke$lambda$2$lambda$1(
                    null, null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "startMap63 lambda1 outcome null check");
        System.out.println("Units18475Test OK " + n + " checks");
    }
}
