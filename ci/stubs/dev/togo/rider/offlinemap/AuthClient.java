package dev.togo.rider.offlinemap;
import android.content.Context;
/** Stub تجميع فقط: الغلاف الحقيقي يرث AuthSource وCompanion يرث
 * AuthClientCompanionSource (18454). */
public final class AuthClient extends dev.togo.rider.source18419.AuthSource {
    public static final Companion Companion = new Companion(null);
    public AuthClient(Context context) { super(context); }
    public static final class Companion
            extends dev.togo.rider.source18419.AuthClientCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super();
        }
    }
    public static class Result extends dev.togo.rider.source18419.AuthResultSource {
        public Result(boolean ok, String error, String code, String token) { super(ok, error, code, token); }
        public Result(boolean ok, String error, String code, String token, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(ok, error, code, token, mask, marker);
        }
    }
    public static class Identity extends dev.togo.rider.source18419.AuthIdentitySource {
        public Identity(String jwt, String subject, String status) { super(jwt, subject, status); }
    }
}
