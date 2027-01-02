package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.NotificationPanel;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$14 implements Runnable {

    protected final NotificationPanel val$box;

    public Nt498$14(NotificationPanel val$box) {
        this.val$box = val$box;
    }

    @Override
    public void run() {
        try {
            run$orig111();
        } catch (Throwable th) {
            Log.e("RiderOfflineMap", "async-guard111 ntPanelHide", th);
        }
    }
    public void run$orig111() {
        if (!Nt498.access$800()) {
            val$box.removeAllViews();
            val$box.setVisibility(8);
        }
    }
}
