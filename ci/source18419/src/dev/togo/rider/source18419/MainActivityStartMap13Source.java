package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18475: نقل MainActivity$startMap$13 حرفيًا من smali tree174 (نصف startMap الأول)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap13Source extends Lambda implements Function0 {
    public final HomeOverlay $homeOverlay;
    public final MainActivity this$0;

    protected MainActivityStartMap13Source(HomeOverlay homeOverlay, MainActivity this_0) {
        super(0);
        this.$homeOverlay = homeOverlay;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        if (this.this$0.consumeOutsideClose("orders")) {
            return Unit.INSTANCE;
        }
        if (!this.$homeOverlay.isOrdersPeekOpen()) {
            Log.i("RiderOfflineMap", "pill-open sheet-folded="
                    + this.$homeOverlay.foldSheet());
            MainActivity.access$closeOtherPopovers(this.this$0,
                    "orders");
        }
        MainActivity.access$toggleOrdersPeek(this.this$0);
        return Unit.INSTANCE;
    }
}
