package dev.togo.rider.source18419;

import android.util.Log;
import android.widget.Toast;
import dev.togo.rider.offlinemap.Nt498;

/** 18465: نقل داخلية Nt498$6 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$6 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt4986Source implements Runnable {

    protected Nt4986Source() {
    }

    @Override
    public void run() {
        try {
            run$orig111();
        } catch (Throwable th) {
            Log.e("RiderOfflineMap", "async-guard111 ntToastFail", th);
        }
    }
    public void run$orig111() {
        Toast.makeText(Nt498.access$400(), "تعذر حفظ الحالة، أعد المحاولة", 0).show();
    }
}
