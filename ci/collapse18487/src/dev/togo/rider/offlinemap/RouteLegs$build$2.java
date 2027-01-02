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
@kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48, d1 = {"\000\020\n\000\n\002\020\r\n\000\n\002\020\006\n\002\010\002\020\000\032\0020\0012\010\020\002\032\004\030\0010\003H\n\u00a2\006\004\010\004\020\005"}, d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Double;)Ljava/lang/CharSequence;"})
public final class RouteLegs$build$2 extends Lambda implements Function1 {

    public RouteLegs$build$2() {
        super(1);
    }

    public final CharSequence invoke(Double it) {
        if (it == null) {
            return "-";
        }
        return String.valueOf(Math.round(it.doubleValue()));
    }

    public Object invoke(Object a0) {
        return invoke((Double) a0);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.RouteLegs$build$2 بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.RouteLegs$build$2 INSTANCE = new dev.togo.rider.offlinemap.RouteLegs$build$2();
}
