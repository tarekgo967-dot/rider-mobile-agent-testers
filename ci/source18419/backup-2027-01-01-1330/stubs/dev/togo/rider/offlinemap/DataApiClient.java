package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.DataApiSource;
import org.json.JSONObject;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث DataApiSource. */
public class DataApiClient extends DataApiSource {
    public static class Outcome {
        public Outcome(boolean ok, String error, JSONObject row) { }
        public boolean getOk() { return false; }
        public String getError() { return null; }
        public JSONObject getRow() { return null; }
    }
    public static class Companion { }
    public DataApiClient(String jwt) { super(jwt); }
}
