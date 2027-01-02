package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapPendingView;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$showMapPending$start$1$ok$1 extends Lambda implements Function2 {

    public final MainActivity this$0;
    public final MapPendingView $pending;

    public MainActivity$showMapPending$start$1$ok$1(MainActivity this_0, MapPendingView pending) {
        super(2);
        this.this$0 = this_0;
        this.$pending = pending;
    }

    public final void invoke(int percent, long megabytes) {
        this.this$0.runOnUiThread(
                new dev.togo.rider.offlinemap.MainActivity$showMapPending$start$1$ok$1$$ExternalSyntheticLambda0(
                        this.this$0, this.$pending, percent, megabytes));
    }

    @Override
    public Object invoke(Object a0, Object a1) {
        invoke(((Number) a0).intValue(), ((Number) a1).longValue());
        return Unit.INSTANCE;
    }

    public static final void invoke$lambda$0(MainActivity this$0,
            MapPendingView $pending, int percent, long megabytes) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($pending, "$pending");
        if (!this$0.isDestroyed() && !this$0.isFinishing()) {
            $pending.progress(percent, megabytes);
        }
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void $r8$lambda$pzPV2gB3wvDT1AOve8KM0bbUMyo(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.MapPendingView a1, int a2, long a3) {
        invoke$lambda$0(a0, a1, a2, a3);
        return;
    }
}
