package dev.togo.rider.source18419;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18453: نقل SurfaceDrawable كاملة من smali إلى سورس Java
 * مترجم (jadx exit 0 متقاطعًا مع smali tree152) بنقل حرفي:
 * نفس الأنصاف أقطار والمسار والعتامة -3.
 */
public class SurfaceDrawableSource extends Drawable {
    private float bottomRadius;
    private final Paint paint;
    private final Path path;
    private final RectF rect;
    private float topRadius;

    public SurfaceDrawableSource(int color) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(color);
        this.paint = paint;
        this.path = new Path();
        this.rect = new RectF();
    }

    public final float getTopRadius() {
        return this.topRadius;
    }

    public final void setTopRadius(float f) {
        this.topRadius = f;
    }

    public final float getBottomRadius() {
        return this.bottomRadius;
    }

    public final void setBottomRadius(float f) {
        this.bottomRadius = f;
    }

    @Override public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        if (bounds.isEmpty()) {
            return;
        }
        float height = bounds.height() / 2.0f;
        float min = Math.min(this.topRadius, height);
        float min2 = Math.min(this.bottomRadius, height);
        this.rect.set(bounds);
        this.path.reset();
        this.path.addRoundRect(this.rect,
                new float[]{min, min, min, min, min2, min2, min2, min2},
                Path.Direction.CW);
        canvas.drawPath(this.path, this.paint);
    }

    @Override public int getOpacity() {
        return -3;
    }

    @Override public void setAlpha(int alpha) {
        this.paint.setAlpha(alpha);
    }

    @Override public void setColorFilter(ColorFilter cf) {
        this.paint.setColorFilter(cf);
    }
}
