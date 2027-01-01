package dev.togo.rider.offlinemap.nav;
/** Stub تجميع فقط: الغلاف الحقيقي يرث NavCameraSource (18451). */
public final class NavCamera extends dev.togo.rider.source18419.NavCameraSource {
    public static final NavCamera INSTANCE = new NavCamera();
    private NavCamera() { super(); }
    public static final class Padding extends dev.togo.rider.source18419.NavCameraPaddingSource {
        public Padding(int top, int bottom, int left, int right) { super(top, bottom, left, right); }
    }
}
