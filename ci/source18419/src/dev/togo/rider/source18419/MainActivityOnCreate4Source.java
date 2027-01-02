package dev.togo.rider.source18419;

import android.os.SystemClock;
import android.util.Log;
import android.widget.FrameLayout;
import dev.togo.rider.offlinemap.MainActivity;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.maps.MapView;

/** 18474: نقل MainActivity$onCreate$4 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityOnCreate4Source implements Runnable {
    public final MainActivity this$0;

    protected MainActivityOnCreate4Source(MainActivity this_0) {
        this.this$0 = this_0;
    }

    @Override
    public void run() {
        try {
            run$orig110();
        } catch (Throwable e) {
            Log.e("RiderOfflineMap", "async-guard110 startupWatchdog", e);
        }
    }

    public void run$orig110() {
        if (this.this$0.isDestroyed() || this.this$0.isFinishing()) {
            return;
        }
        if (MainActivity.access$getMapDownloading$p(this.this$0)
                && SystemClock.elapsedRealtime()
                        - MainActivity.access$getLastMapProgressMs$p(this.this$0)
                        < 20000L) {
            FrameLayout root = MainActivity.access$getRoot$p(this.this$0);
            if (root == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                root = null;
            }
            root.postDelayed(this, 2000L);
            return;
        }
        List startupHistory = MainActivity.access$getStartupHistory$p(this.this$0);
        Intrinsics.checkNotNullExpressionValue(startupHistory,
                "access$getStartupHistory$p(...)");
        Integer last = (Integer) CollectionsKt.lastOrNull(startupHistory);
        int percent = last != null ? last.intValue() : 0;
        if (!MainActivity.access$getMapStarted$p(this.this$0)
                && !MainActivity.access$getStartupFailed$p(this.this$0)) {
            String reason = MainActivity.access$getMapDownloading$p(this.this$0)
                    ? "map-download-stalled" : "map-start-timeout";
            MainActivity.failStartup$default(this.this$0,
                    reason + ": stopped at " + percent + "%", null, 2, null);
            return;
        }
        if (MainActivity.access$getMapStarted$p(this.this$0)
                && this.this$0.getFirstFullFrameNs() == 0L
                && !MainActivity.access$getStartupFailed$p(this.this$0)) {
            Log.w("RiderOfflineMap",
                    "first-frame-timeout: revealing the map at " + percent
                            + "% after 6000ms");
            MapView view = MainActivity.access$getView$p(this.this$0);
            if (view != null) {
                MainActivity.access$revealMap(this.this$0, view);
            }
        }
    }
}
