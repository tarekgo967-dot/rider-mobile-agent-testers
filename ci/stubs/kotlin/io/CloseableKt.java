package kotlin.io;
import java.io.Closeable;
import java.io.IOException;
/** Stub تجميع فقط: توقيع Kotlin الحقيقي. */
public class CloseableKt {
    public static void closeFinally(Closeable closeable, Throwable cause)
            throws IOException {
        if (closeable != null) closeable.close();
    }
}
