package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.Nt498;

/** 18465: نقل داخلية Nt498$2 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$2 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt498$2 implements Runnable {

    public Nt498$2() {
    }

    @Override
    public void run() {
        try {
            Nt498.celCheck();
        } catch (Throwable th) {
        }
        Nt498.access$100().postDelayed(this, 5000L);
    }
}
