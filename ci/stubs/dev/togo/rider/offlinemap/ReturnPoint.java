package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.ReturnPointSource;
/** Stub تجميع فقط: ReturnPoint الحقيقية غلاف smali يرث ReturnPointObjectSource. */
public class ReturnPoint extends dev.togo.rider.source18419.ReturnPointObjectSource {
    public static final ReturnPoint INSTANCE = new ReturnPoint();
    private ReturnPoint() { super(); }
    public static class Point extends ReturnPointSource {
        public Point(String id, double lat, double lng, String source,
                String status, String queued, String after, String at) {
            super(id, lat, lng, source, status, queued, after, at);
        }
    }
}
