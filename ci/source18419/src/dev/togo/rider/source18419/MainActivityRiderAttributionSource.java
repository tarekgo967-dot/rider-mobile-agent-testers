package dev.togo.rider.source18419;

import android.content.Context;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.maps.AttributionDialogManager;
import org.maplibre.android.maps.MapLibreMap;

/** 18474: نقل MainActivity$RiderAttribution حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityRiderAttributionSource extends AttributionDialogManager {
    public final MainActivity this$0;

    protected MainActivityRiderAttributionSource(MainActivity this_0, Context context, MapLibreMap map) {
        super(context, map);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        this.this$0 = this_0;
    }

    @Override
    protected void showAttributionDialog(String[] attributions) {
        Intrinsics.checkNotNullParameter(attributions, "attributions");
        MainActivity.access$showAttribution(this.this$0);
    }
}
