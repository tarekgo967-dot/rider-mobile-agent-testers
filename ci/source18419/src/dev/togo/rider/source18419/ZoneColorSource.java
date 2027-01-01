package dev.togo.rider.source18419;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18447: نقل وحدة ZoneColor كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: apply/applyArray/applyOrder/inPolygon/num/pointLat/
 * pointLng/str بنفس المفاتيح والفروع (zones أو result.zones،
 * orders/rows/admin_assignments.map_order، active/polygon أو points،
 * color أو zone_color وname أو zone_name بلا كتابة فوق الموجود،
 * وابتلاع أي Exception). jadx سمّى ثابت "color" باسم
 * TypedValues.Custom.S_COLOR فأُعيد حرفيًا من smali.
 * ZoneColor في smali غلاف يرث ZoneColorSource وبيحتفظ
 * بالكونستركتور الخاص؛ apply الستاتيك موروثة.
 */
public class ZoneColorSource {
    protected ZoneColorSource() {
    }

    public static void apply(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray("zones");
                if (optJSONArray == null) {
                    JSONObject optJSONObject = jSONObject.optJSONObject("result");
                    if (optJSONObject == null) {
                        return;
                    } else {
                        optJSONArray = optJSONObject.optJSONArray("zones");
                    }
                }
                if (optJSONArray == null || optJSONArray.length() <= 0) {
                    return;
                }
                applyArray(jSONObject.optJSONArray("orders"), optJSONArray);
                applyArray(jSONObject.optJSONArray("rows"), optJSONArray);
                JSONArray optJSONArray2 = jSONObject.optJSONArray("admin_assignments");
                if (optJSONArray2 != null) {
                    int length = optJSONArray2.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i);
                        if (optJSONObject2 != null) {
                            applyOrder(optJSONObject2.optJSONObject("map_order"), optJSONArray);
                        }
                    }
                }
            } catch (Exception e) {
            }
        }
    }

    private static void applyArray(JSONArray jSONArray, JSONArray jSONArray2) throws org.json.JSONException {
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                applyOrder(jSONArray.optJSONObject(i), jSONArray2);
            }
        }
    }

    private static void applyOrder(JSONObject jSONObject, JSONArray jSONArray) throws org.json.JSONException {
        if (jSONObject == null || jSONArray == null) {
            return;
        }
        double num = num(jSONObject, "latitude");
        if (Double.isNaN(num)) {
            num = num(jSONObject, "lat");
        }
        double num2 = num(jSONObject, "longitude");
        if (Double.isNaN(num2)) {
            num2 = num(jSONObject, "lng");
        }
        if (Double.isNaN(num) || Double.isNaN(num2)) {
            return;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null && (!optJSONObject.has("active") || optJSONObject.isNull("active") || optJSONObject.optBoolean("active", true))) {
                JSONArray optJSONArray = optJSONObject.optJSONArray("polygon");
                if (optJSONArray == null) {
                    optJSONArray = optJSONObject.optJSONArray("points");
                }
                if (optJSONArray != null && optJSONArray.length() >= 3 && inPolygon(optJSONArray, num, num2)) {
                    String str = str(optJSONObject, "color");
                    if (str.length() <= 0) {
                        str = str(optJSONObject, "zone_color");
                    }
                    if (str.length() > 0 && str(jSONObject, "zone_color").length() <= 0) {
                        jSONObject.put("zone_color", str);
                    }
                    String str2 = str(optJSONObject, "name");
                    if (str2.length() <= 0) {
                        str2 = str(optJSONObject, "zone_name");
                    }
                    if (str2.length() <= 0 || str(jSONObject, "zone_name").length() > 0) {
                        return;
                    }
                    jSONObject.put("zone_name", str2);
                    return;
                }
            }
        }
    }

    private static boolean inPolygon(JSONArray jSONArray, double d, double d2) {
        int length;
        boolean z = false;
        if (jSONArray != null && (length = jSONArray.length()) >= 3) {
            int i = length - 1;
            for (int i2 = 0; i2 < length; i2++) {
                double pointLat = pointLat(jSONArray, i2);
                double pointLng = pointLng(jSONArray, i2);
                double pointLat2 = pointLat(jSONArray, i);
                double pointLng2 = pointLng(jSONArray, i);
                if (!Double.isNaN(pointLat) && !Double.isNaN(pointLng) && !Double.isNaN(pointLat2) && !Double.isNaN(pointLng2)) {
                    if ((pointLng > d2) != (pointLng2 > d2)) {
                        if (d < (((pointLat2 - pointLat) * (d2 - pointLng)) / (pointLng2 - pointLng)) + pointLat) {
                            z = !z;
                        }
                    }
                    length = jSONArray.length();
                }
                i = i2;
            }
        }
        return z;
    }

    private static double num(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str) || jSONObject.isNull(str)) {
            return Double.NaN;
        }
        return jSONObject.optDouble(str, Double.NaN);
    }

    private static double pointLat(JSONArray jSONArray, int i) {
        JSONArray optJSONArray = jSONArray.optJSONArray(i);
        if (optJSONArray != null) {
            return optJSONArray.optDouble(0, Double.NaN);
        }
        JSONObject optJSONObject = jSONArray.optJSONObject(i);
        if (optJSONObject == null) {
            return Double.NaN;
        }
        double num = num(optJSONObject, "lat");
        return Double.isNaN(num) ? num(optJSONObject, "latitude") : num;
    }

    private static double pointLng(JSONArray jSONArray, int i) {
        JSONArray optJSONArray = jSONArray.optJSONArray(i);
        if (optJSONArray != null) {
            return optJSONArray.optDouble(1, Double.NaN);
        }
        JSONObject optJSONObject = jSONArray.optJSONObject(i);
        if (optJSONObject == null) {
            return Double.NaN;
        }
        double num = num(optJSONObject, "lng");
        return Double.isNaN(num) ? num(optJSONObject, "longitude") : num;
    }

    private static String str(JSONObject jSONObject, String str) {
        String optString;
        return (jSONObject == null || !jSONObject.has(str) || jSONObject.isNull(str) || (optString = jSONObject.optString(str, "")) == null) ? "" : optString.trim();
    }
}
