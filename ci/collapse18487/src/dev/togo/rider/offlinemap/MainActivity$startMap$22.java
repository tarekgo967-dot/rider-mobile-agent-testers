package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$22 extends Lambda implements Function0 {

    public final MainActivity this$0;

    public MainActivity$startMap$22(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        List list = MainActivity.access$getHeldReturns$p(this.this$0);
        Log.i("RiderOfflineMap",
                "held-home tapped count=" + list.size());
        MainActivity.access$showHeldReturns(this.this$0);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
