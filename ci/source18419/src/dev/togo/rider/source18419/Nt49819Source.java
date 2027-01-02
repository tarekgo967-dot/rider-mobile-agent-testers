package dev.togo.rider.source18419;

import android.view.View;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;

/** 18465: نقل داخلية Nt498$19 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$19 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt49819Source implements View.OnClickListener {
    // عيب أصلي محفوظ: $19$1 الميت يقرأ val$n غير
    // الموجود في $19 أصلًا؛ يُعلن هنا ولا يُسند أبدًا
    // حتى يتجمع الكود الميت. قراره لطارق.
    protected NotificationCenter.Item val$n;

    protected Nt49819Source() {
    }

    @Override
    public void onClick(View view) {
        String str = Nt498.access$2100();
        Nt498.celClose();
        if (str != null) {
            Nt498.detail(str);
        }
    }
}
