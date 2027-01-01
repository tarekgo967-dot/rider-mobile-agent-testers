package org.json;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
/** Stub تجميع واختبار فقط: الكلاس الحقيقي من أندرويد وقت التشغيل. */
public class JSONArray {
    private final List<Object> list = new ArrayList<Object>();
    public JSONArray() { }
    public JSONArray(String json) throws JSONException {
        Object parsed = new JsonParser(json).parseValue();
        if (!(parsed instanceof JSONArray)) {
            throw new JSONException("Not a JSONArray");
        }
        list.addAll(((JSONArray) parsed).list);
    }
    public JSONArray(Collection copyFrom) {
        if (copyFrom != null) list.addAll(copyFrom);
    }
    public JSONArray put(boolean value) { list.add(Boolean.valueOf(value)); return this; }
    public JSONArray put(double value) throws JSONException {
        list.add(Double.valueOf(value)); return this;
    }
    public JSONArray put(int value) { list.add(Integer.valueOf(value)); return this; }
    public JSONArray put(long value) { list.add(Long.valueOf(value)); return this; }
    public JSONArray put(Object value) { list.add(value); return this; }
    public JSONArray put(Collection value) {
        list.add(value == null ? null : new JSONArray(value)); return this;
    }
    public JSONArray put(Map value) {
        list.add(value == null ? null : new JSONObject(value)); return this;
    }
    public JSONArray put(int index, boolean value) throws JSONException {
        set(index, Boolean.valueOf(value)); return this;
    }
    public JSONArray put(int index, double value) throws JSONException {
        set(index, Double.valueOf(value)); return this;
    }
    public JSONArray put(int index, int value) throws JSONException {
        set(index, Integer.valueOf(value)); return this;
    }
    public JSONArray put(int index, long value) throws JSONException {
        set(index, Long.valueOf(value)); return this;
    }
    public JSONArray put(int index, Object value) throws JSONException {
        set(index, value); return this;
    }
    private void set(int index, Object value) {
        while (list.size() <= index) list.add(JSONObject.NULL);
        list.set(index, value);
    }
    public Object opt(int index) {
        return index >= 0 && index < list.size() ? list.get(index) : null;
    }
    public boolean optBoolean(int index) { return optBoolean(index, false); }
    public boolean optBoolean(int index, boolean fallback) {
        Object v = opt(index);
        return v instanceof Boolean ? ((Boolean) v).booleanValue() : fallback;
    }
    public double optDouble(int index) { return optDouble(index, Double.NaN); }
    public double optDouble(int index, double fallback) {
        Object v = opt(index);
        return v instanceof Number ? ((Number) v).doubleValue() : fallback;
    }
    public int optInt(int index) { return optInt(index, 0); }
    public int optInt(int index, int fallback) {
        Object v = opt(index);
        return v instanceof Number ? ((Number) v).intValue() : fallback;
    }
    public long optLong(int index) { return optLong(index, 0L); }
    public long optLong(int index, long fallback) {
        Object v = opt(index);
        return v instanceof Number ? ((Number) v).longValue() : fallback;
    }
    public String optString(int index) { return optString(index, ""); }
    public String optString(int index, String fallback) {
        Object v = opt(index);
        return v == null || v == JSONObject.NULL ? fallback : String.valueOf(v);
    }
    public JSONObject optJSONObject(int index) {
        Object v = opt(index);
        return v instanceof JSONObject ? (JSONObject) v : null;
    }
    public JSONArray optJSONArray(int index) {
        Object v = opt(index);
        return v instanceof JSONArray ? (JSONArray) v : null;
    }
    public Object get(int index) throws JSONException {
        Object v = opt(index);
        if (v == null) throw new JSONException("No value at " + index);
        return v;
    }
    public boolean getBoolean(int index) throws JSONException {
        return optBoolean(index);
    }
    public double getDouble(int index) throws JSONException {
        return optDouble(index);
    }
    public int getInt(int index) throws JSONException { return optInt(index); }
    public long getLong(int index) throws JSONException { return optLong(index); }
    public String getString(int index) throws JSONException {
        return String.valueOf(get(index));
    }
    public JSONObject getJSONObject(int index) throws JSONException {
        JSONObject v = optJSONObject(index);
        if (v == null) throw new JSONException("No JSONObject at " + index);
        return v;
    }
    public JSONArray getJSONArray(int index) throws JSONException {
        JSONArray v = optJSONArray(index);
        if (v == null) throw new JSONException("No JSONArray at " + index);
        return v;
    }
    public boolean isNull(int index) {
        Object v = opt(index); return v == null || v == JSONObject.NULL;
    }
    public int length() { return list.size(); }
    public Object remove(int index) {
        return index >= 0 && index < list.size() ? list.remove(index) : null;
    }
    public String join(String separator) throws JSONException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) sb.append(separator);
            sb.append(String.valueOf(list.get(i)));
        }
        return sb.toString();
    }
    @Override public String toString() { return list.toString(); }
    public String toString(int indentSpaces) throws JSONException {
        return toString();
    }
}
