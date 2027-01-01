package dev.togo.rider.offlinemap;
/** Stub تجميع فقط. */
public class GatewayClient {
    public GatewayClient(String jwt) { }
    public Answer setProfile(String courierId, String name, String phone, double rate, boolean working) { return null; }
    public static class Answer {
        public boolean getOk() { return false; }
        public org.json.JSONObject getData() { return null; }
    }
}
