package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.offlinemap.MapPendingView;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$showMapPending$1 extends Lambda implements Function0 {

    public final MapPendingView $pending;
    public final MapInstaller $installer;
    public final MainActivity this$0;

    public MainActivity$showMapPending$1(MapPendingView pending, MapInstaller installer, MainActivity this_0) {
        super(0);
        this.$pending = pending;
        this.$installer = installer;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "map-pending retry");
        this.$pending.progress(0, 0L);
        MainActivity.access$showMapPending$start(this.$installer, this.this$0, this.$pending);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
