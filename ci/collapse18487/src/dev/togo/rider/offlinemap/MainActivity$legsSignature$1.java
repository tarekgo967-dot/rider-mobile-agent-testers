package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$legsSignature$1 extends Lambda implements Function1 {


    public MainActivity$legsSignature$1() {
        super(1);
    }

    public final CharSequence invoke(OrdersPage.Order it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId() + "@" + it.getLat() + "," + it.getLng();
    }

    @Override
    public Object invoke(Object a0) {
        return invoke((OrdersPage.Order) a0);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MainActivity$legsSignature$1 بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.MainActivity$legsSignature$1 INSTANCE = new dev.togo.rider.offlinemap.MainActivity$legsSignature$1();
}
