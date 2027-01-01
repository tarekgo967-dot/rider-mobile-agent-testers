package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.SessionSource;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث SessionSource. */
public class Session extends SessionSource {
    public static final Session INSTANCE = new Session();
    public static class Renew extends dev.togo.rider.source18419.SessionRenewSource {
        public Renew(long ttlSeconds, long renewAtMillis, String basis) { super(ttlSeconds, renewAtMillis, basis); }
    }
}
