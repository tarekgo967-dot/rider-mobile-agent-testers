package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$4$1 implements Runnable {

    protected final Nt498$4 this$0;

    public Nt498$4$1(Nt498$4 this$0) {
        this.this$0 = this$0;
    }

    @Override
    public void run() {
        try {
            run$orig111();
        } catch (Throwable th) {
            Log.e("RiderOfflineMap", "async-guard111 ntNoSessionPost", th);
        }
    }
    public void run$orig111() {
        if (Nt498.access$400() != null) {
            Nt498.access$400().ntPageShow(null, "NO_SESSION");
        }
    }
}
