package dev.togo.rider.source18419;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import dev.togo.rider.offlinemap.routing.LatLng;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18430: نقل وحدة SpeedModel كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر (بما فيه حساب roadFresh كما هو في smali حرفيًا).
 * 18445: SpeedModel في smali بقى غلاف يرث SpeedModelView، والدوال
 * الستاتيك الـ12 بقت declared-synchronized هنا بنفس التوقيع؛ القفل
 * بقى على SpeedModelView.class بدل SpeedModel.class (مفيش أي
 * monitor خارجي على SpeedModel.class في الشجرة، وكل الدخول من نفس
 * الدوال فالاستبعاد المتبادل زي ما هو).
 */
public class SpeedModelView {
    private static double anchorLat;
    private static double anchorLng;
    private static boolean anchorSet;
    private static long anchorT;
    private static HashMap cells = new HashMap();
    private static String cellsFor;
    private static Context ctx;
    private static long effAt;
    private static String effKey;
    private static String effSrc = "unavailable";
    private static double effV = Double.NaN;
    private static long fleetAt;
    private static double fleetV = Double.NaN;
    private static double lastLat;
    private static double lastLng;
    private static boolean lastSet;
    private static long lastT;
    private static double[][] matrixDist;
    private static List matrixPoints;
    private static double prevRemaining;
    private static long prevRemainingAt;
    private static boolean prevRemainingSet;
    private static double rdpD;
    private static boolean rdpSet;
    private static long rdpT;
    private static HashMap roadCache = new HashMap();
    private static double stopRun;
    private static String uid;

    public static synchronized void applyState(JSONObject state) {
        if (state == null) return;
        try {
            double v = fleetFrom(state);
            if (!Double.isFinite(v)) {
                v = fleetFrom(state.optJSONObject("result"));
                if (!Double.isFinite(v)) {
                    v = fleetFrom(state.optJSONObject("work_permission"));
                    if (!Double.isFinite(v)) return;
                }
            }
            fleetV = v;
            long at = System.currentTimeMillis();
            fleetAt = at;
            effKey = "";
            SharedPreferences prefs = prefs();
            if (prefs != null) {
                JSONObject saved = new JSONObject();
                saved.put("v", Double.valueOf(v));
                saved.put("at", Long.valueOf(at));
                prefs.edit().putString("togo_fleet_mps", saved.toString()).apply();
            }
            Log.i("SpeedModel", "fleet mps=" + v);
        } catch (Exception e) {
        }
    }

    private static void cellAdd(double lat, double lng, double dist,
                                double moveSec, double stopSec) {
        try {
            if (!Double.isFinite(lat) || !Double.isFinite(lng)) return;
            cellLoad();
            String key = cellKey(lat, lng);
            double[] cell = (double[]) cells.get(key);
            if (cell == null) {
                cell = new double[5];
                cells.put(key, cell);
            }
            cell[0] += 1.0;
            if (dist > 0) {
                cell[1] += dist;
                cell[2] += moveSec;
            } else {
                cell[3] = Math.min(cell[2] * 2.0,
                    Math.max(0, cell[3] + stopSec));
            }
            cell[4] = (double) System.currentTimeMillis();
            cellSave();
        } catch (Exception e) {
        }
    }

    private static String cellKey(double lat, double lng) {
        long a = (long) Math.floor(lat / 0.01);
        long b = (long) Math.floor(lng / 0.01);
        return a + "_" + b;
    }

    private static void cellLoad() {
        String key = storeKey();
        if (key.equals(cellsFor)) return;
        cellsFor = key;
        cells.clear();
        anchorSet = false;
        effKey = "";
        effAt = 0;
        SharedPreferences prefs = prefs();
        if (prefs == null) return;
        try {
            String saved = prefs.getString(key, null);
            if (saved == null) {
                saved = prefs.getString("togo_cells", null);
                if (saved == null) return;
                prefs.edit().putString(key, saved).remove("togo_cells").apply();
            }
            JSONObject root = new JSONObject(saved);
            Iterator keys = root.keys();
            while (keys.hasNext()) {
                String cellKey = (String) keys.next();
                JSONObject cell = root.optJSONObject(cellKey);
                if (cell == null) continue;
                double[] values = new double[5];
                values[0] = cell.optDouble("n");
                values[1] = cell.optDouble("d");
                values[2] = cell.optDouble("m");
                values[3] = cell.optDouble("s");
                values[4] = cell.optDouble("at");
                cells.put(cellKey, values);
            }
        } catch (Exception e) {
        }
    }

    private static void cellSave() {
        try {
            SharedPreferences prefs = prefs();
            if (prefs == null) return;
            while (cells.size() > 600) {
                String oldestKey = null;
                double oldestAt = Double.MAX_VALUE;
                Iterator keys = cells.keySet().iterator();
                while (keys.hasNext()) {
                    String key = (String) keys.next();
                    double[] cell = (double[]) cells.get(key);
                    double at = cell[4];
                    if (at < oldestAt) {
                        oldestAt = at;
                        oldestKey = key;
                    }
                }
                if (oldestKey == null) break;
                cells.remove(oldestKey);
            }
            JSONObject root = new JSONObject();
            Iterator keys = cells.keySet().iterator();
            while (keys.hasNext()) {
                String key = (String) keys.next();
                double[] cell = (double[]) cells.get(key);
                JSONObject saved = new JSONObject();
                saved.put("n", Double.valueOf(cell[0]));
                saved.put("d", Double.valueOf(cell[1]));
                saved.put("m", Double.valueOf(cell[2]));
                saved.put("s", Double.valueOf(cell[3]));
                saved.put("at", Double.valueOf(cell[4]));
                root.put(key, saved);
            }
            prefs.edit().putString(storeKey(), root.toString()).apply();
        } catch (Exception e) {
        }
    }

    public static synchronized double effSec(double meters) {
        if (Double.isFinite(meters) && meters >= 0) {
            double v = effV();
            if (Double.isFinite(v)) return meters / v;
        }
        return Double.NaN;
    }

    private static double effV() {
        try {
            cellLoad();
            String key = "";
            if (lastSet) key = cellKey(lastLat, lastLng);
            long now = System.currentTimeMillis();
            if (key.equals(effKey) && now - effAt < 5000 && key.length() > 0) {
                return effV;
            }
            double[] totals = new double[3];
            Iterator values = cells.values().iterator();
            while (values.hasNext()) {
                double[] cell = (double[]) values.next();
                if (cell == null) continue;
                totals[0] += cell[0];
                totals[1] += cell[1];
                totals[2] += cell[2];
            }
            double v = fleetSpeed();
            String src;
            if (Double.isFinite(v)) {
                src = "fleet_seed";
            } else {
                v = learnedV(totals[0], totals[1], totals[2]);
                src = effSrc;
            }
            if (Double.isFinite(v)) {
                v = Math.max(4.0, Math.min(9.0, v));
            } else {
                v = 5.5;
                src = "default";
            }
            effV = v;
            effSrc = src;
            effAt = System.currentTimeMillis();
            if (lastSet) effKey = cellKey(lastLat, lastLng);
            Log.i("SpeedModel", "eff v=" + v + " src=" + effSrc);
            return v;
        } catch (Exception e) {
            effSrc = "default";
            effV = 5.5;
            return 5.5;
        }
    }

    public static synchronized void feedFix(double lat, double lng, float accuracy,
                               float speed, long time) {
        try {
            lastT = time;
            if (!Double.isFinite(lat) || !Double.isFinite(lng)) return;
            lastLat = lat;
            lastLng = lng;
            lastSet = true;
            if (!anchorSet) {
                anchorLat = lat;
                anchorLng = lng;
                anchorT = lastT;
                anchorSet = true;
                return;
            }
            double dt = (double) (lastT - anchorT) / 100.0;
            if (dt < 10.0) return;
            if (dt <= 0) return;
            if (dt > 120.0 || (Float.isFinite(accuracy) && accuracy > 50.0f)) {
                anchorLat = lat;
                anchorLng = lng;
                anchorT = lastT;
                stopRun = 0;
                return;
            }
            if (rdpSet && Math.abs(rdpT - System.currentTimeMillis()) <= 1500) {
                if (rdpD >= 25.0) {
                    cellAdd(anchorLat, anchorLng, rdpD, dt, 0);
                    stopRun = 0;
                } else if (rdpD > 0) {
                    return;
                } else {
                    stopRun += dt;
                    if (stopRun <= 900.0) {
                        cellAdd(anchorLat, anchorLng, 0, 0, dt);
                    }
                }
            } else if (Float.isFinite(speed) && speed < 0.5f) {
                stopRun += dt;
                if (stopRun <= 900.0) {
                    cellAdd(anchorLat, anchorLng, 0, 0, dt);
                }
            }
            rdpD = 0;
            rdpSet = false;
            anchorLat = lat;
            anchorLng = lng;
            anchorT = lastT;
        } catch (Exception e) {
        }
    }

    private static double fleetFrom(JSONObject state) {
        double v = Double.NaN;
        if (state == null) return v;
        try {
            double found = state.optDouble("fleetSpeedMps");
            if (Double.isFinite(found) && found > 0) return found;
            found = state.optDouble("fleet_speed_mps");
            if (Double.isFinite(found) && found > 0) return found;
            JSONObject fleet = state.optJSONObject("fleet");
            if (fleet == null) return v;
            found = fleet.optDouble("speed_mps");
            if (Double.isFinite(found) && found > 0) return found;
        } catch (Exception e) {
        }
        return v;
    }

    private static double fleetSpeed() {
        double v = fleetV;
        if (Double.isFinite(v) && v > 0
                && System.currentTimeMillis() - fleetAt < 2592000000L) {
            return v;
        }
        return Double.NaN;
    }

    public static synchronized void init(Context context, String userId) {
        if (context == null) return;
        try {
            Context app = context.getApplicationContext();
            if (app != null) context = app;
            ctx = context;
            if (userId != null && userId.length() > 0) uid = userId;
            SharedPreferences prefs = prefs();
            if (prefs != null) {
                String saved = prefs.getString("togo_fleet_mps", null);
                if (saved != null) {
                    JSONObject fleet = new JSONObject(saved);
                    double v = fleet.optDouble("v");
                    if (v > 0) {
                        fleetV = v;
                        fleetAt = fleet.optLong("at");
                    }
                }
            }
            cellLoad();
        } catch (Exception e) {
        }
    }

    private static double learnedV(double totalN, double totalD, double totalM) {
        if (lastSet) {
            String key = cellKey(lastLat, lastLng);
            int split = key.indexOf('_');
            if (split >= 0) {
                long centerA = Long.parseLong(key.substring(0, split));
                long centerB = Long.parseLong(key.substring(split + 1));
                double[] sums = new double[6];
                Iterator keys = cells.keySet().iterator();
                while (keys.hasNext()) {
                    String cellKey = (String) keys.next();
                    int cellSplit = cellKey.indexOf('_');
                    if (cellSplit < 0) continue;
                    long a = Long.parseLong(cellKey.substring(0, cellSplit));
                    long b = Long.parseLong(cellKey.substring(cellSplit + 1));
                    double[] cell = (double[]) cells.get(cellKey);
                    if (cell == null) continue;
                    if (a == centerA && b == centerB) {
                        sums[0] += cell[0];
                        sums[1] += cell[1];
                        sums[2] += cell[2];
                    }
                    if (Math.abs(a - centerA) > 1) continue;
                    if (Math.abs(b - centerB) > 1) continue;
                    sums[3] += cell[0];
                    sums[4] += cell[1];
                    sums[5] += cell[2];
                }
                if (sums[1] > 0 && sums[2] >= 60.0 && sums[0] >= 3.0) {
                    effSrc = "area_learned";
                    return sums[1] / sums[2];
                }
                if (sums[4] > 0 && sums[5] >= 120.0 && sums[3] >= 6.0) {
                    effSrc = "nearby_learned";
                    return sums[4] / sums[5];
                }
            }
        }
        if (totalD > 0 && totalM >= 240.0 && totalN >= 10.0) {
            effSrc = "phone_learned";
            return totalD / totalM;
        }
        return Double.NaN;
    }

    private static int matrixIndex(double lat, double lng) {
        if (matrixPoints != null) {
            int size = matrixPoints.size();
            for (int i = 0; i < size; i++) {
                LatLng point = (LatLng) matrixPoints.get(i);
                if (Math.abs(point.getLat() - lat) > 1.0E-7) continue;
                if (Math.abs(point.getLng() - lng) > 1.0E-7) continue;
                return i;
            }
        }
        return -1;
    }

    private static SharedPreferences prefs() {
        if (ctx != null) return ctx.getSharedPreferences("togo_speed_model", 0);
        return null;
    }

    public static synchronized double roadBetween(double lat1, double lng1,
                                     double lat2, double lng2) {
        double v = Double.NaN;
        int from = matrixIndex(lat1, lng1);
        if (from >= 0) {
            int to = matrixIndex(lat2, lng2);
            if (to >= 0 && matrixDist != null) {
                v = matrixDist[from][to];
                if (!Double.isFinite(v)) v = Double.NaN;
            }
        }
        return v;
    }

    private static boolean roadFresh(double[] entry) {
        if ((double) System.currentTimeMillis() - entry[1] <= 120000.0) {
            return true;
        }
        if (lastSet) {
            double dy = (lastLat - entry[2]) * 111320.0;
            double dx = lastLng - entry[3];
            dx *= dx;
            dx *= Math.cos(lastLat * 0.017453292519943295);
            double dist = Math.sqrt(dy * dy + dx * dx);
            if (dist <= 150.0) return true;
        }
        return false;
    }

    public static synchronized double roadMeters(String key) {
        double v = Double.NaN;
        if (key != null) {
            double[] entry = (double[]) roadCache.get(key);
            if (entry != null && roadFresh(entry)) v = entry[0];
        }
        return v;
    }

    public static synchronized double roadMetersByPin(double lat, double lng) {
        double v = Double.NaN;
        Iterator values = roadCache.values().iterator();
        while (values.hasNext()) {
            double[] entry = (double[]) values.next();
            if (Math.abs(entry[4] - lat) > 1.0E-7) continue;
            if (Math.abs(entry[5] - lng) > 1.0E-7) continue;
            if (!roadFresh(entry)) continue;
            v = entry[0];
            break;
        }
        return v;
    }

    public static synchronized void setMatrix(List points, JSONArray distances) {
        if (points == null || distances == null) return;
        try {
            int size = points.size();
            if (size != distances.length()) return;
            double[][] matrix = new double[size][];
            for (int i = 0; i < size; i++) {
                JSONArray row = distances.optJSONArray(i);
                if (row == null) return;
                double[] values = new double[size];
                for (int j = 0; j < size; j++) values[j] = row.optDouble(j);
                matrix[i] = values;
            }
            matrixPoints = points;
            matrixDist = matrix;
        } catch (Exception e) {
        }
    }

    public static synchronized void setRoadMeters(String key, double meters,
                                     double pinLat, double pinLng) {
        if (key == null || !Double.isFinite(meters) || meters < 0) return;
        double[] entry = new double[6];
        entry[0] = meters;
        entry[1] = (double) System.currentTimeMillis();
        entry[2] = lastLat;
        entry[3] = lastLng;
        entry[4] = pinLat;
        entry[5] = pinLng;
        roadCache.put(key, entry);
    }

    public static synchronized void setRoadMetersByPin(double meters,
                                          double pinLat, double pinLng) {
        setRoadMeters("pin:" + pinLat + ',' + pinLng, meters, pinLat, pinLng);
    }

    public static synchronized void setRoadProgress(double meters, long at) {
        if (!Double.isFinite(meters) || meters < 0) return;
        rdpD = meters;
        rdpT = at;
        rdpSet = true;
    }

    public static synchronized void setRoadRemaining(double remaining) {
        if (!Double.isFinite(remaining)) return;
        long now = System.currentTimeMillis();
        if (prevRemainingSet) {
            double moved = prevRemaining - remaining;
            double allowed = (double) (now - prevRemainingAt) / 100.0 * 9.0 + 30.0;
            if (moved >= 0 && moved <= allowed) {
                if (rdpSet) moved += rdpD;
                rdpD = moved;
                rdpT = now;
                rdpSet = true;
            }
        }
        prevRemaining = remaining;
        prevRemainingAt = now;
        prevRemainingSet = true;
    }

    private static String storeKey() {
        if (uid != null && uid.length() > 0) return "togo_cells_" + uid;
        return "togo_cells_anon";
    }
}
