package dev.togo.rider.offlinemap;

import android.util.Log;
import android.widget.Toast;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapMarkers;
import dev.togo.rider.offlinemap.ReturnPoint;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$24$4$10 extends Lambda implements Function0 {

    public final MainActivity this$0;

    public MainActivity$startMap$24$4$10(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        ReturnPoint.INSTANCE.clear(this.this$0);
        Toast.makeText(this.this$0,
                "\u062a\u0645 \u0645\u0633\u062d \u0645\u0643\u0627\u0646 \u0627\u0644\u0631\u062c\u0648\u0639",
                0).show();
        Log.i("RiderOfflineMap", "return-point cleared source=marker");
        MapMarkers markers =
                MainActivity.access$getMarkers$p(this.this$0);
        if (markers != null) {
            markers.setReturnPoint(null, null, null);
        }
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
