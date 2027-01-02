package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث GatewaySource. */
public class GatewayClient {
    public GatewayClient(String jwt) { }
    public Answer setProfile(String courierId, String name, String phone, double rate, boolean working) { return null; }
    public static class Answer extends dev.togo.rider.source18419.GatewayAnswerSource {
        public Answer(boolean ok, String code, org.json.JSONObject data, Long version, int bytes) { super(ok, code, data, version, bytes); }
    }
    public static class Companion
            extends dev.togo.rider.source18419.GatewayClientCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super();
        }
    }

    public Answer rpc(String name, org.json.JSONObject args) { return null; }
    public Answer table(String t, String p, org.json.JSONArray f, int limit, String single) { return null; }

}
