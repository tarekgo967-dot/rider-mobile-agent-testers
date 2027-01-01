package kotlin.io;
import java.io.File;
import java.nio.file.Files;
/** Stub تجميع فقط. */
public class FilesKt {
    public static byte[] readBytes(File file) throws java.io.IOException {
        return Files.readAllBytes(file.toPath());
    }
}
