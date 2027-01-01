package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: RiderIdentity الحقيقية غلاف smali يرث RiderIdentitySource. */
public class RiderIdentity extends dev.togo.rider.source18419.RiderIdentitySource {
    public static final RiderIdentity INSTANCE = new RiderIdentity();
    private RiderIdentity() { super(); }
    public static class Found extends dev.togo.rider.source18419.RiderIdentityFoundSource {
        public Found(String name, String phone, Double rate, String where) { super(name, phone, rate, where); }
    }
}
