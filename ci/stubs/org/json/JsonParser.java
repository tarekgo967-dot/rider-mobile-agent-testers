package org.json;
/** Stub اختبار فقط: parser JSON بسيط عشان JSONObject(String) يشتغل في CI.
 * الكلاس الحقيقي من أندرويد وقت التشغيل، ولا يدخل classes5.dex. */
class JsonParser {
    private final String s;
    private int i;
    JsonParser(String s) { this.s = s == null ? "" : s; }
    Object parseValue() throws JSONException {
        skip();
        Object v = value();
        skip();
        if (i != s.length()) throw new JSONException("Trailing characters");
        return v;
    }
    private void skip() {
        while (i < s.length() && Character.isWhitespace(s.charAt(i))) i++;
    }
    private char peek() throws JSONException {
        if (i >= s.length()) throw new JSONException("Unexpected end");
        return s.charAt(i);
    }
    private Object value() throws JSONException {
        char c = peek();
        if (c == '{') return object();
        if (c == '[') return array();
        if (c == '"') return string();
        if (s.startsWith("true", i)) { i += 4; return Boolean.TRUE; }
        if (s.startsWith("false", i)) { i += 5; return Boolean.FALSE; }
        if (s.startsWith("null", i)) { i += 4; return JSONObject.NULL; }
        return number();
    }
    private JSONObject object() throws JSONException {
        JSONObject out = new JSONObject();
        i++; skip();
        if (peek() == '}') { i++; return out; }
        while (true) {
            skip();
            String key = string();
            skip();
            if (peek() != ':') throw new JSONException("Expected :");
            i++; skip();
            out.put(key, value());
            skip();
            char c = peek();
            if (c == '}') { i++; return out; }
            if (c != ',') throw new JSONException("Expected , or }");
            i++;
        }
    }
    private JSONArray array() throws JSONException {
        JSONArray out = new JSONArray();
        i++; skip();
        if (peek() == ']') { i++; return out; }
        while (true) {
            skip();
            out.put(value());
            skip();
            char c = peek();
            if (c == ']') { i++; return out; }
            if (c != ',') throw new JSONException("Expected , or ]");
            i++;
        }
    }
    private String string() throws JSONException {
        if (peek() != '"') throw new JSONException("Expected string");
        i++;
        StringBuilder sb = new StringBuilder();
        while (i < s.length()) {
            char c = s.charAt(i++);
            if (c == '"') return sb.toString();
            if (c == '\\') {
                if (i >= s.length()) break;
                char e = s.charAt(i++);
                switch (e) {
                    case '"': sb.append('"'); break;
                    case '\\': sb.append('\\'); break;
                    case '/': sb.append('/'); break;
                    case 'b': sb.append('\b'); break;
                    case 'f': sb.append('\f'); break;
                    case 'n': sb.append('\n'); break;
                    case 'r': sb.append('\r'); break;
                    case 't': sb.append('\t'); break;
                    case 'u':
                        if (i + 4 > s.length()) throw new JSONException("Bad unicode");
                        sb.append((char) Integer.parseInt(s.substring(i, i + 4), 16));
                        i += 4;
                        break;
                    default: throw new JSONException("Bad escape");
                }
            } else {
                sb.append(c);
            }
        }
        throw new JSONException("Unterminated string");
    }
    private Object number() throws JSONException {
        int start = i;
        while (i < s.length() && "+-0123456789.eE".indexOf(s.charAt(i)) >= 0) i++;
        if (start == i) throw new JSONException("Bad value");
        String text = s.substring(start, i);
        try {
            if (text.indexOf('.') >= 0 || text.indexOf('e') >= 0
                    || text.indexOf('E') >= 0) {
                return Double.valueOf(text);
            }
            long v = Long.parseLong(text);
            if (v >= Integer.MIN_VALUE && v <= Integer.MAX_VALUE) {
                return Integer.valueOf((int) v);
            }
            return Long.valueOf(v);
        } catch (NumberFormatException e) {
            throw new JSONException("Bad number " + text);
        }
    }
}
