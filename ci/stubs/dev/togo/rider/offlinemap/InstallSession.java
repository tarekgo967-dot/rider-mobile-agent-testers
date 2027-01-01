package dev.togo.rider.offlinemap;
import android.content.Context;
import java.io.File;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
/** Stub تجميع فقط: التوقيعات الحقيقية من smali. */
public class InstallSession {
    public static final InstallSession INSTANCE = new InstallSession();
    public Pair cardFor(int status) { return null; }
    public boolean hasRoomFor(long free, long size) { return false; }
    public boolean start(Context context, File apk, Function2 onCard) { return false; }
}
