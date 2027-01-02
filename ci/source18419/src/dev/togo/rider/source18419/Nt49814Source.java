package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.NotificationPanel;
import dev.togo.rider.offlinemap.Nt498;

/** 18465: نقل داخلية Nt498$14 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$14 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt49814Source implements Runnable {
    protected final NotificationPanel val$box;

    protected Nt49814Source(NotificationPanel val$box) {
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
