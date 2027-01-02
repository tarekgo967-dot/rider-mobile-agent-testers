package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$navTick$1 implements Runnable {

    public final MainActivity this$0;

    public MainActivity$navTick$1(MainActivity this_0) {
        this.this$0 = this_0;
    }

    @Override
    public void run() {
        NavSession navSession = MainActivity.access$getNavSession$p(this.this$0);
        if (navSession != null) {
            try {
                navSession.tick();
            } catch (Throwable e) {
                Log.e("RiderOfflineMap", "async-guard110 navTick", e);
            }
        }
        MainActivity.access$getNavTicker$p(this.this$0).postDelayed(this, 250L);
    }
}
