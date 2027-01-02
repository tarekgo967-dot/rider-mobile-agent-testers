package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$16;
import dev.togo.rider.offlinemap.Nt498$Cb;

import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$16;
import dev.togo.rider.offlinemap.Nt498$Cb;

/** 18465: نقل داخلية Nt498$16$1 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$16$1 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt49816_1Source implements Nt498$Cb {
    protected final Nt498$16 this$0;

    protected Nt49816_1Source(Nt498$16 this$0) {
        this.this$0 = this$0;
    }

    @Override
    public void run(boolean z3) {
        if (z3) {
            return;
        }
        this$0.val$okBtn.setEnabled(true);
    }
}
