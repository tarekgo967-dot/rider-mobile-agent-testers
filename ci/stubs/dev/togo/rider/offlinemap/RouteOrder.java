package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: RouteOrder الحقيقية غلاف smali يرث RouteOrderSource. */
public class RouteOrder extends dev.togo.rider.source18419.RouteOrderSource {
    public static final RouteOrder INSTANCE = new RouteOrder();
    private RouteOrder() { super(); }
    public static class Result extends dev.togo.rider.source18419.RouteOrderResultSource {
        public Result(java.util.List ids, String basis, int withoutPosition) { super(ids, basis, withoutPosition); }
    }
    public static class Stop extends dev.togo.rider.source18419.RouteOrderStopSource {
        public Stop(String id, Double lat, Double lng) { super(id, lat, lng); }
    }
}
