import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.offlinemap.nav.NavSession$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.nav.NavSession$$ExternalSyntheticLambda1;
import dev.togo.rider.offlinemap.nav.NavSession$Frame101;
import dev.togo.rider.offlinemap.nav.NavSession$Gesture101;
import dev.togo.rider.offlinemap.nav.NavSession$Resume101;
import dev.togo.rider.offlinemap.nav.NavSession$start$2;
import dev.togo.rider.source18419.NavSessionExternalSyntheticLambda0Source;
import dev.togo.rider.source18419.NavSessionExternalSyntheticLambda1Source;
import dev.togo.rider.source18419.NavSessionFrame101Source;
import dev.togo.rider.source18419.NavSessionGesture101Source;
import dev.togo.rider.source18419.NavSessionResume101Source;
import dev.togo.rider.source18419.NavSessionSource;
import dev.togo.rider.source18419.NavSessionStart2Source;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;
import dev.togo.rider.offlinemap.nav.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;
import java.util.*;

/** اختبار وحدات 18467: NavSession الرئيسي وداخلياته (ملاحة من
 * الممنوعات شكلًا وأداءً). قيم ذهبية من smali tree166: وراثة
 * الغلافات السبعة، 70 حقلًا فريدًا (23 حقل 101 مكررة في smali
 * عيب ترقيع أصلي تُعلن مرة واحدة)، توقيعات وأعلام الدوال
 * وaccess$/$r8/$default. لا تُهيَّأ NavSession هنا (كونستركتورها
 * ينشئ OffRouteGate/Regex)؛ السلوك الحي بوابة Revyl. */
public class Units18467Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }

    public static void main(String[] args) throws Exception {
        Class<?> src = NavSessionSource.class;
        ok(NavSession.class.getSuperclass() == src, "wrapper extends source");
        ok(Modifier.isFinal(NavSession.class.getModifiers())
           && Modifier.isPublic(NavSession.class.getModifiers()),
           "wrapper public final");
        ok(NavSession.class.getDeclaredConstructors().length == 2,
           "wrapper ctor count");
        for (Constructor<?> c : NavSession.class.getDeclaredConstructors()) {
            ok(Modifier.isPublic(c.getModifiers()), "wrapper ctor public");
        }
        // لا INSTANCE/Companion في الأصل
        for (Field f : src.getDeclaredFields()) {
            ok(!f.getName().equals("INSTANCE")
               && !f.getName().equals("Companion"),
               "no INSTANCE/Companion " + f.getName());
        }
        Object[][] fields = {
            {"LITE_LABELS", true},
            {"alternative", false},
            {"alternatives", false},
            {"announcedKilometre", false},
            {"announcedStart", false},
            {"arrived", false},
            {"bearing", false},
            {"cameraFixes", false},
            {"cameraIdleListener", true},
            {"cameraListener", true},
            {"customer", false},
            {"fallbackArrived", false},
            {"fallbackTarget", false},
            {"follow", false},
            {"gestureListener101", false},
            {"headingUp", false},
            {"lastAccuracy", false},
            {"lastFixAt", false},
            {"lastLat", false},
            {"lastLng", false},
            {"lastMeters", false},
            {"lastOffCount", false},
            {"lastSpeedMps", false},
            {"lastState", false},
            {"lastStepIndex", false},
            {"legMeters", false},
            {"liteLayers", true},
            {"map", true},
            {"muted", false},
            {"offRouteFixes", false},
            {"offRouteGate", true},
            {"onReroute", false},
            {"overlay", true},
            {"pauseHandler101", false},
            {"pauseRunnable101", false},
            {"progressAt", false},
            {"progressMessage", false},
            {"quarterSpoken", false},
            {"quietUntil", false},
            {"route", false},
            {"running", false},
            {"smoothSpeedMps", false},
            {"spokenLevel", true},
            {"stations", false},
            {"style", false},
            {"voice", true},
            {"zoom", false},
            {"rawLat101", false},
            {"rawLng101", false},
            {"rawSet101", false},
            {"far101", false},
            {"rej101", false},
            {"prevAlong101", false},
            {"prevFixT101", false},
            {"arrLow101", false},
            {"sdp101", false},
            {"sdpSet101", false},
            {"fs101", false},
            {"ft101", false},
            {"posLat101", false},
            {"posLng101", false},
            {"posSet101", false},
            {"tg101", false},
            {"lf101", false},
            {"dm101", false},
            {"padTop101", false},
            {"padBottom101", false},
            {"padCounter101", false},
            {"frameOn101", false},
            {"frameCb101", false}
        };
        ok(src.getDeclaredFields().length == fields.length,
           "field count " + src.getDeclaredFields().length);
        for (Object[] f : fields) {
            Field fld = src.getDeclaredField((String) f[0]);
            int mod = fld.getModifiers();
            ok(Modifier.isPrivate(mod) && !Modifier.isStatic(mod),
               "field private instance " + f[0]);
            ok(Modifier.isFinal(mod) == (Boolean) f[1],
               "field final " + f[0]);
        }
        // الدوال: الاسم والعلم (0=package 1=public 2=private) وstatic
        Object[][] methods = {
            {"$r8$lambda$S7Ruw6m8bwKtIycCGsAfozkgUNo", 1, true},
            {"$r8$lambda$vNkMyZl9UHiKyft7M7Q51u7gJMU", 1, true},
            {"access$getMap$p", 1, true},
            {"bearingTo", 2, false},
            {"cameraIdleListener$lambda$2", 2, true},
            {"cameraListener$lambda$1", 2, true},
            {"drawRoute", 2, false},
            {"fallbackFix", 2, false},
            {"haversine", 2, false},
            {"liteMap", 2, false},
            {"offCountChanged", 2, false},
            {"online", 2, false},
            {"push", 2, false},
            {"push$default", 0, true},
            {"quarterMaybe", 2, false},
            {"speakIfDue", 2, false},
            {"start$default", 1, true},
            {"statusText", 2, false},
            {"vibrateArrival", 2, false},
            {"vibrateMillis", 2, false},
            {"cancelPause101", 1, false},
            {"drawLegFull101", 1, false},
            {"getAlternative", 1, false},
            {"getFollow", 1, false},
            {"getHeadingUp", 1, false},
            {"getMuted", 1, false},
            {"getOnReroute", 1, false},
            {"installGesture101", 1, false},
            {"installLayers", 1, false},
            {"isRunning", 1, false},
            {"nav053AltRefresh", 1, false},
            {"nav053ApplyAlternatives", 1, false},
            {"nav053DestLatLng", 1, false},
            {"nav053RefreshStreet", 1, false},
            {"nav053Snapshot", 1, false},
            {"nav053Start", 1, false},
            {"nav053Stop", 1, false},
            {"navPause101", 1, false},
            {"navResume101", 1, false},
            {"onFix", 1, false},
            {"overview", 1, false},
            {"recenter", 1, false},
            {"removeGesture101", 1, false},
            {"resetNav101", 1, false},
            {"sayNextOrder", 1, false},
            {"setAlternative", 1, false},
            {"setFollow", 1, false},
            {"setHeadingUp", 1, false},
            {"setMuted", 1, false},
            {"setOnReroute", 1, false},
            {"setStations", 1, false},
            {"setTripVisible101", 1, false},
            {"sheetBottom101", 1, false},
            {"showBannerProgress", 1, false},
            {"showProgress", 1, false},
            {"start", 1, false},
            {"startFallback", 1, false},
            {"stop", 1, false},
            {"switchToAlternative", 1, false},
            {"tick", 1, false},
            {"toggleMute", 1, false},
            {"navFrameStart101", 1, false},
            {"navFrameStop101", 1, false},
            {"navFrame101", 1, false},
            {"navArrowInstall101", 2, false},
            {"navArrowUpdate101", 2, false},
            {"navArrowHide101", 2, false},
            {"navJump101", 2, false},
            {"navWeak101", 2, false},
            {"navResetVoice101", 2, false},
            {"navInitRoute101", 2, false}
        };
        Map<String, Method> byName = new HashMap<String, Method>();
        for (Method m : src.getDeclaredMethods()) {
            ok(!byName.containsKey(m.getName()), "dup method " + m.getName());
            byName.put(m.getName(), m);
        }
        ok(byName.size() == methods.length,
           "method count " + byName.size());
        for (Object[] row : methods) {
            Method m = byName.get((String) row[0]);
            ok(m != null, "method exists " + row[0]);
            int mod = m.getModifiers();
            int flag = Modifier.isPublic(mod) ? 1
                : (Modifier.isPrivate(mod) ? 2 : 0);
            ok(flag == (Integer) row[1], "method flag " + row[0]);
            ok(Modifier.isStatic(mod) == (Boolean) row[2],
               "method static " + row[0]);
        }
        // الغلافات الداخلية ترث سورسها وكونستركتوراتها public
        ok(NavSession$Frame101.class.getSuperclass()
           == NavSessionFrame101Source.class, "Frame101 wrapper");
        ok(NavSession$Gesture101.class.getSuperclass()
           == NavSessionGesture101Source.class, "Gesture101 wrapper");
        ok(NavSession$Resume101.class.getSuperclass()
           == NavSessionResume101Source.class, "Resume101 wrapper");
        ok(NavSession$start$2.class.getSuperclass()
           == NavSessionStart2Source.class, "start$2 wrapper");
        ok(NavSession$$ExternalSyntheticLambda0.class.getSuperclass()
           == NavSessionExternalSyntheticLambda0Source.class, "lambda0 wrapper");
        ok(NavSession$$ExternalSyntheticLambda1.class.getSuperclass()
           == NavSessionExternalSyntheticLambda1Source.class, "lambda1 wrapper");
        Class<?>[] wrappers = {NavSession$Frame101.class,
            NavSession$Gesture101.class, NavSession$Resume101.class,
            NavSession$start$2.class,
            NavSession$$ExternalSyntheticLambda0.class,
            NavSession$$ExternalSyntheticLambda1.class};
        for (Class<?> w : wrappers) {
            ok(Modifier.isPublic(w.getModifiers())
               && Modifier.isFinal(w.getModifiers()),
               "inner wrapper public final " + w.getSimpleName());
            Constructor<?> c = w.getDeclaredConstructor(NavSession.class);
            ok(Modifier.isPublic(c.getModifiers()),
               "inner ctor public " + w.getSimpleName());
        }
        // سلوك داخليات بلا جلسة: حقولها null وstart$2 يرجع null
        NavSession$Frame101 frame = new NavSession$Frame101(null);
        ok(frame.session == null, "Frame101 session null");
        NavSession$Gesture101 gesture = new NavSession$Gesture101(null);
        gesture.onCameraMoveStarted(0);
        ok(true, "Gesture101 reason 0 no-op");
        NavSession$start$2 proj = new NavSession$start$2(null);
        ok(proj.this$0 == null, "start$2 this$0 null");
        ok(proj.invoke(29.9773d, 30.9498d) == null,
           "start$2 invoke failure null");
        ok(proj.invoke(Double.valueOf(29.9773d),
               Double.valueOf(30.9498d)) == null,
           "start$2 bridge failure null");
        NavSession$$ExternalSyntheticLambda0 l0 =
            new NavSession$$ExternalSyntheticLambda0(null);
        ok(l0.f$0 == null, "lambda0 f$0 null");
        NavSession$$ExternalSyntheticLambda1 l1 =
            new NavSession$$ExternalSyntheticLambda1(null);
        ok(l1.f$0 == null, "lambda1 f$0 null");
        System.out.println("Units18467Test OK " + n + " checks");
    }
}
