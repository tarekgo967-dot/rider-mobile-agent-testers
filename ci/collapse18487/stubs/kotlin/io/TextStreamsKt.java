package kotlin.io;
import java.io.Reader;
/** Stub تجميع فقط: توقيع Kotlin الحقيقي readText(Reader). */
public class TextStreamsKt {
    public static String readText(Reader reader) {
        try {
            StringBuilder sb = new StringBuilder();
            char[] buf = new char[8192];
            int n;
            while ((n = reader.read(buf)) >= 0) sb.append(buf, 0, n);
            return sb.toString();
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }
}
