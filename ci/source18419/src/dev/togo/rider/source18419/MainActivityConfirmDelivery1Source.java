package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.LocationSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/** 18473: نقل MainActivity$confirmDelivery$1 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. */
public class MainActivityConfirmDelivery1Source extends Lambda implements Function1 {

    protected MainActivityConfirmDelivery1Source() {
        super(1);
    }

    public final void invoke(LocationSource$Fix fix) {
    }

    @Override
    public Object invoke(Object a0) {
        invoke((LocationSource$Fix) a0);
        return Unit.INSTANCE;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MainActivity$confirmDelivery$1 بنفس الترتيب
    public static dev.togo.rider.offlinemap.MainActivity$confirmDelivery$1 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MainActivity$confirmDelivery$1();
    }
}
