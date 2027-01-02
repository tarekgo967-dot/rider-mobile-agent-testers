package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda48;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import dev.togo.rider.offlinemap.ArrivalStamp;
import dev.togo.rider.offlinemap.EtaFmt;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda48;
import dev.togo.rider.offlinemap.NavBgService;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.offlinemap.UiPatch;
import dev.togo.rider.offlinemap.WriteKey;
import dev.togo.rider.offlinemap.routing.BrouterEngine;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.OsrmEngine;
import dev.togo.rider.offlinemap.routing.RouteStep;
import dev.togo.rider.offlinemap.routing.TurnSide;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.maplibre.android.maps.MapLibreMap;

/**
 * 18452: نقل Nav053 كاملة (ملف واحد 32 method) من smali إلى سورس
 * Java مترجم (jadx exit 0 متقاطعًا مع smali tree151). تصحيحات
 * jadx من smali: الثابت -1.0 (jadx عرضه -4.0 والبتات 0xbff0 هي
 * -1.0)، altDue حرفيًا > -25536 كما في smali، norm أُعيدت من
 * smali (jadx أفسد فروعها)، mergeGateSteps: ARRIVE غير الأخير
 * يُستبدل بـSTRAIGHT ولا يُضاف الأصل وDEPART غير الأول يُحذف
 * (jadx أضاف الأصل دائمًا)، installClick يزيل من الخريطة الجديدة
 * p0 حرفيًا كما في smali، "[]" و5000 و"approximate_address"
 * حرفية. الحقول الستاتيك كلها هنا والغلاف Nav053 يرثها بنفس
 * التوقيعات؛ صادر غير منقول بتوقيعات حرفية: MainActivity
 * وUiPatch.fitStops وWriteKey وEtaFmt وNavBgService.
 * ملحوظة باكدج: السورس في dev.togo.rider.source18419.
 */
public class Nav053Source {
    public static boolean altBusy;
    public static boolean arrowGl101;
    private static boolean battAsked;
    private static MapLibreMap.OnMapClickListener clickListener;
    private static MapLibreMap clickMap;
    public static double destLat;
    public static double destLng;
    public static String destName;
    public static String destSid;
    public static boolean followActive;
    public static boolean gateActive;
    public static String gateKey;
    public static double gateLat;
    public static double gateLng;
    public static double heading = -1.0d;
    public static long lastAltAt;
    public static String lastDeliveredId;
    public static long lastSnapAt;
    public static boolean navOverview101;
    public static boolean navPaused101;
    public static boolean navRunning;
    public static View sheetDeliverView;
    private static String sheetEtaTxt;
    public static TextView sheetEtaView;
    public static double speed;
    public static String street;
    public static boolean uiPaused;
    public static boolean userMoved;

    protected Nav053Source() {
    }

    public static double alongNearest(String str, double d, double d2) {
        try {
            String[] split = str.split(";");
            if (split.length < 2) {
                return -1.0d;
            }
            double d3 = 0.0d;
            double d4 = Double.MAX_VALUE;
            double d5 = 0.0d;
            double d6 = 0.0d;
            double d7 = 0.0d;
            for (int i = 0; i < split.length; i++) {
                if (split[i].length() != 0) {
                    String[] split2 = split[i].split(",");
                    if (split2.length >= 2) {
                        String str2 = split2[1];
                        double parseDouble = Double.parseDouble(split2[0]);
                        double parseDouble2 = Double.parseDouble(str2);
                        if (i != 0) {
                            double d8 = d6;
                            double d9 = d7;
                            d6 = parseDouble;
                            d7 = parseDouble2;
                            d3 += haversine(parseDouble, parseDouble2, d8, d9);
                        } else {
                            d6 = parseDouble;
                            d7 = parseDouble2;
                        }
                        double haversine = haversine(d, d2, d6, d7);
                        if (haversine < d4) {
                            d4 = haversine;
                            d5 = d3;
                        }
                    }
                }
            }
            return d5;
        } catch (Throwable unused) {
            return -1.0d;
        }
    }

    public static boolean altDue() {
        return !altBusy && System.currentTimeMillis() - lastAltAt > -25536;
    }

    public static void batteryOnce(Context context) {
        if (battAsked) {
            return;
        }
        battAsked = true;
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            String packageName = context.getPackageName();
            if (powerManager.isIgnoringBatteryOptimizations(packageName)) {
                return;
            }
            Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
            intent.setData(Uri.parse("package:" + packageName));
            context.startActivity(intent);
        } catch (Throwable unused) {
        }
    }

    public static String bearingsSuffix() {
        return (gateActive || speed <= 3.0d || heading < 0.0d) ? "" : "&bearings=" + Math.round(heading) + ",60;";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static BrouterEngine.Result brouterRoute(BrouterEngine brouterEngine, LatLng latLng, LatLng latLng2) {
        if (!gateActive) {
            return BrouterEngine.route$default(brouterEngine, latLng, latLng2, 0L, 4, null);
        }
        LatLng latLng3 = new LatLng(gateLat, gateLng);
        BrouterEngine.Result route$default = BrouterEngine.route$default(brouterEngine, latLng, latLng3, 0L, 4, null);
        if (!(route$default instanceof BrouterEngine.Result.Ok)) {
            return route$default;
        }
        BrouterRoute route = ((BrouterEngine.Result.Ok) route$default).getRoute();
        BrouterEngine.Result route$default2 = BrouterEngine.route$default(brouterEngine, latLng3, latLng2, 0L, 4, null);
        return route$default2 instanceof BrouterEngine.Result.Ok ? new BrouterEngine.Result.Ok(mergeRoutes(route, ((BrouterEngine.Result.Ok) route$default2).getRoute())) : route$default2;
    }

    public static void clearSnapshot(Context context) {
        try {
            context.getSharedPreferences("rider-return", 0).edit().remove("nav_snapshot").apply();
        } catch (Throwable unused) {
        }
    }

    private static double[] clusterPick(JSONArray jSONArray, String str, double d, double d2) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null && str.equals(optJSONObject.optString("k"))) {
                double optDouble = optJSONObject.optDouble("lat");
                double optDouble2 = optJSONObject.optDouble("lng");
                double[] dArr = null;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    double[] dArr2 = (double[]) arrayList.get(i2);
                    dArr = null;
                    if (haversine(optDouble, optDouble2, dArr2[0], dArr2[1]) <= 120.0d) {
                        dArr = dArr2;
                        break;
                    }
                    i2++;
                }
                if (dArr == null) {
                    dArr = new double[]{optDouble, optDouble2, 0.0d};
                    arrayList.add(dArr);
                }
                dArr[2] = dArr[2] + 1.0d;
            }
        }
        double[] dArr3 = null;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            double[] dArr4 = (double[]) arrayList.get(i3);
            if (dArr4[2] >= 2.0d && haversine(dArr4[0], dArr4[1], d, d2) <= 900.0d && (dArr3 == null || dArr4[2] > dArr3[2])) {
                dArr3 = dArr4;
            }
        }
        return dArr3;
    }

    public static void endPadding(MapLibreMap mapLibreMap, View view) {
        try {
            mapLibreMap.setPadding(0, 0, 0, (int) (view.getHeight() * 0.3f));
        } catch (Throwable unused) {
        }
    }

    public static String gatePart() {
        return gateActive ? new StringBuilder().append(gateLng).append(',').append(gateLat).append(';').toString() : "";
    }

    public static double haversine(double d, double d2, double d3, double d4) {
        double sin = Math.sin(((d3 - d) * 0.017453292519943295d) / 2.0d);
        double sin2 = Math.sin(((d4 - d2) * 0.017453292519943295d) / 2.0d);
        return Math.asin(Math.sqrt((sin * sin) + (sin2 * sin2 * Math.cos(d * 0.017453292519943295d) * Math.cos(d3 * 0.017453292519943295d)))) * 6462.125d;
    }

    public static void installClick(MapLibreMap mapLibreMap, MapLibreMap.OnMapClickListener onMapClickListener) {
        if (clickMap != null && clickListener != null) {
            MapLibreMap mapLibreMap2 = clickMap;
            MapLibreMap.OnMapClickListener onMapClickListener2 = clickListener;
            mapLibreMap.removeOnMapClickListener(clickListener);
        }
        mapLibreMap.addOnMapClickListener(onMapClickListener);
        clickMap = mapLibreMap;
        clickListener = onMapClickListener;
    }

    public static void keepScreen(View view, boolean z) {
        if (view != null) {
            view.setKeepScreenOn(z);
        }
    }

    public static void learnGate(Context context, OrdersPage.Order order, double d, double d2) {
        if (order != null) {
            try {
                String norm = norm(order.getAddress());
                if (norm.length() == 0) {
                    String norm2 = norm(order.getBuilding());
                    if (norm2.length() == 0) {
                        return;
                    } else {
                        norm = "bld:" + norm2;
                    }
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences("rider-return", 0);
                JSONArray jSONArray = new JSONArray(sharedPreferences.getString("togo_gates", "[]"));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("k", norm);
                jSONObject.put("lat", d);
                jSONObject.put("lng", d2);
                String building = order.getBuilding();
                if (building == null) {
                    building = "";
                }
                jSONObject.put("b", building);
                jSONArray.put(jSONObject);
                while (jSONArray.length() > 240) {
                    jSONArray.remove(0);
                }
                sharedPreferences.edit().putString("togo_gates", jSONArray.toString()).apply();
                log("gate-learn vote saved");
            } catch (Throwable unused) {
            }
        }
    }

    public static void log(String str) {
        Log.i("RiderNav053", str);
    }

    public static void maybeFit(MapLibreMap mapLibreMap, List list) {
        if (navRunning || userMoved || followActive) {
            log("fit-stops skipped nav/userMoved/follow like 498");
        } else {
            UiPatch.fitStops(mapLibreMap, list);
        }
    }

    public static BrouterRoute mergeGateSteps(BrouterRoute brouterRoute) {
        List steps = brouterRoute.getSteps();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < steps.size()) {
            RouteStep routeStep = (RouteStep) steps.get(i);
            ManeuverType type = routeStep.getManeuver().getType();
            if (type == ManeuverType.ARRIVE) {
                if (i != steps.size() - 1) {
                    int i2 = i + 1;
                    double d = 0.0d;
                    if (i2 < steps.size()) {
                        RouteStep routeStep2 = (RouteStep) steps.get(i2);
                        if (routeStep2.getManeuver().getType() == ManeuverType.DEPART) {
                            d = routeStep2.getDistanceMeters();
                            i++;
                        }
                    }
                    arrayList.add(new RouteStep(routeStep.getStartMeters(), routeStep.getDistanceMeters() + d, routeStep.getDurationSeconds(), new Maneuver(ManeuverType.STRAIGHT, TurnSide.NONE, null, "")));
                } else {
                    arrayList.add(routeStep);
                }
            } else if (!(type == ManeuverType.DEPART && i != 0)) {
                arrayList.add(routeStep);
            }
            i++;
        }
        return new BrouterRoute(brouterRoute.getPoints(), brouterRoute.getCumulativeMeters(), brouterRoute.getSeconds(), arrayList, brouterRoute.getTotalMeters(), brouterRoute.getTotalSeconds(), brouterRoute.getStepSource());
    }

    public static BrouterRoute mergeRoutes(BrouterRoute brouterRoute, BrouterRoute brouterRoute2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(brouterRoute.getPoints());
        List points = brouterRoute2.getPoints();
        for (int i = 1; i < points.size(); i++) {
            arrayList.add(points.get(i));
        }
        int size = arrayList.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        double d = 0.0d;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i2 != 0) {
                LatLng latLng = (LatLng) arrayList.get(i2 - 1);
                LatLng latLng2 = (LatLng) arrayList.get(i2);
                d += haversine(latLng.getLat(), latLng.getLng(), latLng2.getLat(), latLng2.getLng());
            }
            dArr[i2] = d;
            dArr2[i2] = 0.0d;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(brouterRoute.getSteps());
        double totalMeters = brouterRoute.getTotalMeters();
        List steps = brouterRoute2.getSteps();
        for (int i3 = 0; i3 < steps.size(); i3++) {
            RouteStep routeStep = (RouteStep) steps.get(i3);
            arrayList2.add(new RouteStep(routeStep.getStartMeters() + totalMeters, routeStep.getDistanceMeters(), routeStep.getDurationSeconds(), routeStep.getManeuver()));
        }
        return mergeGateSteps(new BrouterRoute(arrayList, dArr, dArr2, arrayList2, d, brouterRoute.getTotalSeconds() + brouterRoute2.getTotalSeconds(), brouterRoute.getStepSource()));
    }

    public static String norm(String str) {
        if (str == null) {
            return "";
        }
        String lowerCase = str.toLowerCase();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lowerCase.length(); i++) {
            char charAt = lowerCase.charAt(i);
            if ((charAt >= 1611 && charAt <= 1618) || charAt == 1600) {
                charAt = ' ';
            } else if (charAt == 1571 || charAt == 1573 || charAt == 1570) {
                charAt = 1575;
            } else if (charAt == 1609) {
                charAt = 1610;
            } else if (charAt == 1577) {
                charAt = 1607;
            } else if (!Character.isLetterOrDigit(charAt)) {
                charAt = ' ';
            }
            sb.append(charAt);
        }
        return sb.toString().replaceAll("\\s+", " ").trim();
    }

    public static boolean prepareGate(Context context, double d, double d2, double d3, double d4) {
        double[] clusterPick;
        gateActive = false;
        try {
            if (gateKey == null || (clusterPick = clusterPick(new JSONArray(context.getSharedPreferences("rider-return", 0).getString("togo_gates", "[]")), gateKey, d3, d4)) == null) {
                return false;
            }
            double d5 = clusterPick[0];
            double d6 = clusterPick[1];
            double roadMeters = roadMeters(d, d2, d3, d4);
            double roadMeters2 = roadMeters(d, d2, d5, d6);
            if (roadMeters < 0.0d || roadMeters2 < 0.0d || roadMeters <= 150.0d || roadMeters <= roadMeters2 + 30.0d) {
                return false;
            }
            gateLat = d5;
            gateLng = d6;
            gateActive = true;
            log("gate waypoint active");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void registerSheetViews(TextView textView, View view) {
        sheetEtaView = textView;
        sheetDeliverView = view;
        sheetEtaTxt = null;
    }

    private static double roadMeters(double d, double d2, double d3, double d4) {
        double d5 = speed;
        speed = 0.0d;
        OsrmEngine.Outcome route = new OsrmEngine().route(new LatLng(d, d2), new LatLng(d3, d4));
        speed = d5;
        if (route instanceof OsrmEngine.Outcome.Ok) {
            return ((OsrmEngine.Outcome.Ok) route).getPrimary().getTotalMeters();
        }
        return -1.0d;
    }

    public static void setDest(String str, String str2, double d, double d2, String str3, String str4) {
        destSid = str;
        destName = str2;
        destLat = d;
        destLng = d2;
        String norm = norm(str3);
        if (norm.length() != 0) {
            gateKey = norm;
            return;
        }
        String norm2 = norm(str4);
        if (norm2.length() != 0) {
            gateKey = "bld:" + norm2;
        } else {
            gateKey = null;
        }
    }

    public static void setFix(float f, Float f2) {
        speed = f;
        if (f2 != null) {
            heading = f2.floatValue();
        } else {
            heading = -1.0d;
        }
    }

    public static void setFixD(double d, Double d2) {
        float f = (float) d;
        if (d2 != null) {
            setFix(f, Float.valueOf(d2.floatValue()));
        } else {
            setFix(f, null);
        }
    }

    public static void snapshot(Context context, BrouterRoute brouterRoute, boolean z, boolean z2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - lastSnapAt <= 5000L) {
            return;
        }
        lastSnapAt = currentTimeMillis;
        try {
            JSONObject jSONObject = new JSONObject();
            Object obj = destSid;
            if (obj == null) {
                obj = "";
            }
            jSONObject.put("sid", obj);
            Object obj2 = destName;
            if (obj2 == null) {
                obj2 = "";
            }
            jSONObject.put("name", obj2);
            jSONObject.put("lat", destLat);
            jSONObject.put("lng", destLng);
            jSONObject.put("muted", z);
            jSONObject.put("arrived", z2);
            jSONObject.put("at", System.currentTimeMillis());
            JSONArray jSONArray = new JSONArray();
            if (brouterRoute != null) {
                List steps = brouterRoute.getSteps();
                for (int i = 0; i < steps.size(); i++) {
                    RouteStep routeStep = (RouteStep) steps.get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("start", routeStep.getStartMeters());
                    jSONObject2.put("dist", routeStep.getDistanceMeters());
                    Maneuver maneuver = routeStep.getManeuver();
                    jSONObject2.put("type", maneuver.getType().name());
                    jSONObject2.put("side", maneuver.getSide().name());
                    String roadName = maneuver.getRoadName();
                    if (roadName == null) {
                        roadName = "";
                    }
                    jSONObject2.put("road", roadName);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("steps", jSONArray);
            StringBuilder sb = new StringBuilder();
            if (brouterRoute != null) {
                List points = brouterRoute.getPoints();
                for (int i2 = 0; i2 < points.size() && i2 < 2000; i2++) {
                    LatLng latLng = (LatLng) points.get(i2);
                    sb.append(latLng.getLat());
                    sb.append(',');
                    sb.append(latLng.getLng());
                    sb.append(';');
                }
            }
            jSONObject.put("points", sb.toString());
            context.getSharedPreferences("rider-return", 0).edit().putString("nav_snapshot", jSONObject.toString()).apply();
        } catch (Throwable unused) {
        }
    }

    public static JSONObject snapshotJson(Context context) {
        try {
            String string = context.getSharedPreferences("rider-return", 0).getString("nav_snapshot", null);
            if (string == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(string);
            if (System.currentTimeMillis() - jSONObject.optLong("at") <= 1800000) {
                return jSONObject;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void stampOne(Context context, OrdersPage.Order order, LocationSource.Fix fix, String str, HashMap hashMap, MainActivity mainActivity) {
        String decide;
        try {
            if (order.getDone()) {
                return;
            }
            String id = order.getId();
            if ((str == null || !str.equals(id)) && (decide = ArrivalStamp.INSTANCE.decide(context, id, fix.getLat(), fix.getLng(), fix.getAccuracyMeters(), fix.getTimeMillis(), System.currentTimeMillis(), order.getLat(), order.getLng(), hashMap, "approximate_address".equals(order.getLocationSource()))) != null) {
                new Thread(new MainActivity$$ExternalSyntheticLambda48(mainActivity, id, decide, WriteKey.INSTANCE.keyFor(context, "stop_arrive", id, "at=" + decide))).start();
                log("arrival stamp for non-current active order like 498");
            }
        } catch (Throwable unused) {
        }
    }

    public static void startService(Context context) {
        if (context != null) {
            try {
                Intent intent = new Intent(context, (Class<?>) NavBgService.class);
                if (Build.VERSION.SDK_INT < 26 || context.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
                    context.startService(intent);
                } else {
                    context.startForegroundService(intent);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void stopService(Context context) {
        if (context != null) {
            try {
                context.stopService(new Intent(context, (Class<?>) NavBgService.class));
            } catch (Throwable unused) {
            }
        }
    }

    public static void updateSheetEta(double d) {
        String sheetTxt;
        try {
            if (navRunning) {
                TextView textView = sheetEtaView;
                if (textView != null && (sheetTxt = EtaFmt.sheetTxt(SpeedModel.effSec(d), d)) != null) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(13, (int) SpeedModel.effSec(d));
                    int i = calendar.get(11);
                    int i2 = calendar.get(12);
                    StringBuilder sb = new StringBuilder(sheetTxt);
                    sb.append(" · ");
                    String str = i >= 12 ? "م" : "ص";
                    int i3 = i % 12;
                    if (i3 == 0) {
                        i3 = 12;
                    }
                    sb.append(i3);
                    sb.append(":");
                    if (i2 < 10) {
                        sb.append("0");
                    }
                    sb.append(i2);
                    sb.append(" ");
                    sb.append(str);
                    String sb2 = sb.toString();
                    if (sb2.length() != 0 && !sb2.equals(sheetEtaTxt)) {
                        sheetEtaTxt = sb2;
                        textView.setText(sb2);
                    }
                }
                View view = sheetDeliverView;
                if (view == null || d > 1000.0d) {
                    return;
                }
                view.setVisibility(0);
            }
        } catch (Throwable unused) {
        }
    }
}
