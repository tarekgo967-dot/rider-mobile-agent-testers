package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda22;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda43;
import dev.togo.rider.offlinemap.MainActivity$supportPage$2;
import dev.togo.rider.offlinemap.MainActivity$supportPage$3;
import dev.togo.rider.offlinemap.MainActivity$supportPage$4;
import dev.togo.rider.offlinemap.MainActivity$supportPage$5;

import android.util.Log;
import android.widget.FrameLayout;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda22;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda43;
import dev.togo.rider.offlinemap.MainActivity$supportPage$2;
import dev.togo.rider.offlinemap.MainActivity$supportPage$3;
import dev.togo.rider.offlinemap.MainActivity$supportPage$4;
import dev.togo.rider.offlinemap.MainActivity$supportPage$5;
import dev.togo.rider.offlinemap.SessionGate;
import dev.togo.rider.offlinemap.SupportPage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/** 18478: مجموعة دعم من methods الرئيسي MainActivity (خام
 * 330 سطر smali/5 methods في tree177) منقولة حرفيًا من
 * smali/jadx177؛ الغلاف في MainActivity.smali بنفس التوقيع
 * والأعلام يفوّض لهذه static. الحقول تبقى في الرئيسي وتُقرأ/
 * تُكتب عبر access$get/set$p (جديدة setSupport موثقة في
 * patch178). الداخليات المجهولة عادت لغلافاتها القائمة بنفس
 * أسرها من smali (INSTANCE للمفردة supportPage$2). الممنوعات
 * (بطاقة دعم خصوصًا) لم تُلمس شكلًا ولا أداءً؛ النقل حرفي.
 * رفع علم فقط: private final -> public static في السورس. */
public final class MainActivitySupportSource {
    private MainActivitySupportSource() {
    }

    public static SupportPage supportPage(MainActivity self) {
        SupportPage supportPage = MainActivity.access$getSupport$p(self);
        if (supportPage != null) {
            return supportPage;
        }
        SupportPage supportPage2 = new SupportPage(self);
        MainActivity.access$setSupport$p(self, supportPage2);
        FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.addView(supportPage2, new FrameLayout.LayoutParams(-1, -1));
        supportPage2.setOnBack(MainActivity$supportPage$2.INSTANCE);
        supportPage2.setOnOpenOrders(new MainActivity$supportPage$3(supportPage2, self));
        supportPage2.setOnPick(new MainActivity$supportPage$4(self));
        supportPage2.setOnDecide(new MainActivity$supportPage$5(self));
        return supportPage2;
    }

    public static void openSupport(MainActivity self) {
        SupportPage supportPage = supportPage(self);
        supportPage.setOrders(MainActivity.access$getStopOrders$p(self));
        supportPage.open();
        Log.i(MainActivity.TAG, "support-page open orders=" + MainActivity.access$getStopOrders$p(self).size());
        loadSupportState(self);
    }

    public static void loadSupportState(MainActivity self) {
        SupportPage supportPage = MainActivity.access$getSupport$p(self);
        if (supportPage == null) {
            return;
        }
        new Thread(new MainActivity$$ExternalSyntheticLambda43(self, supportPage)).start();
    }

    public static void loadSupportState$lambda$44(MainActivity this$0, SupportPage page) throws org.json.JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(page, "$page");
        MainActivity mainActivity = this$0;
        String ensureFresh = SessionGate.INSTANCE.ensureFresh(mainActivity);
        if (ensureFresh == null) {
            ensureFresh = new AuthClient(mainActivity).refreshJwt(mainActivity);
        }
        String str = ensureFresh;
        if (str == null || StringsKt.isBlank(str)) {
            Log.i(MainActivity.access$getDATA_TAG$p(this$0), "support-state skip reason=no-session");
            return;
        }
        DataApiClient dataApiClient = new DataApiClient(ensureFresh);
        JSONObject put = new JSONObject().put("p", new JSONObject());
        Intrinsics.checkNotNullExpressionValue(put, "put(...)");
        final DataApiClient$Outcome rpc = dataApiClient.rpc("trip_support_state", put);
        String str2 = MainActivity.access$getDATA_TAG$p(this$0);
        boolean ok = rpc.getOk();
        String error = rpc.getError();
        if (error == null) {
            error = "-";
        }
        Log.i(str2, "support-state ok=" + ok + " code=" + error);
        this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda22(rpc, page));
    }

    public static void loadSupportState$lambda$44$lambda$43(DataApiClient$Outcome out, SupportPage page) {
        Intrinsics.checkNotNullParameter(out, "$out");
        Intrinsics.checkNotNullParameter(page, "$page");
        if (out.getOk()) {
            page.setState(out.getRow());
        } else {
            page.setStateFailed();
        }
    }

}
