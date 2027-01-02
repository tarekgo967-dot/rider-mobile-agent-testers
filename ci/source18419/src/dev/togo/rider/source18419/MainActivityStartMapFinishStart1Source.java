package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18475: نقل MainActivity$startMap$finishStart$1 حرفيًا من smali tree174 (نصف startMap الأول)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMapFinishStart1Source extends Lambda implements Function0 {
    public final MainActivity this$0;
    public final HomeOverlay $homeOverlay;

    protected MainActivityStartMapFinishStart1Source(MainActivity this_0, HomeOverlay homeOverlay) {
        super(0);
        this.this$0 = this_0;
        this.$homeOverlay = homeOverlay;
    }

    @Override
    public final Object invoke() {
        MainActivity.access$setStartInFlight$p(this.this$0, false);
        this.$homeOverlay.setStartWorkBusy(false);
        return Integer.valueOf(Log.i("RiderOfflineMap",
                "shift-start finished"));
    }
}
