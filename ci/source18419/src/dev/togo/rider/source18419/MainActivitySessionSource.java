package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda17;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda18;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda30;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda31;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda32;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda34;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda35;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda39;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda57;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda58;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda66;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda69;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda9;
import dev.togo.rider.offlinemap.MainActivity$onAuthExpired$2;
import dev.togo.rider.offlinemap.MainActivity$sessionGone$outcome$1;
import dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$outcome$1;
import dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$page$1$1;
import dev.togo.rider.offlinemap.UpdateController;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.sequences.Sequence;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.IBinder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.Toast;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.AuthDoor;
import dev.togo.rider.offlinemap.Boot102;
import dev.togo.rider.offlinemap.BreakFlag;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.Instapay102;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.LoginPage;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda17;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda18;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda30;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda31;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda32;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda34;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda35;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda39;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda57;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda58;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda66;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda69;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda9;
import dev.togo.rider.offlinemap.MainActivity$onAuthExpired$2;
import dev.togo.rider.offlinemap.MainActivity$sessionGone$outcome$1;
import dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$outcome$1;
import dev.togo.rider.offlinemap.MainActivity$showLoginIfNeeded$page$1$1;
import dev.togo.rider.offlinemap.NewOrderAlert;
import dev.togo.rider.offlinemap.Offline102;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.PendingDelivery;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.SessionGate;
import dev.togo.rider.offlinemap.SessionRecovery;
import dev.togo.rider.offlinemap.ShiftAlarm;
import dev.togo.rider.offlinemap.WriteKey;
import dev.togo.rider.offlinemap.nav.NavRunner;
import dev.togo.rider.offlinemap.nav.NavSession;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/** 18479: مجموعة جلسة/دخول/شيفت من methods الرئيسي
 * MainActivity (خام 3,382 سطر smali/30 method في tree178)
 * منقولة حرفيًا من smali/jadx177؛ الغلاف في MainActivity.smali
 * بنفس التوقيع والأعلام يفوّض لهذه static. الحقول تبقى في
 * الرئيسي وتُقرأ/تُكتب عبر access$get/set$p (قائمة + جديدة
 * موثقة في patch179). الداخليات المجهولة عادت لغلافاتها
 * القائمة بنفس أسرها من smali. readStateOnce$default أُعيدت
 * من smali (mask يصفّر retry=true). الممنوعات لم تُلمس شكلًا
 * ولا أداءً؛ النقل حرفي. رفع علم فقط: private final ->
 * public static في السورس لعبور الباكدجة. */
public final class MainActivitySessionSource {
    private MainActivitySessionSource() {
    }

    public static void attemptLogin(MainActivity self, LoginPage page, String identifier, String password) {
        new Thread(new MainActivity$$ExternalSyntheticLambda58(self, identifier, password, page)).start();
    }

    public static void attemptLogin$lambda$62(MainActivity this$0, String identifier, String password, LoginPage page) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(identifier, "$identifier");
        Intrinsics.checkNotNullParameter(password, "$password");
        Intrinsics.checkNotNullParameter(page, "$page");
        final AuthClient.Result signIn = new AuthClient(this$0).signIn(identifier, password);
        this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda69(signIn, this$0, page, identifier));
    }

    public static void attemptLogin$lambda$62$lambda$61(AuthClient.Result result, MainActivity this$0, LoginPage page, String identifier) {
        InputMethodManager inputMethodManager;
        Intrinsics.checkNotNullParameter(result, "$result");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(page, "$page");
        Intrinsics.checkNotNullParameter(identifier, "$identifier");
        if (result.getOk()) {
            MainActivity.access$setAuthExpiredShown$p(this$0, false);
            page.clearFocus();
            View currentFocus = this$0.getCurrentFocus();
            if (currentFocus != null) {
                currentFocus.clearFocus();
            }
            IBinder windowToken = page.getWindowToken();
            if (windowToken != null && (inputMethodManager = (InputMethodManager) this$0.getSystemService("input_method")) != null) {
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            }
            page.open();
            page.setVisibility(8);
            Log.i(MainActivity.TAG, "signin-ok");
            HomeOverlay homeOverlay = MainActivity.access$getHome$p(this$0);
            if (homeOverlay != null) {
                homeOverlay.clearStateStrip();
            }
            PendingDelivery.Record load = PendingDelivery.INSTANCE.load(this$0);
            if (load != null) {
                Log.i(MainActivity.TAG, "pending-delivery after-login id=" + load.getOrderId() + " due_minor=" + load.getDueMinor() + " action=rider-confirms");
            }
            if (Boot102.holdIfNeeded(this$0)) {
                return;
            }
            Offline102.restoreInto(this$0);
            Instapay102.startPoll(this$0);
            MainActivity.access$setHomeVisible(this$0, true);
            MainActivityNotificationsSource.requestNotificationPermissionIfNeeded$default(this$0, false, 1, null);
            String token = result.getToken();
            if (token != null) {
                MainActivity.access$startReadPoll(this$0);
                readStateOnce$default(this$0, token, false, 2, null);
            }
            MainActivityPagesSource.maybeTour(this$0);
            return;
        }
        LoginPage.render$default(page, result.getError(), identifier, null, 4, null);
        Log.i(MainActivity.TAG, "signin-error code=" + result.getCode() + " shown=" + result.getError());
    }

    public static void showLoginIfNeeded(MainActivity self) {
        MainActivity mainActivity = self;
        String str = Session.INSTANCE.token(mainActivity);
        String cookie = Session.INSTANCE.cookie(mainActivity);
        boolean z = str != null;
        boolean z2 = cookie != null;
        boolean z3 = Session.INSTANCE.jwt(mainActivity) != null;
        String subject = Session.INSTANCE.subject(mainActivity);
        Log.i(MainActivity.TAG, "boot token=" + z + " cookie=" + z2 + " jwt=" + z3 + " subject_len=" + (subject != null ? subject.length() : -1));
        if (str != null && cookie == null) {
            Log.i(MainActivity.TAG, "session-incomplete reason=no-cookie action=retry");
            if (SessionRecovery.INSTANCE.decide("boot-no-cookie", new MainActivity$showLoginIfNeeded$outcome$1(self)).getDecision() == SessionRecovery.Decision.SIGN_IN) {
                onAuthExpired(self, "AUTH_REQUIRED", "boot-no-cookie");
                return;
            }
        }
        FrameLayout frameLayout = null;
        if (str != null) {
            Log.i(MainActivity.TAG, "session-restored subject=" + Session.INSTANCE.subject(mainActivity));
            touchSession(self, "open");
            MainActivity.access$startReadPoll(self);
            readStateOnce$default(self, str, false, 2, null);
            MainActivity.access$startJwtTicker(self);
            MainActivityNotificationsSource.requestNotificationPermissionIfNeeded$default(self, false, 1, null);
            return;
        }
        MainActivity.access$setHomeVisible(self, false);
        LoginPage loginPage = new LoginPage(mainActivity);
        loginPage.setOnLogin(new MainActivity$showLoginIfNeeded$page$1$1(self, loginPage));
        LoginPage.render$default(loginPage, null, null, null, 7, null);
        loginPage.open();
        FrameLayout frameLayout2 = MainActivity.access$getRoot$p(self);
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.addView(loginPage, new FrameLayout.LayoutParams(-1, -1));
        MainActivity.access$setLoginPage$p(self, loginPage);
    }

    public static void touchSession(MainActivity self, String why) {
        SharedPreferences sharedPreferences = self.getSharedPreferences("rider-diag", 0);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Africa/Cairo"));
        String format = simpleDateFormat.format(new Date());
        String string = sharedPreferences.getString("session-touch", null);
        if (Intrinsics.areEqual(why, "daily") && Intrinsics.areEqual(string, format)) {
            Log.i(MainActivity.TAG, "session-touch skip reason=same-day day=" + format);
        } else {
            new Thread(new MainActivity$$ExternalSyntheticLambda39(self, why, sharedPreferences, format)).start();
        }
    }

    public static void touchSession$lambda$250(MainActivity mainActivity, String str, SharedPreferences sharedPreferences, String str2) {
        try {
            touchSession$lambda$250$orig110(mainActivity, str, sharedPreferences, str2);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard110 touchSession", th);
            MainActivity.access$guardDiag110(mainActivity, "touchSession", th);
        }
    }

    public static void touchSession$lambda$250$orig110(MainActivity this$0, String why, SharedPreferences sharedPreferences, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(why, "$why");
        MainActivity mainActivity = this$0;
        AuthClient.Identity readIdentity = new AuthClient(mainActivity).readIdentity(mainActivity);
        Log.i(MainActivity.TAG, "session-touch why=" + why + " status=" + readIdentity.getStatus() + " jwt=" + (readIdentity.getJwt() != null));
        if (readIdentity.getJwt() != null) {
            long currentTimeMillis = System.currentTimeMillis();
            Log.i(MainActivity.TAG, "session-life why=" + why + " " + Session.INSTANCE.life(readIdentity.getJwt(), Session.INSTANCE.sessionExpiry(mainActivity), currentTimeMillis));
            Session.Renew renew = Session.INSTANCE.renew(readIdentity.getJwt(), Session.INSTANCE.jwtArrival(mainActivity), currentTimeMillis);
            Log.i(MainActivity.TAG, renew.line(currentTimeMillis) + " why=" + why);
            sharedPreferences.edit().putLong("session-ttl-ms", renew.getTtlSeconds() * 1000).putLong("session-renew-at", renew.getRenewAtMillis()).putString("session-touch", str).apply();
        }
    }

    public static void onAuthExpired(MainActivity self, String reason, String source) {
        try {
            onAuthExpired$orig112(this$0, reason, source);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard112 authExpired", th);
            MainActivity.access$guardDiag110(self, "authExpired", th);
        }
    }

    public static void onAuthExpired$orig112(MainActivity self, String str, String str2) {
        if (!Intrinsics.areEqual(str, "AUTH_REQUIRED") && !Intrinsics.areEqual(str, "SIGNED_OUT")) {
            Log.i(MainActivity.TAG, "auth-expired ignored reason=" + str + " source=" + str2);
            return;
        }
        AuthDoor.Step onExpired = AuthDoor.INSTANCE.onExpired(str, MainActivity.access$getAuthExpiredShown$p(self));
        if (onExpired == AuthDoor.Step.IGNORE) {
            Log.i(MainActivity.TAG, "auth-expired ignored reason=" + str + " source=" + str2 + " already_shown=" + MainActivity.access$getAuthExpiredShown$p(self));
            return;
        }
        MainActivity.access$setAuthExpiredShown$p(self, true);
        Log.i(MainActivity.TAG, "auth-expired reason=" + str + " source=" + str2 + " step=" + onExpired);
        NavSession navSession = MainActivity.access$getNavSession$p(self);
        if (navSession != null) {
            navSession.stop();
        }
        NavRunner navRunner = MainActivity.access$getNavRunner$p(self);
        if (navRunner != null) {
            navRunner.release();
        }
        LocationSource locationSource = MainActivity.access$getLocation$p(self);
        if (locationSource != null) {
            locationSource.stop();
        }
        MainActivity.access$stopReadPoll(self);
        NewOrderAlert newOrderAlert = MainActivity.access$getNewOrderAlert$p(self);
        if (newOrderAlert != null) {
            newOrderAlert.stop("auth-expired");
        }
        MainActivity mainActivity = self;
        ShiftAlarm.INSTANCE.cancelAll(mainActivity, "auth-expired");
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
        if (homeOverlay != null) {
            homeOverlay.setStartNavVisible(false);
        }
        MainActivity.access$setCurrentDestination$p(self, null);
        PendingDelivery.Record load = PendingDelivery.INSTANCE.load(mainActivity);
        if (load != null) {
            Log.i(MainActivity.TAG, "pending-delivery kept id=" + load.getOrderId() + " due_minor=" + load.getDueMinor() + " at=" + load.getAtMillis() + " reason=auth-expired");
        }
        if (onExpired == AuthDoor.Step.OPEN_DOOR) {
            openLoginDoor(self, "signed-out");
            return;
        }
        MainActivity.access$setHomeVisible(self, true);
        HomeOverlay homeOverlay2 = MainActivity.access$getHome$p(self);
        if (homeOverlay2 != null) {
            homeOverlay2.setStateStrip(HomeOverlay.Strip.AUTH, "انتهت الجلسة. يرجى تسجيل الدخول من جديد.", AuthDoorSource.STRIP_ACTION, new MainActivity$onAuthExpired$2(self));
        }
    }

    public static void endShift(MainActivity self) {
        if (endShiftGuard498(self)) {
            return;
        }
        String str = MainActivity.access$getOpenShiftId$p(self);
        Log.i(MainActivity.TAG, "shift-end tapped shift=" + (str == null ? "-" : str));
        if (str == null) {
            Log.w(MainActivity.TAG, "shift-end refused reason=no-open-shift");
            Toast.makeText(self, "تعذر تحديد المناوبة المفتوحة. حدّث وحاول مرة أخرى.", 1).show();
            MainActivity.access$loadOrders(self);
        } else {
            String keyFor = WriteKey.INSTANCE.keyFor(self, "shift_end", str, "shift=" + str);
            new Thread(new MainActivity$$ExternalSyntheticLambda66(self, str, keyFor)).start();
        }
    }

    public static void endShift$lambda$90(MainActivity this$0, String str, String key) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        MainActivity mainActivity = this$0;
        String ensureFresh = SessionGate.INSTANCE.ensureFresh(mainActivity);
        if (ensureFresh == null) {
            ensureFresh = new AuthClient(mainActivity).refreshJwt(mainActivity);
        }
        String str2 = ensureFresh;
        if (str2 == null || StringsKt.isBlank(str2)) {
            Log.i(MainActivity.access$getDATA_TAG$p(this$0), "shift-end skip reason=no-session");
            return;
        }
        final DataApiClient.Outcome shiftEnd = new DataApiClient(ensureFresh).shiftEnd(str, key);
        boolean ok = shiftEnd.getOk();
        String error = shiftEnd.getError();
        if (error == null) {
            error = "-";
        }
        Log.i(MainActivity.TAG, "shift-end done ok=" + ok + " code=" + error);
        this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda57(shiftEnd, this$0, str));
    }

    public static void endShift$lambda$90$lambda$89(DataApiClient.Outcome out, MainActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(out, "$out");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (out.getOk()) {
            MainActivity mainActivity = this$0;
            WriteKey.INSTANCE.clear(mainActivity, "shift_end", str);
            MainActivity.access$setOpenShiftId$p(this$0, null);
            BreakFlag.INSTANCE.clear(mainActivity);
            HomeOverlay homeOverlay = MainActivity.access$getHome$p(this$0);
            if (homeOverlay != null) {
                homeOverlay.setWorking(false);
            }
            HomeOverlay homeOverlay2 = MainActivity.access$getHome$p(this$0);
            if (homeOverlay2 != null) {
                homeOverlay2.setEndShiftVisible(false);
            }
            RiderProfile.INSTANCE.saveWorking(mainActivity, false);
            Log.i(MainActivity.TAG, "shift-end ok");
        } else {
            String error = out.getError();
            if (error == null) {
                error = "-";
            }
            String str2 = StringsKt.contains$default((CharSequence) error, (CharSequence) "409", false, 2, (Object) null) ? "تغيّرت حالة المناوبة. حدّث وحاول مرة أخرى." : "تعذر إنهاء المناوبة. حاول مرة أخرى.";
            Log.w(MainActivity.TAG, "shift-end failed code=" + error);
            Toast.makeText(this$0, str2, 1).show();
        }
        MainActivity.access$loadOrders(this$0);
    }

    public static void readStateOnce(MainActivity self, String token, boolean retry) {
        new Thread(new MainActivity$$ExternalSyntheticLambda9(self, retry)).start();
    }

    public static void readStateOnce$lambda$73(MainActivity mainActivity, boolean z) {
        try {
            readStateOnce$lambda$73$orig110(mainActivity, z);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard110 readStateOnce", th);
            MainActivity.access$guardDiag110(mainActivity, "readStateOnce", th);
        }
    }

    public static void readStateOnce$lambda$73$lambda$63(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        onAuthExpired(this$0, "AUTH_REQUIRED", "session-refused");
    }

    public static void readStateOnce$lambda$73$lambda$69(MainActivity this$0, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MainActivity.access$setCanOperateNow$p(this$0, Boolean.valueOf(z));
    }

    public static void readStateOnce$lambda$73$lambda$70(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MainActivity.access$setScopeRetryCount$p(this$0, 0);
    }

    public static void readStateOnce$lambda$73$lambda$71(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        sessionGone(this$0, "state-read");
    }

    public static void readStateOnce$lambda$73$lambda$72(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MainActivity.access$onScopeDenied(this$0, "state-read");
    }

    public static void readStateOnce$lambda$73$orig110(MainActivity this$0, boolean z) {
        String error;
        String freshJwt;
        JSONArray optJSONArray;
        String optString;
        String optString2;
        String optString3;
        Object m120constructorimpl;
        String optString4;
        String optString5;
        Iterator<String> keys;
        Sequence asSequence;
        List list;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MainActivity mainActivity = this$0;
        AuthClient.Identity readIdentity = new AuthClient(mainActivity).readIdentity(mainActivity);
        String str = MainActivity.access$getDATA_TAG$p(this$0);
        String status = readIdentity.getStatus();
        String jwt = readIdentity.getJwt();
        int length = jwt != null ? jwt.length() : 0;
        String subject = readIdentity.getSubject();
        int i = -1;
        Log.i(str, "data-identity source=" + status + " jwt=" + length + " subject_len=" + (subject != null ? subject.length() : -1));
        if (Intrinsics.areEqual(readIdentity.getStatus(), "refused")) {
            Log.w(MainActivity.access$getDATA_TAG$p(this$0), "data-session-refused action=sign-in");
            this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda30(this$0));
            return;
        }
        String jwt2 = readIdentity.getJwt();
        String subject2 = readIdentity.getSubject();
        if (jwt2 == null) {
            Log.w(MainActivity.access$getDATA_TAG$p(this$0), "data-no-jwt");
            return;
        }
        SessionGate.INSTANCE.ensureFresh(mainActivity);
        String str2 = subject2;
        if (str2 != null && str2.length() != 0) {
            DataApiClient.Outcome courierState$default = DataApiClient.courierState$default(new DataApiClient(jwt2), subject2, null, 2, null);
            if (!courierState$default.getOk()) {
                Log.w(MainActivity.access$getDATA_TAG$p(this$0), "data-courier-state-failed code=" + courierState$default.getError());
                courierState$default = new DataApiClient(jwt2).courierState(subject2, "working");
                String str3 = MainActivity.access$getDATA_TAG$p(this$0);
                boolean ok = courierState$default.getOk();
                String error2 = courierState$default.getError();
                if (error2 == null) {
                    error2 = "-";
                }
                Log.i(str3, "data-courier-state-retry ok=" + ok + " code=" + error2);
            }
            if (courierState$default.getOk()) {
                JSONObject row = courierState$default.getRow();
                MainActivity.access$setScopeRetryCount$p(this$0, 0);
                Log.i(MainActivity.access$getDATA_TAG$p(this$0), "data-courier-state-ok fields=" + ((row == null || (keys = row.keys()) == null || (asSequence = SequencesKt.asSequence(keys)) == null || (list = SequencesKt.toList(asSequence)) == null) ? null : CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null)));
                if (row != null && (optString5 = row.optString("full_name")) != null) {
                    RiderProfile.INSTANCE.saveStateName(mainActivity, optString5);
                }
                if (row != null && (optString4 = row.optString("phone")) != null) {
                    RiderProfile.INSTANCE.savePhone(mainActivity, optString4);
                }
                if (row != null && row.has("rate") && !row.isNull("rate")) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        m120constructorimpl = Result.m120constructorimpl(Double.valueOf(row.getDouble("rate")));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        m120constructorimpl = Result.m120constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m126isFailureimpl(m120constructorimpl)) {
                        m120constructorimpl = null;
                    }
                    Double d = (Double) m120constructorimpl;
                    if (d != null) {
                        RiderProfile.INSTANCE.saveRate(mainActivity, d.doubleValue());
                    }
                }
                if (row != null) {
                    String optString6 = row.optString("courier_id");
                    if (!StringsKt.isBlank(optString6)) {
                        RiderProfile.INSTANCE.saveCourierId(mainActivity, optString6);
                    }
                }
                if (row != null && row.has("working") && !row.isNull("working")) {
                    RiderProfile.INSTANCE.saveWorking(mainActivity, row.optBoolean("working", false));
                }
                Log.i(MainActivity.TAG, "data-profile lens=name:" + ((row == null || (optString3 = row.optString("full_name")) == null) ? -1 : optString3.length()) + ",phone:" + ((row == null || (optString2 = row.optString("phone")) == null) ? -1 : optString2.length()) + ",rate:" + ((row == null || (optString = row.optString("rate")) == null) ? -1 : optString.length()));
            } else {
                Log.w(MainActivity.access$getDATA_TAG$p(this$0), "data-courier-state-failed code=" + courierState$default.getError());
                Log.i(MainActivity.access$getDATA_TAG$p(this$0), "courier-state-kept-local working=" + RiderProfile.INSTANCE.working(mainActivity));
            }
        }
        DataApiClient.Outcome state = new DataApiClient(jwt2).state();
        JSONObject row2 = state.getRow();
        JSONObject optJSONObject = row2 != null ? row2.optJSONObject("work_permission") : null;
        boolean z2 = true;
        boolean optBoolean = optJSONObject != null ? optJSONObject.optBoolean("can_read", true) : true;
        boolean optBoolean2 = optJSONObject != null ? optJSONObject.optBoolean("can_operate", true) : true;
        String optString7 = optJSONObject != null ? optJSONObject.optString("card_state") : null;
        if (optString7 == null) {
            optString7 = "";
        }
        String str4 = optString7;
        if (str4.length() == 0) {
            str4 = "-";
        }
        Log.i(MainActivity.access$getDATA_TAG$p(this$0), "data-manifest can_read=" + optBoolean + " can_operate=" + optBoolean2 + " card_state=" + str4);
        this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda31(this$0, optBoolean2));
        if (state.getOk()) {
            String str5 = MainActivity.access$getDATA_TAG$p(this$0);
            JSONObject row3 = state.getRow();
            if (row3 != null && (optJSONArray = row3.optJSONArray("orders")) != null) {
                i = optJSONArray.length();
            }
            Log.i(str5, "data-rpc leader_v2_state ok=true code=- orders=" + i);
            this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda32(this$0));
        } else {
            String str6 = MainActivity.access$getDATA_TAG$p(this$0);
            String error3 = state.getError();
            Log.w(str6, "data-rpc leader_v2_state ok=false code=" + (error3 != null ? error3 : "-"));
        }
        boolean z3 = Intrinsics.areEqual(state.getError(), "AUTH_REQUIRED") || Intrinsics.areEqual(state.getError(), "HTTP_401");
        String error4 = state.getError();
        if ((error4 == null || !StringsKt.contains$default((CharSequence) error4, (CharSequence) "403", false, 2, (Object) null)) && ((error = state.getError()) == null || !StringsKt.contains$default((CharSequence) error, (CharSequence) "PT403", false, 2, (Object) null))) {
            z2 = false;
        }
        if (!z3) {
            if (z2 || !optBoolean) {
                this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda35(this$0));
                return;
            }
            return;
        }
        if (z && (freshJwt = SessionGate.INSTANCE.freshJwt(mainActivity, jwt2)) != null && !Intrinsics.areEqual(freshJwt, jwt2)) {
            Log.i(MainActivity.access$getDATA_TAG$p(this$0), "data-retry reason=401 after=refresh");
            readStateOnce(this$0, freshJwt, false);
        } else {
            Log.w(MainActivity.access$getDATA_TAG$p(this$0), "data-session-gone source=state-read");
            this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda34(this$0));
        }
    }

    public static void readStateOnce$default(
            MainActivity mainActivity, String str, boolean z, int i,
            Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        readStateOnce(mainActivity, str, z);
    }

    public static void signOut(MainActivity self, String source) {
        SessionRecovery.INSTANCE.signOut(self, source);
        MainActivity.access$setAuthExpiredShown$p(self, false);
        onAuthExpired(self, "SIGNED_OUT", source);
    }

    public static void signOut(MainActivity self) {
        Log.i(MainActivity.TAG, "signout asked pending_edits=0");
        new AlertDialog.Builder(self).setTitle("تسجيل الخروج").setMessage("ستحتاج إلى تسجيل الدخول بالبريد الإلكتروني وكلمة المرور مجددًا.").setNegativeButton("إلغاء", new MainActivity$$ExternalSyntheticLambda17()).setPositiveButton("تسجيل الخروج", new MainActivity$$ExternalSyntheticLambda18(self)).show();
    }

    public static void signOut$lambda$255(DialogInterface dialogInterface, int i) {
        Log.i(MainActivity.TAG, "signout cancelled");
        dialogInterface.dismiss();
    }

    public static void signOut$lambda$256(MainActivity this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(MainActivity.TAG, "signout confirmed");
        dialogInterface.dismiss();
        performSignOut(this$0);
    }

    public static void performSignOut(MainActivity self) {
        NavSession navSession = MainActivity.access$getNavSession$p(self);
        if (navSession != null) {
            navSession.stop();
        }
        NavRunner navRunner = MainActivity.access$getNavRunner$p(self);
        if (navRunner != null) {
            navRunner.release();
        }
        LocationSource locationSource = MainActivity.access$getLocation$p(self);
        if (locationSource != null) {
            locationSource.stop();
        }
        MainActivity mainActivity = self;
        ShiftAlarm.INSTANCE.cancelAll(mainActivity, "signout");
        Session.INSTANCE.clear(mainActivity);
        RiderProfile.INSTANCE.clear(mainActivity);
        UpdateController updateController = MainActivity.access$getUpdates$p(self);
        if (updateController != null) {
            updateController.stop();
        }
        Log.i(MainActivity.TAG, "signout done session=cleared profile=cleared nav=stopped location=stopped");
        Log.i(MainActivity.TAG, "map-kept bytes=" + MainActivityHelpersSource.mapKeptBytes(self));
        self.recreate();
    }

    public static void sessionGone(MainActivity self, String source) {
        try {
            sessionGone$orig112(this$0, source);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard112 sessionGone", th);
            MainActivity.access$guardDiag110(self, "sessionGone", th);
        }
    }

    public static void sessionGone$orig112(MainActivity self, String str) {
        Log.i(MainActivity.TAG, "session-gone source=" + str + " action=retry");
        SessionRecovery.Outcome decide = SessionRecovery.INSTANCE.decide(str, new MainActivity$sessionGone$outcome$1(self));
        MainActivity.access$setAuthExpiredShown$p(self, false);
        if (decide.getDecision() == SessionRecovery.Decision.RETRY) {
            MainActivity.access$startReadPoll(self);
            MainActivity.access$loadOrders(self);
        } else {
            onAuthExpired(self, "AUTH_REQUIRED", str);
        }
    }

    public static void openLoginDoor(MainActivity self, String source) {
        Log.i(MainActivity.TAG, "login-door open source=" + source);
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
        if (homeOverlay != null) {
            homeOverlay.clearStateStrip();
        }
        LoginPage loginPage = MainActivity.access$getLoginPage$p(self);
        if (loginPage == null) {
            loginPage = new LoginPage(self);
            loginPage.setOnLogin(new MainActivityOpenLoginDoorPage11Source(self, loginPage));
            FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            frameLayout.addView(loginPage, new FrameLayout.LayoutParams(-1, -1));
            MainActivity.access$setLoginPage$p(self, loginPage);
        }
        MainActivity.access$setHomeVisible(self, false);
        LoginPage.render$default(loginPage, "الجلسة انتهت — سجّل الدخول برقم هاتفك وكلمة المرور بتوع ToGo", "", null, 4, null);
        loginPage.open();
    }

    public static boolean endShiftGuard498(MainActivity self) {
        List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(self);
        if (list == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            OrdersPage.Order order = list.get(i2);
            if (!order.getDone() && (i = i + 1) <= 3) {
                sb.append("\n• ");
                String customerName = order.getCustomerName();
                if (customerName == null) {
                    customerName = "عميل";
                }
                sb.append(customerName);
            }
        }
        if (i == 0) {
            return false;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(self);
        builder.setTitle("لا يمكن إنهاء المناوبة");
        builder.setMessage("لسه في طلبات ما اتسلمتش:" + sb.toString() + "\n\nالطلبات دي لسه في عهدتك. سلّمها الأول، أو خد استراحة لو محتاج توقف مؤقتًا.");
        builder.setPositiveButton("حسنًا", (DialogInterface.OnClickListener) null);
        builder.show();
        return true;
    }

}
