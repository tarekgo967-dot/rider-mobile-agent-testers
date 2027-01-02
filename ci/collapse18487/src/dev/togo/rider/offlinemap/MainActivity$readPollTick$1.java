package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$readPollTick$1 implements Runnable {

    public final MainActivity this$0;

    public MainActivity$readPollTick$1(MainActivity this_0) {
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
