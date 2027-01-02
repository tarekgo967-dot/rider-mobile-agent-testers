package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/** 18468: نقل HomeOverlay$ProgressBar حرفيًا (شريط كبسولة:
 * خلفية 0x33ffffff ونصف قطر نصف الارتفاع، وملء من اليمين
 * بلون -890341 عند progress>0؛ الممنوعات شكلًا وأداءً)؛
 * الغلاف بنفس الاسم public final والكونستركتور (Context)
 * يرث هذا السورس، وpaint/progress private كما الأصل. */
public class HomeOverlayProgressBarSource extends View {
    private final Paint paint;
    private int progress;

    protected HomeOverlayProgressBarSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paint = new Paint(1);
    }

    public final int getProgress() {
        return this.progress;
    }

    public final void setProgress(int value) {
        this.progress = value;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float height = getHeight();
        float radius = height / 2.0f;
        float width = getWidth();
        Paint paint = this.paint;
        paint.setColor(0x33ffffff);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, width, height),
                radius, radius, paint);
        int progress = this.progress;
        if (progress > 0) {
            paint.setColor(-890341);
            canvas.drawRoundRect(new RectF(
                    width - progress * width / 100.0f, 0.0f, width, height),
                    radius, radius, paint);
        }
    }
}
