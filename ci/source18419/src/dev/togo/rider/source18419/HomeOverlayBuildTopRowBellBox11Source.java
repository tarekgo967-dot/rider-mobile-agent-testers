package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.HomeOverlay;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18468: نقل HomeOverlay$buildTopRow$bellBox$1$1 حرفيًا (الممنوعات قائمة/
 * كبسولة/إشعارات/رفريش داخل الرئيسي لا تُلمس؛ هذا تفويض
 * on* فقط)؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى
 * public فقط، وthis$0 public لعبور الباكدجة؛ invoke()V
 * الأصلي في الغلاف يفوّض لـinvoke()Object هنا (نمط 18458). */
public class HomeOverlayBuildTopRowBellBox11Source extends Lambda implements Function0 {
    public final HomeOverlay this$0;

    protected HomeOverlayBuildTopRowBellBox11Source(HomeOverlay homeOverlay) {
        super(0);
        this.this$0 = homeOverlay;
    }

    @Override
    public final Object invoke() {
        Function0 fn = this.this$0.getOnBellClick();
        if (fn != null) {
            fn.invoke();
        }
        return Unit.INSTANCE;
    }
}
