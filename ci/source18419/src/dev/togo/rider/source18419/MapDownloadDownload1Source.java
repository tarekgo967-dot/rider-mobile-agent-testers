package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.RouteOrder;
import dev.togo.rider.offlinemap.SpeedModel;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18482: نقل MapDownload$download$1 حرفيًا من smali؛ الغلاف بنفس الاسم
 * يرث هذا السورس وINSTANCE/clinit فيه كما هما، والجسر
 * invoke(Object...) بنفس التوقيع. super(arity) كما ctor
 * الأصلي. عيب/فراغ أصلي محفوظ إن وجد وقراره لطارق. */
public class MapDownloadDownload1Source extends Lambda implements Function3 {
    protected MapDownloadDownload1Source() {
        super(3);
    }

    public final void invoke(int a0, int a1, int a2) {
    }

    public Object invoke(Object a0, Object a1, Object a2) {
        invoke(((Number) a0).intValue(), ((Number) a1).intValue(),
                ((Number) a2).intValue());
        return Unit.INSTANCE;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MapDownload$download$1 بنفس الترتيب
    public static dev.togo.rider.offlinemap.MapDownload$download$1 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MapDownload$download$1();
    }
}
