package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.Home103;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.SupportSheet;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$6$2 extends Lambda implements Function1 {

    public final MainActivity this$0;

    public MainActivity$startMap$6$2(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(String it) {
        Intrinsics.checkNotNullParameter(it,
                "<anonymous parameter 0>");
        Thread thread = new Thread(new dev.togo.rider.offlinemap.MainActivity$startMap$6$2$$ExternalSyntheticLambda0(
                this.this$0), "rider-instapay-channel");
        thread.setDaemon(true);
        thread.start();
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }

    // private في الأصل؛ رُفع علمها public فقط ليفوّض لها $r8 في الغلاف
    public static final void invoke$lambda$2(MainActivity this$0) {
        try {
            invoke$lambda$2$orig110(this$0);
        } catch (Throwable th) {
            Log.e("RiderOfflineMap",
                    "async-guard110 instapayChannel", th);
        }
    }

    private static final void invoke$lambda$2$orig110(
            MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String jwt = Session.INSTANCE.jwt(this$0);
        if (jwt == null) {
            jwt = "";
        }
        GatewayClient.Answer answer = new PostgrestClient(jwt)
                .riderPost("/rider/rider_instapay_channel",
                        new JSONObject());
        JSONObject data = answer.getData();
        String code = answer.getCode();
        Home103.stash(data != null ? data.toString() : null, code);
        String handle = data != null ? data.optString("handle") : null;
        if (handle == null) {
            handle = "";
        }
        String status;
        if (answer.getOk()) {
            status = "ok";
        } else {
            status = answer.getCode();
            if (status == null) {
                status = "-";
            }
        }
        Log.i("RiderOfflineMap", "instapay-channel status=" + status
                + " handle=" + (StringsKt.isBlank(handle)
                        ? "-" : "present"));
        this$0.runOnUiThread(new dev.togo.rider.offlinemap.MainActivity$startMap$6$2$$ExternalSyntheticLambda1(
                this$0, handle));
    }

    // private في الأصل؛ رُفع علمها public فقط ليفوّض لها $r8 في الغلاف
    public static final void invoke$lambda$2$lambda$1(
            MainActivity this$0, String handle) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(handle, "$handle");
        SupportSheet supportSheet =
                MainActivity.access$getSupportSheet$p(this$0);
        if (supportSheet != null) {
            supportSheet.showHandle(
                    StringsKt.isBlank(handle) ? null : handle);
        }
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void $r8$lambda$W8brinA5V9odSbl2BBc8qlctIs8(dev.togo.rider.offlinemap.MainActivity a0) {
        invoke$lambda$2(a0);
        return;
    }
    public static void $r8$lambda$zaj6IU6BXpJHpkIZX04FjY4ceQM(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {
        invoke$lambda$2$lambda$1(a0, a1);
        return;
    }
}
