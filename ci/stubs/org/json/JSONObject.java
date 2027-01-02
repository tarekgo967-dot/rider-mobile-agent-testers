package org.json;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
/** Stub تجميع واختبار فقط: الكلاس الحقيقي من أندرويد وقت التشغيل،
 * ولا يدخل classes5.dex. التوقيعات بنفس واجهة أندرويد المستخدمة. */
public class JSONObject {
    public static final Object NULL = new Object() {
        @Override public String toString() { return "null"; }
    };
    private final Map<String, Object> map = new LinkedHashMap<String, Object>();
    public JSONObject() { }
    public JSONObject(String json) throws JSONException {
        Object parsed = new JsonParser(json).parseValue();
        if (!(parsed instanceof JSONObject)) {
            throw new JSONException("Not a JSONObject");
        }
        map.putAll(((JSONObject) parsed).map);
    }
    public JSONObject(Map copyFrom) { if (copyFrom != null) map.putAll(copyFrom); }
    public JSONObject put(String name, boolean value) throws JSONException {
        map.put(name, Boolean.valueOf(value)); return this;
    }
    public JSONObject put(String name, double value) throws JSONException {
        map.put(name, Double.valueOf(value)); return this;
    }
    public JSONObject put(String name, int value) throws JSONException {
        map.put(name, Integer.valueOf(value)); return this;
    }
    public JSONObject put(String name, long value) throws JSONException {
        map.put(name, Long.valueOf(value)); return this;
    }
    public JSONObject put(String name, Object value) throws JSONException {
        if (value == null) map.remove(name); else map.put(name, value);
        return this;
    }
    public JSONObject put(String name, Collection value) throws JSONException {
        map.put(name, value == null ? null : new JSONArray(value)); return this;
    }
    public JSONObject put(String name, Map value) throws JSONException {
        map.put(name, value == null ? null : new JSONObject(value)); return this;
    }
    public JSONObject putOpt(String name, Object value) throws JSONException {
        if (value != null) map.put(name, value); return this;
    }
    public JSONObject accumulate(String name, Object value) throws JSONException {
        map.put(name, value); return this;
    }
    public Object opt(String name) { return map.get(name); }
    public boolean optBoolean(String name) { return optBoolean(name, false); }
    public boolean optBoolean(String name, boolean fallback) {
        Object v = map.get(name);
        return v instanceof Boolean ? ((Boolean) v).booleanValue() : fallback;
    }
    public double optDouble(String name) { return optDouble(name, Double.NaN); }
    public double optDouble(String name, double fallback) {
        Object v = map.get(name);
        return v instanceof Number ? ((Number) v).doubleValue() : fallback;
    }
    public int optInt(String name) { return optInt(name, 0); }
    public int optInt(String name, int fallback) {
        Object v = map.get(name);
        return v instanceof Number ? ((Number) v).intValue() : fallback;
    }
    public long optLong(String name) { return optLong(name, 0L); }
    public long optLong(String name, long fallback) {
        Object v = map.get(name);
        return v instanceof Number ? ((Number) v).longValue() : fallback;
    }
    public String optString(String name) { return optString(name, ""); }
    public String optString(String name, String fallback) {
        Object v = map.get(name);
        return v == null || v == NULL ? fallback : String.valueOf(v);
    }
    public JSONObject optJSONObject(String name) {
        Object v = map.get(name);
        return v instanceof JSONObject ? (JSONObject) v : null;
    }
    public JSONArray optJSONArray(String name) {
        Object v = map.get(name);
        return v instanceof JSONArray ? (JSONArray) v : null;
    }
    public Object get(String name) throws JSONException {
        if (!map.containsKey(name)) throw new JSONException("No value for " + name);
        return map.get(name);
    }
    public boolean getBoolean(String name) throws JSONException {
        return optBoolean(name);
    }
    public double getDouble(String name) throws JSONException {
        return optDouble(name);
    }
    public int getInt(String name) throws JSONException { return optInt(name); }
    public long getLong(String name) throws JSONException { return optLong(name); }
    public String getString(String name) throws JSONException {
        Object v = get(name); return String.valueOf(v);
    }
    public JSONObject getJSONObject(String name) throws JSONException {
        JSONObject v = optJSONObject(name);
        if (v == null) throw new JSONException("No JSONObject for " + name);
        return v;
    }
    public JSONArray getJSONArray(String name) throws JSONException {
        JSONArray v = optJSONArray(name);
        if (v == null) throw new JSONException("No JSONArray for " + name);
        return v;
    }
    public boolean has(String name) { return map.containsKey(name); }
    public boolean isNull(String name) {
        Object v = map.get(name); return v == null || v == NULL;
    }
    public int length() { return map.size(); }
    public Iterator<String> keys() { return map.keySet().iterator(); }
    public JSONArray names() {
        JSONArray a = new JSONArray();
        for (String k : map.keySet()) a.put(k);
        return a;
    }
    public Object remove(String name) { return map.remove(name); }
    public static String quote(String string) { return "\"" + string + "\""; }
    public static Object wrap(Object o) { return o; }
    @Override public String toString() { return map.toString(); }
    public String toString(int indentSpaces) throws JSONException {
        return toString();
    }
}
