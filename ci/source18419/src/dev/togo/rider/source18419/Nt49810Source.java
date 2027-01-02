package dev.togo.rider.source18419;

import android.util.Log;
import android.view.View;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;
import java.util.ArrayList;
import java.util.Iterator;

/** 18465: نقل داخلية Nt498$10 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$10 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt49810Source implements View.OnClickListener {

    protected Nt49810Source() {
    }

    @Override
    public void onClick(View view) {
        Log.i("RiderOfflineMap", "notification-read-all");
        Iterator it = new ArrayList(Nt498.access$700()).iterator();
        while (it.hasNext()) {
            Nt498.mark((NotificationCenter.Item) it.next(), "read", false, null);
        }
    }
}
