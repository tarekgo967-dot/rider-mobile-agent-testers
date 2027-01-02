package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$16 extends Lambda implements Function1 {

    public final MainActivity this$0;

    public MainActivity$startMap$16(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        MainActivity.access$pickStopFromPeek(this.this$0, id);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
