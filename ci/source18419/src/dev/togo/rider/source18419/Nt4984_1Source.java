package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$4;

import android.util.Log;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$4;

/** 18465: نقل داخلية Nt498$4$1 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$4$1 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt4984_1Source implements Runnable {
    protected final Nt498$4 this$0;

    protected Nt4984_1Source(Nt498$4 this$0) {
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
