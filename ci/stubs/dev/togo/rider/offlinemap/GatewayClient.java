package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث GatewaySource. */
public class GatewayClient {
    public GatewayClient(String jwt) { }
    public Answer setProfile(String courierId, String name, String phone, double rate, boolean working) { return null; }
    public static class Answer {
        public Answer(boolean ok, String code, org.json.JSONObject data, Long version, int bytes) { }
        public boolean getOk() { return false; }
        public String getCode() { return null; }
        public org.json.JSONObject getData() { return null; }
        public Long getVersion() { return null; }
        public int getBytes() { return 0; }
    }
    public static class Companion { }
}
