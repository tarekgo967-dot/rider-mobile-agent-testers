package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.BundledMapSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.WayNameIndex;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$24$4$16 extends Lambda implements Function0<dev.togo.rider.offlinemap.WayNameIndex> {

    public final MainActivity this$0;

    public MainActivity$startMap$24$4$16(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final dev.togo.rider.offlinemap.WayNameIndex invoke() {
        BundledMapSource source =
                MainActivity.access$getSource$p(this.this$0);
        WayNameIndex wayNames =
                source != null ? source.wayNames() : null;
        Log.i("RiderOfflineMap", "nav-names index=".concat(
                wayNames == null ? "null" : "ready"));
        return wayNames;
    }
}
