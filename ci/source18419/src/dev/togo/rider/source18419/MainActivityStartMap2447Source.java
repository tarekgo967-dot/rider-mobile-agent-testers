package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.LocationDot;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.UpdateCardView;
import dev.togo.rider.offlinemap.nav.NavDestination;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.camera.CameraUpdateFactory;
import org.maplibre.android.maps.MapLibreMap;

/** 18476: نقل MainActivity$startMap$24$4$7 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap2447Source extends Lambda implements Function0 {
    public final dev.togo.rider.offlinemap.nav.NavSession $session;
    public final MainActivity this$0;
    public final HomeOverlay $homeOverlay;
    public final MapLibreMap $map;

    protected MainActivityStartMap2447Source(dev.togo.rider.offlinemap.nav.NavSession session, MainActivity this_0, HomeOverlay homeOverlay, MapLibreMap map) {
        super(0);
        this.$session = session;
        this.this$0 = this_0;
        this.$homeOverlay = homeOverlay;
        this.$map = map;
    }

    @Override
    public final Object invoke() {
        this.$session.stop();
        UpdateCardView card =
                MainActivity.access$getCard$p(this.this$0);
        if (card != null) {
            card.setPadding(0, 0, 0, 0);
        }
        // runCatching في الأصل بُسّطت لtry/catch مكافئة؛
        // الكاميرا حرفيًا: target/zoom الحاليان وtilt/bearing
        // صفر ومدة 700ms كما الأصل بلا أي تغيير خريطة
        try {
            CameraPosition cameraPosition = this.$map.getCameraPosition();
            Intrinsics.checkNotNullExpressionValue(cameraPosition,
                    "getCameraPosition(...)");
            this.$map.animateCamera(
                    CameraUpdateFactory.newCameraPosition(
                            new CameraPosition.Builder()
                                    .target(cameraPosition.target)
                                    .zoom(cameraPosition.zoom)
                                    .tilt(0.0d).bearing(0.0d).build()),
                    700);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        this.$homeOverlay.setNavMode(false);
        this.$homeOverlay.applyNavCap(null);
        this.$homeOverlay.setStartNavVisible(
                MainActivity.access$getCurrentDestination$p(this.this$0)
                        != null);
        LocationDot locationDot =
                MainActivity.access$getLocationDot$p(this.this$0);
        if (locationDot != null) {
            locationDot.setNavHidden(false);
        }
        UpdateCardView card2 =
                MainActivity.access$getCard$p(this.this$0);
        if (card2 != null) {
            card2.setVisibility(0);
        }
        Log.i("RiderOfflineMap", "nav-closed reason=banner-x");
        this.$homeOverlay.toastEndNav(
                "\u062a\u0645 \u0625\u0646\u0647\u0627\u0621 \u0627\u0644\u0645\u0644\u0627\u062d\u0629");
        // 18380: 498 stopNav redraws next-stop card on nav exit.
        MainActivity.access$renderMapSheet(this.this$0);
        return Unit.INSTANCE;
    }
}
