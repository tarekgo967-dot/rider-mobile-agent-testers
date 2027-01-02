package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$4;

import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$4;
import java.util.Comparator;

/** 18465: نقل داخلية Nt498$4$3 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$4$3 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt4984_3Source implements Comparator<NotificationCenter.Item> {
    protected final Nt498$4 this$0;

    protected Nt4984_3Source(Nt498$4 this$0) {
        this.this$0 = this$0;
    }

    @Override
    public int compare(NotificationCenter.Item item2, NotificationCenter.Item item3) {
        boolean pend = Nt498.pend(item2);
        boolean pend2 = Nt498.pend(item3);
        if (pend != pend2) {
            return (pend2 ? 1 : 0) - (pend ? 1 : 0);
        }
        return (item3.getCreatedAt() != null ? item3.getCreatedAt() : "").compareTo(item2.getCreatedAt() == null ? "" : item2.getCreatedAt());
    }
}
