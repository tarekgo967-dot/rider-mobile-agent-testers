package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MapSheet;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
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
