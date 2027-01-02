package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$jwtTick$1 implements Runnable {

    public final MainActivity this$0;

    public MainActivity$jwtTick$1(MainActivity this_0) {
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
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void $r8$lambda$i1AwvcD3S7KeazSt19BCld9M4PI(dev.togo.rider.offlinemap.MainActivity a0) {
        run$lambda$1$lambda$0(a0);
        return;
    }
    public static void $r8$lambda$wF8ls0hjB7iYuOytY7QxaOvK6vI(dev.togo.rider.offlinemap.MainActivity a0) {
        run$lambda$1(a0);
        return;
    }
}
