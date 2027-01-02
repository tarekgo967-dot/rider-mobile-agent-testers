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
@kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48, d1 = {"\000\016\n\000\n\002\020\002\n\000\n\002\020\016\n\000\020\000\032\0020\0012\006\020\002\032\0020\003H\n\u00a2\006\002\010\004"}, d2 = {"<anonymous>", "", "it", "", "invoke"})
public final class MapDownload$download$2 extends Lambda implements Function1 {

    public MapDownload$download$2() {
        super(1);
    }

    public final void invoke(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
    }

    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MapDownload$download$2 بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.MapDownload$download$2 INSTANCE = new dev.togo.rider.offlinemap.MapDownload$download$2();
}
