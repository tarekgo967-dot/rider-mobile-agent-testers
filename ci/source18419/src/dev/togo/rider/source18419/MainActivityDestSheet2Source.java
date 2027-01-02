package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.nav.NavDestination;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18474: نقل MainActivity$destSheet$2 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityDestSheet2Source extends Lambda implements Function4 {
    public final MainActivity this$0;

    protected MainActivityDestSheet2Source(MainActivity this_0) {
        super(4);
        this.this$0 = this_0;
    }

    public final void invoke(double lat, double lng, String label,
            String source) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(source, "source");
        Log.i("RiderOfflineMap", "dest-nav go label=" + label + " source=" + source);
        NavDestination destination = new NavDestination(lat, lng,
                MainActivity.access$stationsFor(this.this$0, null, lat, lng),
                "dest", label, source);
        MainActivity.access$setCurrentOrderId$p(this.this$0, null);
        this.this$0.startNavigationTo(destination);
    }

    @Override
    public Object invoke(Object a0, Object a1, Object a2, Object a3) {
        invoke(((Number) a0).doubleValue(), ((Number) a1).doubleValue(),
                (String) a2, (String) a3);
        return Unit.INSTANCE;
    }
}
