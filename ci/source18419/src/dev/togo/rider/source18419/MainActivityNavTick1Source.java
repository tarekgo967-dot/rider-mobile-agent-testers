package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.nav.NavSession;

/** 18474: نقل MainActivity$navTick$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityNavTick1Source implements Runnable {
    public final MainActivity this$0;

    protected MainActivityNavTick1Source(MainActivity this_0) {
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
