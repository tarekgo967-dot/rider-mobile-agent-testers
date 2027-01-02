package dev.togo.rider.offlinemap;

import android.util.Log;
import android.widget.Toast;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.FreshFix;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.SessionGate;
import dev.togo.rider.offlinemap.ShiftGate;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$3 extends Lambda implements Function0 {

    public final kotlin.jvm.functions.Function0 $finishStart;
    public final HomeOverlay $homeOverlay;
    public final MainActivity this$0;

    public MainActivity$startMap$3(MainActivity this_0, HomeOverlay homeOverlay, kotlin.jvm.functions.Function0 finishStart) {
        super(0);
        this.this$0 = this_0;
        this.$homeOverlay = homeOverlay;
        this.$finishStart = finishStart;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOverlay", "ns-sm3");
        if (MainActivity.access$getStartInFlight$p(this.this$0)) {
            Log.i("RiderOfflineMap",
                    "shift-start ignored reason=in-flight");
            return Unit.INSTANCE;
        }
        MainActivity.access$setStartInFlight$p(this.this$0, true);
        this.$homeOverlay.setStartWorkBusy(true);
        LocationSource location = this.this$0.location;
        if (location != null) {
            FreshFix freshFix = new FreshFix();
            location.requestOneShot(10000L, freshFix);
            LocationSource.Fix await = freshFix.await();
            if (await != null) {
                LocationSource.access$setLastFix$p(location, await);
            }
        }
        String subject = Session.INSTANCE.subject(this.this$0);
        Log.i("RiderOfflineMap", "shift-start tapped subject="
                .concat((subject == null || subject.length() == 0)
                        ? "\u2014" : "present"));
        if (subject == null || subject.length() == 0) {
            Log.w("RiderOfflineMap",
                    "shift-start refused reason=no-session");
            this.$finishStart.invoke();
            Toast.makeText(this.this$0,
                    "\u0627\u0646\u062a\u0647\u062a \u0627\u0644\u062c\u0644\u0633\u0629. \u0633\u062c\u0651\u0644 \u062f\u062e\u0648\u0644 \u062a\u0627\u0646\u064a.",
                    1).show();
            MainActivity.access$onAuthExpired(this.this$0,
                    "AUTH_REQUIRED", "shift-start");
            return Unit.INSTANCE;
        }
        // runCatching في الأصل (Result بشرطة) بُسّطت لtry/catch مكافئة
        boolean blocked;
        try {
            HomeOverlay home =
                    MainActivity.access$getHome$p(this.this$0);
            blocked = ShiftGate.INSTANCE.blocked(
                    System.currentTimeMillis(),
                    ShiftGate.INSTANCE.startText(this.this$0), false,
                    home != null && home.isWorking());
        } catch (Throwable th) {
            Log.i("RiderOfflineMap",
                    "shift-gate allow reason=unknown error="
                            + th.getMessage());
            blocked = false;
        }
        if (blocked) {
            Log.i("RiderOfflineMap",
                    "shift-start refused reason=before-shift-start cairo="
                            + ShiftGate.INSTANCE.cairoMinutes(
                                    System.currentTimeMillis())
                            + " shift="
                            + ShiftGate.INSTANCE.shiftMinutes(
                                    ShiftGate.INSTANCE.startText(
                                            this.this$0)));
            this.$finishStart.invoke();
            Toast.makeText(this.this$0,
                    ShiftGate.INSTANCE.message(
                            ShiftGate.INSTANCE.startText(this.this$0)),
                    1).show();
            return Unit.INSTANCE;
        }
        String phone = RiderProfile.INSTANCE.phone(this.this$0);
        new Thread(new dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda0(
                this.this$0, this.this$0, subject, phone,
                this.$finishStart, this.$homeOverlay)).start();
        return Unit.INSTANCE;
    }

    // private في الأصل؛ رُفع علمها public فقط ليفوّض لها $r8 في الغلاف
    public static final void invoke$lambda$4(MainActivity app,
            MainActivity this$0, String subject, String phone,
            kotlin.jvm.functions.Function0 finishStart,
            HomeOverlay homeOverlay) {
        Intrinsics.checkNotNullParameter(app, "$app");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(finishStart, "$finishStart");
        Intrinsics.checkNotNullParameter(homeOverlay, "$homeOverlay");
        boolean uiPostFailed = false;
        try {
            String jwt = SessionGate.INSTANCE.ensureFresh(app);
            if (jwt == null
                    && (jwt = new AuthClient(app).refreshJwt(app))
                            == null) {
                jwt = "";
            }
            DataApiClient.Outcome dayOpen =
                    new DataApiClient(jwt).dayOpenIfNeeded(app);
            boolean ok = dayOpen.getOk();
            String error = dayOpen.getError();
            if (error == null) {
                error = "-";
            }
            Log.i("RiderOfflineMap",
                    "day-open ok=" + ok + " code=" + error);
            MainActivity.ShiftStart started =
                    MainActivity.access$openShift(this$0, jwt);
            if (started.getOk()) {
                DataApiClient.Outcome working =
                        new DataApiClient(jwt).setWorking(subject, true,
                                phone);
                String workingError = working.getError();
                Log.i("RiderOfflineMap", "shift-flag ok="
                        + working.getOk() + " code="
                        + (workingError != null ? workingError : "-"));
            }
            try {
                this$0.runOnUiThread(new dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda1(
                        finishStart, started, this$0, homeOverlay));
            } catch (Throwable th) {
                uiPostFailed = true;
                throw th;
            }
        } catch (Throwable th) {
            Log.w("RiderOfflineMap", "shift-start crashed "
                    + th.getClass().getSimpleName() + ": "
                    + th.getMessage());
            if (!uiPostFailed) {
                this$0.runOnUiThread(new dev.togo.rider.offlinemap.MainActivity$startMap$3$$ExternalSyntheticLambda2(
                        finishStart, this$0));
            }
        }
    }

    // private في الأصل؛ رُفع علمها public فقط ليفوّض لها $r8 في الغلاف
    public static final void invoke$lambda$4$lambda$2(
            kotlin.jvm.functions.Function0 finishStart,
            MainActivity.ShiftStart started, MainActivity this$0,
            HomeOverlay homeOverlay) {
        Intrinsics.checkNotNullParameter(finishStart, "$finishStart");
        Intrinsics.checkNotNullParameter(started, "$started");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(homeOverlay, "$homeOverlay");
        finishStart.invoke();
        if (!started.getOk()) {
            if (Intrinsics.areEqual(started.getError(), "AUTH_REQUIRED")
                    || Intrinsics.areEqual(started.getError(),
                            "HTTP_401")) {
                MainActivity.access$sessionGone(this$0, "shift-start");
                return;
            }
            String error = started.getError();
            if (error == null) {
                error = "-";
            }
            Log.w("RiderOfflineMap",
                    "shift-start failed code=" + error);
            String message = started.getMessage();
            if (message == null) {
                message = "\u0644\u0645 \u064a\u0628\u062f\u0623 \u0627\u0644\u0639\u0645\u0644. \u062c\u0631\u0651\u0628 \u062a\u0627\u0646\u064a.";
            }
            Toast.makeText(this$0, message, 1).show();
            return;
        }
        Log.i("RiderOfflineMap",
                "shift-start ok reconciled=" + started.getReconciled());
        homeOverlay.setWorking(true);
        RiderProfile.INSTANCE.saveWorking(this$0, true);
        MainActivity.access$loadOrders(this$0);
    }

    // private في الأصل؛ رُفع علمها public فقط ليفوّض لها $r8 في الغلاف
    public static final void invoke$lambda$4$lambda$3(
            kotlin.jvm.functions.Function0 finishStart,
            MainActivity this$0) {
        Intrinsics.checkNotNullParameter(finishStart, "$finishStart");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        finishStart.invoke();
        Toast.makeText(this$0,
                "\u062a\u0639\u0630\u0631 \u0641\u062a\u062d \u0627\u0644\u0645\u0646\u0627\u0648\u0628\u0629. \u062c\u0631\u0651\u0628 \u062a\u0627\u0646\u064a.",
                1).show();
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void $r8$lambda$hjIeGHToQ4HOUJi4egrIlMMddcw(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.MainActivity a1, java.lang.String a2, java.lang.String a3, kotlin.jvm.functions.Function0 a4, dev.togo.rider.offlinemap.HomeOverlay a5) {
        invoke$lambda$4(a0, a1, a2, a3, a4, a5);
        return;
    }
    public static void $r8$lambda$z1BLTLhvQeF560GLRlZjLSIaSso(kotlin.jvm.functions.Function0 a0, dev.togo.rider.offlinemap.MainActivity a1) {
        invoke$lambda$4$lambda$3(a0, a1);
        return;
    }
    public final void invoke() {
        invoke();
        return;
    }
    public static void access$r8$lambda$DVW2i4LNnFAZ__eNfho2lutDTYQ(kotlin.jvm.functions.Function0 a0, dev.togo.rider.offlinemap.MainActivity.ShiftStart a1, dev.togo.rider.offlinemap.MainActivity a2, dev.togo.rider.offlinemap.HomeOverlay a3) {
        invoke$lambda$4$lambda$2(a0, a1, a2, a3);
        return;
    }
}
