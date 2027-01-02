package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$supportPage$5 extends Lambda implements Function4 {

    public final MainActivity this$0;

    public MainActivity$supportPage$5(MainActivity this$0) {
        super(4);
        this.this$0 = this$0;
    }

    public final void invoke(String orderId, String decision, String reason, String str) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(decision, "decision");
        Intrinsics.checkNotNullParameter(reason, "reason");
        MainActivity.access$decide(this.this$0, orderId, decision, reason, str);
    }

    @Override
    public Object invoke(Object a0, Object a1, Object a2, Object a3) {
        invoke((String) a0, (String) a1, (String) a2, (String) a3);
        return Unit.INSTANCE;
    }
}
