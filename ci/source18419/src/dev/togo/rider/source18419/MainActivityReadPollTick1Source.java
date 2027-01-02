package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Session;

/** 18474: نقل MainActivity$readPollTick$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityReadPollTick1Source implements Runnable {
    public final MainActivity this$0;

    protected MainActivityReadPollTick1Source(MainActivity this_0) {
        this.this$0 = this_0;
    }

    @Override
    public void run() {
        boolean session = Session.INSTANCE.token(this.this$0) != null;
        Log.i(MainActivity.access$getDATA_TAG$p(this.this$0),
                "read-poll tick session=" + session);
        if (!this.this$0.isFinishing() && session) {
            try {
                MainActivity.access$loadOrders(this.this$0);
            } catch (Throwable e) {
                Log.e("RiderOfflineMap", "async-guard110 readPollTick", e);
            }
        }
        MainActivity.access$getReadPoll$p(this.this$0).postDelayed(this, 30000L);
    }
}
