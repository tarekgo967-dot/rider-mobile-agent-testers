package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MapSheet;

/** 18468: نقل HomeOverlay$clockTick$1 حرفيًا (renderShiftNow عند
 * SHIFT فقط داخل async-guard110، وإعادة جدولة 60000ms دائمًا)؛
 * الغلاف بنفس الاسم public final والكونستركتور يرث هذا
 * السورس، وthis$0 public لعبور الباكدجة، وrun public كما الأصل. */
public final class HomeOverlay$clockTick$1 implements Runnable {
    public final HomeOverlay this$0;

    public HomeOverlay$clockTick$1(HomeOverlay homeOverlay) {
        this.this$0 = homeOverlay;
    }

    @Override
    public void run() {
        if (this.this$0.sheetState() == MapSheet.State.SHIFT) {
            try {
                this.this$0.renderShiftNow();
            } catch (Throwable th) {
                Log.e("RiderOfflineMap", "async-guard110 clockTick", th);
            }
        }
        this.this$0.postDelayed(this, 60000L);
    }
}
