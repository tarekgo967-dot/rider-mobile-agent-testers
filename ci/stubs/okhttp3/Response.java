package okhttp3;
/** Stub تجميع فقط. */
public class Response implements java.io.Closeable {
    public ResponseBody body() { return null; }
    public int code() { return 0; }
    public boolean isSuccessful() { return false; }
    public java.util.List<String> headers(String n) { return java.util.Collections.emptyList(); }
    public void close() { }
    public String header(String name) { return null; }
    public static String header$default(Response response, String name,
            String defaultValue, int mask, Object marker) {
        String value = response.header(name);
        return value != null ? value : defaultValue;
    }
}
