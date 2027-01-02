package dev.togo.rider.offlinemap;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.SurfaceDrawable;
import dev.togo.rider.source18419.*;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class ExpandableSurface extends FrameLayout {

    public static final float CURVE_X1 = 0.22f;
    public static final float CURVE_X2 = 0.36f;
    public static final float CURVE_Y1 = 1.0f;
    public static final float CURVE_Y2 = 1.0f;
    public static final ExpandableSurface.Companion Companion =
            new ExpandableSurface.Companion(null);
    public static final int DURATION_MS = 400;
    public static final int HEADER_DP = 43;
    public static final int PANEL_COLOR = -1;
    public static final int PANEL_DURATION_MS = 320;
    public static final int PANEL_RADIUS_DP = 22;
    public static final int RADIUS_DP = 48;
    public static final int SURFACE_COLOR = -15656921;
    public static final int TOP_RADIUS_DP = 24;
    private ValueAnimator animator;
    private int cardWidth;
    private final FrameLayout content;
    private float contentRevealAt;
    private final float density;
    private int frameFromH;
    private int frameFromLeft;
    private int frameFromW;
    private int frameToH;
    private int frameToLeft;
    private int frameToW;
    private ExpandableSurface.Motion motion;
    private int notchColor;
    private int notchHeightPx;
    private final Paint notchPaint;
    private int notchRoom;
    private int notchWidthPx;
    private int notchX;
    private Function1 onProgress;
    private int openHeight;
    private final Paint shadowPaint;
    private int startCentre;
    private final ExpandableSurface.Style style;
    private final View surfaceView;

    public ExpandableSurface(Context context,
            ExpandableSurface.Style style, int i,
            DefaultConstructorMarker marker) {
        this(context, (i & 2) != 0 ? ExpandableSurface.Style.CARD : style);
    }

    public ExpandableSurface(Context context,
            ExpandableSurface.Style style) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(style, "style");
        this.style = style;
        this.density = getResources().getDisplayMetrics().density;
        View view = new View(context);
        view.setId(R.id.surface_background);
        SurfaceDrawable surfaceDrawable =
                new SurfaceDrawable(style.getColor());
        surfaceDrawable.setTopRadius(dp(style.getTopRadiusDp()));
        surfaceDrawable.setBottomRadius(dp(style.getRadiusDp()));
        view.setBackground(surfaceDrawable);
        this.surfaceView = view;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id.surface_content);
        frameLayout.setClipChildren(true);
        this.content = frameLayout;
        setClipChildren(true);
        FrameLayout.LayoutParams layoutParams =
                new FrameLayout.LayoutParams(0, dp(43));
        layoutParams.gravity = 51;
        addView(view, layoutParams);
        FrameLayout.LayoutParams layoutParams2 =
                new FrameLayout.LayoutParams(-1, 0);
        layoutParams2.gravity = 48;
        addView(frameLayout, layoutParams2);
        this.motion = ExpandableSurface.Motion.MORPH;
        this.notchX = -1;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        this.shadowPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        this.notchPaint = paint2;
    }

    private final int dp(int value) {
        return (int) (value * this.density);
    }

    public final FrameLayout getContent() {
        return this.content;
    }

    public final float getContentRevealAt() {
        return this.contentRevealAt;
    }

    public final void setContentRevealAt(float f) {
        this.contentRevealAt = f;
    }

    public final Function1 getOnProgress() {
        return this.onProgress;
    }

    public final void setOnProgress(Function1 function1) {
        this.onProgress = function1;
    }

    public final ExpandableSurface.Motion getMotion() {
        return this.motion;
    }

    public final void setMotion(ExpandableSurface.Motion motion) {
        Intrinsics.checkNotNullParameter(motion, "<set-?>");
        this.motion = motion;
    }

    public static void setNotch$default(ExpandableSurface self, int x,
            int widthPx, int heightPx, int color, int visiblePx, int mask,
            Object marker) {
        if ((mask & 0x10) != 0) {
            visiblePx = heightPx;
        }
        self.setNotch(x, widthPx, heightPx, color, visiblePx);
    }

    public final void setNotch(int xInSurface, int widthPx, int heightPx,
            int color, int visiblePx) {
        this.notchX = xInSurface;
        this.notchWidthPx = widthPx;
        this.notchHeightPx = heightPx;
        this.notchColor = color;
        this.notchRoom = visiblePx;
        setPadding(0, visiblePx, 0, 0);
        requestLayout();
        invalidate();
    }

    private final void drawShadow(Canvas canvas) {
        if (this.surfaceView.getWidth() <= 0
                || this.surfaceView.getHeight() <= 0) {
            return;
        }
        float height = this.surfaceView.getHeight() / 2.0f;
        float min = Math.min(dp(this.style.getTopRadiusDp()), height);
        float min2 = Math.min(dp(this.style.getRadiusDp()), height);
        Path path = new Path();
        path.addRoundRect(new RectF(this.surfaceView.getLeft(),
                this.surfaceView.getTop(), this.surfaceView.getRight(),
                this.surfaceView.getBottom()),
                new float[]{min, min, min, min, min2, min2, min2, min2},
                Path.Direction.CW);
        int save = canvas.save();
        canvas.clipRect(0.0f, this.surfaceView.getTop(), getWidth(),
                getHeight());
        this.shadowPaint.setShadowLayer(dp(7), 0.0f, dp(3),
                Color.argb(51, 0, 0, 0));
        canvas.drawPath(path, this.shadowPaint);
        this.shadowPaint.setShadowLayer(dp(34), 0.0f, dp(16),
                Color.argb(77, 0, 0, 0));
        canvas.drawPath(path, this.shadowPaint);
        this.shadowPaint.clearShadowLayer();
        canvas.restoreToCount(save);
    }

    public static void open$default(ExpandableSurface self, int i, int i2,
            int i3, int i4, int mask, Object marker) {
        if ((mask & 8) != 0) {
            i4 = -1;
        }
        self.open(i, i2, i3, i4);
    }

    public final void open(int startWidthPx, int heightPx, int parentWidthPx,
            int startCentreX) {
        this.openHeight = heightPx;
        this.cardWidth = parentWidthPx;
        if (startCentreX < 0) {
            startCentreX = parentWidthPx / 2;
        }
        this.startCentre = startCentreX;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        }
        layoutParams.height = this.notchRoom + heightPx;
        setLayoutParams(layoutParams);
        requestLayout();
        play(startWidthPx, heightPx, true);
        Log.i("RiderSurface", "surface-open start_w=" + startWidthPx
                + " h=" + heightPx);
    }

    public final void close() {
        if (this.openHeight <= 0) {
            return;
        }
        play((int) (this.cardWidth * 0.4f), dp(43), false);
        Log.i("RiderSurface", "surface-close");
    }

    private final void play(int startWidthPx, int targetHeightPx,
            boolean forward) {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.motion == ExpandableSurface.Motion.SCALE) {
            playScale(startWidthPx, targetHeightPx, forward);
            return;
        }
        int i = forward ? startWidthPx : this.cardWidth;
        int i2 = forward ? this.cardWidth : startWidthPx;
        int i3 = forward ? this.startCentre - (startWidthPx / 2) : 0;
        int i4 = forward ? 0 : this.startCentre - (startWidthPx / 2);
        int dp = forward ? dp(43) : this.openHeight;
        if (forward) {
            targetHeightPx = this.openHeight + this.notchRoom;
        }
        FrameLayout frameLayout = this.content;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, 0);
        }
        layoutParams.height = this.openHeight;
        frameLayout.setLayoutParams(layoutParams);
        this.frameFromW = i;
        this.frameToW = i2;
        this.frameFromH = dp;
        this.frameToH = targetHeightPx;
        this.frameFromLeft = i3;
        this.frameToLeft = i4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f));
        ofFloat.addUpdateListener(
                new ValueAnimator.AnimatorUpdateListener() {
                    @Override public void onAnimationUpdate(
                            ValueAnimator animator) {
                        Object animatedValue = animator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue,
                                "null cannot be cast to non-null type kotlin.Float");
                        applyProgress(((Float) animatedValue).floatValue());
                    }
                });
        ofFloat.start();
        this.animator = ofFloat;
    }

    private final void playScale(int startWidthPx, int targetHeightPx,
            final boolean forward) {
        FrameLayout frameLayout = this.content;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, 0);
        }
        layoutParams.height = this.openHeight;
        frameLayout.setLayoutParams(layoutParams);
        int i = this.cardWidth;
        this.frameFromW = i;
        this.frameToW = i;
        int i2 = this.openHeight + this.notchRoom;
        this.frameFromH = i2;
        this.frameToH = i2;
        this.frameFromLeft = 0;
        this.frameToLeft = 0;
        applyProgress(1.0f);
        this.surfaceView.setPivotX(this.startCentre);
        this.surfaceView.setPivotY(0.0f);
        this.surfaceView.setScaleX(forward ? 0.12f : 1.0f);
        this.surfaceView.setScaleY(forward ? 0.12f : 1.0f);
        this.surfaceView.setAlpha(forward ? 0.0f : 1.0f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(320L);
        ofFloat.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
        ofFloat.addUpdateListener(
                new ValueAnimator.AnimatorUpdateListener() {
                    @Override public void onAnimationUpdate(
                            ValueAnimator animator) {
                        Object animatedValue = animator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue,
                                "null cannot be cast to non-null type kotlin.Float");
                        float floatValue =
                                ((Float) animatedValue).floatValue();
                        float f = forward ? (0.88f * floatValue) + 0.12f
                                : 1.0f - (0.88f * floatValue);
                        surfaceView.setScaleX(f);
                        surfaceView.setScaleY(f);
                        surfaceView.setAlpha(
                                forward ? floatValue : 1.0f - floatValue);
                        Function1 function1 = onProgress;
                        if (function1 != null) {
                            function1.invoke(Float.valueOf(forward
                                    ? floatValue : 1.0f - floatValue));
                        }
                    }
                });
        ofFloat.start();
        this.animator = ofFloat;
        Log.i("RiderSurface", "surface-scale-open forward=" + forward);
    }

    private final void applyRadius() {
        ViewGroup.LayoutParams layoutParams =
                this.surfaceView.getLayoutParams();
        if (layoutParams != null) {
            float f = layoutParams.height / 2.0f;
            Drawable background = this.surfaceView.getBackground();
            SurfaceDrawable surfaceDrawable =
                    background instanceof SurfaceDrawable
                            ? (SurfaceDrawable) background : null;
            if (surfaceDrawable != null) {
                surfaceDrawable.setTopRadius(
                        Math.min(dp(this.style.getTopRadiusDp()), f));
                surfaceDrawable.setBottomRadius(
                        Math.min(dp(this.style.getRadiusDp()), f));
                surfaceDrawable.invalidateSelf();
            }
        }
    }

    public final void applyProgress(float f) {
        View view = this.surfaceView;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 =
                layoutParams instanceof FrameLayout.LayoutParams
                        ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(0, 0);
        }
        layoutParams2.width = (int) (this.frameFromW
                + ((this.frameToW - this.frameFromW) * f));
        layoutParams2.height = (int) (this.frameFromH
                + ((this.frameToH - this.frameFromH) * f));
        layoutParams2.leftMargin = (int) (this.frameFromLeft
                + ((this.frameToLeft - this.frameFromLeft) * f));
        view.setLayoutParams(layoutParams2);
        applyRadius();
        Function1 function1 = this.onProgress;
        if (function1 != null) {
            function1.invoke(Float.valueOf(f));
        }
        float f2 = this.contentRevealAt;
        if (f2 > 0.0f) {
            this.content.setVisibility(f < f2 ? 4 : 0);
        }
        this.surfaceView.requestLayout();
    }

    public final void seekTo(float f) {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        applyProgress(f);
    }

    public final void reset() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        View view = this.surfaceView;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 =
                layoutParams instanceof FrameLayout.LayoutParams
                        ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(0, 0);
        }
        layoutParams2.width = 0;
        layoutParams2.height = dp(43);
        layoutParams2.leftMargin = 0;
        view.setLayoutParams(layoutParams2);
        this.surfaceView.requestLayout();
    }

    @Override protected void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getLayerType() != 1) {
            setLayerType(1, null);
        }
        drawShadow(canvas);
        int save = canvas.save();
        canvas.clipRect(this.surfaceView.getLeft(), this.surfaceView.getTop(),
                this.surfaceView.getRight(), this.surfaceView.getBottom());
        super.dispatchDraw(canvas);
        canvas.restoreToCount(save);
        drawNotch(canvas);
    }

    private final void drawNotch(Canvas canvas) {
        int i = this.notchX;
        if (i < 0 || this.notchWidthPx <= 0 || this.notchHeightPx <= 0) {
            return;
        }
        float f = i;
        if (f < 0.0f || f > getWidth()) {
            return;
        }
        float f2 = this.notchWidthPx / 2.0f;
        float top = this.surfaceView.getTop() - this.notchRoom;
        this.notchPaint.setColor(this.notchColor);
        canvas.drawRoundRect(new RectF(f - f2, top, f + f2,
                this.notchHeightPx + top), dp(3), dp(3), this.notchPaint);
    }
    public static final class Companion {

        private Companion() {
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
        public static enum Style {
            CARD(-15656921, 48, 24),
            PANEL(-1, 22, 22);
            private final int color;
            private final int radiusDp;
            private final int topRadiusDp;
            Style(int color, int radiusDp, int topRadiusDp) {
                this.color = color;
                this.radiusDp = radiusDp;
                this.topRadiusDp = topRadiusDp;
            }
            Style(int color, int radiusDp, int topRadiusDp, int mask,
                    DefaultConstructorMarker marker) {
                this(color, radiusDp, (mask & 4) != 0 ? radiusDp : topRadiusDp);
            }
            public final int getColor() { return color; }
            public final int getRadiusDp() { return radiusDp; }
            public final int getTopRadiusDp() { return topRadiusDp; }
            private static final EnumEntries $ENTRIES =
                EnumEntriesKt.enumEntries(values());
            public static EnumEntries getEntries() { return $ENTRIES; }
        }
        public static enum Motion {
            MORPH, SCALE;
            private static final EnumEntries $ENTRIES =
                EnumEntriesKt.enumEntries(values());
            public static EnumEntries getEntries() { return $ENTRIES; }
        }
}
