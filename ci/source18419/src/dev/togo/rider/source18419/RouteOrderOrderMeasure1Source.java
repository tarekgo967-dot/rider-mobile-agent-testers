package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.RouteOrder;
import dev.togo.rider.offlinemap.SpeedModel;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18482: نقل RouteOrder$order$measure$1 حرفيًا من smali؛ الغلاف بنفس الاسم
 * يرث هذا السورس وINSTANCE/clinit فيه كما هما، والجسر
 * invoke(Object...) بنفس التوقيع. super(arity) كما ctor
 * الأصلي. عيب/فراغ أصلي محفوظ إن وجد وقراره لطارق. */
public class RouteOrderOrderMeasure1Source extends Lambda implements Function2 {
    protected RouteOrderOrderMeasure1Source() {
        super(2);
    }

    public final Double invoke(RouteOrder$Stop a,
            RouteOrder$Stop b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        double result;
        if (a.getLat() != null && a.getLng() != null
                && b.getLat() != null && b.getLng() != null) {
            result = SpeedModel.roadBetween(a.getLat().doubleValue(),
                    a.getLng().doubleValue(), b.getLat().doubleValue(),
                    b.getLng().doubleValue());
            if (!Double.isFinite(result)) {
                result = Double.MAX_VALUE;
            }
        } else {
            result = Double.MAX_VALUE;
        }
        return Double.valueOf(result);
    }

    public Object invoke(Object a0, Object a1) {
        return invoke((RouteOrder$Stop) a0, (RouteOrder$Stop) a1);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.RouteOrder$order$measure$1 بنفس الترتيب
    public static dev.togo.rider.offlinemap.RouteOrder$order$measure$1 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.RouteOrder$order$measure$1();
    }
}
