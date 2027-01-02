package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$3 implements Runnable {

    protected final String val$id;

    public Nt498$3(String val$id) {
        this.val$id = val$id;
    }

    @Override
    public void run() {
        try {
            run$orig111();
        } catch (Throwable th) {
            Log.e("RiderOfflineMap", "async-guard111 ntTapPost", th);
        }
    }
    public void run$orig111() {
        if (val$id != null && val$id.equals(Nt498.access$200()) && Nt498.access$300(val$id) != null) {
            Nt498.access$202(null);
            Nt498.detail(val$id);
        }
    }
}
