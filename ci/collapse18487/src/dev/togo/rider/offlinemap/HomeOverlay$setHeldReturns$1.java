package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class HomeOverlay$setHeldReturns$1 extends Lambda
        implements Function1 {

    public HomeOverlay$setHeldReturns$1() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.HomeOverlay$setHeldReturns$1 INSTANCE = new dev.togo.rider.offlinemap.HomeOverlay$setHeldReturns$1();
}
