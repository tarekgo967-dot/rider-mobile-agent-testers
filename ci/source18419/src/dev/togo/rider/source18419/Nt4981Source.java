package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.Nt498;

/** 18465: نقل داخلية Nt498$1 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$1 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt4981Source implements Runnable {

    protected Nt4981Source() {
    }

    @Override
    public void run() {
        if (Nt498.access$000()) {
            try {
                Nt498.load(false);
            } catch (Throwable th) {
            }
        }
        Nt498.access$100().postDelayed(this, 120000L);
    }
}
