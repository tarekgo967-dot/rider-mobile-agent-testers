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
    public static class Result {
        public Result(boolean ok, String error, String code, String token) { }
        public boolean getOk() { return false; }
        public String getError() { return null; }
        public String getCode() { return null; }
        public String getToken() { return null; }
    }
    public static class Identity {
        public Identity(String jwt, String subject, String status) { }
        public String getJwt() { return null; }
        public String getSubject() { return null; }
        public String getStatus() { return null; }
    }
}
