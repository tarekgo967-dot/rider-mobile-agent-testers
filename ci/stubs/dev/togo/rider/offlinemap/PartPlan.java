package dev.togo.rider.offlinemap;
import java.util.List;
import java.util.Map;
/** Stub تجميع فقط: التوقيعات الحقيقية من smali. */
public class PartPlan {
    public static final PartPlan INSTANCE = new PartPlan();
    public enum Action { FETCH, KEEP }
    public static class Part {
        public Part(String name, long size, String sha256) { }
        public String getName() { return null; }
        public long getSize() { return 0L; }
        public String getSha256() { return null; }
    }
    public Action action(Part part, long existing) { return null; }
    public boolean complete(List parts, Map done) { return false; }
    public String tempName(Part part) { return null; }
}
