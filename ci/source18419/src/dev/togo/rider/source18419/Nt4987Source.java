package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$Cb;

import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$Cb;
import java.util.List;

/** 18465: نقل داخلية Nt498$7 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$7 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt4987Source implements Nt498$Cb {
    protected final Nt498$Cb val$done;
    protected final int val$ei;
    protected final String[] val$evs;
    protected final List val$grp;
    protected final boolean val$loud;
    protected final int val$mi;
    protected final boolean val$okSoFar;

    protected Nt4987Source(List val$grp, String[] val$evs, int val$mi, boolean val$loud, Nt498$Cb val$done, int val$ei, boolean val$okSoFar) {
        this.val$grp = val$grp;
        this.val$evs = val$evs;
        this.val$mi = val$mi;
        this.val$loud = val$loud;
        this.val$done = val$done;
        this.val$ei = val$ei;
        this.val$okSoFar = val$okSoFar;
    }

    @Override
    public void run(boolean z3) {
        if (!z3) {
            Nt498.access$1800(val$grp, val$evs, val$mi + 1, 0, val$loud, false, val$done);
        } else {
            Nt498.access$1800(val$grp, val$evs, val$mi, val$ei + 1, val$loud, val$okSoFar, val$done);
        }
    }
}
