package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$20;
import dev.togo.rider.offlinemap.Nt498$20$1;
import dev.togo.rider.offlinemap.Nt498$20$1$1;
import dev.togo.rider.offlinemap.Nt498$Cb;

import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$20;
import dev.togo.rider.offlinemap.Nt498$20$1;
import dev.togo.rider.offlinemap.Nt498$20$1$1;
import dev.togo.rider.offlinemap.Nt498$Cb;

/** 18465: نقل داخلية Nt498$20$1 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$20$1 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt49820_1Source implements Nt498$Cb {
    protected final Nt498$20 this$0;

    protected Nt49820_1Source(Nt498$20 this$0) {
        this.this$0 = this$0;
    }

    @Override
    public void run(boolean z2) {
        Nt498.mark(this$0.val$n, "acknowledged", false, new Nt498$20$1$1((Nt498$20$1) this));
    }
}
