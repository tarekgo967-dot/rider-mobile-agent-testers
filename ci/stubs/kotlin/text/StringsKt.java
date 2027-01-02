package kotlin.text;
/** Stub تجميع فقط: توقيعات Kotlin الحقيقية. */
public class StringsKt {
    public static String decodeToString(byte[] bytes) {
        try { return new String(bytes, "UTF-8"); }
        catch (Exception e) { throw new RuntimeException(e); } }
    public static boolean isBlank(CharSequence s) { return s.toString().trim().isEmpty(); }
    public static Double toDoubleOrNull(String s) {
        try { return Double.valueOf(s); } catch (Exception e) { return null; } }
    public static String replace$default(String s, String oldValue,
            String newValue, boolean ignoreCase, int mask, Object marker) {
        return s.replace(oldValue, newValue); }
    public static java.util.List split$default(CharSequence s, char[] delimiters,
            boolean ignoreCase, int limit, int mask, Object marker) {
        java.util.List out = new java.util.ArrayList();
        StringBuilder cur = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean delim = false;
            for (char d : delimiters) if (c == d) delim = true;
            if (delim) { out.add(cur.toString()); cur.setLength(0); }
            else cur.append(c);
        }
        out.add(cur.toString());
        return out;
    }
    public static java.util.List split$default(CharSequence s, String[] delimiters,
            boolean ignoreCase, int limit, int mask, Object marker) {
        java.util.List out = new java.util.ArrayList();
        String cur = s.toString();
        for (String d : delimiters) {
            java.util.List next = new java.util.ArrayList();
            for (Object part : out.isEmpty() ? java.util.Collections.singletonList(cur) : out) {
                String p = (String) part;
                int i;
                while ((i = p.indexOf(d)) >= 0) {
                    next.add(p.substring(0, i)); p = p.substring(i + d.length());
                }
                next.add(p);
            }
            out = next;
        }
        return out;
    }
    public static CharSequence trimEnd(CharSequence s) {
        int end = s.length();
        while (end > 0 && Character.isWhitespace(s.charAt(end - 1))) end--;
        return s.subSequence(0, end);
    }
    public static CharSequence trim(CharSequence s) { return s.toString().trim(); }
    public static String take(String s, int n) { return s.length() <= n ? s : s.substring(0, n); }
    public static boolean startsWith$default(String s, String p, boolean ic, int m, Object o) { return s.startsWith(p); }
    public static String substringAfter$default(String s, String d, String miss, int m, Object o) {
        int i = s.indexOf(d); return i < 0 ? (miss == null ? s : miss) : s.substring(i + d.length()); }
    public static String substringBefore$default(String s, String d, String miss, int m, Object o) {
        int i = s.indexOf(d); return i < 0 ? (miss == null ? s : miss) : s.substring(0, i); }
    public static boolean contains$default(CharSequence s, char c, boolean ic, int m, Object o) {
        return s.toString().indexOf(c) >= 0; }
    public static String substringBeforeLast$default(String s, char d, String miss, int m, Object o) {
        int i = s.lastIndexOf(d); return i < 0 ? (miss == null ? s : miss) : s.substring(0, i); }
    public static String substringAfter(String s, char c, String miss) {
        int i = s.indexOf(c); return i < 0 ? miss : s.substring(i + 1); }
    public static boolean contains(CharSequence s, CharSequence o, boolean ic) {
        return ic ? s.toString().toLowerCase().contains(o.toString().toLowerCase())
                  : s.toString().contains(o.toString()); }
    public static boolean contains$default(CharSequence s, CharSequence o, boolean ic, int m, Object x) {
        return contains(s, o, ic); }
    public static Integer toIntOrNull(String s, int radix) {
        try { return Integer.valueOf(s, radix); } catch (Exception e) { return null; } }
    public static Long toLongOrNull(String s) {
        try { return Long.valueOf(s); } catch (Exception e) { return null; } }
    public static Integer toIntOrNull(String s) {
        try { return Integer.valueOf(s); } catch (Exception e) { return null; } }
    public static boolean equals(String a, String b, boolean ic) {
        return a == null ? b == null : (ic ? a.equalsIgnoreCase(b) : a.equals(b)); }
    public static String substringBefore$default(String s, char d, String miss, int m, Object o) {
        int i = s.indexOf(d); return i < 0 ? (miss == null ? s : miss) : s.substring(0, i); }

    public static boolean endsWith$default(String s, String suffix,
            boolean ignoreCase, int mask, Object marker) {
        return ignoreCase ? s.toLowerCase().endsWith(suffix.toLowerCase())
                          : s.endsWith(suffix); }
    public static String removePrefix(String s, CharSequence prefix) {
        String p = prefix.toString();
        return s.startsWith(p) ? s.substring(p.length()) : s; }
    public static String removeSuffix(String s, CharSequence suffix) {
        String p = suffix.toString();
        return s.endsWith(p) ? s.substring(0, s.length() - p.length()) : s; }
    public static CharSequence trim(CharSequence s) {
        return s.toString().trim();
    }
    public static int indexOf$default(CharSequence s, char c,
            int startIndex, boolean ignoreCase, int mask, Object obj) {
        return s.toString().indexOf(c, startIndex);
    }
}
