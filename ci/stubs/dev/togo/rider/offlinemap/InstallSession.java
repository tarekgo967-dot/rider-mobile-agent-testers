package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.InstallSessionSource;
/** Stub تجميع فقط: الغلاف الحقيقي smali يرث InstallSessionSource
 * (18449) وبيحتفظ بـACTION/TAG/INSTANCE والكونستركتور الخاص. */
public class InstallSession extends InstallSessionSource {
    public static final String ACTION = "dev.togo.rider.offlinemap.INSTALL_STATUS";
    public static final String TAG = "RiderUpdate";
    public static final InstallSession INSTANCE = new InstallSession();
    private InstallSession() { super(); }
}
