package okhttp3;
/** Stub تجميع فقط. */
public class ResponseBody { public String string() throws java.io.IOException { return ""; }
    public java.io.InputStream byteStream() { return null; }
    public long contentLength() { return -1L; }     public static final Companion Companion = new Companion();
    public static class Companion {
        public ResponseBody create(byte[] body, MediaType type) { return new ResponseBody(); }
    }
}
