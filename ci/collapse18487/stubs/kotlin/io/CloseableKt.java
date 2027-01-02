package kotlin.io;
import java.io.Closeable;
import java.io.IOException;
/** Stub تجميع فقط: توقيع Kotlin الحقيقي. */
public class CloseableKt {
    public static void closeFinally(Closeable closeable, Throwable cause)
            {
        if (closeable != null) { try { closeable.close(); } catch (IOException e) { throw new RuntimeException(e); } }
    }
}
