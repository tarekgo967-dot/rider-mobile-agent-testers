package okhttp3;
/** Stub تجميع فقط. */
public class OkHttpClient {
    public Call newCall(Request r) { return null; }
    public static class Builder {
        public Builder connectTimeout(long t, java.util.concurrent.TimeUnit u) { return this; }
        public Builder readTimeout(long t, java.util.concurrent.TimeUnit u) { return this; }
        public Builder callTimeout(long t, java.util.concurrent.TimeUnit u) { return this; }
        public OkHttpClient build() { return new OkHttpClient(); }
    }
}
