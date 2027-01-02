package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.ReturnPoint;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$askReturnPoint$prompt$1$1 extends Lambda implements Function0 {

    public final ReturnPoint.Point $point;
    public final MainActivity this$0;

    public MainActivity$askReturnPoint$prompt$1$1(ReturnPoint.Point point, MainActivity this_0) {
        super(0);
        this.$point = point;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "ret-answer go-now id=" + this.$point.getId());
        MainActivity.access$navToRet(this.this$0);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
