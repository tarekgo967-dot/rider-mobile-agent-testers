package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.OrdersPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18474: نقل MainActivity$legsSignature$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityLegsSignature1Source extends Lambda implements Function1 {

    protected MainActivityLegsSignature1Source() {
        super(1);
    }

    public final CharSequence invoke(OrdersPage$Order it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId() + "@" + it.getLat() + "," + it.getLng();
    }

    @Override
    public Object invoke(Object a0) {
        return invoke((OrdersPage$Order) a0);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MainActivity$legsSignature$1 بنفس الترتيب
    public static dev.togo.rider.offlinemap.MainActivity$legsSignature$1 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MainActivity$legsSignature$1();
    }
}
