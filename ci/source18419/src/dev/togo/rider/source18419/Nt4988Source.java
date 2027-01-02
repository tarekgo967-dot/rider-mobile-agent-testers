package dev.togo.rider.source18419;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/** 18465: نقل داخلية Nt498$8 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$8 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt4988Source extends ViewOutlineProvider {

    protected Nt4988Source() {
    }

    @Override
    public void getOutline(View view, Outline outline) {
        outline.setAlpha(0.0f);
    }
}
