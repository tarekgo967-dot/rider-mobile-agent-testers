package kotlin.io;
/** Stub تجميع فقط: توقيع Kotlin الحقيقي readBytes. */
public class ByteStreamsKt {
    public static byte[] readBytes(java.io.InputStream in) {
        try {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
            byte[] buf = new byte[8192]; int n;
            while ((n = in.read(buf)) >= 0) out.write(buf, 0, n);
            return out.toByteArray();
        } catch (java.io.IOException e) { throw new RuntimeException(e); }
    }
}
