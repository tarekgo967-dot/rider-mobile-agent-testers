package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.AssignmentsPage;
import dev.togo.rider.offlinemap.MainActivity;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openAssignments$page$1$5 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenAssignmentsPage15Source extends Lambda implements Function2 {
    public final MainActivity this$0;
    public final AssignmentsPage $view;

    protected MainActivityOpenAssignmentsPage15Source(MainActivity this$0, AssignmentsPage view) {
        super(2);
        this.this$0 = this$0;
        this.$view = view;
    }

    public final void invoke(double d, double d2) {
        org.maplibre.android.maps.MapLibreMap mapLibreMap;
        Log.i("RiderOfflineMap", "assignments-map open lat=" + d + " lng=" + d2);
        mapLibreMap = MainActivity.access$getMapRef$p(this.this$0);
        if (mapLibreMap != null) {
            mapLibreMap.animateCamera(org.maplibre.android.camera.CameraUpdateFactory.newLatLngZoom(new org.maplibre.android.geometry.LatLng(d, d2), 16.0d));
        }
        this.$view.close();
    }

    @Override
    public Object invoke(Object a0, Object a1) {
        invoke(((Double) a0).doubleValue(), ((Double) a1).doubleValue());
        return Unit.INSTANCE;
    }
}
