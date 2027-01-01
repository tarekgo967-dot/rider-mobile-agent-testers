package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.UpdateServiceCompanionSource;
import dev.togo.rider.source18419.UpdateServiceSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الغلاف الحقيقي smali يرث UpdateServiceSource
 * (18449) وبيحتفظ بـCHANNEL/Companion/NOTIF_ID والكونستركتور
 * العام وaccess$build؛ الاسم في المانيفست بلا تغيير. */
public class UpdateService extends UpdateServiceSource {
    public static final String CHANNEL = "rider_update_download";
    public static final int NOTIF_ID = 4711;
    public static final Companion Companion = new Companion(null);
    public UpdateService() { super(); }
    public static class Companion extends UpdateServiceCompanionSource {
        private Companion() { super(); }
        public Companion(DefaultConstructorMarker marker) { super(); }
    }
}
