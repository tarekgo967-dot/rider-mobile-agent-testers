package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$20$1;
import dev.togo.rider.offlinemap.Nt498$20$1$1;
import dev.togo.rider.offlinemap.Nt498$20$1$1$1;
import dev.togo.rider.offlinemap.Nt498$Cb;

import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$20;
import dev.togo.rider.offlinemap.Nt498$20$1;
import dev.togo.rider.offlinemap.Nt498$20$1$1;
import dev.togo.rider.offlinemap.Nt498$20$1$1$1;
import dev.togo.rider.offlinemap.Nt498$Cb;

/** 18465: نقل داخلية Nt498$20$1$1 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$20$1$1 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt49820_1_1Source implements Nt498$Cb {
    protected final Nt498$20$1 this$1;

    protected Nt49820_1_1Source(Nt498$20$1 this$1) {
        this.this$1 = this$1;
    }

    @Override
    public void run(boolean z3) {
        Nt498.renderBadge();
        if (Nt498.access$800()) {
            Nt498.renderPanel();
        }
        Nt498.access$100().postDelayed(new Nt498$20$1$1$1((Nt498$20$1$1) this), 500L);
    }
}
