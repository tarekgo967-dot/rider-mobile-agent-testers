package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.RouteOrder;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.source18419.*;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
@kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48, d1 = {"\000\020\n\000\n\002\020\006\n\000\n\002\030\002\n\002\010\003\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\003H\n\u00a2\006\004\010\005\020\006"}, d2 = {"<anonymous>", "", "a", "Ldev/togo/rider/offlinemap/RouteOrder$Stop;", "b", "invoke", "(Ldev/togo/rider/offlinemap/RouteOrder$Stop;Ldev/togo/rider/offlinemap/RouteOrder$Stop;)Ljava/lang/Double;"})
public final class RouteOrder$order$measure$1 extends Lambda implements Function2 {

    public RouteOrder$order$measure$1() {
        super(2);
    }

    public final Double invoke(RouteOrder.Stop a,
            RouteOrder.Stop b) {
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
        return invoke((RouteOrder.Stop) a0, (RouteOrder.Stop) a1);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.RouteOrder$order$measure$1 بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.RouteOrder$order$measure$1 INSTANCE = new dev.togo.rider.offlinemap.RouteOrder$order$measure$1();
}
