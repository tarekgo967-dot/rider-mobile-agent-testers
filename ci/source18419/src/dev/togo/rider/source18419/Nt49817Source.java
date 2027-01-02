package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$Cb;

import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$Cb;

/** 18465: نقل داخلية Nt498$17 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$17 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt49817Source implements Nt498$Cb {
    protected final Nt498$Cb val$done;

    protected Nt49817Source(Nt498$Cb val$done) {
        this.val$done = val$done;
    }

    @Override
    public void run(boolean z2) {
        if (!z2) {
            if (val$done != null) {
                val$done.run(false);
            }
        } else {
            Nt498.access$2000();
            if (val$done != null) {
                val$done.run(true);
            }
        }
    }
}
