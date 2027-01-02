package dev.togo.rider.offlinemap;
import dev.togo.rider.offlinemap.nav.NavSession;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.LocationDot;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.UpdateCardView;
import dev.togo.rider.offlinemap.nav.NavDestination;
import dev.togo.rider.offlinemap.nav.RerouteAlert;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.RouteStep;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$24$4$17 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public final class MainActivity$startMap$24$4$17 extends Lambda implements Function4 {
    public final MainActivity this$0;
    public final dev.togo.rider.offlinemap.nav.NavSession $session;
    public final HomeOverlay $homeOverlay;

    public MainActivity$startMap$24$4$17(MainActivity this_0, dev.togo.rider.offlinemap.nav.NavSession session, HomeOverlay homeOverlay) {
        super(4);
        this.this$0 = this_0;
        this.$session = session;
        this.$homeOverlay = homeOverlay;
    }

    public final void invoke(BrouterRoute route, List stations,
            NavDestination destination, List alternatives) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(stations, "stations");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(alternatives, "alternatives");
        String reason =
                MainActivity.access$getReroutePending$p(this.this$0)
                        ? "deviation" : null;
        boolean changed = RerouteAlert.INSTANCE.changed(
                MainActivity.access$getLastRouteGeometry$p(this.this$0),
                route.getPoints());
        boolean eligible = RerouteAlert.INSTANCE.eligible(reason, true,
                false,
                MainActivity.access$getLastRouteGeometry$p(this.this$0),
                route.getPoints());
        if (reason == null) {
            reason = "-";
        }
        Log.i("RiderOfflineMap", "nav-alert shown=" + eligible
                + " reason=" + reason + " changed=" + changed);
        if (eligible) {
            RerouteAlert.INSTANCE.play(this.this$0,
                    this.$session.getMuted(), "nav-alert-chime");
        }
        MainActivity.access$setLastRouteGeometry$p(this.this$0,
                route.getPoints());
        MainActivity.access$setReroutePending$p(this.this$0, false);
        // الأصل يبدأ الجلسة بوجهة currentDestination لا باراميتر
        // destination (الباراميتر للوج source فقط)؛ محفوظ وقراره
        // لطارق
        this.$session.start(route, stations, alternatives,
                MainActivity.access$getCurrentDestination$p(this.this$0));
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
        List steps = route.getSteps();
        int named = 0;
        if (!(steps instanceof Collection) || !steps.isEmpty()) {
            Iterator it = steps.iterator();
            while (it.hasNext()) {
                if (((RouteStep) it.next()).getManeuver()
                        .getRoadName() != null) {
                    named++;
                    if (named < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        Log.i("RiderOfflineMap", "nav-start ok steps="
                + route.getSteps().size() + " named=" + named
                + " meters=" + (int) route.getTotalMeters()
                + " source=" + destination.getSource()
                + " alternatives=" + alternatives.size());
    }

    @Override
    public Object invoke(Object a0, Object a1, Object a2, Object a3) {
        invoke((BrouterRoute) a0, (List) a1, (NavDestination) a2,
                (List) a3);
        return Unit.INSTANCE;
    }
}
