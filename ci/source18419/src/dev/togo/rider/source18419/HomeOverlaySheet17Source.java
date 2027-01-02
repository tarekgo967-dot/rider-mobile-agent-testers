package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.HomeOverlay;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import android.util.Log;

/** 18468: نقل HomeOverlay$sheet$1$7 حرفيًا (الممنوعات قائمة/
 * كبسولة/إشعارات/رفريش داخل الرئيسي لا تُلمس؛ هذا تفويض
 * on* فقط)؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى
 * public فقط، وthis$0 public لعبور الباكدجة. */
public class HomeOverlaySheet17Source extends Lambda implements Function0 {
    public final HomeOverlay this$0;

    protected HomeOverlaySheet17Source(HomeOverlay homeOverlay) {
        super(0);
        this.this$0 = homeOverlay;
    }

    public final void invoke() {
        Log.i("RiderOverlay", "ns-l7");
        Function0 fn = this.this$0.getOnStartWork();
        if (fn != null) {
            fn.invoke();
        }
    }

    @Override
    public Object invoke() {
        invoke();
        return Unit.INSTANCE;
    }
}
