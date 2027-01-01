package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث AuthSource. */
public class AuthClient {
    public static final Companion Companion = new Companion();
    public static class Companion {
        public String arabic(String code, int http) { return code; }
        public String normPhone(String s) { return s; }
        public String phoneEmail(String s) { return s; }
        public String legacySuffix(String s) { return s; }
    }
    public static class Result extends dev.togo.rider.source18419.AuthResultSource {
        public Result(boolean ok, String error, String code, String token) { super(ok, error, code, token); }
        public Result(boolean ok, String error, String code, String token, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(ok, error, code, token);
        }
    }
    public static class Identity extends dev.togo.rider.source18419.AuthIdentitySource {
        public Identity(String jwt, String subject, String status) { super(jwt, subject, status); }
    }
}
