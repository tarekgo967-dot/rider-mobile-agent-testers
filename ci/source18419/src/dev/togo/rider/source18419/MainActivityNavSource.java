package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.DeliveryGate;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda10;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda50;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda51;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda8;
import dev.togo.rider.offlinemap.ShiftState;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.PointF;
import android.location.Location;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import dev.togo.rider.offlinemap.ArrivalStamp;
import dev.togo.rider.offlinemap.BundledMapSource;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.LocationDot;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda10;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda50;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda51;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda8;
import dev.togo.rider.offlinemap.MapMarkers;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.OsrmTable;
import dev.togo.rider.offlinemap.PlaceStore;
import dev.togo.rider.offlinemap.ReturnPoint;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.RouteLegs;
import dev.togo.rider.offlinemap.RouteOrder;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.ShiftCounts;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.offlinemap.StartupSplashView;
import dev.togo.rider.offlinemap.UiPatch;
import dev.togo.rider.offlinemap.UpdateController;
import dev.togo.rider.offlinemap.nav.NavDestination;
import dev.togo.rider.offlinemap.nav.NavLayers;
import dev.togo.rider.offlinemap.nav.NavOverlay;
import dev.togo.rider.offlinemap.nav.NavRunner;
import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.offlinemap.routing.LatLng;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.camera.CameraUpdateFactory;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.MapView;
import org.maplibre.android.maps.Style;

/** 18479: مجموعة ملاحة/خريطة مساعدة من methods الرئيسي
 * MainActivity (خام 4,646 سطر smali/31 method في tree178)
 * منقولة حرفيًا من smali/jadx177؛ الغلاف في MainActivity.smali
 * بنفس التوقيع والأعلام يفوّض لهذه static. الحقول تبقى في
 * الرئيسي وتُقرأ/تُكتب عبر access$get/set$p (قائمة + جديدة
 * موثقة في patch179). الداخليات المجهولة عادت لغلافاتها
 * القائمة بنفس أسرها من smali. فشل jadx: onLocationFix كليًا
 * أُعيد من smali، وonMapLongPress$lambda$269 فقد r23
 * فاستُعيد ReturnPoint.save$default بmask 0x60 من smali،
 * وonMapLongPress$lambda$270 يدويًا من smali. الممنوعات
 * والخريطة حرفيًا بلا تغيير شكل/أداء؛ النقل حرفي. رفع علم
 * فقط: private final -> public static في السورس. */
public final class MainActivityNavSource {
    private MainActivityNavSource() {
    }

    public static void applyDefaultCamera(MainActivity self, MapLibreMap map, String when_) {
        String str;
        boolean areEqual = Intrinsics.areEqual(when_, "after-style");
        if (areEqual ? MainActivity.access$getDefaultCameraReapplied$p(self) : MainActivity.access$getDefaultCameraApplied$p(self)) {
            str = "already-applied";
        } else if (MainActivity.access$getFollowRider$p(self)) {
            str = MainActivity.access$getSource$p(self) == null ? "map-missing" : null;
        } else {
            str = "rider-moved";
        }
        if (str != null) {
            Log.i(MainActivity.TAG, "map-default-camera at=" + when_ + " applied=false reason=" + str);
            return;
        }
        if (areEqual) {
            MainActivity.access$setDefaultCameraReapplied$p(self, true);
        } else {
            MainActivity.access$setDefaultCameraApplied$p(self, true);
        }
        LatLngBounds from = LatLngBounds.INSTANCE.from(MainActivity.access$getMAP_REGION_LAT_MAX$p(self), MainActivity.access$getMAP_REGION_LNG_MAX$p(self), MainActivity.access$getMAP_REGION_LAT_MIN$p(self), MainActivity.access$getMAP_REGION_LNG_MIN$p(self));
        int[] mapRegionPadding = mapRegionPadding(self);
        map.setCameraPosition(new CameraPosition.Builder(map.getCameraForLatLngBounds(from, mapRegionPadding)).bearing(0.0d).tilt(0.0d).build());
        double d = MainActivity.access$getMAP_REGION_LAT_MIN$p(self);
        double d2 = MainActivity.access$getMAP_REGION_LNG_MIN$p(self);
        double d3 = MainActivity.access$getMAP_REGION_LAT_MAX$p(self);
        double d4 = MainActivity.access$getMAP_REGION_LNG_MAX$p(self);
        String joinToString$default = ArraysKt.joinToString$default(mapRegionPadding, (CharSequence) ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Double.valueOf(map.getCameraPosition().zoom)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        Log.i(MainActivity.TAG, "map-region at=" + when_ + " applied=true bounds=" + d + "," + d2 + ".." + d3 + "," + d4 + " padding=" + joinToString$default + " zoom=" + format);
    }

    public static void refreshMapMarkers(MainActivity self) {
        MapMarkers mapMarkers = MainActivity.access$getMarkers$p(self);
        if (mapMarkers == null) {
            return;
        }
        MainActivity mainActivity = self;
        PlaceStore.Place load = PlaceStore.INSTANCE.load(mainActivity, "home");
        PlaceStore.Place load2 = PlaceStore.INSTANCE.load(mainActivity, "work");
        mapMarkers.setPlaces(load != null ? TuplesKt.to(Double.valueOf(load.getLat()), Double.valueOf(load.getLng())) : null, load2 != null ? TuplesKt.to(Double.valueOf(load2.getLat()), Double.valueOf(load2.getLng())) : null, PlaceStore.INSTANCE.active(mainActivity));
        ReturnPoint.Point load3 = ReturnPoint.INSTANCE.load(mainActivity);
        mapMarkers.setReturnPoint(load3 != null ? Double.valueOf(load3.getLat()) : null, load3 != null ? Double.valueOf(load3.getLng()) : null, load3 != null ? load3.getId() : null);
        boolean z = load != null;
        boolean z2 = load2 != null;
        String active = PlaceStore.INSTANCE.active(mainActivity);
        if (active == null) {
            active = "-";
        }
        Log.i(MainActivity.TAG, "map-markers home=" + z + " work=" + z2 + " active=" + active + " return=" + (load3 != null));
    }

    public static void onLocationFix(MainActivity self,
            LocationSource.Fix fix) {
        // أُعيد من smali حرفيًا (فشل jadx كليًا في هذه method)
        SpeedModel.init(self, Session.INSTANCE.subject(self));
        SpeedModel.feedFix(fix.getLat(), fix.getLng(),
                fix.getAccuracyMeters(), fix.getSpeedMps(),
                fix.getTimeMillis());
        LocationDot locationDot =
                MainActivity.access$getLocationDot$p(self);
        if (locationDot != null) {
            locationDot.setFix(fix.getLat(), fix.getLng());
        }
        updateCoverageLine(self, fix.getLat(), fix.getLng());
        boolean rebuild;
        if (MainActivity.access$getRoutePlan$p(self) == null) {
            rebuild = true;
        } else if (fix == null
                || MainActivity.access$getRoutePlanHasOrigin$p(self)) {
            rebuild = false;
        } else {
            long now = System.currentTimeMillis();
            if (now - MainActivity.access$getRouteOriginRetryAt$p(self)
                    < 10000L) {
                rebuild = false;
            } else {
                MainActivity.access$setRouteOriginRetryAt$p(self, now);
                rebuild = true;
            }
        }
        if (rebuild) {
            List stopOrders =
                    MainActivity.access$getStopOrders$p(self);
            if (!(stopOrders instanceof Collection)
                    || !stopOrders.isEmpty()) {
                for (Object obj : stopOrders) {
                    if (!((OrdersPage.Order) obj).getDone()) {
                        rebuildRouteLegs(self);
                        break;
                    }
                }
            }
        }
        String reason;
        if (!MainActivity.access$getFollowRider$p(self)) {
            reason = "rider-moved-map";
        } else if (!MainActivity.access$getMapStarted$p(self)) {
            reason = "map-not-started";
        } else if (MainActivity.access$getNavSession$p(self) != null
                && MainActivity.access$getNavSession$p(self)
                        .isRunning()) {
            reason = "route-running";
        } else if (MainActivity.access$getMapRef$p(self) == null) {
            reason = "no-map";
        } else {
            reason = null;
        }
        if (reason == null) {
            MapLibreMap mapRef =
                    MainActivity.access$getMapRef$p(self);
            if (mapRef != null && !UiPatch.overview) {
                mapRef.animateCamera(CameraUpdateFactory.newLatLngZoom(
                        new org.maplibre.android.geometry.LatLng(
                                fix.getLat(), fix.getLng()), 15.5), 500);
                int followLogs =
                        MainActivity.access$getFollowLogs$p(self);
                MainActivity.access$setFollowLogs$p(self,
                        followLogs + 1);
                if (followLogs < 3) {
                    String format = String.format(Locale.US,
                            "%.6f,%.6f", Arrays.copyOf(new Object[]{
                                    Double.valueOf(fix.getLat()),
                                    Double.valueOf(fix.getLng())}, 2));
                    Intrinsics.checkNotNullExpressionValue(format,
                            "format(...)");
                    Log.i(MainActivity.TAG, "camera-follow fix="
                            + format + " zoom=15.5");
                }
            }
        } else {
            int followSkips =
                    MainActivity.access$getFollowSkips$p(self);
            MainActivity.access$setFollowSkips$p(self, followSkips + 1);
            if (followSkips < 3) {
                Log.i(MainActivity.TAG,
                        "camera-follow-skip reason=" + reason);
            }
        }
        NavSession navSession =
                MainActivity.access$getNavSession$p(self);
        if (navSession != null) {
            double accuracy = Float.isNaN(fix.getAccuracyMeters())
                    ? 0.0 : (double) fix.getAccuracyMeters();
            double speed = (double) fix.getSpeedMps();
            Double bearing = fix.getBearing() != null
                    ? Double.valueOf((double) fix.getBearing()
                            .floatValue()) : null;
            long timeMillis = fix.getTimeMillis();
            Nav053.setFixD(speed, bearing);
            navSession.onFix(fix.getLat(), fix.getLng(), accuracy,
                    speed, bearing, timeMillis);
        }
        MainActivityDeliverySource.stampArrival(self, fix);
    }

    public static void rebuildRouteLegs(MainActivity self) {
        try {
            rebuildRouteLegs$orig110(self);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard110 rebuildRouteLegs", th);
            MainActivity.access$guardDiag110(self, "rebuildRouteLegs", th);
        }
    }

    public static void rebuildRouteLegs$lambda$145(MainActivity mainActivity, ArrayList arrayList, String str) {
        try {
            rebuildRouteLegs$lambda$145$orig110(mainActivity, arrayList, str);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard110 rebuildRouteLegsUI", th);
            MainActivity.access$guardDiag110(mainActivity, "rebuildRouteLegsUI", th);
        }
    }

    public static void rebuildRouteLegs$lambda$145$lambda$144(MainActivity this$0, String sig, RouteLegs.Plan plan) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(sig, "$sig");
        Intrinsics.checkNotNullParameter(plan, "$plan");
        MainActivity.access$setLegsBusy$p(this$0, false);
        List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(this$0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            OrdersPage.Order order = (OrdersPage.Order) obj;
            if (!order.getDone() && order.getLat() != null && order.getLng() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!Intrinsics.areEqual(MainActivityHelpersSource.legsSignature(this$0, arrayList2), sig)) {
            Log.i(MainActivity.TAG, "legs stale drop=true rebuilt=" + arrayList2.size());
            rebuildRouteLegs(this$0);
            return;
        }
        MainActivity.access$setRoutePlan$p(this$0, plan);
        MainActivity.access$setRoutePlanSig$p(this$0, sig);
        MapLibreMap mapLibreMap = MainActivity.access$getMapRef$p(this$0);
        Style style = mapLibreMap != null ? mapLibreMap.getStyle() : null;
        if (style != null) {
            if (plan.getOk()) {
                NavLayers navLayers = NavLayers.INSTANCE;
                List<LatLng> points = plan.getPoints();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, 10));
                for (LatLng latLng : points) {
                    arrayList3.add(new org.maplibre.android.geometry.LatLng(latLng.getLat(), latLng.getLng()));
                }
                navLayers.updateTrip(style, arrayList3);
            } else {
                NavLayers.INSTANCE.clear(style);
            }
        }
        MainActivity.access$renderOrdersNow(this$0);
        MainActivity.access$refreshOpenPeek(this$0);
        MainActivity.access$renderMapSheet(this$0);
        if (!MainActivity.access$getNotificationsLoadedOnce$p(this$0).get()) {
            MainActivity.access$getNotificationsLoadedOnce$p(this$0).set(true);
            MainActivityNotificationsSource.loadNotifications(this$0);
        }
        if (MainActivity.access$getLegsPending$p(this$0)) {
            MainActivity.access$setLegsPending$p(this$0, false);
            rebuildRouteLegs(this$0);
        }
    }

    public static void rebuildRouteLegs$lambda$145$orig110(MainActivity this$0, ArrayList stops, String sig) {
        Double d;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(stops, "$stops");
        Intrinsics.checkNotNullParameter(sig, "$sig");
        ArrayList arrayList = stops;
        final RouteLegs.Plan plan = OsrmTable.plan(arrayList);
        if (MainActivity.access$getRoutePlanHasOrigin$p(this$0)) {
            List distances = plan.getDistances();
            if (!distances.isEmpty() && arrayList.size() >= 2 && (d = (Double) distances.get(0)) != null) {
                double doubleValue = d.doubleValue();
                LatLng latLng = (LatLng) arrayList.get(1);
                SpeedModel.setRoadMetersByPin(doubleValue, latLng.getLat(), latLng.getLng());
            }
        }
        Log.i(MainActivity.TAG, "legs ready ok=" + plan.getOk() + " legs=" + plan.getDistances().size());
        this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda10(this$0, sig, plan));
    }

    public static void rebuildRouteLegs$orig110(MainActivity self) {
        LocationSource.Fix lastKnown;
        List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(self);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            OrdersPage.Order order = (OrdersPage.Order) obj;
            if (!order.getDone() && order.getLat() != null && order.getLng() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList<OrdersPage.Order> arrayList2 = arrayList;
        LocationSource locationSource = MainActivity.access$getLocation$p(self);
        if (locationSource == null || (lastKnown = locationSource.getLastFix()) == null) {
            LocationSource locationSource2 = MainActivity.access$getLocation$p(self);
            lastKnown = locationSource2 != null ? locationSource2.lastKnown() : null;
        }
        boolean z = lastKnown != null;
        if (arrayList2.isEmpty() || (!z && arrayList2.size() < 2)) {
            MainActivity.access$setRoutePlan$p(self, null);
            MainActivity.access$setRoutePlanSig$p(self, null);
            Log.i(MainActivity.TAG, "legs skip reason=stops-" + arrayList2.size() + " origin=" + z);
            return;
        }
        String legsSignature = MainActivityHelpersSource.legsSignature(self, arrayList2);
        if (MainActivity.access$getLegsBusy$p(self)) {
            MainActivity.access$setLegsPending$p(self, true);
            Log.i(MainActivity.TAG, "legs queued busy=true");
            return;
        }
        MainActivity.access$setLegsBusy$p(self, true);
        MainActivity.access$setLegsPending$p(self, false);
        ArrayList arrayList3 = new ArrayList();
        if (z) {
            Intrinsics.checkNotNull(lastKnown);
            arrayList3.add(new LatLng(lastKnown.getLat(), lastKnown.getLng()));
        }
        for (OrdersPage.Order order2 : arrayList2) {
            Double lat = order2.getLat();
            Intrinsics.checkNotNull(lat);
            double doubleValue = lat.doubleValue();
            Double lng = order2.getLng();
            Intrinsics.checkNotNull(lng);
            arrayList3.add(new LatLng(doubleValue, lng.doubleValue()));
        }
        MainActivity.access$setRoutePlanHasOrigin$p(self, z);
        Log.i(MainActivity.TAG, "legs build stops=" + arrayList2.size() + " origin=" + z + " points=" + arrayList3.size());
        new Thread(new MainActivity$$ExternalSyntheticLambda8(self, arrayList3, legsSignature)).start();
    }

    public static void onMapLongPress(MainActivity self, org.maplibre.android.geometry.LatLng point) {
        Log.i(MainActivity.TAG, "ret-ask shown lat=" + point.getLatitude() + " lng=" + point.getLongitude());
        new AlertDialog.Builder(self).setTitle("تحديد مكان الرجوع؟").setMessage("ستُضاف كمحطة مؤقتة بعد الطلب الحالي، وعند وصولك إليها تُزال تلقائيًا ويتابع التطبيق إلى المحطة التالية.").setPositiveButton("تحديد المكان", new MainActivity$$ExternalSyntheticLambda50(self, point)).setNegativeButton("إلغاء", new MainActivity$$ExternalSyntheticLambda51()).show();
    }

    public static void onMapLongPress$lambda$269(MainActivity this$0, org.maplibre.android.geometry.LatLng point, DialogInterface dialogInterface, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(point, "$point");
        Iterator it = MainActivity.access$getStopOrders$p(this$0).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (!((OrdersPage.Order) obj).getDone()) {
                    break;
                }
            }
        }
        OrdersPage.Order order = (OrdersPage.Order) obj;
        String id = order != null ? order.getId() : null;
        MainActivity mainActivity = this$0;
        // save$default بmask 0x60 من smali (فقده jadx: r23)
        ReturnPoint.save$default(ReturnPoint.INSTANCE, mainActivity, point.getLatitude(), point.getLongitude(), "manual", id, null, 0L, 96, null);
        Nav053.learnGate(mainActivity, order, point.getLatitude(), point.getLongitude());
        double latitude = point.getLatitude();
        double longitude = point.getLongitude();
        if (id == null) {
            id = "-";
        }
        Log.i(MainActivity.TAG, "ret-ask answer=ok lat=" + latitude + " lng=" + longitude + " after=" + id);
        Toast.makeText(mainActivity, "تم حفظ مكان الرجوع — سنسألك بعد كل تسليم: الذهاب إليه أم متابعة الطلبات؟", 1).show();
    }

    public static void onMapLongPress$lambda$270(
            DialogInterface dialogInterface, int i) {
        Log.i(MainActivity.TAG, "ret-ask answer=cancel");
    }

    public static void locate(MainActivity self) {
        LocationSource.Fix lastKnown;
        LocationSource locationSource = MainActivity.access$getLocation$p(self);
        if (locationSource == null || (lastKnown = locationSource.getLastFix()) == null) {
            LocationSource locationSource2 = MainActivity.access$getLocation$p(self);
            lastKnown = locationSource2 != null ? locationSource2.lastKnown() : null;
        }
        if (lastKnown == null) {
            Log.i(MainActivity.TAG, "locate-tapped source=no-fix toast=waiting-gps");
            HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
            if (homeOverlay != null) {
                HomeOverlay.toast$default(homeOverlay, "بانتظار إشارة GPS", null, null, 6, null);
                return;
            }
            return;
        }
        MainActivity.access$setFollowRider$p(self, true);
        Nav053.userMoved = false;
        Nav053.followActive = true;
        org.maplibre.android.geometry.LatLng latLng = new org.maplibre.android.geometry.LatLng(lastKnown.getLat(), lastKnown.getLng());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%.6f,%.6f", Arrays.copyOf(new Object[]{Double.valueOf(latLng.getLatitude()), Double.valueOf(latLng.getLongitude())}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        Log.i(MainActivity.TAG, "locate-tapped source=fix target=" + format);
        MapLibreMap mapLibreMap = MainActivity.access$getMapRef$p(self);
        if (mapLibreMap == null) {
            return;
        }
        double max = Math.max(mapLibreMap.getCameraPosition().zoom, 15.5d);
        int i = (int) (self.getResources().getDisplayMetrics().heightPixels * 0.3f);
        mapLibreMap.setPadding(0, 0, 0, i);
        mapLibreMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, max), 400);
        Log.i(MainActivity.TAG, "locate-camera zoom=" + max + " paddingBottom=" + i + " ms=400 follow=true");
    }

    public static boolean startNavigationTo(MainActivity self, NavDestination destination) {
        NavRunner navRunner = MainActivity.access$getNavRunner$p(self);
        if (navRunner == null) {
            Log.w(MainActivity.TAG, "nav-fail code=not-ready message=the map is not ready yet");
            Toast.makeText(self, "الخريطة ما زالت تُحمّل", 1).show();
            return false;
        }
        nav053SetDestFrom(self, destination);
        if (MainActivity.access$getNavSession$p(self) != null) {
            MainActivity.access$getNavSession$p(self).showBannerProgress("جارٍ حساب المسار…");
        }
        boolean start = navRunner.start(destination);
        if (start) {
            MainActivity.access$setCurrentDestination$p(self, destination);
            NavSession navSession = MainActivity.access$getNavSession$p(self);
            if (navSession != null) {
                navSession.showBannerProgress("جارٍ حساب المسار…");
            }
        }
        return start;
    }

    public static void updateNearButton(MainActivity self, LocationSource.Fix fix, OrdersPage.Order order) {
        Double lat = order.getLat();
        Double lng = order.getLng();
        if (lat == null || lng == null) {
            HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
            if (homeOverlay != null) {
                HomeOverlay.setDeliverVisible$default(homeOverlay, false, null, false, 6, null);
                return;
            }
            return;
        }
        ArrivalStamp arrivalStamp = ArrivalStamp.INSTANCE;
        double lat2 = fix.getLat();
        double lng2 = fix.getLng();
        double doubleValue = lat.doubleValue();
        double doubleValue2 = lng.doubleValue();
        double roadMetersByPin = SpeedModel.roadMetersByPin(doubleValue, doubleValue2);
        if (roadMetersByPin != roadMetersByPin) {
            float[] fArr = new float[1];
            Location.distanceBetween(lat2, lng2, doubleValue, doubleValue2, fArr);
            roadMetersByPin = fArr[0];
        }
        boolean z = roadMetersByPin <= 1000.0d;
        String str = Intrinsics.areEqual(order.getJobKind(), "return_pickup") ? "تأكيد استلام المرتجع" : "تسليم الطلب";
        HomeOverlay homeOverlay2 = MainActivity.access$getHome$p(self);
        if (homeOverlay2 != null) {
            HomeOverlay.setDeliverVisible$default(homeOverlay2, z, str, false, 4, null);
        }
        if (Intrinsics.areEqual(Boolean.valueOf(z), MainActivity.access$getLastNear$p(self))) {
            return;
        }
        MainActivity.access$setLastNear$p(self, Boolean.valueOf(z));
        MainActivity.access$renderMapSheet(self);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(roadMetersByPin)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        Log.i(MainActivity.TAG, "deliver-near on=" + z + " meters=" + format + " basis=road id=" + order.getId());
    }

    public static boolean routeLockGap(MainActivity self) {
        JSONObject jSONObject = MainActivity.access$getLastState$p(self);
        if (jSONObject == null || !jSONObject.optBoolean("route_locked", false)) {
            return false;
        }
        List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(self);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (true ^ ((OrdersPage.Order) obj).getDone()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((OrdersPage.Order) it.next()).getId());
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            return false;
        }
        List locked = RouteOrder.INSTANCE.locked(jSONObject, arrayList4);
        if (locked == null) {
            return true;
        }
        List list2 = locked;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (arrayList4.contains((String) it2.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean requireFreshFix(MainActivity self, String orderId) {
        String str;
        String d;
        LocationSource locationSource = MainActivity.access$getLocation$p(self);
        Double d2 = null;
        LocationSource.Fix lastFix = locationSource != null ? locationSource.getLastFix() : null;
        Long valueOf = lastFix != null ? Long.valueOf(System.currentTimeMillis() - lastFix.getTimeMillis()) : null;
        if (lastFix != null) {
            Float valueOf2 = Float.valueOf(lastFix.getAccuracyMeters());
            if (Float.isNaN(valueOf2.floatValue())) {
                valueOf2 = null;
            }
            if (valueOf2 != null) {
                d2 = Double.valueOf(valueOf2.floatValue());
            }
        }
        String fixRejection = DeliveryGate.INSTANCE.fixRejection(valueOf, d2);
        if (fixRejection == null) {
            Log.i(MainActivity.TAG, "deliver fix=ok age_ms=" + (valueOf != null ? valueOf.longValue() : 0L) + " acc=" + (d2 != null ? d2.doubleValue() : 0.0d) + " id=" + orderId);
            return true;
        }
        String str2 = "-";
        if (valueOf == null || (str = valueOf.toString()) == null) {
            str = "-";
        }
        if (d2 != null && (d = d2.toString()) != null) {
            str2 = d;
        }
        Log.w(MainActivity.TAG, "deliver refused reason=gps why=" + fixRejection + " age_ms=" + str + " acc=" + str2 + " id=" + orderId);
        Toast.makeText(self, Intrinsics.areEqual(fixRejection, "no-fix") ? "تعذر تحديد موقعك. فعّل GPS." : "تعذر تحديد موقعك بدقة. فعّل GPS في مكان مفتوح وأعد المحاولة.", 1).show();
        return false;
    }

    public static int[] mapRegionPadding(MainActivity self) {
        Float sheetTopDp;
        float f = self.getResources().getDisplayMetrics().density;
        float f2 = self.getResources().getDisplayMetrics().heightPixels / f;
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
        int min = Math.min(Math.round(0.34f * f2), Math.max(140, (int) ((f2 - ((homeOverlay == null || (sheetTopDp = homeOverlay.sheetTopDp()) == null) ? f2 : sheetTopDp.floatValue())) + 24)));
        float f3 = 40 * f;
        return new int[]{Math.round(f3), Math.round(96 * f), Math.round(f3), Math.round(min * f)};
    }

    public static void applyMapCreditMargins(MainActivity self) {
        MapLibreMap mapLibreMap = MainActivity.access$getMapRef$p(self);
        if (mapLibreMap == null) {
            return;
        }
        int bottomInset = ((int) (16 * self.getResources().getDisplayMetrics().density)) + MainActivity.access$bottomInset(self);
        mapLibreMap.getUiSettings().setLogoMargins(bottomInset, 0, 0, bottomInset);
        mapLibreMap.getUiSettings().setAttributionMargins(bottomInset, 0, 0, bottomInset);
        Log.i(MainActivity.TAG, "map-credit-margins px=" + bottomInset + " bottomInset=" + MainActivity.access$bottomInset(self));
    }

    public static void revealMap(MainActivity self, MapView mapView) {
        StartupSplashView startupSplashView = MainActivity.access$getSplash$p(self);
        if (startupSplashView != null) {
            FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            frameLayout.removeView(startupSplashView);
        }
        MainActivity.access$setSplash$p(self, null);
        MainActivity mainActivity = self;
        MainActivity.access$setHomeVisible(self, Session.INSTANCE.token(mainActivity) != null);
        if (Session.INSTANCE.token(mainActivity) != null) {
            MainActivityPagesSource.maybeTour(self);
        }
        mapView.setImportantForAccessibility(0);
        self.getWindow().getDecorView().setSystemUiVisibility(MainActivityHelpersSource.layoutFlags(self));
    }

    public static void drawPill(MainActivity self) {
        MainActivitySessionSource.touchSession(self, "daily");
        long j = self.getSharedPreferences("rider-diag", 0).getLong("session-renew-at", 0L);
        if (j > 0 && System.currentTimeMillis() >= j) {
            MainActivitySessionSource.touchSession(self, "renew");
        }
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
        if (homeOverlay != null) {
            homeOverlay.render(ShiftState.NONE, MainActivityHelpersSource.shiftCounts(self));
        }
        String str = MainActivity.access$getDATA_TAG$p(self);
        int size = MainActivity.access$getStopOrders$p(self).size();
        ShiftCounts shiftCounts = MainActivityHelpersSource.shiftCounts(self);
        int doneToday = shiftCounts != null ? shiftCounts.getDoneToday() : -1;
        ShiftCounts shiftCounts2 = MainActivityHelpersSource.shiftCounts(self);
        int total = shiftCounts2 != null ? shiftCounts2.getTotal() : -1;
        String str2 = MainActivity.access$getOrdersLoadedFrom$p(self);
        if (str2 == null) {
            str2 = "none";
        }
        Log.i(str, "pill rows=" + size + " done=" + doneToday + " total=" + total + " source=" + str2);
    }

    public static void updateCoverageLine(MainActivity self, double lat, double lng) {
        double[] coverageBounds;
        BundledMapSource bundledMapSource = MainActivity.access$getSource$p(self);
        if (bundledMapSource == null || (coverageBounds = bundledMapSource.getCoverageBounds()) == null) {
            return;
        }
        boolean z = false;
        if (lat >= coverageBounds[1] && lat <= coverageBounds[3] && lng >= coverageBounds[0] && lng <= coverageBounds[2]) {
            z = true;
        }
        if (MainActivity.access$getCoverageInside$p(self) != z) {
            MainActivity.access$setCoverageInside$p(self, z);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%.5f,%.5f", Arrays.copyOf(new Object[]{Double.valueOf(lat), Double.valueOf(lng)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            Log.i(MainActivity.TAG, "map-coverage fix=" + format + " inside=" + z + " line=" + (z ? "hidden" : "shown"));
        }
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
        if (homeOverlay != null) {
            homeOverlay.setCoverageLine(!z);
        }
    }

    public static boolean nav053AfterDelivery(MainActivity self, String str) {
        NavDestination navDestination;
        Nav053.lastDeliveredId = str;
        if (!Nav053.navRunning || (navDestination = MainActivity.access$getCurrentDestination$p(self)) == null || !str.equals(navDestination.getSid()) || ReturnPoint.INSTANCE.load(self) != null) {
            return false;
        }
        nav053NavNext(self, str);
        return true;
    }

    public static NavDestination nav053DestinationFor(MainActivity self, OrdersPage.Order order, String str) {
        double doubleValue = order.getLat().doubleValue();
        double doubleValue2 = order.getLng().doubleValue();
        String id = order.getId();
        String clean = RiderName.INSTANCE.clean(order.getCustomerName());
        if (clean == null) {
            clean = "العميل";
        }
        Nav053.setDest(id, clean, doubleValue, doubleValue2, order.getAddress(), order.getBuilding());
        return new NavDestination(doubleValue, doubleValue2, MainActivity.access$stationsFor(self, id, doubleValue, doubleValue2), str, id, clean);
    }

    public static void nav053EnsureStartButton(MainActivity self, OrdersPage.Order order) {
        if (order != null) {
            try {
                if (Nav053.navRunning) {
                    return;
                }
                Double lat = order.getLat();
                Double lng = order.getLng();
                HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
                if (lat == null || lng == null) {
                    if (homeOverlay != null) {
                        homeOverlay.setStartNavVisible(false);
                        return;
                    }
                    return;
                }
                NavDestination navDestination = MainActivity.access$getCurrentDestination$p(self);
                String id = order.getId();
                if (navDestination == null || !id.equals(navDestination.getSid())) {
                    MainActivity.access$setCurrentDestination$p(self, nav053DestinationFor(self, order, "render-next"));
                    MainActivity.access$setCurrentOrderId$p(self, id);
                    Nav053.log("start-nav restored destination=next-stop");
                }
                if (homeOverlay != null) {
                    homeOverlay.setStartNavVisible(true);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void nav053NavNext(MainActivity self, String str) {
        List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(self);
        for (int i = 0; i < list.size(); i++) {
            OrdersPage.Order order = list.get(i);
            if (!order.getDone()) {
                String id = order.getId();
                if ((str == null || !str.equals(id)) && order.getLat() != null && order.getLng() != null) {
                    MainActivity.access$setCurrentOrderId$p(self, order.getId());
                    NavDestination nav053DestinationFor = nav053DestinationFor(self, order, "nav-next");
                    NavSession navSession = MainActivity.access$getNavSession$p(self);
                    if (navSession != null) {
                        navSession.sayNextOrder();
                    }
                    startNavigationTo(self, nav053DestinationFor);
                    MainActivity.access$renderMapSheet(self);
                    Nav053.log("navNext moved to next order like 498");
                    return;
                }
            }
        }
        NavSession navSession2 = MainActivity.access$getNavSession$p(self);
        if (navSession2 != null) {
            navSession2.stop();
        }
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
        if (homeOverlay != null) {
            homeOverlay.setNavMode(false);
        }
        Toast.makeText(self, "اكتملت كل طلبات اليوم 👏", 1).show();
    }

    public static void nav053Restore(MainActivity self) {
        try {
            if (Nav053.navRunning) {
                Nav053.log("snapshot adopt: session already running");
                return;
            }
            JSONObject snapshotJson = Nav053.snapshotJson(self);
            if (snapshotJson != null) {
                String optString = snapshotJson.optString("sid");
                if (optString.length() != 0) {
                    NavDestination navDestination = MainActivity.access$getCurrentDestination$p(self);
                    if (navDestination != null && optString.equals(navDestination.getSid())) {
                        Nav053.log("snapshot adopt: destination already set");
                        return;
                    }
                    List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(self);
                    for (int i = 0; i < list.size(); i++) {
                        OrdersPage.Order order = list.get(i);
                        if (optString.equals(order.getId())) {
                            if (order.getDone() || order.getLat() == null) {
                                return;
                            }
                            MainActivity.access$setCurrentOrderId$p(self, optString);
                            startNavigationTo(self, nav053DestinationFor(self, order, "snapshot-restore"));
                            Nav053.log("snapshot restore restarted navigation");
                            return;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void nav053SetDestFrom(MainActivity self, NavDestination navDestination) {
        try {
            String sid = navDestination.getSid();
            String name = navDestination.getName();
            double lat = navDestination.getLat();
            double lng = navDestination.getLng();
            String str = null;
            String str2 = null;
            List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(self);
            int i = 0;
            while (true) {
                if (i >= list.size()) {
                    break;
                }
                OrdersPage.Order order = list.get(i);
                if (sid.equals(order.getId())) {
                    str = order.getAddress();
                    str2 = order.getBuilding();
                    break;
                }
                i++;
            }
            Nav053.setDest(sid, name, lat, lng, str, str2);
        } catch (Throwable unused) {
        }
    }

    public static void nav053ShiftChanged(MainActivity self, String str) {
        try {
            String str2 = MainActivity.access$getOpenShiftId$p(self);
            boolean z = Nav053.navRunning;
            if (str2 == null) {
                if (!z || str == null) {
                    return;
                }
            } else if (str != null && str2.equals(str)) {
                return;
            }
            NavDestination navDestination = MainActivity.access$getCurrentDestination$p(self);
            if (z || navDestination != null) {
                Nav053.log("nav-stale-clear reason=shift-closed-or-changed");
                MainActivity.access$setCurrentDestination$p(self, null);
                MainActivity.access$setCurrentOrderId$p(self, null);
                Nav053.street = null;
                NavSession navSession = MainActivity.access$getNavSession$p(self);
                if (navSession != null) {
                    navSession.stop();
                }
                HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
                if (homeOverlay != null) {
                    homeOverlay.setNavMode(false);
                    homeOverlay.setStartNavVisible(false);
                }
                Nav053.clearSnapshot(self);
            }
        } catch (Throwable unused) {
        }
    }

    public static void nav053StampOthers(MainActivity self, LocationSource.Fix fix) {
        List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(self);
        String str = MainActivity.access$getCurrentOrderId$p(self);
        HashMap<String, Long> hashMap = MainActivity.access$getArrivalCandidates$p(self);
        for (int i = 0; i < list.size(); i++) {
            Nav053.stampOne(self, list.get(i), fix, str, hashMap, self);
        }
    }

    public static void nav053StartButton(MainActivity self) {
        NavDestination navDestination = MainActivity.access$getCurrentDestination$p(self);
        if (navDestination != null) {
            startNavigationTo(self, navDestination);
            return;
        }
        List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(self);
        for (int i = 0; i < list.size(); i++) {
            OrdersPage.Order order = list.get(i);
            if (!order.getDone() && order.getLat() != null && order.getLng() != null) {
                MainActivity.access$setCurrentOrderId$p(self, order.getId());
                startNavigationTo(self, nav053DestinationFor(self, order, "gon-first"));
                return;
            }
        }
        if (ReturnPoint.INSTANCE.load(self) != null) {
            MainActivity.access$navToRet(self);
        } else {
            Toast.makeText(self, "لا يوجد طلب تالٍ", 0).show();
        }
    }

    public static boolean nav053StopBack(MainActivity self) {
        HomeOverlay homeOverlay;
        View childAt;
        NavSession navSession;
        StringBuilder append = new StringBuilder("back navRunning=").append(Nav053.navRunning).append(" dest=").append(MainActivity.access$getCurrentDestination$p(self) != null ? 1 : 0).append(" overlayVis=");
        NavOverlay navOverlay = MainActivity.access$getNavOverlay$p(self);
        Log.i("RiderNav053", append.append(navOverlay != null ? navOverlay.getVisibility() : -1).append(" session=").append(MainActivity.access$getNavSession$p(self) != null ? 1 : 0).toString());
        if (!Nav053.navRunning && MainActivity.access$getCurrentDestination$p(self) == null && ((homeOverlay = MainActivity.access$getHome$p(self)) == null || (!homeOverlay.isNavMode() && ((navSession = MainActivity.access$getNavSession$p(self)) == null || !navSession.isRunning())))) {
            NavOverlay navOverlay2 = MainActivity.access$getNavOverlay$p(self);
            if (navOverlay2 == null) {
                return false;
            }
            if (navOverlay2.getVisibility() != 0 && (navOverlay2.getChildCount() <= 0 || (childAt = navOverlay2.getChildAt(0)) == null || childAt.getVisibility() != 0)) {
                return false;
            }
        }
        NavSession navSession2 = MainActivity.access$getNavSession$p(self);
        if (navSession2 != null) {
            navSession2.stop();
        }
        Nav053.navRunning = false;
        MainActivity.access$setCurrentDestination$p(self, null);
        MainActivity.access$setCurrentOrderId$p(self, null);
        Nav053.street = null;
        Nav053.clearSnapshot(self);
        NavOverlay navOverlay3 = MainActivity.access$getNavOverlay$p(self);
        if (navOverlay3 != null) {
            navOverlay3.setVisibility(8);
        }
        HomeOverlay homeOverlay2 = MainActivity.access$getHome$p(self);
        if (homeOverlay2 != null) {
            homeOverlay2.setNavMode(false);
        }
        MainActivity.access$renderMapSheet(self);
        MapLibreMap mapLibreMap = MainActivity.access$getMapRef$p(self);
        MapView mapView = MainActivity.access$getView$p(self);
        if (mapLibreMap != null && mapView != null) {
            Nav053.endPadding(mapLibreMap, mapView);
        }
        HomeOverlay homeOverlay3 = MainActivity.access$getHome$p(self);
        if (homeOverlay3 != null) {
            homeOverlay3.toastEndNav("تم إنهاء الملاحة");
            return true;
        }
        Toast.makeText(self, "تم إنهاء الملاحة", 0).show();
        return true;
    }

}
