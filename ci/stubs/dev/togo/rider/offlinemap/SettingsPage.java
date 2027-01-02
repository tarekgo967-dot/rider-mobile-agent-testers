package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: Place الحقيقية في smali وقت التشغيل. */
public class SettingsPage extends dev.togo.rider.source18419.SettingsView {
    // 18477 stub تجميع: الغلاف الحقيقي يرث SettingsView
    public SettingsPage(android.content.Context context) { super(context); }
    // 18472 stub تجميع: الجسم الحقيقي في SettingsView والغلاف
    public void close() {}
    // 18474 stub تجميع
    public boolean isPageOpen() { return false; }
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
