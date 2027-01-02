package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$5$1 implements Runnable {

    protected final Nt498$5 this$0;
    protected final boolean val$g;

    public Nt498$5$1(Nt498$5 this$0, boolean val$g) {
        this.this$0 = this$0;
        this.val$g = val$g;
    }

    @Override
    public void run() {
        try {
            run$orig111();
        } catch (Throwable th) {
            Log.e("RiderOfflineMap", "async-guard111 ntMarkPost", th);
        }
    }
    public void run$orig111() {
        Nt498.access$1600(this$0.val$key, val$g);
        if (!val$g && this$0.val$loud) {
            Nt498.access$1700();
        }
        Nt498.renderBadge();
        if (Nt498.access$800()) {
            Nt498.renderPanel();
        }
        if (this$0.val$done != null) {
            this$0.val$done.run(val$g);
        }
    }
}
