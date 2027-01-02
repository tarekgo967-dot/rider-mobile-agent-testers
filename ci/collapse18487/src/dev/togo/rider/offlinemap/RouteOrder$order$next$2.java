package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.RouteOrder;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.source18419.*;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
@kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48, d1 = {"\000\026\n\000\n\002\020\017\n\000\n\002\030\002\n\002\020\016\n\002\020\006\n\000\020\000\032\010\022\002\010\003\030\0010\0012\022\020\002\032\016\022\004\022\0020\004\022\004\022\0020\0050\003H\n\u00a2\006\002\010\006"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "", "", "invoke"})
public final class RouteOrder$order$next$2 extends Lambda implements Function1 {

    public RouteOrder$order$next$2() {
        super(1);
    }

    public final Comparable invoke(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (Comparable) it.getSecond();
    }

    public Object invoke(Object a0) {
        return invoke((Pair) a0);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.RouteOrder$order$next$2 بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.RouteOrder$order$next$2 INSTANCE = new dev.togo.rider.offlinemap.RouteOrder$order$next$2();
}
