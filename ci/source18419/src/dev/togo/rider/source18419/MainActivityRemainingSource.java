package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.BuildConfig;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.Home103;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda53;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda54;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda56;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda70;
import dev.togo.rider.offlinemap.MainActivity$installBackStack$1;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.NavBgService;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.Partial102;
import dev.togo.rider.offlinemap.ReturnFix108;
import dev.togo.rider.offlinemap.ReturnPoint;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.SessionGate;
import dev.togo.rider.offlinemap.StartupSplashView;
import dev.togo.rider.offlinemap.Ui102;
import dev.togo.rider.offlinemap.WriteKey;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.offlinemap.nav.NavDestination;
import dev.togo.rider.offlinemap.nav.NavOverlay;
import dev.togo.rider.offlinemap.nav.NavRunner;
import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.offlinemap.nav.StopPins;
import dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import org.maplibre.android.MapLibre;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.MapView;
import org.maplibre.android.maps.Style;
import org.maplibre.android.module.http.HttpRequestUtil;

/** 18481: بقية methods الرئيسي الخام الصغيرة/دورة الحياة (خام 4,379/69 سطر smali في tree180) منقولة حرفيًا؛ الغلاف في MainActivity.smali بنفس التوقيع والأعلام يفوّض لهذه static، ونداءات super عبر access$super* الموثقة في patch181. الحقول تبقى في الرئيسي عبر access$get/set$p وlocation/TAG العامة مباشرة. عيب أصلي محفوظ حرفيًا وقراره لطارق: onActivityResult ترجع عند intent غير null ثم تنادي intent.getData() على null فـNPE خارج try، وترجع عند data غير null؛ وrenderShiftOrNextCard تعرض البطاقة في كل الفروع كما smali. الممنوعات والخريطة والمطوية حرفيًا بلا تغيير شكل/أداء. رفع علم فقط: private/protected -> public static. */
public final class MainActivityRemainingSource {
    private MainActivityRemainingSource() {
    }

    public static void askConfirm(MainActivity self, String title, String message, String okLabel, Function0 onYes) {
        Context context = (Context) self;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        int i = (int) (20 * linearLayout.getResources().getDisplayMetrics().density);
        linearLayout.setPadding(i, i, i, i);
        TextView textView = new TextView(context);
        textView.setText(message);
        textView.setTextSize(15.0f);
        textView.setTextColor(-15656921);
        textView.setGravity(17);
        linearLayout.addView(textView);
        linearLayout.setPadding(0, 0, 0, 0);
        Ui102.sheet(context, title, linearLayout, okLabel, new MainActivity$$ExternalSyntheticLambda54(onYes), "إلغاء", new MainActivity$$ExternalSyntheticLambda56(self), -890341, 1);
    }

    public static void askConfirm$lambda$96(Function0 function0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(function0, "$onYes");
        function0.invoke();
    }

    public static void askConfirm$lambda$97(MainActivity mainActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        String str = MainActivity.access$getCurrentOrderId$p(mainActivity);
        if (str == null) {
            str = "-";
        }
        Log.i(MainActivity.TAG, "deliver kind-ask=back id=" + str);
    }

    public static void bgPause498(MainActivity self) {
        if (Nav053.navRunning) {
            NavSession navSession = MainActivity.access$getNavSession$p(self);
            if (navSession != null) {
                Nav053.lastSnapAt = 0L;
                navSession.nav053Snapshot();
            }
            NavBgService.setUiPaused(true);
        }
    }

    public static int bottomInset(MainActivity self) {
        if (Build.VERSION.SDK_INT < 30) {
            return 0;
        }
        FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        WindowInsets rootWindowInsets = frameLayout.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return 0;
        }
        return rootWindowInsets.getInsets(WindowInsets.Type.systemBars()).bottom;
    }

    public static void decide(MainActivity self, String orderId, String decision, String reason, String postponeOn) {
        String keyFor = WriteKey.INSTANCE.keyFor((Context) self, "trip_decision", orderId, decision + "|" + reason + "|" + (postponeOn == null ? "" : postponeOn));
        Log.i(MainActivity.TAG, "support-decide send order=" + orderId + " kind=" + decision + " postpone_on=" + (postponeOn == null ? "-" : postponeOn));
        new Thread((Runnable) new MainActivity$$ExternalSyntheticLambda53(self, keyFor, orderId, decision, reason, postponeOn)).start();
    }

    public static void decide$lambda$46(MainActivity mainActivity, String str, String str2, String str3, String str4, String str5) throws org.json.JSONException {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        Intrinsics.checkNotNullParameter(str, "$key");
        Intrinsics.checkNotNullParameter(str2, "$orderId");
        Intrinsics.checkNotNullParameter(str3, "$decision");
        Intrinsics.checkNotNullParameter(str4, "$reason");
        Context context = (Context) mainActivity;
        String ensureFresh = SessionGate.INSTANCE.ensureFresh(context);
        if (ensureFresh == null) {
            ensureFresh = new AuthClient(context).refreshJwt(context);
        }
        String str6 = ensureFresh;
        if (str6 == null || StringsKt.isBlank(str6)) {
            Log.i(MainActivity.access$getDATA_TAG$p(mainActivity), "support-decide skip reason=no-session");
            return;
        }
        JSONObject put = new JSONObject().put("request_key", str).put("order_id", str2).put("decision", str3).put("reason", str4).put("custody_confirmed", true).put("met_customer", false).put("collection_minor", "0");
        Partial102.enrich(put, str3);
        Object obj = str5;
        if (!ReturnFix108.enrich108(mainActivity, put, str3, str2, ensureFresh)) {
            mainActivity.runOnUiThread(new MainActivity$$ExternalSyntheticLambda70(new DataApiClient$Outcome(false, "ENRICH108", (JSONObject) null), mainActivity));
            return;
        }
        if (str5 == null) {
            obj = JSONObject.NULL;
        }
        JSONObject put2 = put.put("postpone_on", obj);
        DataApiClient dataApiClient = new DataApiClient(ensureFresh);
        JSONObject put3 = new JSONObject().put("p", put2);
        Intrinsics.checkNotNullExpressionValue(put3, "put(...)");
        DataApiClient$Outcome rpc = dataApiClient.rpc("trip_support_decide", put3);
        String str7 = MainActivity.access$getDATA_TAG$p(mainActivity);
        boolean ok = rpc.getOk();
        String error = rpc.getError();
        if (error == null) {
            error = "-";
        }
        Log.i(str7, "support-decide done ok=" + ok + " code=" + error);
        mainActivity.runOnUiThread(new MainActivity$$ExternalSyntheticLambda70(rpc, mainActivity));
    }

    public static void decide$lambda$46$lambda$45(DataApiClient$Outcome outcome, MainActivity mainActivity) {
        Intrinsics.checkNotNullParameter(outcome, "$out");
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        if (outcome.getOk()) {
            Toast.makeText((Context) mainActivity, "تم تسجيل القرار", 1).show();
            MainActivityLoadOrdersSource.loadOrders(mainActivity);
        } else {
            Toast.makeText((Context) mainActivity, "تعذر تسجيل القرار. أعد المحاولة.", 1).show();
        }
    }

    public static void failStartup(MainActivity self, String message, Throwable error) {
        if (error == null) {
            Log.e(MainActivity.TAG, message);
        } else {
            Log.e(MainActivity.TAG, message, error);
        }
        MainActivity.access$setStartupFailed$p(self, true);
        MainActivityRemainingSource.recordStartupDiag(self, message, error);
        StartupSplashView startupSplashView = MainActivity.access$getSplash$p(self);
        if (startupSplashView != null) {
            startupSplashView.showError();
        }
    }

    public static void failStartup$default(MainActivity mainActivity, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        MainActivityRemainingSource.failStartup(mainActivity, str, th);
    }

    public static void guardDiag110(MainActivity mainActivity, String str, Throwable th) {
        try {
            Home103 home103 = new Home103();
            home103.act = mainActivity;
            home103.code = "async110-" + str + "-v" + BuildConfig.VERSION_CODE;
            home103.msg = Log.getStackTraceString(th);
            new Thread((Runnable) home103).start();
        } catch (Throwable unused) {
        }
    }

    public static void holdKindSend(MainActivity self, OrdersPage$Order order, boolean pickup) {
        String jobKind = order.getJobKind();
        if (jobKind == null) {
            jobKind = "-";
        }
        Log.w(MainActivity.TAG, "deliver send-held reason=flags-not-in-body kind=" + jobKind + " pickup=" + pickup + " id=" + order.getId());
        Toast.makeText((Context) self, "الطلب ده محتاج مراجعة الإدارة قبل التسليم.", 1).show();
    }

    public static void injectDemoOrder(MainActivity self) {
    }

    public static void installBackStack(MainActivity self) {
        self.getOnBackPressedDispatcher().addCallback((LifecycleOwner) self, new MainActivity$installBackStack$1(self));
    }

    public static void maybeShowReward(MainActivity self) {
        Nt498.celCheck();
    }

    public static void navToRet(MainActivity self) {
        ReturnPoint$Point load = ReturnPoint.INSTANCE.load((Context) self);
        if (load == null) {
            Log.i(MainActivity.TAG, "ret-nav skip reason=no-point");
            return;
        }
        NavDestination navDestination = new NavDestination(load.getLat(), load.getLng(), MainActivityHelpersSource.stationsFor(self, null, load.getLat(), load.getLng()), "return-point", "ret", (String) null, 32, (DefaultConstructorMarker) null);
        MainActivity.access$setCurrentOrderId$p(self, null);
        Log.i(MainActivity.TAG, "ret-nav start ok=" + MainActivityNavSource.startNavigationTo(self, navDestination) + " id=" + load.getId());
        MainActivityRenderMapSheetSource.renderMapSheet(self);
    }

    public static void ntHandleIntent(MainActivity self) {
        String stringExtra;
        Intent intent = self.getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("nt_id")) == null) {
            return;
        }
        intent.removeExtra("nt_id");
        Nt498.fromTap(self, stringExtra);
    }

    public static void onScopeDenied(MainActivity self, String source) {
        Context context = (Context) self;
        if (Session.INSTANCE.token(context) != null) {
            Log.i(MainActivity.TAG, "auth-scope-denied source=" + source + " action=stay session=kept");
            MainActivityRemainingSource.showScopeDenied(self);
            MainActivityRemainingSource.scheduleScopeRetry(self);
            return;
        }
        long mapKeptBytes = MainActivityHelpersSource.mapKeptBytes(self);
        Log.i(MainActivity.TAG, "auth-invalid host=https://ep-noisy-feather-b72o2ma5.neonauth.c-13.us-east-1.aws.neon.tech/neondb/auth source=" + source + " action=show-login");
        Log.i(MainActivity.TAG, "map-kept bytes=" + mapKeptBytes);
        Session.INSTANCE.clear(context);
        RiderProfile.INSTANCE.clear(context);
        MainActivity.access$setAuthExpiredShown$p(self, false);
        MainActivitySessionSource.onAuthExpired(self, "AUTH_REQUIRED", source);
    }

    public static void pickStopFromPeek(MainActivity self, String id) {
        Object obj;
        Iterator it = MainActivity.access$getStopOrders$p(self).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (Intrinsics.areEqual(((OrdersPage$Order) obj).getId(), id)) {
                    break;
                }
            }
        }
        OrdersPage$Order order = (OrdersPage$Order) obj;
        if (order == null) {
            return;
        }
        if (order.getLat() == null || order.getLng() == null) {
            Toast.makeText((Context) self, "الموقع غير محدد. تواصل مع الإدارة قبل التوجّه.", 1).show();
            return;
        }
        String clean = RiderName.INSTANCE.clean(order.getCustomerName());
        if (clean == null) {
            clean = "العميل";
        }
        Stations106.confirm((Context) self, "تغيير الوجهة", "الذهاب إلى " + clean + " أولًا؟", new MainActivity$$ExternalSyntheticLambda45(self, order, clean, id));
    }

    public static void pickStopFromPeek$lambda$171(MainActivity mainActivity, OrdersPage$Order order, String str, String str2, DialogInterface dialogInterface, int i) throws org.json.JSONException {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        Intrinsics.checkNotNullParameter(order, "$order");
        Intrinsics.checkNotNullParameter(str, "$who");
        Intrinsics.checkNotNullParameter(str2, "$id");
        MainActivityRemainingSource.reorderStopOrders(mainActivity, str2);
        MainActivity.access$setCurrentDestination$p(mainActivity, new NavDestination(order.getLat().doubleValue(), order.getLng().doubleValue(), MainActivityHelpersSource.stationsFor(mainActivity, order.getId(), order.getLat().doubleValue(), order.getLng().doubleValue()), "peek-number", order.getId(), RiderName.INSTANCE.clean(order.getCustomerName())));
        MainActivity.access$setCurrentOrderId$p(mainActivity, order.getId());
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(mainActivity);
        if (homeOverlay != null) {
            homeOverlay.setStartNavVisible(true);
        }
        HomeOverlay homeOverlay2 = MainActivity.access$getHome$p(mainActivity);
        if (homeOverlay2 != null) {
            homeOverlay2.closeOrdersPeek("whatsapp");
        }
        Toast.makeText((Context) mainActivity, "وجهتك التالية: " + str, 0).show();
        MainActivity.access$setCurrentOrderId$p(mainActivity, str2);
        MainActivityRenderMapSheetSource.renderMapSheet(mainActivity);
        Log.i(MainActivity.TAG, "peek-pick id=" + str2 + " lat=" + order.getLat() + " lng=" + order.getLng());
    }

    public static void recordSigningCert(MainActivity self, String cert) {
        Object obj;
        SharedPreferences sharedPreferences = self.getSharedPreferences("rider-diag", 0);
        try {
                    MainActivity mainActivity = self;
            obj = (Long.valueOf(self.getPackageManager().getPackageInfo(self.getPackageName(), 0).getLongVersionCode()));
        } catch (Throwable th) {
                    obj = (ResultKt.createFailure(th));
        }
        if ((obj instanceof kotlin.Result.Failure)) {
            obj = 0L;
        }
        long longValue = ((Number) obj).longValue();
        String str = longValue + ":" + cert;
        String string = sharedPreferences.getString("cert-history", "");
        if (string == null) {
            string = "";
        }
        List split$default = StringsKt.split$default(string, new char[]{'|'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : split$default) {
            if (((String) obj2).length() > 0) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.contains(str)) {
            sharedPreferences.edit().putString("cert-history", CollectionsKt.joinToString$default(CollectionsKt.plus(arrayList2, str), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).apply();
        }
        String string2 = sharedPreferences.getString("cert-history", str);
        String str2 = string2 != null ? string2 : "";
        Log.i(MainActivity.TAG, "app-signing-cert sha256=" + cert + " versionCode=" + longValue + " history=" + str2);
        MainActivity.access$setSigningHistory$p(self, str2);
    }

    public static void recordStartupDiag(MainActivity self, String str, Throwable th) {
        String str2;
        if (th == null) {
            str2 = str;
        } else {
            try {
                str2 = str + " | " + th.toString();
            } catch (Throwable th2) {
                return;
            }
        }
        self.getSharedPreferences("diag", 0).edit().putString("startup-fail", str2).commit();
        if (str2.length() > 400) {
            str2 = str2.substring(0, 400);
        }
        Toast.makeText((Context) self, (CharSequence) str2, 1).show();
    }

    public static void recordStartupNumbers(MainActivity self) {
        long j = (MainActivity.access$getFirstFullFrameNs$p(self) / 1000000) - MainActivity.access$getProcessStartMs$p(self);
        long elapsedRealtime = SystemClock.elapsedRealtime() - MainActivity.access$getActivityStartMs$p(self);
        long j2 = MainActivity.access$getArchiveMs$p(self);
        long j3 = MainActivity.access$getRendererMs$p(self);
        long j4 = MainActivity.access$getStyleMs$p(self);
        MainActivity.access$setStartupInfo$p(self, "من العملية " + j + " مللي · من الشاشة " + elapsedRealtime + " مللي\nأرشيف " + j2 + " · مكتبة " + (j3 - j2) + " · ستايل " + (j4 - j3) + " · أول فريم " + (j - j4));
    }

    public static void refreshAlarmPermissions(MainActivity self, SettingsPage page) {
        Context context = (Context) self;
        boolean z = ShiftAlarm.INSTANCE.canNotify(context) && NotificationManagerCompat.from(context).areNotificationsEnabled();
        boolean exactAlarmAllowed = MainActivityHelpersSource.exactAlarmAllowed(self);
        page.refreshPermissions$app_release(z, exactAlarmAllowed);
        Log.i(MainActivity.TAG, "alarm-permissions notifications=" + z + " exact=" + exactAlarmAllowed);
    }

    public static void refreshOpenPeek(MainActivity self) {
        HomeOverlay homeOverlay;
        HomeOverlay homeOverlay2 = MainActivity.access$getHome$p(self);
        if (homeOverlay2 != null) {
            if (!homeOverlay2.isOrdersPeekOpen() || ((homeOverlay = MainActivity.access$getHome$p(self)) != null && homeOverlay.peekAutoOpened)) {
                List<OrdersPeek$Row> peekRows = MainActivityDeliverySource.peekRows(self);
                Log.i(MainActivity.TAG, "peek-refresh rows=" + peekRows.size() + " pending=" + (MainActivity.access$getOrdersLoadedFrom$p(self) == null));
                HomeOverlay homeOverlay3 = MainActivity.access$getHome$p(self);
                if (homeOverlay3 != null) {
                    homeOverlay3.refreshOrdersPeek(peekRows, MainActivity.access$getOrdersLoadedFrom$p(self) == null);
                }
            }
        }
    }

    public static void renderOrdersNow(MainActivity self) {
        OrdersPage ordersPage = MainActivity.access$getOrdersPage$p(self);
        if (ordersPage != null) {
            OrdersPage.render$default(ordersPage, MainActivityPagesSource.pageOrders(self, MainActivity.access$getOrdersFilter$p(self)), MainActivity.access$getOrdersFilter$p(self), "", MainActivity.access$getOrdersDate$p(self), MainActivityHelpersSource.deliveryCounts(self), MainActivity.access$getOrdersError$p(self), MainActivity.access$getOrdersAdmin$p(self), MainActivity.access$getOrdersPageIndex$p(self), (List) null, MainActivityHelpersSource.routeNumbers(self), MainActivityHelpersSource.routeTravel(self), MainActivity.access$getDeliveryLog$p(self), 256, (Object) null);
        }
    }

    public static void renderShiftOrNextCard(MainActivity self, HomeOverlay homeOverlay) {
        if (MainActivity.access$getOpenShiftId$p(self) == null) {
            if (!Boolean.TRUE.equals(MainActivity.access$getCanOperateNow$p(self))) {
                if (NextShift$Companion.of(true, Boolean.FALSE, (String) null, false, false, MainActivity.access$getShiftCardStartMillis$p(self), MainActivity.access$getShiftCardEndMillis$p(self), MainActivity.access$getShiftCardServerNowMillis$p(self), MainActivity.access$getShiftCardCheckedAtMillis$p(self), MainActivity.access$getPlannedOrdersCount$p(self), System.currentTimeMillis()) != null) {
                    homeOverlay.showShiftCard();
                    return;
                }
            }
        }
        homeOverlay.showShiftCard();
    }

    public static void renderStops(MainActivity self, org.maplibre.android.maps.Style style) throws org.json.JSONException {
        MapLibreMap mapLibreMap = MainActivity.access$getMapRef$p(self);
        if (mapLibreMap == null) {
            return;
        }
        StopPins.INSTANCE.install(mapLibreMap, style, OrderStops.INSTANCE.of(MainActivity.access$getStopOrders$p(self)), self.getResources().getDisplayMetrics().density, Typefaces.INSTANCE.bold(), new MainActivity$renderStops$1(self), new MainActivity$renderStops$2(self));
    }

    public static void reorderStopOrders(MainActivity self, String str) throws org.json.JSONException {
        Style style;
        Capsule498.setPicked(str);
        List<OrdersPage$Order> list = MainActivity.access$getStopOrders$p(self);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            OrdersPage$Order order = (OrdersPage$Order) it.next();
            if (Intrinsics.areEqual(order.getId(), str)) {
                arrayList.add(order);
                break;
            }
        }
        for (OrdersPage$Order order2 : list) {
            if (!Intrinsics.areEqual(order2.getId(), str)) {
                arrayList.add(order2);
            }
        }
        MainActivity.access$setStopOrders$p(self, arrayList);
        MapLibreMap mapLibreMap = MainActivity.access$getMapRef$p(self);
        if (mapLibreMap != null && (style = mapLibreMap.getStyle()) != null) {
            MainActivityRemainingSource.renderStops(self, style);
        }
        MainActivityNavSource.rebuildRouteLegs(self);
        MainActivityRemainingSource.refreshOpenPeek(self);
    }

    public static void requestLocationPermission(MainActivity self) {
        if (ContextCompat.checkSelfPermission((Context) self, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            return;
        }
        ActivityCompat.requestPermissions((Activity) self, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, MainActivity.access$getLOCATION_REQUEST$p());
    }

    public static void scheduleScopeRetry(MainActivity self) {
        if (MainActivity.access$getScopeRetryPending$p(self)) {
            return;
        }
        int i = MainActivity.access$getScopeRetryCount$p(self);
        if (i >= MainActivity.access$getSCOPE_RETRY_LIMIT$p()) {
            Log.i(MainActivity.TAG, "auth-scope-final retry=manual count=" + i);
            return;
        }
        MainActivity.access$setScopeRetryPending$p(self, true);
        Log.i(MainActivity.TAG, "auth-scope-retry in=45s n=" + (i + 1));
        MainActivity.access$getScopeRetry$p(self).postDelayed(new MainActivity$$ExternalSyntheticLambda68(self), 45000L);
    }

    public static void scheduleScopeRetry$lambda$251(MainActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        MainActivity.access$setScopeRetryPending$p(mainActivity, false);
        String str = Session.INSTANCE.token((Context) mainActivity);
        if (str == null) {
            Log.i(MainActivity.TAG, "auth-scope-retry skipped reason=no-session");
            return;
        }
        int i = MainActivity.access$getScopeRetryCount$p(mainActivity) + 1;
        MainActivity.access$setScopeRetryCount$p(mainActivity, i);
        Log.i(MainActivity.TAG, "auth-scope-retry run n=" + i);
        MainActivitySessionSource.readStateOnce$default(mainActivity, str, false, 2, null);
    }

    public static void seedDemoOrderOnStart(MainActivity self) {
    }

    public static void seedDemoOrderOnStart$lambda$271(MainActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
    }

    public static void setHomeVisible(MainActivity self, boolean visible) {
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
        if (homeOverlay != null) {
            homeOverlay.setVisibility(visible ? 0 : 8);
            homeOverlay.setImportantForAccessibility(visible ? 0 : 4);
        }
        Log.i(MainActivity.TAG, "home-visible=" + visible);
    }

    public static void showScopeDenied(MainActivity self) {
        MainActivity.access$setOrdersError$p(self, "الحساب ده ملوش صلاحية على الشغل. جرّب تاني بعد شوية.");
        OrdersPage ordersPage = MainActivity.access$getOrdersPage$p(self);
        if (ordersPage != null) {
            OrdersPage.render$default(ordersPage, MainActivityPagesSource.pageOrders(self, MainActivity.access$getOrdersFilter$p(self)), MainActivity.access$getOrdersFilter$p(self), "", MainActivity.access$getOrdersDate$p(self), MainActivityHelpersSource.deliveryCounts(self), MainActivity.access$getOrdersError$p(self), MainActivity.access$getOrdersAdmin$p(self), MainActivity.access$getOrdersPageIndex$p(self), (List) null, (Map) null, (Map) null, MainActivity.access$getDeliveryLog$p(self), 1792, (Object) null);
        }
        if (MainActivity.access$getScopeDeniedShown$p(self)) {
            return;
        }
        MainActivity.access$setScopeDeniedShown$p(self, true);
        Toast.makeText((Context) self, "الحساب ده ملوش صلاحية على الشغل", 1).show();
    }

    public static void stage(MainActivity self, int percent, String reason) {
        CrashLog.stage(self, percent + ":" + reason);
        MainActivity.access$getStartupHistory$p(self).add(Integer.valueOf(percent));
        long elapsedRealtime = SystemClock.elapsedRealtime() - MainActivity.access$getProcessStartMs$p(self);
        if (percent == 25) {
            MainActivity.access$setArchiveMs$p(self, elapsedRealtime);
        } else if (percent == 45) {
            MainActivity.access$setRendererMs$p(self, elapsedRealtime);
        } else if (percent == 78) {
            MainActivity.access$setStyleMs$p(self, elapsedRealtime);
        }
        MainActivity.access$getStartupTimeline$p(self).add(percent + "@" + elapsedRealtime + "ms:" + reason);
        StartupSplashView startupSplashView = MainActivity.access$getSplash$p(self);
        if (startupSplashView != null) {
            startupSplashView.setRealProgress(percent);
        }
        Log.i(MainActivity.TAG, "startup-progress percent=" + percent + " reason=" + reason + " sinceProcessStartMs=" + elapsedRealtime);
    }

    public static void startDemoNavigation(MainActivity self) {
    }

    public static void startJwtTicker(MainActivity self) {
        MainActivity.access$getJwtTicker$p(self).removeCallbacks((Runnable) MainActivity.access$getJwtTick$p(self));
        MainActivity.access$getJwtTicker$p(self).postDelayed((Runnable) MainActivity.access$getJwtTick$p(self), 600000L);
    }

    public static void startReadPoll(MainActivity self) {
        MainActivity.access$getReadPoll$p(self).removeCallbacks((Runnable) MainActivity.access$getReadPollTick$p(self));
        MainActivity.access$getReadPoll$p(self).post((Runnable) MainActivity.access$getReadPollTick$p(self));
        Log.i(MainActivity.access$getDATA_TAG$p(self), "read-poll start every=30s first=now");
    }

    public static void startWhenReady(MainActivity self, Bundle state) {
        BundledMapSource bundledMapSource;
        if (MainActivity.access$getMapStarted$p(self) || MainActivity.access$getStartupFailed$p(self) || self.isDestroyed() || self.isFinishing() || (bundledMapSource = MainActivity.access$getSource$p(self)) == null || !MainActivity.access$getRendererReady$p(self)) {
            return;
        }
        MainActivity.access$setMapStarted$p(self, true);
        MainActivityRemainingSource.stage(self, 45, "loopback-and-local-style-ready");
        try {
            MainActivityStartMapSource.startMap(self, bundledMapSource, state);
        } catch (Throwable th) {
            MainActivityRemainingSource.failStartup(self, "map-start-failed", th);
        }
    }

    public static void stopReadPoll(MainActivity self) {
        MainActivity.access$getReadPoll$p(self).removeCallbacks((Runnable) MainActivity.access$getReadPollTick$p(self));
    }

    public static void toggleOrdersPeek(MainActivity self) {
        List<OrdersPeek$Row> peekRows = MainActivityDeliverySource.peekRows(self);
        boolean z = MainActivity.access$getOrdersLoadedFrom$p(self) == null;
        int size = peekRows.size();
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
        Log.i(MainActivity.TAG, "peek-toggle rows=" + size + " pending=" + z + " open_now=" + (homeOverlay != null ? homeOverlay.isOrdersPeekOpen() : false));
        HomeOverlay homeOverlay2 = MainActivity.access$getHome$p(self);
        if (homeOverlay2 == null || !homeOverlay2.isOrdersPeekOpen()) {
            HomeOverlay homeOverlay3 = MainActivity.access$getHome$p(self);
            Log.i(MainActivity.TAG, "peek-open sheet-folded=" + (homeOverlay3 != null && homeOverlay3.foldSheet()));
        }
        HomeOverlay homeOverlay4 = MainActivity.access$getHome$p(self);
        if (homeOverlay4 != null) {
            homeOverlay4.toggleOrdersPeek(peekRows, z);
        }
    }

    public static Thread worker$lambda$6(Runnable runnable) {
        Thread thread = new Thread(runnable, "rider-map-preparation");
        thread.setDaemon(true);
        return thread;
    }

    public static boolean consumeOutsideClose(MainActivity self, String str) {
        String str2 = MainActivity.access$getOutsideCloseWhich$p(self);
        if (str2 == null || !str2.equals(str) || SystemClock.uptimeMillis() - MainActivity.access$getOutsideCloseAt$p(self) > 700) {
            return false;
        }
        MainActivity.access$setOutsideCloseWhich$p(self, null);
        return true;
    }

    public static boolean dispatchTouchEvent(MainActivity self, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            MainActivity.access$setOutsideCloseWhich$p(self, null);
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            MenuDrawer menuDrawer = MainActivity.access$getMenu$p(self);
            if (menuDrawer != null && menuDrawer.isDrawerOpen() && !menuDrawer.panelContains(rawX, rawY)) {
                menuDrawer.close();
                MainActivity.access$setOutsideCloseWhich$p(self, "menu");
                Log.i(MainActivity.TAG, "menu-close source=outside");
            }
            NotificationPanel notificationPanel = MainActivity.access$getNotificationPanelView$p(self);
            if (notificationPanel != null && notificationPanel.isPanelOpen() && notificationPanel.isOutsideCard(rawX, rawY)) {
                notificationPanel.close();
                MainActivity.access$setOutsideCloseWhich$p(self, "notifications");
                Log.i(MainActivity.TAG, "notifications-close source=outside");
            }
            HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
            if (homeOverlay != null && homeOverlay.isOrdersPeekOpen() && homeOverlay.peekOutside(rawX, rawY)) {
                homeOverlay.closeOrdersPeek("outside");
                MainActivity.access$setOutsideCloseWhich$p(self, "orders");
                Log.i(MainActivity.TAG, "orders-close source=outside");
            }
            SupportSheet supportSheet = MainActivity.access$getSupportSheet$p(self);
            if (supportSheet != null && supportSheet.isOpen() && !supportSheet.panelContains(rawX, rawY)) {
                supportSheet.close();
                MainActivity.access$setOutsideCloseWhich$p(self, "support");
                Log.i(MainActivity.TAG, "support-close source=outside");
            }
            DestinationSheet destinationSheet = MainActivity.access$getDest$p(self);
            if (destinationSheet != null && destinationSheet.isSheetOpen() && !destinationSheet.sheetContains(rawX, rawY)) {
                destinationSheet.dismiss();
                MainActivity.access$setOutsideCloseWhich$p(self, "dest");
                Log.i(MainActivity.TAG, "dest-close source=outside");
            }
            if (MainActivity.access$getOutsideCloseWhich$p(self) != null) {
                MainActivity.access$setOutsideCloseAt$p(self, SystemClock.uptimeMillis());
            }
        }
        return MainActivity.access$superDispatchTouchEvent(self, motionEvent);
    }

    public static long getFirstFullFrameNs(MainActivity self) {
        return MainActivity.access$getFirstFullFrameNs$p(self);
    }

    public static void home102CheckUpdate(MainActivity self) {
        UpdateController updateController = MainActivity.access$getUpdates$p(self);
        if (updateController != null) {
            updateController.checkNow();
        }
    }

    public static void home102Reload(MainActivity self) {
        MainActivityLoadOrdersSource.loadOrders(self);
    }

    public static void home102SetOrders(MainActivity self, List list) {
        MainActivity.access$setStopOrders$p(self, list);
        MainActivityNavSource.drawPill(self);
    }

    public static void home102SignOut(MainActivity self) {
        MainActivitySessionSource.signOut(self);
    }

    public static HomeOverlay ntHome(MainActivity self) {
        return MainActivity.access$getHome$p(self);
    }

    public static boolean ntHomeVisible(MainActivity self) {
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
        return homeOverlay != null && homeOverlay.getVisibility() == 0;
    }

    public static boolean ntMenuOpen(MainActivity self) {
        MenuDrawer menuDrawer = MainActivity.access$getMenu$p(self);
        if (menuDrawer != null) {
            return menuDrawer.isDrawerOpen();
        }
        return false;
    }

    public static void ntPageShow(MainActivity self, List list, String str) {
        NotificationsPage notificationsPage = MainActivity.access$getNotificationsPage$p(self);
        if (notificationsPage != null) {
            notificationsPage.show(list, str);
        }
    }

    public static void ntSetItems(MainActivity self, List list) {
        MainActivity.access$setNotificationItems$p(self, list);
    }

    public static String ntShiftKey(MainActivity self) {
        return MainActivity.access$getOpenShiftId$p(self);
    }

    public static void onActivityResult(MainActivity self, int i, int i2, Intent intent) {
        Uri data;
        MainActivity.access$superOnActivityResult(self, i, i2, intent);
        if (!Instapay102.onResult(self, i, i2, intent) && i == 4711 && i2 == -1 && intent == null && (data = intent.getData()) == null) {
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(self.getContentResolver().openInputStream(data));
                if (decodeStream != null) {
                    File file = new File(self.getFilesDir(), "avatar.jpg");
                    int width = decodeStream.getWidth();
                    int height = decodeStream.getHeight();
                    int i3 = width < height ? height : width;
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(Bitmap.createBitmap(decodeStream, (width - i3) / 2, (height - i3) / 2, i3, i3), 256, 256, true);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                    fileOutputStream.close();
                    String absolutePath = file.getAbsolutePath();
                    RiderProfile.INSTANCE.saveImage(self, absolutePath);
                    new Thread((Runnable) new MainActivity$pushPhoto$1(self, absolutePath)).start();
                    SettingsPage settingsPage = MainActivity.access$getSettings$p(self);
                    if (settingsPage != null) {
                        settingsPage.setPhotoPreview(absolutePath);
                    }
                }
            } catch (Exception e) {
                Log.i(MainActivity.TAG, "settings-pick-image failed");
            }
        }
    }

    public static void onDestroy(MainActivity self) {
        MainActivity.access$getNavTicker$p(self).removeCallbacks((Runnable) MainActivity.access$getNavTick$p(self));
        UpdateController updateController = MainActivity.access$getUpdates$p(self);
        if (updateController != null) {
            updateController.stop();
        }
        MainActivity.access$getWorker$p(self).shutdown();
        LocationSource locationSource = self.location;
        if (locationSource != null) {
            locationSource.stop();
        }
        NavRunner navRunner = MainActivity.access$getNavRunner$p(self);
        if (navRunner != null) {
            navRunner.release();
        }
        MapView mapView = MainActivity.access$getView$p(self);
        if (mapView != null) {
            mapView.onDestroy();
        }
        BundledMapSource bundledMapSource = MainActivity.access$getSource$p(self);
        if (bundledMapSource != null) {
            bundledMapSource.close();
        }
        MainActivity.access$superOnDestroy(self);
    }

    public static void onLowMemory(MainActivity self) {
        MainActivity.access$superOnLowMemory(self);
        MapView mapView = MainActivity.access$getView$p(self);
        if (mapView != null) {
            mapView.onLowMemory();
        }
    }

    public static void onNewIntent(MainActivity self, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        MainActivity.access$superOnNewIntent(self, intent);
        self.setIntent(intent);
        if (intent.getBooleanExtra("install_ready", false)) {
            intent.removeExtra("install_ready");
            UpdateController updateController = MainActivity.access$getUpdates$p(self);
            if (updateController != null) {
                updateController.installFromNotification();
            }
        }
    }

    public static void onPause(MainActivity self) {
        Nav053.uiPaused = true;
        MainActivityRemainingSource.bgPause498(self);
        MainActivityRemainingSource.stopReadPoll(self);
        MainActivity.access$setResumed$p(self, false);
        MapView mapView = MainActivity.access$getView$p(self);
        if (mapView != null) {
            mapView.onPause();
        }
        NewOrderAlert newOrderAlert = MainActivity.access$getNewOrderAlert$p(self);
        if (newOrderAlert != null) {
            newOrderAlert.stop("background");
        }
        MainActivity.access$superOnPause(self);
        Nt498.onPause();
    }

    public static void onRequestPermissionsResult(MainActivity self, int requestCode, String[] permissions, int[] grantResults) {
        LocationSource locationSource;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        MainActivity.access$superOnRequestPermissionsResult(self, requestCode, permissions, grantResults);
        if (requestCode == MainActivity.access$getNOTIF_REQUEST$p()) {
            boolean z = ((grantResults.length == 0) ^ true) && grantResults[0] == 0;
            self.getSharedPreferences("rider-diag", 0).edit().putBoolean("notif-asked", true).apply();
            Log.i(MainActivity.TAG, "notif-permission granted=" + z);
            SettingsPage settingsPage = MainActivity.access$getSettings$p(self);
            if (settingsPage != null) {
                MainActivityRemainingSource.refreshAlarmPermissions(self, settingsPage);
                return;
            }
            return;
        }
        if (requestCode != MainActivity.access$getLOCATION_REQUEST$p()) {
            return;
        }
        boolean z2 = ((grantResults.length == 0) ^ true) && grantResults[0] == 0;
        Log.i(MainActivity.TAG, "location-permission granted=" + z2);
        if (z2 && (locationSource = self.location) != null) {
            LocationSource$Fix lastKnown = locationSource.lastKnown();
            if (lastKnown != null) {
                MainActivityNavSource.onLocationFix(self, lastKnown);
            }
            locationSource.start(new MainActivity$onRequestPermissionsResult$3(self));
        }
    }

    public static void onResume(MainActivity self) {
        MainActivity.access$superOnResume(self);
        MainActivity.access$setResumed$p(self, true);
        MainActivitySessionSource.touchSession(self, "resume");
        MapView mapView = MainActivity.access$getView$p(self);
        if (mapView != null) {
            mapView.onResume();
        }
        UpdateController updateController = MainActivity.access$getUpdates$p(self);
        if (updateController != null) {
            updateController.onResume();
        }
        if (Session.INSTANCE.token((Context) self) != null) {
            MainActivityRemainingSource.startReadPoll(self);
        }
        SettingsPage settingsPage = MainActivity.access$getSettings$p(self);
        if (settingsPage != null) {
            MainActivityRemainingSource.refreshAlarmPermissions(self, settingsPage);
        }
        Intent intent = self.getIntent();
        if (intent != null && intent.getBooleanExtra("install_ready", false)) {
            Intent intent2 = self.getIntent();
            if (intent2 != null) {
                intent2.removeExtra("install_ready");
            }
            UpdateController updateController2 = MainActivity.access$getUpdates$p(self);
            if (updateController2 != null) {
                updateController2.installFromNotification();
            }
        }
        Nt498.onResume(self);
        MainActivityRemainingSource.ntHandleIntent(self);
        Nav053.uiPaused = false;
        NavBgService.setUiPaused(false);
        MainActivityNavSource.nav053Restore(self);
    }

    public static void onSaveInstanceState(MainActivity self, Bundle out) {
        Intrinsics.checkNotNullParameter(out, "out");
        MainActivity.access$superOnSaveInstanceState(self, out);
        MapView mapView = MainActivity.access$getView$p(self);
        if (mapView != null) {
            mapView.onSaveInstanceState(out);
        }
    }

    public static void onStart(MainActivity self) {
        MainActivity.access$superOnStart(self);
        MainActivity.access$setStarted$p(self, true);
        MapView mapView = MainActivity.access$getView$p(self);
        if (mapView != null) {
            mapView.onStart();
        }
    }

    public static void onStop(MainActivity self) {
        LoginPage loginPage = MainActivity.access$getLoginPage$p(self);
        if (loginPage != null) {
            loginPage.clearPassword();
        }
        MainActivity.access$setStarted$p(self, false);
        MainActivity.access$setBackPresses$p(self, 0);
        MapView mapView = MainActivity.access$getView$p(self);
        if (mapView != null) {
            mapView.onStop();
        }
        MainActivity.access$superOnStop(self);
    }

    public static List startupStages$app_release(MainActivity self) {
        List<Integer> list;
        List<Integer> list2 = MainActivity.access$getStartupHistory$p(self);
        Intrinsics.checkNotNullExpressionValue(list2, "startupHistory");
        synchronized (list2) {
            List<Integer> list3 = MainActivity.access$getStartupHistory$p(self);
            Intrinsics.checkNotNullExpressionValue(list3, "startupHistory");
            list = CollectionsKt.toList(list3);
        }
        return list;
    }

    public static List startupTimings$app_release(MainActivity self) {
        List<String> list;
        List<String> list2 = MainActivity.access$getStartupTimeline$p(self);
        Intrinsics.checkNotNullExpressionValue(list2, "startupTimeline");
        synchronized (list2) {
            List<String> list3 = MainActivity.access$getStartupTimeline$p(self);
            Intrinsics.checkNotNullExpressionValue(list3, "startupTimeline");
            list = CollectionsKt.toList(list3);
        }
        return list;
    }

}
