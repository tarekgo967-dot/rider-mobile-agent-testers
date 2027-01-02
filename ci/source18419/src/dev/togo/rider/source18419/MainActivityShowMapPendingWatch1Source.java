package dev.togo.rider.source18419;

import android.util.Log;
import android.widget.FrameLayout;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapInstaller;
import kotlin.jvm.internal.Intrinsics;

/** 18473: نقل MainActivity$showMapPending$watch$1 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. */
public class MainActivityShowMapPendingWatch1Source implements Runnable {
    public final MainActivity this$0;
    public final MapInstaller $installer;

    protected MainActivityShowMapPendingWatch1Source(MainActivity this_0, MapInstaller installer) {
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
