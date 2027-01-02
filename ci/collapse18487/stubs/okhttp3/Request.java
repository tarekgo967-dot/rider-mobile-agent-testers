package okhttp3;
/** Stub تجميع فقط. */
public class Request {
    public static class Builder {
        public Builder url(String u) { return this; }
        public Builder post(RequestBody b) { return this; }
        public Builder get() { return this; }
        public Builder header(String n, String v) { return this; }
        public Request build() { return new Request(); }
    }
    public HttpUrl url() { return new HttpUrl(); }
}
