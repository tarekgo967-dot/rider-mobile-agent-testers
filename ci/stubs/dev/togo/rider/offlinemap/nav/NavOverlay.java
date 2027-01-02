package dev.togo.rider.offlinemap.nav;
/** Stub تجميع فقط: الرئيسي الحقيقي NavOverlay في smali لا ينقل
 * في 18463؛ التوقيعات حرفية من smali (access$ وdraw$default). */
public class NavOverlay extends android.widget.FrameLayout {
    public NavOverlay(android.content.Context context) { super(context); }
    public static android.graphics.Typeface access$getDigitsFace$p(
            NavOverlay overlay) { return null; }
    public static android.graphics.Typeface access$getTypeface$p(
            NavOverlay overlay) { return null; }
    public static float access$smoothRotation(NavOverlay overlay,
            float target) { return target; }
    public static void drawArriveGlyph$default(NavOverlay overlay,
            android.graphics.Canvas canvas, float cx, float cy,
            float size, boolean arrived, int mask, Object obj) { }
    public static void drawTurnGlyph$default(NavOverlay overlay,
            android.graphics.Canvas canvas, RouteStepView step,
            float cx, float cy, float size, boolean arrived,
            int mask, Object obj) { }
    public static class BannerView
            extends dev.togo.rider.source18419.NavOverlayBannerViewSource {
        public BannerView(NavOverlay overlay,
                android.content.Context context) {
            super(overlay, context);
        }
    }
    public static class PillView
            extends dev.togo.rider.source18419.NavOverlayPillViewSource {
        public PillView(NavOverlay overlay,
                android.content.Context context) {
            super(overlay, context);
        }
    }
    public static class ControlView
            extends dev.togo.rider.source18419.NavOverlayControlViewSource {
        public ControlView(NavOverlay overlay,
                android.content.Context context) {
            super(overlay, context);
        }
    }
    public static class MarkersView
            extends dev.togo.rider.source18419.NavOverlayMarkersViewSource {
        public MarkersView(NavOverlay overlay,
                android.content.Context context) {
            super(overlay, context);
        }
    }
}
