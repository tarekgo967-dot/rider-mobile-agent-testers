package dev.togo.rider.source18419;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/** 18468: نقل HomeOverlay$setHeldReturns$1 حرفيًا (اسم/سبب غير
 * فارغين يوصلا بـ" \u00b7 ")؛ الغلاف بنفس الاسم رُفع علمه
 * وكونستركتوره إلى public فقط ويحتفظ بـINSTANCE وclinit
 * بنفس التوقيع (نمط ArrivalStamp). */
public class HomeOverlaySetHeldReturns1Source extends Lambda
        implements Function1 {
    protected HomeOverlaySetHeldReturns1Source() {
        super(1);
    }

    public final CharSequence invoke(Pair pair) {
        Intrinsics.checkNotNullParameter(pair,
                "<name for destructuring parameter 0>");
        String first = (String) pair.component1();
        String second = (String) pair.component2();
        if (first == null || StringsKt.isBlank(first)) {
            first = null;
        }
        if (second == null || StringsKt.isBlank(second)) {
            second = null;
        }
        List list = CollectionsKt.listOfNotNull(
                new String[]{first, second});
        return CollectionsKt.joinToString$default(list, " \u00b7 ",
                null, null, 0, null, null, 62, null);
    }

    @Override
    public Object invoke(Object pair) {
        return invoke((Pair) pair);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.HomeOverlay$setHeldReturns$1 بنفس الترتيب
    public static dev.togo.rider.offlinemap.HomeOverlay$setHeldReturns$1 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.HomeOverlay$setHeldReturns$1();
    }
}
