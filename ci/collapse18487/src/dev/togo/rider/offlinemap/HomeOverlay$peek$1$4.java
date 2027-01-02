package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.source18419.*;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class HomeOverlay$peek$1$4 extends Lambda implements Function1 {

    public final HomeOverlay this$0;

    public HomeOverlay$peek$1$4(HomeOverlay homeOverlay) {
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
