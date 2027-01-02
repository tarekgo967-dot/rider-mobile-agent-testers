package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.RouteOrder;
import dev.togo.rider.offlinemap.SpeedModel;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18482: نقل MapDownload$download$2 حرفيًا من smali؛ الغلاف بنفس الاسم
 * يرث هذا السورس وINSTANCE/clinit فيه كما هما، والجسر
 * invoke(Object...) بنفس التوقيع. super(arity) كما ctor
 * الأصلي. عيب/فراغ أصلي محفوظ إن وجد وقراره لطارق. */
public class MapDownloadDownload2Source extends Lambda implements Function1 {
    protected MapDownloadDownload2Source() {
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
    public static dev.togo.rider.offlinemap.MapDownload$download$2 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MapDownload$download$2();
    }
}
