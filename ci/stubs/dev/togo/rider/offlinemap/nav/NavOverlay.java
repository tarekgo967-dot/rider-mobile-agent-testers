package dev.togo.rider.offlinemap.nav;
/** Stub تجميع فقط: الغلاف الحقيقي NavOverlay في smali يرث
 * NavOverlaySource (18464) بنفس الاسم والكونستركتور (Context)؛
 * access$/draw$default/$r8 موروثة من السورس بنفس التوقيعات.
 * Views الداخلية غلافات ترث سورس 18463. */
public final class NavOverlay
        extends dev.togo.rider.source18419.NavOverlaySource {
    public NavOverlay(android.content.Context context) { super(context); }
    public static final class BannerView
            extends dev.togo.rider.source18419.NavOverlayBannerViewSource {
        public BannerView(NavOverlay overlay,
                android.content.Context context) {
            super(overlay, context);
        }
    }
    public static final class PillView
            extends dev.togo.rider.source18419.NavOverlayPillViewSource {
        public PillView(NavOverlay overlay,
                android.content.Context context) {
            super(overlay, context);
        }
    }
    public static final class ControlView
            extends dev.togo.rider.source18419.NavOverlayControlViewSource {
        public ControlView(NavOverlay overlay,
                android.content.Context context) {
            super(overlay, context);
        }
    }
    public static final class MarkersView
            extends dev.togo.rider.source18419.NavOverlayMarkersViewSource {
        public MarkersView(NavOverlay overlay,
                android.content.Context context) {
            super(overlay, context);
        }
    }
}
