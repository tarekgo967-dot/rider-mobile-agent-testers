package dev.togo.rider.source18419;

import android.view.View;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Nt498;

/** 18465: نقل داخلية Nt498$15 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$15 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt49815Source implements View.OnClickListener {
    // عيب أصلي محفوظ: $15$1 الميت يقرأ val$okBtn
    // غير الموجود في $15 أصلًا؛ يُعلن هنا ولا يُسند
    // أبدًا حتى يتجمع الكود الميت. قراره لطارق.
    protected TextView val$okBtn;

    protected Nt49815Source() {
    }

    @Override
    public void onClick(View view) {
        Nt498.detailClose(false);
    }
}
