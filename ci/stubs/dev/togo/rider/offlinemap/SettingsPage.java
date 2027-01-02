package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: Place الحقيقية في smali وقت التشغيل. */
public class SettingsPage {
    // 18472 stub تجميع: الجسم الحقيقي في SettingsView والغلاف
    public void close() {}
    public void setStatus(String text, boolean danger) {}
    public void setPlaceStatus(String key, String text, boolean danger) {}
    public static void setStatus$default(SettingsPage p, String text,
            boolean danger, int mask, Object o) {}
    public static void setPlaceStatus$default(SettingsPage p, String key,
            String text, boolean danger, int mask, Object o) {}
    public static class Place extends dev.togo.rider.source18419.SettingsPlaceSource {
        public Place(double lat, double lng) { super(lat, lng); }
    }
}
