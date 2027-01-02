package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$4;

import android.util.Log;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$4;

/** 18465: نقل داخلية Nt498$4$4 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$4$4 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt4984_4Source implements Runnable {
    protected final Nt498$4 this$0;

    protected Nt4984_4Source(Nt498$4 this$0) {
        this.this$0 = this$0;
    }

    @Override
    public void run() {
        try {
            run$orig110();
        } catch (Throwable th) {
            Log.e("RiderOfflineMap", "async-guard110 ntLoadUI", th);
        }
    }
    public void run$orig110() {
        if (Nt498.access$400() != null) {
            Nt498.access$400().ntSetItems(Nt498.access$700());
            Nt498.access$400().ntPageShow(Nt498.access$700(), null);
        }
        Nt498.renderBadge();
        if (Nt498.access$800()) {
            Nt498.renderPanel();
        }
        if (Nt498.access$200() != null && Nt498.access$300(Nt498.access$200()) != null) {
            String str2 = Nt498.access$200();
            Nt498.access$202(null);
            Nt498.detail(str2);
        }
        Nt498.celCheck();
    }
}
