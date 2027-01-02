package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$finishStart$1 extends Lambda implements Function0<java.lang.Integer> {

    public final MainActivity this$0;
    public final HomeOverlay $homeOverlay;

    public MainActivity$startMap$finishStart$1(MainActivity this_0, HomeOverlay homeOverlay) {
        super(0);
        this.this$0 = this_0;
        this.$homeOverlay = homeOverlay;
    }

    @Override
    public final java.lang.Integer invoke() {
        MainActivity.access$setStartInFlight$p(this.this$0, false);
        this.$homeOverlay.setStartWorkBusy(false);
        return Integer.valueOf(Log.i("RiderOfflineMap",
                "shift-start finished"));
    }
}
