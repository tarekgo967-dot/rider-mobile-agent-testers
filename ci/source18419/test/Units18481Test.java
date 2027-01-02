import dev.togo.rider.source18419.MainActivityOnCreateSource;
import dev.togo.rider.source18419.MainActivityRemainingSource;
import dev.togo.rider.source18419.MainActivityStartMapSource;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;
import java.util.*;

/** اختبار وحدات 18481: بقية methods الرئيسي الخام كلها
 * startMap 11 + onCreate 6 + صغير/دورة حياة 69 = 86
 * method، خام 6,550 سطر smali في tree180. انعكاس: كل
 * method منقولة موجودة في سورسها بنفس التوقيع (self أول
 * وسيط لغير static). أجسام Log/Views/خريطة/شبكة لا
 * تستدعى؛ السلوك الحي بوابة محاكي. عيب أصلي محفوظ
 * حرفيًا وقراره لطارق: onActivityResult ترجع عند intent
 * غير null ثم intent.getData() على null فـNPE خارج try.
 * فحوص ذهبية نقية: worker$lambda$6 خيط daemon بالاسم،
 * وaskConfirm$lambda$96 تستدعي Function0. */
public class Units18481Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object got, Object want, String name) {
        n++; if (got == null ? want != null : !got.equals(want))
            throw new AssertionError(name + " got=" + got);
    }

    public static void main(String[] args) throws Exception {
        ok(MainActivityRemainingSource.class.getDeclaredMethod("askConfirm", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, kotlin.jvm.functions.Function0.class) != null, "MainActivityRemainingSource askConfirm");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("askConfirm$lambda$96", kotlin.jvm.functions.Function0.class, android.content.DialogInterface.class, int.class) != null, "MainActivityRemainingSource askConfirm$lambda$96");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("askConfirm$lambda$97", dev.togo.rider.offlinemap.MainActivity.class, android.content.DialogInterface.class, int.class) != null, "MainActivityRemainingSource askConfirm$lambda$97");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("bgPause498", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource bgPause498");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("bottomInset", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource bottomInset");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("decide", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class) != null, "MainActivityRemainingSource decide");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("decide$lambda$46", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class) != null, "MainActivityRemainingSource decide$lambda$46");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("decide$lambda$46$lambda$45", dev.togo.rider.offlinemap.DataApiClient.Outcome.class, dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource decide$lambda$46$lambda$45");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("failStartup", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class, java.lang.Throwable.class) != null, "MainActivityRemainingSource failStartup");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("failStartup$default", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class, java.lang.Throwable.class, int.class, java.lang.Object.class) != null, "MainActivityRemainingSource failStartup$default");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("guardDiag110", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class, java.lang.Throwable.class) != null, "MainActivityRemainingSource guardDiag110");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("holdKindSend", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage.Order.class, boolean.class) != null, "MainActivityRemainingSource holdKindSend");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("injectDemoOrder", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource injectDemoOrder");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("installBackStack", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource installBackStack");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("maybeShowReward", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource maybeShowReward");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("navToRet", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource navToRet");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("ntHandleIntent", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource ntHandleIntent");
        ok(MainActivityOnCreateSource.class.getDeclaredMethod("onCreate$lambda$14", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.MapInstaller.class, android.os.Bundle.class) != null, "MainActivityOnCreateSource onCreate$lambda$14");
        ok(MainActivityOnCreateSource.class.getDeclaredMethod("onCreate$lambda$14$lambda$11", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityOnCreateSource onCreate$lambda$14$lambda$11");
        ok(MainActivityOnCreateSource.class.getDeclaredMethod("onCreate$lambda$14$lambda$12", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.BundledMapSource.class, android.os.Bundle.class) != null, "MainActivityOnCreateSource onCreate$lambda$14$lambda$12");
        ok(MainActivityOnCreateSource.class.getDeclaredMethod("onCreate$lambda$14$lambda$13", dev.togo.rider.offlinemap.MainActivity.class, java.lang.Throwable.class) != null, "MainActivityOnCreateSource onCreate$lambda$14$lambda$13");
        ok(MainActivityOnCreateSource.class.getDeclaredMethod("onCreate$lambda$15", dev.togo.rider.offlinemap.MainActivity.class, android.os.Bundle.class) != null, "MainActivityOnCreateSource onCreate$lambda$15");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("onScopeDenied", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class) != null, "MainActivityRemainingSource onScopeDenied");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("pickStopFromPeek", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class) != null, "MainActivityRemainingSource pickStopFromPeek");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("pickStopFromPeek$lambda$171", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage.Order.class, java.lang.String.class, java.lang.String.class, android.content.DialogInterface.class, int.class) != null, "MainActivityRemainingSource pickStopFromPeek$lambda$171");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("recordSigningCert", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class) != null, "MainActivityRemainingSource recordSigningCert");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("recordStartupDiag", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class, java.lang.Throwable.class) != null, "MainActivityRemainingSource recordStartupDiag");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("recordStartupNumbers", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource recordStartupNumbers");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("refreshAlarmPermissions", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.SettingsPage.class) != null, "MainActivityRemainingSource refreshAlarmPermissions");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("refreshOpenPeek", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource refreshOpenPeek");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("renderOrdersNow", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource renderOrdersNow");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("renderShiftOrNextCard", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.HomeOverlay.class) != null, "MainActivityRemainingSource renderShiftOrNextCard");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("renderStops", dev.togo.rider.offlinemap.MainActivity.class, org.maplibre.android.maps.Style.class) != null, "MainActivityRemainingSource renderStops");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("reorderStopOrders", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class) != null, "MainActivityRemainingSource reorderStopOrders");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("requestLocationPermission", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource requestLocationPermission");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("scheduleScopeRetry", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource scheduleScopeRetry");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("scheduleScopeRetry$lambda$251", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource scheduleScopeRetry$lambda$251");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("seedDemoOrderOnStart", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource seedDemoOrderOnStart");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("seedDemoOrderOnStart$lambda$271", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource seedDemoOrderOnStart$lambda$271");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("setHomeVisible", dev.togo.rider.offlinemap.MainActivity.class, boolean.class) != null, "MainActivityRemainingSource setHomeVisible");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("showScopeDenied", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource showScopeDenied");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("stage", dev.togo.rider.offlinemap.MainActivity.class, int.class, java.lang.String.class) != null, "MainActivityRemainingSource stage");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("startDemoNavigation", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource startDemoNavigation");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("startJwtTicker", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource startJwtTicker");
        ok(MainActivityStartMapSource.class.getDeclaredMethod("startMap", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.BundledMapSource.class, android.os.Bundle.class) != null, "MainActivityStartMapSource startMap");
        ok(MainActivityStartMapSource.class.getDeclaredMethod("startMap$lambda$20", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class) != null, "MainActivityStartMapSource startMap$lambda$20");
        ok(MainActivityStartMapSource.class.getDeclaredMethod("startMap$lambda$30", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.BundledMapSource.class, org.maplibre.android.maps.MapView.class, boolean.class, double.class, double.class) != null, "MainActivityStartMapSource startMap$lambda$30");
        ok(MainActivityStartMapSource.class.getDeclaredMethod("startMap$lambda$30$lambda$27$lambda$25", dev.togo.rider.offlinemap.MapInstaller.class) != null, "MainActivityStartMapSource startMap$lambda$30$lambda$27$lambda$25");
        ok(MainActivityStartMapSource.class.getDeclaredMethod("startMap$lambda$40", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.BundledMapSource.class, dev.togo.rider.offlinemap.HomeOverlay.class, dev.togo.rider.offlinemap.LocationDot.class, org.maplibre.android.maps.MapLibreMap.class) != null, "MainActivityStartMapSource startMap$lambda$40");
        ok(MainActivityStartMapSource.class.getDeclaredMethod("startMap$lambda$40$lambda$31", dev.togo.rider.offlinemap.MainActivity.class, int.class) != null, "MainActivityStartMapSource startMap$lambda$40$lambda$31");
        ok(MainActivityStartMapSource.class.getDeclaredMethod("startMap$lambda$40$lambda$32", dev.togo.rider.offlinemap.MainActivity.class, org.maplibre.android.geometry.LatLng.class) != null, "MainActivityStartMapSource startMap$lambda$40$lambda$32");
        ok(MainActivityStartMapSource.class.getDeclaredMethod("startMap$lambda$40$lambda$33", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityStartMapSource startMap$lambda$40$lambda$33");
        ok(MainActivityStartMapSource.class.getDeclaredMethod("startMap$lambda$40$lambda$39", dev.togo.rider.offlinemap.MainActivity.class, org.maplibre.android.maps.MapLibreMap.class, dev.togo.rider.offlinemap.HomeOverlay.class, dev.togo.rider.offlinemap.LocationDot.class, org.maplibre.android.maps.Style.class) != null, "MainActivityStartMapSource startMap$lambda$40$lambda$39");
        ok(MainActivityStartMapSource.class.getDeclaredMethod("startMap$lambda$40$lambda$39$lambda$35", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityStartMapSource startMap$lambda$40$lambda$39$lambda$35");
        ok(MainActivityStartMapSource.class.getDeclaredMethod("startMap$lambda$40$lambda$39$lambda$36", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityStartMapSource startMap$lambda$40$lambda$39$lambda$36");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("startReadPoll", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource startReadPoll");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("startWhenReady", dev.togo.rider.offlinemap.MainActivity.class, android.os.Bundle.class) != null, "MainActivityRemainingSource startWhenReady");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("stopReadPoll", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource stopReadPoll");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("toggleOrdersPeek", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource toggleOrdersPeek");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("worker$lambda$6", java.lang.Runnable.class) != null, "MainActivityRemainingSource worker$lambda$6");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("consumeOutsideClose", dev.togo.rider.offlinemap.MainActivity.class, java.lang.String.class) != null, "MainActivityRemainingSource consumeOutsideClose");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("dispatchTouchEvent", dev.togo.rider.offlinemap.MainActivity.class, android.view.MotionEvent.class) != null, "MainActivityRemainingSource dispatchTouchEvent");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("getFirstFullFrameNs", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource getFirstFullFrameNs");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("home102CheckUpdate", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource home102CheckUpdate");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("home102Reload", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource home102Reload");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("home102SetOrders", dev.togo.rider.offlinemap.MainActivity.class, java.util.List.class) != null, "MainActivityRemainingSource home102SetOrders");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("home102SignOut", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource home102SignOut");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("ntHome", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource ntHome");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("ntHomeVisible", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource ntHomeVisible");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("ntMenuOpen", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource ntMenuOpen");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("ntPageShow", dev.togo.rider.offlinemap.MainActivity.class, java.util.List.class, java.lang.String.class) != null, "MainActivityRemainingSource ntPageShow");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("ntSetItems", dev.togo.rider.offlinemap.MainActivity.class, java.util.List.class) != null, "MainActivityRemainingSource ntSetItems");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("ntShiftKey", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource ntShiftKey");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("onActivityResult", dev.togo.rider.offlinemap.MainActivity.class, int.class, int.class, android.content.Intent.class) != null, "MainActivityRemainingSource onActivityResult");
        ok(MainActivityOnCreateSource.class.getDeclaredMethod("onCreate", dev.togo.rider.offlinemap.MainActivity.class, android.os.Bundle.class) != null, "MainActivityOnCreateSource onCreate");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("onDestroy", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource onDestroy");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("onLowMemory", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource onLowMemory");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("onNewIntent", dev.togo.rider.offlinemap.MainActivity.class, android.content.Intent.class) != null, "MainActivityRemainingSource onNewIntent");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("onPause", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource onPause");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("onRequestPermissionsResult", dev.togo.rider.offlinemap.MainActivity.class, int.class, java.lang.String[].class, int[].class) != null, "MainActivityRemainingSource onRequestPermissionsResult");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("onResume", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource onResume");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("onSaveInstanceState", dev.togo.rider.offlinemap.MainActivity.class, android.os.Bundle.class) != null, "MainActivityRemainingSource onSaveInstanceState");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("onStart", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource onStart");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("onStop", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource onStop");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("startupStages$app_release", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource startupStages$app_release");
        ok(MainActivityRemainingSource.class.getDeclaredMethod("startupTimings$app_release", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRemainingSource startupTimings$app_release");

        Thread worker = MainActivityRemainingSource
                .worker$lambda$6(new Runnable() {
                    public void run() { }
                });
        eq(worker.getName(), "rider-map-preparation",
                "worker thread name");
        ok(worker.isDaemon(), "worker thread daemon");
        final boolean[] called = {false};
        MainActivityRemainingSource.askConfirm$lambda$96(
                new kotlin.jvm.functions.Function0() {
                    public Object invoke() {
                        called[0] = true;
                        return kotlin.Unit.INSTANCE;
                    }
                }, null, 0);
        ok(called[0], "askConfirm lambda96 invokes onYes");
        System.out.println("Units18481Test OK " + n + " checks");
    }
}
