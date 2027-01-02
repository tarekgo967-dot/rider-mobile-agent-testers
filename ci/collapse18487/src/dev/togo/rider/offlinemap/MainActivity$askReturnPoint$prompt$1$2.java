package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.ReturnPoint;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$askReturnPoint$prompt$1$2 extends Lambda implements Function0 {

    public final ReturnPoint.Point $point;
    public final MainActivity this$0;

    public MainActivity$askReturnPoint$prompt$1$2(ReturnPoint.Point point, MainActivity this_0) {
        super(0);
        this.$point = point;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "ret-answer continue id=" + this.$point.getId());
        ReturnPoint.INSTANCE.queue(this.this$0, false);
        if (Nav053.navRunning) {
            this.this$0.nav053NavNext(Nav053.lastDeliveredId);
        }
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
