package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$confirmDelivery$1 extends Lambda implements Function1 {


    public MainActivity$confirmDelivery$1() {
        super(1);
    }

    public final void invoke(LocationSource.Fix fix) {
    }

    @Override
    public Object invoke(Object a0) {
        invoke((LocationSource.Fix) a0);
        return Unit.INSTANCE;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MainActivity$confirmDelivery$1 بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.MainActivity$confirmDelivery$1 INSTANCE = new dev.togo.rider.offlinemap.MainActivity$confirmDelivery$1();
}
