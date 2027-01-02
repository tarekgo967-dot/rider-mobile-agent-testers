package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$16;
import dev.togo.rider.offlinemap.Nt498$16$1;

import android.view.View;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$16;
import dev.togo.rider.offlinemap.Nt498$16$1;

/** 18465: نقل داخلية Nt498$16 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$16 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt49816Source implements View.OnClickListener {
    protected final TextView val$okBtn;

    protected Nt49816Source(TextView val$okBtn) {
        this.val$okBtn = val$okBtn;
    }

    @Override
    public void onClick(View view) {
        val$okBtn.setEnabled(false);
        Nt498.detailClose(true, new Nt498$16$1((Nt498$16) this));
    }
}
