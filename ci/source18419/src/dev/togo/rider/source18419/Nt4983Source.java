package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.Nt498;

/** 18465: نقل داخلية Nt498$3 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$3 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt4983Source implements Runnable {
    protected final String val$id;

    protected Nt4983Source(String val$id) {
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
