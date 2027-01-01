package kotlin.text;
/** Stub تجميع فقط: توقيعات Kotlin الحقيقية. */
public class StringsKt {
    public static boolean isBlank(CharSequence s) { return s.toString().trim().isEmpty(); }
    public static CharSequence trim(CharSequence s) { return s.toString().trim(); }
    public static String take(String s, int n) { return s.length() <= n ? s : s.substring(0, n); }
    public static boolean startsWith$default(String s, String p, boolean ic, int m, Object o) { return s.startsWith(p); }
    public static String substringAfter$default(String s, String d, String miss, int m, Object o) {
        int i = s.indexOf(d); return i < 0 ? (miss == null ? s : miss) : s.substring(i + d.length()); }
    public static String substringBefore$default(String s, String d, String miss, int m, Object o) {
        int i = s.indexOf(d); return i < 0 ? (miss == null ? s : miss) : s.substring(0, i); }
    public static boolean contains$default(CharSequence s, char c, boolean ic, int m, Object o) {
        return s.toString().indexOf(c) >= 0; }
    public static String substringAfter(String s, char c, String miss) {
        int i = s.indexOf(c); return i < 0 ? miss : s.substring(i + 1); }
    public static boolean contains(CharSequence s, CharSequence o, boolean ic) {
        return ic ? s.toString().toLowerCase().contains(o.toString().toLowerCase())
                  : s.toString().contains(o.toString()); }
    public static boolean contains$default(CharSequence s, CharSequence o, boolean ic, int m, Object x) {
        return contains(s, o, ic); }
    public static Integer toIntOrNull(String s) {
        try { return Integer.valueOf(s); } catch (Exception e) { return null; } }
    public static boolean equals(String a, String b, boolean ic) {
        return a == null ? b == null : (ic ? a.equalsIgnoreCase(b) : a.equals(b)); }
    public static String substringBefore$default(String s, char d, String miss, int m, Object o) {
        int i = s.indexOf(d); return i < 0 ? (miss == null ? s : miss) : s.substring(0, i); }
}
