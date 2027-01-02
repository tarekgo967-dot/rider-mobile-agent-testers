package dev.togo.rider.offlinemap;
import dev.togo.rider.offlinemap.nav.NavSession;

import android.util.Log;
import android.widget.Toast;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.LocationDot;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.UpdateCardView;
import dev.togo.rider.offlinemap.nav.NavDestination;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$24$4$18 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public final class MainActivity$startMap$24$4$18 extends Lambda implements Function2 {
    public final MainActivity this$0;
    public final dev.togo.rider.offlinemap.nav.NavSession $session;
    public final HomeOverlay $homeOverlay;

    public MainActivity$startMap$24$4$18(MainActivity this_0, dev.togo.rider.offlinemap.nav.NavSession session, HomeOverlay homeOverlay) {
        super(2);
        this.this$0 = this_0;
        this.$session = session;
        this.$homeOverlay = homeOverlay;
    }

    public final void invoke(String code, String message) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        Log.w("RiderOfflineMap", "nav-fail code=" + code);
        NavDestination destination =
                MainActivity.access$getCurrentDestination$p(this.this$0);
        if (destination != null
                && !Intrinsics.areEqual(code, "no-destination")) {
            this.$session.startFallback(destination);
            MainActivity.access$closeOtherPopovers(this.this$0,
                    "navigation");
            this.$homeOverlay.setNavMode(true);
            MainActivity.access$renderMapSheet(this.this$0);
            LocationDot locationDot =
                    MainActivity.access$getLocationDot$p(this.this$0);
            if (locationDot != null) {
                locationDot.setNavHidden(true);
            }
            UpdateCardView card =
                    MainActivity.access$getCard$p(this.this$0);
            if (card != null) {
                card.setVisibility(8);
            }
            Log.i("RiderOfflineMap", "nav-fallback-start code=" + code
                    + " source=" + destination.getSource());
            return;
        }
        Toast.makeText(this.this$0, message, 1).show();
    }

    @Override
    public Object invoke(Object a0, Object a1) {
        invoke((String) a0, (String) a1);
        return Unit.INSTANCE;
    }
}
