package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الخريطة لا تُلمس، الحقل الحقيقي في smali.
 * 18468: وارد داخليات HomeOverlay بتوقيعات smali (isCollapsed/
 * getTop/getTranslationY/foldOffset وState.SHIFT). */
public class MapSheet {
    public static String invNow;
    public enum State {
        BREAK, DONE, LOCK_GAP, NEXT, NONE, NO_LOCATION, NO_NEXT_ORDER,
        NO_SHIFT, PREPARING, RETURN_POINT, SHIFT
    }
    public final boolean isCollapsed() { return false; }
    public final int getTop() { return 0; }
    public final float getTranslationY() { return 0.0f; }
    public final int foldOffset() { return 0; }
}
