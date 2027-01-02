package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MapSheet$snapToLineBoundary$3 extends Lambda
        implements Function1 {

    public MapSheet$snapToLineBoundary$3() {
        super(1);
    }

    public final CharSequence invoke(int[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it[0] + "-" + it[1] + (it[2] == 1 ? "B" : "");
    }

    @Override
    public Object invoke(Object it) {
        return invoke((int[]) it);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MapSheet$snapToLineBoundary$3 بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.MapSheet$snapToLineBoundary$3 INSTANCE = new dev.togo.rider.offlinemap.MapSheet$snapToLineBoundary$3();
}
