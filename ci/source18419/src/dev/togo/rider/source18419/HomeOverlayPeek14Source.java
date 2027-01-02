package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.HomeOverlay;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18468: نقل HomeOverlay$peek$1$4 حرفيًا؛ الغلاف بنفس الاسم
 * رُفع علمه وكونستركتوره إلى public فقط، وthis$0 public
 * لعبور الباكدجة، وفحص Intrinsics كما الأصل. */
public class HomeOverlayPeek14Source extends Lambda implements Function1 {
    public final HomeOverlay this$0;

    protected HomeOverlayPeek14Source(HomeOverlay homeOverlay) {
        super(1);
        this.this$0 = homeOverlay;
    }

    public final void invoke(String value) {
        Intrinsics.checkNotNullParameter(value, "phone");
        Function1 fn = this.this$0.getOnPeekWhatsApp();
        if (fn != null) {
            fn.invoke(value);
        }
    }

    @Override
    public Object invoke(Object value) {
        invoke((String) value);
        return kotlin.Unit.INSTANCE;
    }
}
