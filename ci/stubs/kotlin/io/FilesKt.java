package kotlin.io;
import java.io.File;
import java.nio.file.Files;
/** Stub تجميع فقط. */
public class FilesKt {
    public static byte[] readBytes(File file) throws java.io.IOException {
        return Files.readAllBytes(file.toPath());
    }

    public static String readText$default(File file, java.nio.charset.Charset charset,
            int mask, Object marker) throws java.io.IOException {
        return new String(Files.readAllBytes(file.toPath()),
                charset == null ? java.nio.charset.StandardCharsets.UTF_8 : charset); }
    public static void writeText$default(File file, String text,
            java.nio.charset.Charset charset, int mask, Object marker)
            throws java.io.IOException {
        Files.write(file.toPath(), text.getBytes(
                charset == null ? java.nio.charset.StandardCharsets.UTF_8 : charset)); }
}
