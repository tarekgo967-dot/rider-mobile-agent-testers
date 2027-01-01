package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.RouteLegs;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.offlinemap.routing.LatLng;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18455: نقل OsrmTable من smali إلى سورس Java مترجم بنفس
 * التوقيعات وحقل body الستاتيك ونصوص اللوج والمهلات 7000؛
 * jadx أخطأ في حلقة plan فجعل إضافة null غير مشروطة،
 * وأُصلحت من smali (else فقط) وكذلك خطة الفراغ التي تشارك
 * قائمة واحدة بين distances وpoints. استثناءات fetch
 * المفحوصة RuntimeException بنفس مسارات الالتقاط في
 * geometry وplan (catch Exception).
 */
public class OsrmTableSource {
    public static String body;

    public OsrmTableSource() {
    }

    public static void fetch(String str) {
        try {
            System.setProperty("http.agent", "ToGoRider/1.0 (Android)");
            URLConnection openConnection = new URL(str).openConnection();
            openConnection.setConnectTimeout(7000);
            openConnection.setReadTimeout(7000);
            InputStream inputStream = openConnection.getInputStream();
            if (inputStream == null) {
                return;
            }
            BufferedReader bufferedReader =
                    new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    bufferedReader.close();
                    body = sb.toString();
                    return;
                }
                sb.append(readLine);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static String coords(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            LatLng latLng = (LatLng) it.next();
            if (z) {
                z = false;
            } else {
                sb.append(';');
            }
            sb.append(latLng.getLng());
            sb.append(',');
            sb.append(latLng.getLat());
        }
        return sb.toString();
    }

    public static List geometry(List list) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("https://router.project-osrm.org/route/v1/driving/");
            sb.append(coords(list));
            sb.append("?overview=full&geometries=geojson");
            fetch(sb.toString());
            String str = body;
            JSONArray routes;
            JSONObject route;
            JSONObject geometry;
            JSONArray coordinates;
            if (str != null
                    && (routes = new JSONObject(str).optJSONArray("routes")) != null
                    && (route = routes.optJSONObject(0)) != null
                    && (geometry = route.optJSONObject("geometry")) != null
                    && (coordinates = geometry.optJSONArray("coordinates")) != null
                    && coordinates.length() >= 2) {
                int length = coordinates.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    JSONArray point = coordinates.optJSONArray(i);
                    if (point != null) {
                        double lng = point.optDouble(0);
                        double lat = point.optDouble(1);
                        if (Double.isFinite(lng) && Double.isFinite(lat)) {
                            arrayList.add(new LatLng(lat, lng));
                        }
                    }
                }
                if (arrayList.size() >= 2) {
                    Log.i("RiderOsrmTable", "geometry points=" + arrayList.size());
                    return arrayList;
                }
            }
        } catch (Exception e) {
            Log.w("RiderOsrmTable", "geometry failed", e);
        }
        return new ArrayList();
    }

    public static final RouteLegs.Plan plan(List points) {
        Intrinsics.checkNotNullParameter(points, "points");
        int size = points.size();
        Log.i("RiderOsrmTable", "table in size=" + size);
        if (size >= 2) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("https://router.project-osrm.org/table/v1/driving/");
                sb.append(coords(points));
                sb.append("?annotations=distance");
                fetch(sb.toString());
                String str = body;
                JSONArray distances;
                if (str != null && (distances =
                        new JSONObject(str).optJSONArray("distances")) != null) {
                    SpeedModel.setMatrix(points, distances);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < size - 1; i++) {
                        JSONArray row = distances.optJSONArray(i);
                        double value = row != null
                                ? row.optDouble(i + 1) : Double.NaN;
                        if (row != null && Double.isFinite(value)) {
                            arrayList.add(Double.valueOf(value));
                            arrayList2.add(
                                    Double.valueOf(SpeedModel.effSec(value)));
                        } else {
                            arrayList.add(null);
                            arrayList2.add(null);
                        }
                    }
                    return new RouteLegs.Plan(
                            arrayList, arrayList2, geometry(points));
                }
            } catch (Exception e) {
                Log.i("OsrmCatch", "caught");
                Log.w("RiderOsrmTable", "table failed", e);
            }
        }
        Log.i("OsrmFail", "fail-path");
        Log.i("RiderOsrmTable", "table empty");
        ArrayList arrayList3 = new ArrayList();
        return new RouteLegs.Plan(arrayList3, new ArrayList(), arrayList3);
    }
}
