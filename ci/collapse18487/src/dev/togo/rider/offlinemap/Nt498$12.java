package dev.togo.rider.offlinemap;

import android.util.Log;
import android.view.View;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$12 implements View.OnClickListener {

    protected final NotificationCenter.Item val$n;

    public Nt498$12(NotificationCenter.Item val$n) {
        this.val$n = val$n;
    }

    @Override
    public void onClick(View view2) {
        Log.i("RiderOfflineMap", "notification-panel ack id=" + val$n.getId());
        Nt498.seq(val$n, new String[]{"opened", "read", "acknowledged"}, true, null);
    }
}
