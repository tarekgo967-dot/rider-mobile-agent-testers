package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$tour$3 extends Lambda implements Function1 {

    public final MainActivity this$0;

    public MainActivity$tour$3(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(boolean z) {
        if (z) {
            MainActivity.access$drawer(this.this$0).open();
        } else {
            MainActivity.access$drawer(this.this$0).close();
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke(((Boolean) a0).booleanValue());
        return Unit.INSTANCE;
    }
}
