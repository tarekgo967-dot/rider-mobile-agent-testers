package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$5;

import android.util.Log;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$5;

/** 18465: نقل داخلية Nt498$5$1 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$5$1 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt4985_1Source implements Runnable {
    protected final Nt498$5 this$0;
    protected final boolean val$g;

    protected Nt4985_1Source(Nt498$5 this$0, boolean val$g) {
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
