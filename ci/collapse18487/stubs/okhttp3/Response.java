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
    public static class Builder {
        public Builder request(Request r) { return this; }
        public Builder protocol(Protocol p) { return this; }
        public Builder code(int c) { return this; }
        public Builder message(String m) { return this; }
        public Builder header(String n, String v) { return this; }
        public Builder body(ResponseBody b) { return this; }
        public Response build() { return new Response(); }
    }
}
