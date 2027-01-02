package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.jvm.internal.Intrinsics;

/** 18474: نقل MainActivity$jwtTick$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityJwtTick1Source implements Runnable {
    public final MainActivity this$0;

    protected MainActivityJwtTick1Source(MainActivity this_0) {
        this.this$0 = this_0;
    }

    @Override
    public void run() {
        new Thread(new dev.togo.rider.offlinemap.MainActivity$jwtTick$1$$ExternalSyntheticLambda0(
                this.this$0)).start();
        MainActivity.access$getJwtTicker$p(this.this$0).postDelayed(this, 600000L);
    }

    // private في الأصل؛ رُفع علمها public فقط ليفوّض لها $r8 في الغلاف
    public static final void run$lambda$1(MainActivity this$0) {
        try {
            run$lambda$1$orig110(this$0);
        } catch (Throwable e) {
            Log.e("RiderOfflineMap", "async-guard110 jwtRefresh", e);
        }
    }

    // private في الأصل؛ رُفع علمها public فقط ليفوّض لها $r8 في الغلاف
    public static final void run$lambda$1$lambda$0(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i("RiderOfflineMap", "auth-refresh-failed action=stay session=kept");
        MainActivity.access$scheduleScopeRetry(this$0);
    }

    private static final void run$lambda$1$orig110(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String jwt = new AuthClient(this$0).refreshJwt(this$0);
        Log.i("RiderOfflineMap",
                jwt == null ? "data-jwt-refresh expired" : "data-jwt-refresh ok");
        if (jwt == null) {
            this$0.runOnUiThread(
                    new dev.togo.rider.offlinemap.MainActivity$jwtTick$1$$ExternalSyntheticLambda1(
                            this$0));
        }
    }
}
