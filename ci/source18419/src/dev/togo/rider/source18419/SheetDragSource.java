package dev.togo.rider.source18419;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/**
 * 18453: نقل SheetDrag كاملة من smali إلى سورس Java مترجم
 * (jadx exit 0 متقاطعًا مع smali tree152) بنقل حرفي: نفس
 * الثوابت والعتبات ونص اللوج؛ INSTANCE وclinit في الغلاف
 * بنفس التوقيع الأصلي.
 */
public class SheetDragSource {
    public static final float CURVE_X1 = 0.22f;
    public static final float CURVE_X2 = 0.36f;
    public static final float CURVE_Y1 = 1.0f;
    public static final float CURVE_Y2 = 1.0f;
    public static final long DURATION_MS = 550L;
    public static final float SLOP_PX = 6.0f;
    public static final float VELOCITY_CLOSE = 0.3f;
    public static final float VELOCITY_OPEN = -0.3f;

    protected SheetDragSource() {
    }

    public final boolean settleOpen(float velocity, float y, int offset) {
        if (velocity < -0.3f) {
            return true;
        }
        return velocity <= 0.3f && y < ((float) offset) / 2.0f;
    }

    public final float clampY(float base, float dy, int offset) {
        return RangesKt.coerceIn(base + dy, 0.0f, offset);
    }

    public final String line(float velocity, float y, int offset,
            boolean open, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String str = open ? "open" : "collapsed";
        String format = String.format(Locale.US, "%.2f",
                new Object[]{Float.valueOf(velocity)});
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return "map-sheet snap=" + str + " source=" + source + " v="
                + format + " y=" + ((int) y) + " offset=" + offset;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.SheetDrag بنفس الترتيب
    public static dev.togo.rider.offlinemap.SheetDrag clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.SheetDrag();
    }
}
