package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.BundledMapSource;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.OrdersPage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.maplibre.android.maps.MapLibreMap;

/** 18475: نقل MainActivity$startMap$2 حرفيًا من smali tree174 (نصف startMap الأول)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap2Source extends Lambda implements Function0 {
    public final HomeOverlay $homeOverlay;
    public final MainActivity this$0;

    protected MainActivityStartMap2Source(HomeOverlay homeOverlay, MainActivity this_0) {
        super(0);
        this.$homeOverlay = homeOverlay;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "refresh tapped");
        this.$homeOverlay.setRefreshSpinning(true);
        BundledMapSource source =
                MainActivity.access$getSource$p(this.this$0);
        Log.i("RiderOfflineMap", "map-refresh recovered="
                + (source != null ? source.recover() : false));
        MapLibreMap mapRef =
                MainActivity.access$getMapRef$p(this.this$0);
        if (mapRef != null) {
            mapRef.triggerRepaint();
        }
        List stopOrders =
                MainActivity.access$getStopOrders$p(this.this$0);
        ArrayList arrayList = new ArrayList(
                CollectionsKt.collectionSizeOrDefault(stopOrders, 10));
        Iterator it = stopOrders.iterator();
        while (it.hasNext()) {
            arrayList.add(((OrdersPage$Order) it.next()).getId());
        }
        MainActivity.access$setRefreshBefore$p(this.this$0,
                CollectionsKt.toSet(arrayList));
        MainActivity.access$setRefreshAsked$p(this.this$0, true);
        Log.i("RiderOfflineMap",
                "refresh notifications reload source=refresh-tap");
        Nt498.ensure(this.this$0);
        Nt498.load(true);
        MainActivity.access$loadOrders(this.this$0);
        return Unit.INSTANCE;
    }
}
