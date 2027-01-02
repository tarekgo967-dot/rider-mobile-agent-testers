package dev.togo.rider.source18419;

import android.content.Context;
import android.view.View;
import android.widget.ScrollView;

/** 18465: نقل داخلية Nt498$CapScroll (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$CapScroll في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt498CapScrollSource extends ScrollView {
    public int capPx;

    protected Nt498CapScrollSource(Context context) {
        super(context);
        this.capPx = Integer.MAX_VALUE;
    }

    @Override
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.capPx,
                Integer.MIN_VALUE));
    }
}
