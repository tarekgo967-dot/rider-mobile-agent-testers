package dev.togo.rider.offlinemap;

import android.util.Log;
import android.widget.FrameLayout;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$showMapPending$watch$1 implements Runnable {

    public final MainActivity this$0;
    public final MapInstaller $installer;

    public MainActivity$showMapPending$watch$1(MainActivity this_0, MapInstaller installer) {
        this.this$0 = this_0;
        this.$installer = installer;
    }

    @Override
    public void run() {
        if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            return;
        }
        if (!this.$installer.ready()) {
            FrameLayout root = MainActivity.access$getRoot$p(this.this$0);
            if (root == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                root = null;
            }
            root.postDelayed(this, 1000L);
            return;
        }
        Log.i("RiderOfflineMap", "map-pending ready-from-disk; reopening");
        this.this$0.recreate();
    }
}
