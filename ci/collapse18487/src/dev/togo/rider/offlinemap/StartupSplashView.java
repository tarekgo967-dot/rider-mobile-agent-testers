package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.source18419.*;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class StartupSplashView extends View {

    public static final StartupSplashView.Companion Companion =
            new StartupSplashView.Companion(null);
    private static final int FILL = Color.rgb(242, 106, 27);
    private static final int GROUND = Color.rgb(16, 34, 56);
    private static final int TRACK = Color.rgb(50, 67, 85);
    private final RectF bounds;
    private boolean failed;
    private Function0 finish;
    private boolean finishPosted;
    private long lastFrameNs;
    private final Bitmap logo;
    private final Paint paint;
    private float shown;
    private float target;

    public StartupSplashView(Context context, Bitmap bitmap) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.logo = bitmap;
        this.paint = new Paint(3);
        this.bounds = new RectF();
        setClickable(true);
        setFocusable(true);
        setImportantForAccessibility(1);
        setContentDescription("خريطة تو جو بتجهز");
    }

    public static int access$getFILL$cp() {
        return FILL;
    }

    public static int access$getGROUND$cp() {
        return GROUND;
    }

    public static int access$getTRACK$cp() {
        return TRACK;
    }

    public final void setRealProgress(int value) {
        if (this.failed) {
            return;
        }
        float coerceIn = RangesKt.coerceIn(value, 0, 100);
        if (coerceIn <= this.target) {
            return;
        }
        this.target = coerceIn;
        setContentDescription("تجهيز الخريطة: " + value + "%");
        invalidate();
    }

    public final void complete(Function0 onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        if (this.failed) {
            onDone.invoke();
            return;
        }
        this.target = 100.0f;
        this.finish = onDone;
        this.lastFrameNs = 0L;
        invalidate();
    }

    public final void showError() {
        this.failed = true;
        this.finish = null;
        setContentDescription("تعذّر تجهيز الخريطة المحلية");
        invalidate();
    }

    @Override protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawColor(GROUND);
        float width = getWidth();
        float height = getHeight();
        if (width == 0.0f || height == 0.0f) {
            return;
        }
        long nanoTime = System.nanoTime();
        float dt = this.lastFrameNs == 0 ? 0.0f : RangesKt.coerceIn(
                (nanoTime - this.lastFrameNs) / 1.0E9f, 0.0f, 0.05f);
        this.lastFrameNs = nanoTime;
        if (!this.failed) {
            float f = this.shown;
            float f2 = this.target;
            if (f < f2) {
                float exp = f + ((f2 - f) * (1.0f - ((float) Math.exp(
                        (-dt) / (this.finish == null ? 0.18f : 0.05f)))));
                this.shown = exp;
                if (this.finish == null) {
                    this.shown = exp + (dt * 1.2f);
                }
                this.shown = Math.min(this.shown, this.target);
            }
        }
        if (this.finish != null && this.shown >= 99.4f) {
            this.shown = 100.0f;
        }
        float min = Math.min(width, 1.8f * height);
        float logoW = 0.7f * min;
        float logoH = (this.logo == null ? 0.2847222f
                : (float) this.logo.getHeight() / this.logo.getWidth())
                * logoW;
        float gap = min * 0.0625f;
        float barH = 0.019444445f * min;
        float barW = min * 0.72f;
        float top = (((height - logoH) - gap) - barH) * 0.5f;
        float left = (width - logoW) * 0.5f;
        float bottom = logoH + top;
        this.bounds.set(left, top, logoW + left, bottom);
        Bitmap bitmap = this.logo;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.bounds, this.paint);
        }
        float barLeft = (width - barW) * 0.5f;
        float barRight = barLeft + barW;
        float barTop = bottom + gap;
        float barBottom = barTop + barH;
        float radius = barH * 0.5f;
        this.paint.setColor(TRACK);
        canvas.drawRoundRect(barLeft, barTop, barRight, barBottom,
                radius, radius, this.paint);
        float f15 = this.shown;
        if (f15 > 0.0f) {
            float fillW = (barW * f15) / 100.0f;
            float min2 = Math.min(radius, fillW * 0.5f);
            this.paint.setColor(FILL);
            canvas.drawRoundRect(barRight - fillW, barTop, barRight,
                    barBottom, min2, min2, this.paint);
        }
        if (this.failed) {
            this.paint.setColor(-1);
            this.paint.setTextAlign(Paint.Align.CENTER);
            this.paint.setTypeface(Typefaces.INSTANCE.regular());
            this.paint.setTextSize(min * 0.045f);
            canvas.drawText("تعذّر تجهيز الخريطة المحلية", width * 0.5f,
                    barBottom + gap, this.paint);
        }
        if (this.shown < this.target) {
            postInvalidateOnAnimation();
        }
        final Function0 function0 = this.finish;
        if (function0 == null || this.shown < 100.0f || this.finishPosted) {
            return;
        }
        this.finishPosted = true;
        this.finish = null;
        Log.d(MainActivity.TAG, "startup-bar-complete at="
                + SystemClock.elapsedRealtime());
        post(new Runnable() {
            @Override public void run() {
                function0.invoke();
            }
        });
    }
    public static final class Companion {

        private Companion() {
        }

        public final int getGROUND() {
            return dev.togo.rider.offlinemap.StartupSplashView.access$getGROUND$cp();
        }

        public final int getTRACK() {
            return dev.togo.rider.offlinemap.StartupSplashView.access$getTRACK$cp();
        }

        public final int getFILL() {
            return dev.togo.rider.offlinemap.StartupSplashView.access$getFILL$cp();
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
}
