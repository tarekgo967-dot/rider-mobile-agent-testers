package dev.togo.rider.source18419;

/**
 * 18457: نقل NavStyle (عنقود C3) من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا أي تغيير مقاسات/ألوان ملاحة: كل الثوابت
 * (67) والحقول الستاتيك compact/peekHeightPx/safeAreaBottomPx/
 * sheetTopPx وكل دوال المقاسات بنفس قيم compact وغيره.
 * NavStyle في smali غلاف يرث هذا السورس وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص. سلوكان أصليان محفوظان حرفيًا:
 * setCompact تتجاهل وسيطها وتضبط compact=true دائمًا،
 * وbannerMarginTopDp ترجع 6 رغم ثابت BANNER_MARGIN_TOP_DP=10.
 */
public class NavStyleSource {
    public static final float ALT_PILL_GAP_DP = 8.0f;
    public static final float ALT_PILL_HEIGHT_DP = 34.0f;
    public static final float ALT_PILL_ICON_DP = 24.0f;
    public static final float ALT_PILL_ICON_RADIUS_DP = 8.0f;
    public static final float ALT_PILL_MARGIN_TOP_DP = 8.0f;
    public static final float ALT_PILL_PADDING_END_DP = 10.0f;
    public static final float ALT_PILL_PADDING_START_DP = 14.0f;
    public static final float ALT_PILL_PADDING_V_DP = 4.0f;
    public static final float ALT_PILL_TEXT_SP = 14.0f;
    public static final int ARRIVED = -15368131;
    public static final float ARROW_BORDER_DP = 3.0f;
    public static final int ARROW_COLOR = -890341;
    public static final float ARROW_SIZE_DP = 40.0f;
    public static final int BANNER_BG = -15785416;
    public static final float BANNER_GAP_DP = 14.0f;
    public static final float BANNER_HEIGHT_DP = 100.0f;
    public static final float BANNER_ICON_DP = 76.0f;
    public static final float BANNER_ICON_RADIUS_DP = 18.0f;
    public static final float BANNER_MARGIN_H_DP = 10.0f;
    public static final float BANNER_MARGIN_TOP_DP = 10.0f;
    public static final float BANNER_PADDING_H_DP = 12.0f;
    public static final float BANNER_PADDING_V_DP = 12.0f;
    public static final float BANNER_RADIUS_DP = 22.0f;
    public static final float BOTTOM_GAP_DP = 22.0f;
    public static final float BOTTOM_SHEET_DP = 150.0f;
    public static final double CAMERA_PITCH = 40.0d;
    public static final int CLOSE_DISC = 536870911;
    public static final float CLOSE_SIZE_DP = 38.5f;
    public static final float CONTROL_GAP_DP = 12.0f;
    public static final float CONTROL_ICON_DP = 20.0f;
    public static final float CONTROL_INSET_DP = 14.0f;
    public static final float CONTROL_SIZE_DP = 44.0f;
    public static final float DISTANCE_TEXT_SP = 32.0f;
    public static final float INSTRUCTION_INK_EM = 0.75f;
    public static final float INSTRUCTION_LINE_DP = 22.4f;
    public static final int INSTRUCTION_TEXT = -2761240;
    public static final float INSTRUCTION_TEXT_SP = 16.0f;
    public static final int MUTED_RED = -4645860;
    public static final int NAVY = -15785416;
    public static final int ORANGE = -890341;
    public static final float PADDING_BOTTOM_EXTRA_DP = 10.0f;
    public static final double PADDING_TOP_FRACTION = 0.4d;
    public static final int PILL_ICON_BG = 587202559;
    public static final int PILL_NAVY = -435215816;
    public static final float PIN_BORDER_DP = 3.0f;
    public static final float PIN_CURRENT_SIZE_DP = 40.0f;
    public static final float PIN_CURRENT_TEXT_SP = 17.0f;
    public static final float PIN_SIZE_DP = 32.0f;
    public static final float PIN_TEXT_SP = 14.0f;
    public static final int ROUTE_CASING = -1;
    public static final float ROUTE_CASING_WIDTH_DP = 12.0f;
    public static final int ROUTE_LINE = -890341;
    public static final float ROUTE_WIDTH_DP = 7.0f;
    public static final float SPEED_BUBBLE_SIZE_DP = 37.5f;
    public static final float SPEED_TEXT_SP = 13.0f;
    public static final int STATUS_AMBER = -4959479;
    public static final float STATUS_HEIGHT_DP = 22.0f;
    public static final float STATUS_TEXT_SP = 13.0f;
    public static final float STREET_PILL_HEIGHT_DP = 34.0f;
    public static final float STREET_PILL_MAX_WIDTH_VW = 0.56f;
    public static final float STREET_PILL_PADDING_H_DP = 18.0f;
    public static final float STREET_PILL_RADIUS_DP = 17.0f;
    public static final float STREET_PILL_TEXT_SP = 15.0f;
    public static final int TRIP_LINE = -7035976;
    public static final float TRIP_OPACITY = 0.8f;
    public static final float TRIP_WIDTH_DP = 5.0f;
    public static final int WHITE = -1;

    private static boolean compact = true;
    private static int peekHeightPx;
    private static int safeAreaBottomPx;
    private static int sheetTopPx;

    protected NavStyleSource() {
    }

    public final float altPillHeightDp() {
        return compact ? 28.0f : 34.0f;
    }

    public final float altPillPadEndDp() {
        return compact ? 8.0f : 10.0f;
    }

    public final float altPillPadStartDp() {
        return compact ? 12.0f : 14.0f;
    }

    public final float altPillPadVDp() {
        return compact ? 2.0f : 4.0f;
    }

    public final float altPillTextSp() {
        return compact ? 13.0f : 14.0f;
    }

    public final float bannerGapDp() {
        return compact ? 10.0f : 14.0f;
    }

    public final float bannerHeightDp() {
        return bannerIconDp() + (bannerPadVDp() * 2.0f);
    }

    public final float bannerIconDp() {
        return compact ? 54.0f : 76.0f;
    }

    public final float bannerIconRadiusDp() {
        return compact ? 14.0f : 18.0f;
    }

    public final float bannerMarginTopDp() {
        return 6.0f;
    }

    public final float bannerPadHDp() {
        return compact ? 10.0f : 12.0f;
    }

    public final float bannerPadVDp() {
        return compact ? 8.0f : 12.0f;
    }

    public final float bannerRadiusDp() {
        return compact ? 18.0f : 22.0f;
    }

    public final float controlGapDp() {
        return compact ? 10.0f : 12.0f;
    }

    public final float controlIconDp() {
        return 20.0f;
    }

    public final float controlInsetDp() {
        return compact ? 16.0f : 14.0f;
    }

    public final float controlSizeDp() {
        return 44.0f;
    }

    public final float distanceTextSp() {
        return compact ? 26.0f : 32.0f;
    }

    public final int getPeekHeightPx() {
        return peekHeightPx;
    }

    public final int getSafeAreaBottomPx() {
        return safeAreaBottomPx;
    }

    public final int getSheetTopPx() {
        return sheetTopPx;
    }

    public final float instructionLineDp() {
        return instructionTextSp() * (compact ? 1.3f : 1.4f);
    }

    public final float instructionTextSp() {
        return compact ? 14.5f : 16.0f;
    }

    public final boolean isCompact() {
        return compact;
    }

    public final void setCompact(boolean on) {
        compact = true;
    }

    public final void setPeekHeightPx(int i) {
        peekHeightPx = i;
    }

    public final void setSafeAreaBottomPx(int i) {
        safeAreaBottomPx = i;
    }

    public final void setSheetTopPx(int i) {
        sheetTopPx = i;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.NavStyle بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.NavStyle clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.NavStyle();
    }
}
