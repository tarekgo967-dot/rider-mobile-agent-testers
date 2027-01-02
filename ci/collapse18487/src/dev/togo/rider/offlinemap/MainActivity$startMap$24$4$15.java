package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$24$4$15 extends Lambda implements Function0<dev.togo.rider.offlinemap.LocationSource.Fix> {

    public final MainActivity this$0;

    public MainActivity$startMap$24$4$15(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final dev.togo.rider.offlinemap.LocationSource.Fix invoke() {
        LocationSource location =
                MainActivity.access$getLocation$p(this.this$0);
        LocationSource.Fix lastFix =
                location != null ? location.getLastFix() : null;
        if (lastFix != null) {
            return lastFix;
        }
        LocationSource location2 =
                MainActivity.access$getLocation$p(this.this$0);
        return location2 != null ? location2.lastKnown() : null;
    }
}
