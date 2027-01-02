package okhttp3;
/** Stub تجميع فقط. */
public class OkHttpClient implements Call.Factory {
    public Call newCall(Request r) { return null; }
    public static class Builder {
        public Builder connectTimeout(long t, java.util.concurrent.TimeUnit u) { return this; }
        public Builder readTimeout(long t, java.util.concurrent.TimeUnit u) { return this; }
        public Builder writeTimeout(long t, java.util.concurrent.TimeUnit u) { return this; }
        public Builder retryOnConnectionFailure(boolean r) { return this; }
        public Builder callTimeout(long t, java.util.concurrent.TimeUnit u) { return this; }
        public Builder addInterceptor(Interceptor i) { return this; }
        public Builder followRedirects(boolean f) { return this; }
        public Builder followSslRedirects(boolean f) { return this; }
        public Builder proxy(java.net.Proxy p) { return this; }
        public OkHttpClient build() { return new OkHttpClient(); }
    }
}
