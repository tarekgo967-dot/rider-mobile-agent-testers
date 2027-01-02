package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.nav.NavDestination;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$24$4$2 extends Lambda implements Function1 {

    public final MainActivity this$0;

    public MainActivity$startMap$24$4$2(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Log.i("RiderOfflineMap", "nav-reroute reason=" + reason);
        MainActivity.access$setReroutePending$p(this.this$0, true);
        NavDestination destination =
                MainActivity.access$getCurrentDestination$p(this.this$0);
        if (destination != null) {
            this.this$0.startNavigationTo(destination);
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
