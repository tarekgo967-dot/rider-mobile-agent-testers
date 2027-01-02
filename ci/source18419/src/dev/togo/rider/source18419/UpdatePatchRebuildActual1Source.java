package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.RouteOrder;
import dev.togo.rider.offlinemap.SpeedModel;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18482: نقل UpdatePatch$rebuild$actual$1 حرفيًا من smali؛ الغلاف بنفس الاسم
 * يرث هذا السورس وINSTANCE/clinit فيه كما هما، والجسر
 * invoke(Object...) بنفس التوقيع. super(arity) كما ctor
 * الأصلي. عيب/فراغ أصلي محفوظ إن وجد وقراره لطارق. */
public class UpdatePatchRebuildActual1Source extends Lambda implements Function1 {
    protected UpdatePatchRebuildActual1Source() {
        super(1);
    }

    public final CharSequence invoke(byte it) {
        String formatted = String.format("%%02x",
                Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(formatted, "format(...)");
        return formatted;
    }

    public Object invoke(Object a0) {
        return invoke(((Number) a0).byteValue());
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.UpdatePatch$rebuild$actual$1 بنفس الترتيب
    public static dev.togo.rider.offlinemap.UpdatePatch$rebuild$actual$1 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.UpdatePatch$rebuild$actual$1();
    }
}
