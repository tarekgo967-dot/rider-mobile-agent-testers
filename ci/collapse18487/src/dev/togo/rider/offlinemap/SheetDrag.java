package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class SheetDrag {

    public static final float CURVE_X1 = 0.22f;
    public static final float CURVE_X2 = 0.36f;
    public static final float CURVE_Y1 = 1.0f;
    public static final float CURVE_Y2 = 1.0f;
    public static final long DURATION_MS = 550L;
    public static final float SLOP_PX = 6.0f;
    public static final float VELOCITY_CLOSE = 0.3f;
    public static final float VELOCITY_OPEN = -0.3f;

    public SheetDrag() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.SheetDrag INSTANCE = new dev.togo.rider.offlinemap.SheetDrag();
}
