package dev.togo.rider.source18419;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.LinearInterpolator;
import dev.togo.rider.offlinemap.NavBeacon;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/**
 * 18450: نقل NavBeacon (View) كاملة من smali (jadx exit 0).
 * Style enum نُقل سورسًا بنفس الاسم الكامل وترتيب PULSE/HALO
 * (jadx فشل في استعادته)؛ when على ordinal بنفس فروع
 * WhenMappings (PULSE=1، HALO=2). orange ‏0xFFFF6B12 من smali
 * (jadx سمّاه ProfileView.AVATAR_BG وهي نفس القيمة).
 * صفر مراجع واردة خارج العنقود في tree149.
 */
public class NavBeaconSource extends View {
    private ValueAnimator animator;
    private final Paint core;
    private float cx;
    private float cy;
    private final float density;
    private final Paint halo;
    private final int orange;
    private float phase;
    private final Paint ring;
    private boolean shown;
    private NavBeacon.Style style;

    public NavBeaconSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        style = NavBeacon.Style.PULSE;
        density = getResources().getDisplayMetrics().density;
        orange = 0xFFFF6B12;
        Paint ringPaint = new Paint(1);
        ringPaint.setStyle(Paint.Style.STROKE);
        ringPaint.setStrokeWidth(dp(3.0f));
        ringPaint.setColor(orange);
        ring = ringPaint;
        Paint corePaint = new Paint(1);
        corePaint.setStyle(Paint.Style.FILL);
        corePaint.setColor(orange);
        core = corePaint;
        halo = new Paint(1);
    }

    public final NavBeacon.Style getStyle() { return style; }

    public final void setStyle(NavBeacon.Style value) {
        Intrinsics.checkNotNullParameter(value, "value");
        style = value;
        invalidate();
    }

    private final float dp(float value) { return value * density; }

    public final void setPoint(float x, float y) {
        cx = x;
        cy = y;
        shown = true;
        invalidate();
    }

    public final void hide() {
        shown = false;
        invalidate();
    }

    public final void start() {
        if (style == NavBeacon.Style.HALO || animator != null) return;
        ValueAnimator anim = ValueAnimator.ofFloat(0.0f, 1.0f);
        anim.setDuration(1400L);
        anim.setRepeatCount(-1);
        anim.setInterpolator(new LinearInterpolator());
        anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override public void onAnimationUpdate(ValueAnimator value) {
                start$lambda$3$lambda$2(
                    (NavBeacon) NavBeaconSource.this, value);
            }
        });
        anim.start();
        animator = anim;
    }

    private static final void start$lambda$3$lambda$2(
            NavBeacon this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Object value = it.getAnimatedValue();
        Intrinsics.checkNotNull(value,
            "null cannot be cast to non-null type kotlin.Float");
        ((NavBeaconSource) this$0).phase = ((Float) value).floatValue();
        this$0.invalidate();
    }

    public static void $r8$lambda$gGe4aAN6WvwROS3PizYusKWtZ6o(
            NavBeacon self, ValueAnimator value) {
        start$lambda$3$lambda$2(self, value);
    }

    public final void stop() {
        ValueAnimator anim = animator;
        if (anim != null) anim.cancel();
        animator = null;
    }

    @Override protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!shown) return;
        if (style == NavBeacon.Style.PULSE) {
            float base = dp(14.0f);
            float grow = dp(20.0f);
            float f = phase;
            ring.setAlpha(RangesKt.coerceIn((int) (255 * (1.0f - f)), 0, 255));
            canvas.drawCircle(cx, cy, base + grow * f, ring);
            canvas.drawCircle(cx, cy, dp(7.0f), core);
        } else if (style == NavBeacon.Style.HALO) {
            float radius = dp(40.0f);
            halo.setShader(new RadialGradient(cx, cy, radius,
                new int[] {0x66FF6B12, 0x22FF6B12, 0x00FF6B12},
                new float[] {0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawCircle(cx, cy, radius, halo);
            canvas.drawCircle(cx, cy, dp(8.0f), core);
        }
    }
}
