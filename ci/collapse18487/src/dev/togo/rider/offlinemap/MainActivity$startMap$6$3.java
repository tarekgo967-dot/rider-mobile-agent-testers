package dev.togo.rider.offlinemap;

import android.util.Log;
import android.widget.Toast;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$6$3 extends Lambda implements Function3 {

    public final MainActivity this$0;

    public MainActivity$startMap$6$3(MainActivity this_0) {
        super(3);
        this.this$0 = this_0;
    }

    public final void invoke(String id, String kind, String note) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(note, "note");
        Thread thread = new Thread(new dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda0(
                this.this$0, id, kind, note), "rider-support-claim");
        thread.setDaemon(true);
        thread.start();
    }

    @Override
    public Object invoke(Object a0, Object a1, Object a2) {
        invoke((String) a0, (String) a1, (String) a2);
        return Unit.INSTANCE;
    }

    // private في الأصل؛ رُفع علمها public فقط ليفوّض لها $r8 في الغلاف
    public static final void invoke$lambda$2(MainActivity this$0,
            String id, String kind, String note) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(id, "$id");
        Intrinsics.checkNotNullParameter(kind, "$kind");
        Intrinsics.checkNotNullParameter(note, "$note");
        if (kind.startsWith("postpone") || kind.startsWith("cancel")) {
            String[] split = kind.split("\\|");
            String action = split[0];
            String reason = null;
            if (split.length > 1 && split[1].length() != 0) {
                reason = split[1];
            }
            MainActivity.access$decide(this$0, id, action, note,
                    reason);
            return;
        }
        String jwt = Session.INSTANCE.jwt(this$0);
        if (jwt == null) {
            jwt = "";
        }
        LocationSource location =
                MainActivity.access$getLocation$p(this$0);
        LocationSource.Fix fix = location != null
                ? location.getLastFix() : null;
        if (fix == null) {
            LocationSource location2 =
                    MainActivity.access$getLocation$p(this$0);
            fix = location2 != null ? location2.lastKnown() : null;
        }
        double[] gps = null;
        if (fix != null) {
            gps = new double[]{fix.getLat(), fix.getLng(),
                    Float.isNaN(fix.getAccuracyMeters())
                            ? 0.0d : fix.getAccuracyMeters()};
        }
        DataApiClient.Outcome outcome =
                new DataApiClient(jwt).claimSupport(id, kind, note,
                        gps);
        String error = outcome.getError();
        if (error == null) {
            error = "-";
        }
        Log.i("RiderOfflineMap", "support-claim result kind=" + kind
                + " ok=" + outcome.getOk() + " error=" + error
                + " gps=" + (gps != null));
        this$0.runOnUiThread(new dev.togo.rider.offlinemap.MainActivity$startMap$6$3$$ExternalSyntheticLambda1(
                outcome, this$0));
    }

    // private في الأصل؛ رُفع علمها public فقط ليفوّض لها $r8 في الغلاف
    public static final void invoke$lambda$2$lambda$1(
            DataApiClient.Outcome outcome, MainActivity this$0) {
        Intrinsics.checkNotNullParameter(outcome, "$outcome");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Toast.makeText(this$0, outcome.getOk()
                ? "\u0623\u064f\u0631\u0633\u0644 \u0627\u0644\u0637\u0644\u0628 \u0625\u0644\u0649 \u0627\u0644\u062f\u0639\u0645"
                : "\u062a\u0639\u0630\u0651\u0631 \u0625\u0631\u0633\u0627\u0644 \u0627\u0644\u0637\u0644\u0628. \u0623\u0639\u062f \u0627\u0644\u0645\u062d\u0627\u0648\u0644\u0629.",
                0).show();
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void $r8$lambda$H3kMEG072lg7_T3I0LviRlWCORg(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, java.lang.String a3) {
        invoke$lambda$2(a0, a1, a2, a3);
        return;
    }
    public static void access$r8$lambda$NcgeAur_8IgAlwd5Ju7YPLfuODo(dev.togo.rider.offlinemap.DataApiClient.Outcome a0, dev.togo.rider.offlinemap.MainActivity a1) {
        invoke$lambda$2$lambda$1(a0, a1);
        return;
    }
}
