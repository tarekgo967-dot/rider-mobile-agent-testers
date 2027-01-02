package kotlin.io;
import java.io.File;
import java.nio.file.Files;
/** Stub تجميع فقط. */
public class FilesKt {
    public static byte[] readBytes(File file) {
        try { return Files.readAllBytes(file.toPath()); } catch (java.io.IOException e) { throw new RuntimeException(e); }
    }

    public static String readText$default(File file, java.nio.charset.Charset charset,
            int mask, Object marker) {
        try { return new String(Files.readAllBytes(file.toPath()),
                charset == null ? java.nio.charset.StandardCharsets.UTF_8 : charset); }
        catch (java.io.IOException e) { throw new RuntimeException(e); } }
    public static void writeText$default(File file, String text,
            java.nio.charset.Charset charset, int mask, Object marker)
            {
        try { Files.write(file.toPath(), text.getBytes(
                charset == null ? java.nio.charset.StandardCharsets.UTF_8 : charset)); }
        catch (java.io.IOException e) { throw new RuntimeException(e); } }

    public static java.util.List walkTopDown(java.io.File f) { return new java.util.ArrayList(); }

}
