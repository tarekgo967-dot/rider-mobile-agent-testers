package dev.togo.rider.source18419;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18470: نقل MapSheet$snapToLineBoundary$3 حرفيًا (مفتاح
 * فرز «a-b» مع B عند العلم 1، لوج SNAP في الرئيسي). الغلاف
 * بنفس الاسم رُفع علمه وكونستركتوره public فقط ويحتفظ
 * بـINSTANCE وclinit بنفس التوقيع (نمط setHeldReturns). */
public class MapSheetSnapToLineBoundary3Source extends Lambda
        implements Function1 {
    protected MapSheetSnapToLineBoundary3Source() {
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
    public static dev.togo.rider.offlinemap.MapSheet$snapToLineBoundary$3 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MapSheet$snapToLineBoundary$3();
    }
}
