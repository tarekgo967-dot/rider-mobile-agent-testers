package dev.togo.rider.source18419;

import android.util.Log;
import android.view.View;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;

/** 18465: نقل داخلية Nt498$12 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$12 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt49812Source implements View.OnClickListener {
    protected final NotificationCenter.Item val$n;

    protected Nt49812Source(NotificationCenter.Item val$n) {
        this.val$n = val$n;
    }

    @Override
    public void onClick(View view2) {
        Log.i("RiderOfflineMap", "notification-panel ack id=" + val$n.getId());
        Nt498.seq(val$n, new String[]{"opened", "read", "acknowledged"}, true, null);
    }
}
