package okhttp3;
/** Stub تجميع فقط. */
public interface Interceptor {
    Response intercept(Chain chain) throws java.io.IOException;
    interface Chain { Request request(); }
}
