package dev.togo.rider.offlinemap.nav;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.nav.ControlKind;
import dev.togo.rider.offlinemap.nav.HeadingArrow;
import dev.togo.rider.offlinemap.nav.ManeuverTypeNames;
import dev.togo.rider.offlinemap.nav.NavFormat;
import dev.togo.rider.offlinemap.nav.NavState;
import dev.togo.rider.offlinemap.nav.NavStation;
import dev.togo.rider.offlinemap.nav.NavStyle;
import dev.togo.rider.offlinemap.nav.RouteStepView;
import dev.togo.rider.offlinemap.nav.StatusStrip;
import dev.togo.rider.offlinemap.nav.TurnIcon;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.TurnSide;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NavOverlay extends FrameLayout {

    private final NavOverlay.PillView altPill;
    private final LinearLayout altRow;
    private final NavOverlay.BannerView banner;
    private int bannerInsetPx;
    private final Typeface digitsFace;
    private final NavOverlay.MarkersView markers;
    private final NavOverlay.ControlView mute;
    private Function1 onAlternative;
    private Function0 onClose;
    private Function1 onFollowMode;
    private Function0 onMuteToggle;
    private Function0 onRecenter;
    private Function1 onVisible;
    private Typeface overlayTypeface;
    private final NavOverlay.ControlView overview;
    private Function2 project;
    private ValueAnimator rotationAnimator;
    private float shownRotation;
    private final NavOverlay.ControlView speed;
    private NavState state;
    private final StatusStrip statusPill;
    private TextView streetPill;
    private Typeface typeface;

    private static final float drawTurnGlyph$px(float f, float f2, float f3) {
        return f + ((f3 - 32.0f) * f2);
    }

    private static final float drawTurnGlyph$py(float f, float f2, float f3) {
        return f + ((f3 - 32.0f) * f2);
    }

    private void nav053MakeStreetPill(Context context) {
        try {
            TextView textView = new TextView(context);
            this.streetPill = textView;
            float f = context.getResources().getDisplayMetrics().density;
            textView.setMaxWidth((int) (context.getResources().getDisplayMetrics().widthPixels * 0.56f));
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setTextSize(1, 15.0f);
            textView.setTextColor(-15656921);
            textView.setTypeface(Typeface.create(textView.getTypeface(), 1));
            Typeface typeface = this.typeface;
            if (typeface != null) {
                textView.setTypeface(Typeface.create(typeface, 1));
            }
            textView.setLineSpacing(0.0f, 1.5f);
            textView.setGravity(17);
            int i = (int) (18.0f * f);
            int i2 = (int) (7.0f * f);
            textView.setPadding(i, i2, i, i2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(17.0f * f);
            textView.setBackground(gradientDrawable);
            textView.setElevation(3.0f * f);
            textView.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 81;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = NavStyle.INSTANCE.getSafeAreaBottomPx() + ((int) (172.0f * f));
            addView(textView, layoutParams);
        } catch (Throwable unused) {
        }
    }

    private void nav053UpdateStreet(NavState navState) {
        try {
            TextView textView = this.streetPill;
            if (textView != null) {
                String str = Nav053.street;
                if (!navState.getArrived() && !navState.getFallback() && str != null) {
                    String trim = str.trim();
                    if (trim.length() != 0) {
                        textView.setText(trim);
                        int width = getWidth();
                        if (width > 0) {
                            textView.setMaxWidth((int) (width * 0.56f));
                        }
                        textView.setVisibility(0);
                        textView.bringToFront();
                        return;
                    }
                }
                textView.setVisibility(8);
            }
        } catch (Throwable unused) {
        }
    }

    @Override
    protected void onAttachedToWindow() {
        int systemWindowInsetBottom;
        super.onAttachedToWindow();
        try {
            WindowInsets rootWindowInsets = getRootWindowInsets();
            if (rootWindowInsets == null || (systemWindowInsetBottom = rootWindowInsets.getSystemWindowInsetBottom()) < 0) {
                return;
            }
            NavStyle.INSTANCE.setSafeAreaBottomPx(systemWindowInsetBottom);
        } catch (Throwable unused) {
        }
    }
    public NavOverlay(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Typeface DEFAULT = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.typeface = DEFAULT;
        Typeface create = Typeface.create(Typeface.SANS_SERIF, 1);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        this.digitsFace = create;
        NavOverlay.BannerView bannerView = new NavOverlay.BannerView((NavOverlay) this, context);
        this.banner = bannerView;
        NavOverlay.PillView pillView = new NavOverlay.PillView((NavOverlay) this, context);
        this.altPill = pillView;
        pillView.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(GravityCompat.END);
        this.altRow = linearLayout;
        Typeface DEFAULT2 = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT2, "DEFAULT");
        this.overlayTypeface = DEFAULT2;
        StatusStrip statusStrip = new StatusStrip(context);
        this.statusPill = statusStrip;
        NavOverlay.MarkersView markersView = new NavOverlay.MarkersView((NavOverlay) this, context);
        this.markers = markersView;
        NavOverlay.ControlView controlView = new NavOverlay.ControlView((NavOverlay) this, context);
        this.mute = controlView;
        NavOverlay.ControlView controlView2 = new NavOverlay.ControlView((NavOverlay) this, context);
        this.speed = controlView2;
        NavOverlay.ControlView controlView3 = new NavOverlay.ControlView((NavOverlay) this, context);
        this.overview = controlView3;
        this.state = new NavState(false, false, 0.0d, null, null, 0.0d, null, null, null, null, null, false, false, false, null, null, 0.0d, 0.0d, null, false, 0.0d, 2097151, null);
        setWillNotDraw(true);
        addView(markersView, new FrameLayout.LayoutParams(-1, -1));
        addView(bannerView, new FrameLayout.LayoutParams(-1, -2));
        addView(pillView, new FrameLayout.LayoutParams(-2, -2));
        addView(linearLayout, new FrameLayout.LayoutParams(-2, -2));
        addView(statusStrip, new FrameLayout.LayoutParams(-2, -2));
        addView(controlView, new FrameLayout.LayoutParams(-2, -2));
        addView(controlView2, new FrameLayout.LayoutParams(-2, -2));
        addView(controlView3, new FrameLayout.LayoutParams(-2, -2));
        pillView.setNavy(true);
        bannerView.setOnClose(new Function0() {
            public Object invoke() {
                Function0 fn = NavOverlay.this.getOnClose();
                if (fn != null) {
                    fn.invoke();
                }
                return Unit.INSTANCE;
            }
        });
        controlView.setOnTap(new Function0() {
            public Object invoke() {
                Function0 fn = NavOverlay.this.getOnMuteToggle();
                if (fn != null) {
                    fn.invoke();
                }
                return Unit.INSTANCE;
            }
        });
        controlView3.setOnTap(new Function0() {
            public Object invoke() {
                Function1 fn = NavOverlay.this.getOnFollowMode();
                if (fn != null) {
                    // 18380: 498 toggles overview on NV.ov, not on
                    // follow; paused (pan) must reach overview,
                    // not recenter. navOverview101 is NV.ov.
                    fn.invoke(Boolean.valueOf(Nav053.navOverview101));
                }
                return Unit.INSTANCE;
            }
        });
        controlView.setKind(ControlKind.MUTE);
        controlView2.setKind(ControlKind.SPEED);
        controlView3.setKind(ControlKind.OVERVIEW);
        setVisibility(8);
        this.shownRotation = Float.NaN;
        nav053MakeStreetPill(context);
    }

    public static final Typeface access$getTypeface$p(NavOverlay navOverlay) {
        return ((NavOverlay) navOverlay).typeface;
    }

    public static final float access$smoothRotation(NavOverlay navOverlay, float f) {
        return ((NavOverlay) navOverlay).smoothRotation(f);
    }

    public final int getBannerInsetPx() {
        return this.bannerInsetPx;
    }

    public final void setBannerInsetPx(int i) {
        this.bannerInsetPx = i;
        requestLayout();
    }

    private final int systemTopInset() {
        WindowInsets rootWindowInsets = getRootWindowInsets();
        if (rootWindowInsets == null) {
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return rootWindowInsets.getInsets(WindowInsets.Type.systemBars()).top;
        }
        return rootWindowInsets.getSystemWindowInsetTop();
    }

    public final int topBlockHeightPx() {
        return ((int) ((NavStyle.INSTANCE.bannerMarginTopDp() + NavStyle.INSTANCE.bannerHeightDp() + 8.0f) * getResources().getDisplayMetrics().density)) + this.bannerInsetPx;
    }

    public final boolean bannerVisibleForTest() {
        return this.state.getHasRoute();
    }

    public final View bannerViewForTest() {
        return this.banner;
    }

    public final void showStatus(String text) {
        this.statusPill.setText(text);
        this.statusPill.setWeakFix(true);
        String str = text;
        this.statusPill.setVisibility((str == null || str.length() == 0) ? 8 : 0);
        requestLayout();
        invalidate();
    }

    public final boolean hasRouteForTest() {
        return this.state.getHasRoute();
    }

    public final Function0 getOnClose() {
        return this.onClose;
    }

    public final void setOnClose(Function0 function0) {
        this.onClose = function0;
    }

    public final Function1 getOnAlternative() {
        return this.onAlternative;
    }

    public final void setOnAlternative(Function1 function1) {
        this.onAlternative = function1;
    }

    public final Function0 getOnMuteToggle() {
        return this.onMuteToggle;
    }

    public final void setOnMuteToggle(Function0 function0) {
        this.onMuteToggle = function0;
    }

    public final Function0 getOnRecenter() {
        return this.onRecenter;
    }

    public final void setOnRecenter(Function0 function0) {
        this.onRecenter = function0;
    }

    public final Function1 getOnFollowMode() {
        return this.onFollowMode;
    }

    public final void setOnFollowMode(Function1 function1) {
        this.onFollowMode = function1;
    }

    public final Typeface distanceDigitsFace() {
        return this.digitsFace;
    }

    public final float distanceTextSizePx() {
        return NavStyle.INSTANCE.distanceTextSp() * getResources().getDisplayMetrics().density;
    }

    public final List stationScreenPoints() {
        return this.markers.screenPoints();
    }

    public final String bannerDistanceText() {
        return this.banner.currentDistance();
    }

    public final String bannerInstructionText() {
        return this.banner.currentInstruction();
    }

    public final TurnIcon.Shape turnIconShape(ManeuverType type, TurnSide side) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(side, "side");
        return TurnIcon.INSTANCE.shape(type, side);
    }

    public final String cameraModeLabel() {
        return this.state.getFollow() ? "follow" : "overview";
    }

    public final void setTypeface(Typeface tf) {
        Intrinsics.checkNotNullParameter(tf, "tf");
        this.overlayTypeface = tf;
        this.typeface = tf;
        this.banner.setTf(tf);
        this.altPill.setTf(tf);
        this.statusPill.setTf(tf);
        this.speed.setTf(tf);
        invalidateAll();
    }

    public final void bindProjection(Function2 fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        this.project = fn;
        this.markers.setProject(fn);
    }

    public final void refreshMarkers() {
        this.markers.invalidate();
    }

    public final Function1 getOnVisible() {
        return this.onVisible;
    }

    public final void setOnVisible(Function1 function1) {
        this.onVisible = function1;
    }

    public final void show(boolean on) {
        setVisibility(on ? 0 : 8);
        Function1 function1 = this.onVisible;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(on));
        }
        if (on) {
            return;
        }
        this.state = new NavState(false, false, 0.0d, null, null, 0.0d, null, null, null, null, null, false, false, false, null, null, 0.0d, 0.0d, null, false, 0.0d, 2097151, null);
        invalidateAll();
        this.altPill.setVisibility(8);
    }

    public final void setStations(List stations) {
        Intrinsics.checkNotNullParameter(stations, "stations");
        NavState copy$default = NavState.copy$default(this.state, false, false, 0.0d, null, null, 0.0d, null, null, null, null, null, false, false, false, null, stations, 0.0d, 0.0d, null, false, 0.0d, 2064383, null);
        this.state = copy$default;
        this.markers.apply(copy$default);
        requestLayout();
        invalidate();
    }

    public final int stationCount() {
        return this.state.getStations().size();
    }

    public final void update(NavState next) {
        Intrinsics.checkNotNullParameter(next, "next");
        this.state = next;
        this.banner.apply(next);
        this.altPill.setText(next.getAlternative());
        this.altPill.setIconStep(next.getFollowing());
        String alternative = next.getAlternative();
        this.altPill.setVisibility(
                alternative == null || alternative.length() == 0 ? 8 : 0);
        renderAlternatives(next.getAltLabels());
        this.statusPill.setText(next.getStatus());
        String status = next.getStatus();
        this.statusPill.setWeakFix(status != null
                && StringsKt.contains$default((CharSequence) status,
                        (CharSequence) "GPS", false, 2, (Object) null));
        String status2 = next.getStatus();
        this.statusPill.setVisibility(
                status2 == null || status2.length() == 0 ? 8 : 0);
        this.speed.setText(next.getSpeedText());
        this.mute.setMuted(next.getMuted());
        this.overview.setActive(next.getFollow());
        this.overview.setKind(next.getFollow() ? ControlKind.OVERVIEW
                : Nav053.navOverview101 ? ControlKind.FOLLOW
                : ControlKind.OVERVIEW);
        this.markers.apply(next);
        nav053UpdateStreet(next);
        requestLayout();
    }

    private final void renderAlternatives(List labels) {
        if (labels.isEmpty()) {
            if (this.altRow.getVisibility() != 8) {
                this.altRow.removeAllViews();
                this.altRow.setTag(null);
                this.altRow.setVisibility(8);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(this.altRow.getTag(), labels)) {
            this.altRow.removeAllViews();
            float f = getResources().getDisplayMetrics().density;
            int i = 0;
            for (Object obj : labels) {
                final int index = i;
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TextView textView = new TextView(getContext());
                String str = (String) obj;
                textView.setText(str);
                textView.setTextColor(-15785416);
                textView.setTextSize(13.0f);
                textView.setTypeface(this.overlayTypeface);
                textView.setGravity(17);
                int i3 = (int) (12 * f);
                int i4 = (int) (7 * f);
                textView.setPadding(i3, i4, i3, i4);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(18.0f * f);
                gradientDrawable.setColor(-1);
                textView.setBackground(gradientDrawable);
                textView.setClickable(true);
                textView.setContentDescription(str);
                textView.setOnClickListener(new View.OnClickListener() { // from class: dev.togo.rider.offlinemap.nav.NavOverlay$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        renderAlternatives$lambda$5$lambda$4$lambda$3((NavOverlay) NavOverlay.this, index, view);
                    }
                });
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i > 0) {
                    layoutParams.topMargin = (int) (6 * f);
                }
                this.altRow.addView(textView, layoutParams);
                i = i2;
            }
            this.altRow.setTag(labels);
        }
        this.altRow.setVisibility(0);
    }

    private static final void renderAlternatives$lambda$5$lambda$4$lambda$3(NavOverlay this$0, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1 function1 = ((NavOverlay) this$0).onAlternative;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    private final void invalidateAll() {
        this.banner.invalidate();
        this.altPill.invalidate();
        this.statusPill.invalidate();
        this.speed.invalidate();
        this.mute.invalidate();
        this.overview.invalidate();
        this.markers.invalidate();
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        placeChildren(right - left, bottom - top);
    }

    private final void placeChildren(int w, int h) {
        float f = getResources().getDisplayMetrics().density;
        int i = (int) (10.0f * f);
        int bannerMarginTopDp = ((int) (NavStyle.INSTANCE.bannerMarginTopDp() * f)) + this.bannerInsetPx + systemTopInset();
        int i2 = w - (i * 2);
        int heightFor = this.banner.heightFor(i2, NavStyle.INSTANCE.bannerHeightDp() * f);
        this.banner.measure(View.MeasureSpec.makeMeasureSpec(i2, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(heightFor, View.MeasureSpec.EXACTLY));
        int i3 = w - i;
        int i4 = heightFor + bannerMarginTopDp;
        this.banner.layout(i, bannerMarginTopDp, i3, i4);
        int altPillHeightDp = (int) (NavStyle.INSTANCE.altPillHeightDp() * f);
        this.statusPill.measure(View.MeasureSpec.makeMeasureSpec(w, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        boolean z = this.statusPill.getVisibility() == 0;
        int measuredHeight = z ? this.statusPill.getMeasuredHeight() : 0;
        int i5 = i4 + (z ? (int) (f * 6.0f) : 0);
        int measuredWidth = this.statusPill.getMeasuredWidth();
        int i6 = (w - measuredWidth) / 2;
        this.statusPill.layout(i6, i5, measuredWidth + i6, i5 + measuredHeight);
        int i7 = 0;
        if (z) {
            int i8 = (int) (6.0f * f);
            i7 = i8 + i8 + measuredHeight;
        }
        int i9 = (int) (2.0f * f);
        if (this.altPill.getVisibility() == 0) {
            i9 = i9 + altPillHeightDp + ((int) (8.0f * f));
        }
        LinearLayout linearLayout = this.altRow;
        if (linearLayout.getVisibility() == 0) {
            linearLayout.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            measuredHeight = measuredHeight;
            i9 = i9 + linearLayout.getMeasuredHeight() + ((int) (8.0f * f));
        }
        StatusStrip statusStrip = this.statusPill;
        int measuredWidth2 = statusStrip.getMeasuredWidth();
        int i10 = (w - measuredWidth2) / 2;
        int i11 = i5 + i9;
        int i12 = i11 + measuredHeight;
        statusStrip.layout(i10, i11, measuredWidth2 + i10, i12);
        int i13 = (i11 - i12) + measuredHeight + (z ? ((int) (6.0f * f)) + measuredHeight : 0);
        int i14 = (int) (8.0f * f);
        int i15 = (i13 + i14) - i7;
        int bottom = this.banner.getBottom() + i14;
        this.altPill.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(altPillHeightDp, View.MeasureSpec.EXACTLY));
        int measuredWidth3 = this.altPill.getMeasuredWidth();
        int i16 = i3 - measuredWidth3;
        int i17 = altPillHeightDp + bottom;
        this.altPill.layout(i16, bottom, measuredWidth3 + i16, i17);
        if (this.altRow.getVisibility() == 0) {
            if (this.altPill.getVisibility() != 0) {
                i17 = (i17 - altPillHeightDp) - i14;
            }
            int i18 = i17 + i14;
            this.altRow.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            this.altRow.layout(i3 - this.altRow.getMeasuredWidth(), i18, i3, this.altRow.getMeasuredHeight() + i18);
        }
        int peekHeightPx = NavStyle.INSTANCE.getPeekHeightPx();
        int safeAreaBottomPx = (h - (peekHeightPx <= 0 ? (int) (172.0f * f) : peekHeightPx + ((int) (32.0f * f)))) - NavStyle.INSTANCE.getSafeAreaBottomPx();
        int controlSizeDp = (int) (NavStyle.INSTANCE.controlSizeDp() * f);
        int controlGapDp = (int) (NavStyle.INSTANCE.controlGapDp() * f);
        int controlInsetDp = (int) (NavStyle.INSTANCE.controlInsetDp() * f);
        List listOf = CollectionsKt.listOf((Object[]) new NavOverlay.ControlView[]{this.mute, this.speed, this.overview});
        int size = safeAreaBottomPx - ((listOf.size() * controlSizeDp) + ((listOf.size() - 1) * controlGapDp));
        int i19 = 0;
        for (Object obj : listOf) {
            int i20 = i19 + 1;
            if (i19 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            NavOverlay.ControlView controlView = (NavOverlay.ControlView) obj;
            int i21 = (i19 * (controlSizeDp + controlGapDp)) + size;
            controlView.measure(View.MeasureSpec.makeMeasureSpec(controlSizeDp, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(controlSizeDp, View.MeasureSpec.EXACTLY));
            int i22 = (w - controlInsetDp) - controlSizeDp;
            controlView.layout(i22, i21, i22 + controlSizeDp, i21 + controlSizeDp);
            i19 = i20;
        }
        this.markers.measure(View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(h, View.MeasureSpec.EXACTLY));
        this.markers.layout(0, 0, w, h);
        TextView textView = this.streetPill;
        if (textView != null) {
            textView.measure(Integer.MIN_VALUE | w, 0);
            int measuredWidth4 = textView.getMeasuredWidth();
            int measuredHeight2 = textView.getMeasuredHeight();
            int peekHeightPx2 = NavStyle.INSTANCE.getPeekHeightPx();
            int i23 = (w - measuredWidth4) / 2;
            int safeAreaBottomPx2 = (h - (peekHeightPx2 <= 0 ? ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).bottomMargin : (peekHeightPx2 + ((int) (32.0f * this.mute.getResources().getDisplayMetrics().density))) + NavStyle.INSTANCE.getSafeAreaBottomPx())) - measuredHeight2;
            textView.layout(i23, safeAreaBottomPx2, i23 + measuredWidth4, safeAreaBottomPx2 + measuredHeight2);
        }
    }

    private final void drawThenGlyph(Canvas canvas, float cx, float cy, float size, float d) {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(d * 2.0f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        Path path = new Path();
        float f = (0.6f * size) + cy;
        path.moveTo((0.5f * size) + cx, f);
        float f2 = 0.4f * size;
        float f3 = cx - f2;
        path.lineTo(f3, f);
        float f4 = cy - f2;
        path.lineTo(f3, f4);
        float f5 = (0.2f * size) + cx;
        path.lineTo(f5, f4);
        canvas.drawPath(path, paint);
        Path path2 = new Path();
        path2.moveTo(f5, cy - (0.9f * size));
        path2.lineTo(cx + (0.75f * size), f4);
        path2.lineTo(f5, cy + (size * 0.1f));
        canvas.drawPath(path2, paint);
    }

    private final float smoothRotation(float target) {
        if (Float.isNaN(this.shownRotation)) {
            this.shownRotation = target;
            return target;
        }
        float f = ((((target - this.shownRotation) % 360.0f) + 540.0f) % 360.0f) - 180.0f;
        if (Math.abs(f) < 0.5f) {
            return this.shownRotation;
        }
        ValueAnimator valueAnimator = this.rotationAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f);
        ofFloat.setDuration(330L);
        ofFloat.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.2f, 1.0f));
        final float f2 = this.shownRotation;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dev.togo.rider.offlinemap.nav.NavOverlay$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                smoothRotation$lambda$8$lambda$7((NavOverlay) NavOverlay.this, f2, valueAnimator2);
            }
        });
        ofFloat.start();
        this.rotationAnimator = ofFloat;
        return this.shownRotation;
    }

    private static final void smoothRotation$lambda$8$lambda$7(NavOverlay this$0, float f, ValueAnimator a) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(a, "a");
        Object animatedValue = a.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((NavOverlay) this$0).shownRotation = f + ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    public static void drawTurnGlyph$default(NavOverlay navOverlay, Canvas canvas, RouteStepView routeStepView, float f, float f2, float f3, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            z = false;
        }
        ((NavOverlay) navOverlay).drawTurnGlyph(canvas, routeStepView, f, f2, f3, z);
    }

    private final void drawTurnGlyph(Canvas canvas, RouteStepView step, float cx, float cy, float size, boolean arrived) {
        ManeuverType straight;
        TurnSide turnSide;
        if (step == null || (straight = step.getType()) == null) {
            straight = ManeuverTypeNames.INSTANCE.getSTRAIGHT();
        }
        if (step == null || (turnSide = step.getSide()) == null) {
            turnSide = TurnSide.NONE;
        }
        TurnIcon.Shape shape = TurnIcon.INSTANCE.shape(straight, turnSide);
        float f = size / 64.0f;
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(6.0f * f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        Paint paint2 = new Paint(1);
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.FILL);
        if (shape.getKind() == TurnIcon.Kind.PIN) {
            Path path = new Path();
            path.moveTo(drawTurnGlyph$px(cx, f, 32.0f), drawTurnGlyph$py(cy, f, 8.0f));
            path.arcTo(new RectF(drawTurnGlyph$px(cx, f, 18.0f), drawTurnGlyph$py(cy, f, 8.0f), drawTurnGlyph$px(cx, f, 46.0f), drawTurnGlyph$py(cy, f, 36.0f)), -90.0f, -180.0f, false);
            path.cubicTo(drawTurnGlyph$px(cx, f, 18.0f), drawTurnGlyph$py(cy, f, 33.0f), drawTurnGlyph$px(cx, f, 32.0f), drawTurnGlyph$py(cy, f, 54.0f), drawTurnGlyph$px(cx, f, 32.0f), drawTurnGlyph$py(cy, f, 54.0f));
            path.cubicTo(drawTurnGlyph$px(cx, f, 32.0f), drawTurnGlyph$py(cy, f, 54.0f), drawTurnGlyph$px(cx, f, 46.0f), drawTurnGlyph$py(cy, f, 33.0f), drawTurnGlyph$px(cx, f, 46.0f), drawTurnGlyph$py(cy, f, 22.0f));
            path.arcTo(new RectF(drawTurnGlyph$px(cx, f, 18.0f), drawTurnGlyph$py(cy, f, 8.0f), drawTurnGlyph$px(cx, f, 46.0f), drawTurnGlyph$py(cy, f, 36.0f)), 90.0f, -180.0f, false);
            path.close();
            canvas.drawPath(path, paint2);
            Paint paint3 = new Paint(1);
            paint3.setColor(arrived ? -15368131 : -890341);
            paint3.setStyle(Paint.Style.FILL);
            canvas.drawCircle(drawTurnGlyph$px(cx, f, 32.0f), drawTurnGlyph$py(cy, f, 22.0f), f * 5.5f, paint3);
            return;
        }
        Triple circle = shape.getCircle();
        if (circle != null) {
            canvas.drawCircle(drawTurnGlyph$px(cx, f, ((Number) circle.component1()).floatValue()), drawTurnGlyph$py(cy, f, ((Number) circle.component2()).floatValue()), ((Number) circle.component3()).floatValue() * f, paint);
        }
        List leg = shape.getLeg();
        int size2 = leg.size() - 1;
        int i = 0;
        while (i < size2) {
            int i2 = i + 1;
            canvas.drawLine(drawTurnGlyph$px(cx, f, ((Number) ((Pair) leg.get(i)).getFirst()).floatValue()), drawTurnGlyph$py(cy, f, ((Number) ((Pair) leg.get(i)).getSecond()).floatValue()), drawTurnGlyph$px(cx, f, ((Number) ((Pair) leg.get(i2)).getFirst()).floatValue()), drawTurnGlyph$py(cy, f, ((Number) ((Pair) leg.get(i2)).getSecond()).floatValue()), paint);
            i = i2;
        }
        List arm = shape.getArm();
        if (arm != null) {
            canvas.drawLine(drawTurnGlyph$px(cx, f, ((Number) ((Pair) arm.get(0)).getFirst()).floatValue()), drawTurnGlyph$py(cy, f, ((Number) ((Pair) arm.get(0)).getSecond()).floatValue()), drawTurnGlyph$px(cx, f, ((Number) ((Pair) arm.get(1)).getFirst()).floatValue()), drawTurnGlyph$py(cy, f, ((Number) ((Pair) arm.get(1)).getSecond()).floatValue()), paint);
        }
        List head = shape.getHead();
        if (head != null) {
            Path path2 = new Path();
            path2.moveTo(drawTurnGlyph$px(cx, f, ((Number) ((Pair) head.get(0)).getFirst()).floatValue()), drawTurnGlyph$py(cy, f, ((Number) ((Pair) head.get(0)).getSecond()).floatValue()));
            path2.lineTo(drawTurnGlyph$px(cx, f, ((Number) ((Pair) head.get(1)).getFirst()).floatValue()), drawTurnGlyph$py(cy, f, ((Number) ((Pair) head.get(1)).getSecond()).floatValue()));
            path2.lineTo(drawTurnGlyph$px(cx, f, ((Number) ((Pair) head.get(2)).getFirst()).floatValue()), drawTurnGlyph$py(cy, f, ((Number) ((Pair) head.get(2)).getSecond()).floatValue()));
            path2.close();
            canvas.drawPath(path2, paint2);
        }
    }

    public static void drawArriveGlyph$default(NavOverlay navOverlay, Canvas canvas, float f, float f2, float f3, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = true;
        }
        ((NavOverlay) navOverlay).drawArriveGlyph(canvas, f, f2, f3, z);
    }

    private final void drawArriveGlyph(Canvas canvas, float cx, float cy, float size, boolean arrived) {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        Path path = new Path();
        float f = cy + size;
        path.moveTo(cx, f);
        float f2 = size * 0.75f;
        float f3 = cy - size;
        path.cubicTo(cx - size, cy, cx - f2, f3, cx, f3);
        path.cubicTo(cx + f2, f3, cx + size, cy, cx, f);
        path.close();
        canvas.drawPath(path, paint);
        Paint paint2 = new Paint(1);
        paint2.setColor(arrived ? -15368131 : -890341);
        canvas.drawCircle(cx, cy - (0.25f * size), 0.3f * size, paint2);
    }

    public static final Typeface access$getDigitsFace$p(
            NavOverlay navOverlay) {
        return ((NavOverlay) navOverlay).digitsFace;
    }

    public static final NavState access$getState$p(NavOverlay navOverlay) {
        return ((NavOverlay) navOverlay).state;
    }

    public static void $r8$lambda$EICURzJOFoajhcLaZo4bP67TkDA(
            NavOverlay navOverlay, int i, View view) {
        renderAlternatives$lambda$5$lambda$4$lambda$3(navOverlay, i, view);
    }

    public static void $r8$lambda$NNsnL7O22yhG156rl1gUM_G2r_k(
            NavOverlay navOverlay, float f, ValueAnimator a) {
        smoothRotation$lambda$8$lambda$7(navOverlay, f, a);
    }
    public static final class BannerView extends View {

        private boolean arrived;
        private final Paint bg;
        private final Paint closeDisc;
        private final RectF closeRect;
        private final Paint disc;
        private String distance;
        private final Paint iconTile;
        private String instruction;
        private Function0 onClose;
        private RouteStepView step;
        private final Paint stroke;
        private final Paint text;
        private Typeface tf;
        protected final NavOverlay this$0;

            public BannerView(NavOverlay navOverlay, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = navOverlay;
            Paint paint = new Paint(1);
            paint.setColor(dev.togo.rider.offlinemap.nav.NavStyle.CLOSE_DISC);
            this.closeDisc = paint;
            Typeface DEFAULT = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            this.tf = DEFAULT;
            this.bg = new Paint(1);
            this.disc = new Paint(1);
            this.iconTile = new Paint(1);
            this.text = new Paint(1);
            this.stroke = new Paint(1);
            this.distance = "";
            this.instruction = "";
            this.closeRect = new RectF();
        }

        public final Typeface getTf() {
            return this.tf;
        }

        public final void setTf(Typeface typeface) {
            Intrinsics.checkNotNullParameter(typeface, "<set-?>");
            this.tf = typeface;
        }

        public final Function0 getOnClose() {
            return this.onClose;
        }

        public final void setOnClose(Function0 function0) {
            this.onClose = function0;
        }

        public final String currentDistance() {
            return this.distance;
        }

        public final String currentInstruction() {
            return this.instruction;
        }

        public final void apply(NavState s) {
            Intrinsics.checkNotNullParameter(s, "s");
            this.distance = s.getArrived() ? "\u0648\u0635\u0644\u062a"
                    : NavFormat.INSTANCE.distance(s.getDistanceToManeuver());
            String str;
            if (s.getArrived()) {
                String customer = s.getCustomer();
                String trimmed = customer == null ? null
                        : StringsKt.trim((CharSequence) customer).toString();
                if (trimmed != null
                        && StringsKt.isBlank((CharSequence) trimmed)) {
                    trimmed = null;
                }
                str = trimmed == null ? "\u0627\u0644\u0639\u0645\u064a\u0644" : trimmed;
            } else if (s.getFallback()) {
                str = "\u0627\u062a\u062c\u0647 \u0646\u062d\u0648 \u0645\u0648\u0642\u0639 "
                        + "\u0627\u0644\u0639\u0645\u064a\u0644 (\u0645\u0644\u0627\u062d\u0629 "
                        + "\u062a\u0642\u0631\u064a\u0628\u064a\u0629)";
            } else {
                RouteStepView step = s.getStep();
                String instruction = step == null ? null
                        : NavFormat.INSTANCE.instructionWithRoad(step)
                                .replace("\u0641\u064a \u0646\u0647\u0627\u064a\u0629 "
                                        + "\u0627\u0644\u0637\u0631\u064a\u0642\u060c ", "");
                str = instruction == null ? "" : instruction;
            }
            this.instruction = str;
            this.step = s.getStep();
            this.arrived = s.getArrived();
            setContentDescription((CharSequence) ("\u0625\u0631\u0634\u0627\u062f "
                    + "\u0627\u0644\u0645\u0644\u0627\u062d\u0629: " + this.distance
                    + " \u2014 " + this.instruction));
            invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float f = getResources().getDisplayMetrics().density;
            float width = getWidth();
            float height = getHeight();
            float bannerRadiusDp = NavStyle.INSTANCE.bannerRadiusDp() * f;
            this.bg.setColor(-15785416);
            canvas.drawRoundRect(0.0f, 0.0f, width, height, bannerRadiusDp, bannerRadiusDp, this.bg);
            float bannerPadVDp = NavStyle.INSTANCE.bannerPadVDp() * f;
            float bannerPadHDp = NavStyle.INSTANCE.bannerPadHDp() * f;
            float f2 = 34.0f * f;
            float f3 = (height - f2) / 2.0f;
            float f4 = bannerPadHDp + f2;
            this.closeRect.set(bannerPadHDp, f3, f4, f3 + f2);
            canvas.drawCircle(this.closeRect.centerX(), this.closeRect.centerY(), f2 / 2.0f, this.closeDisc);
            this.stroke.setColor(-1);
            this.stroke.setStyle(Paint.Style.FILL);
            this.stroke.setTypeface(this.tf);
            this.stroke.setTextSize(16.0f * f);
            this.stroke.setTextAlign(Paint.Align.CENTER);
            canvas.drawText("✕", this.closeRect.centerX(), this.closeRect.centerY() - ((this.stroke.descent() + this.stroke.ascent()) / 2.0f), this.stroke);
            float bannerIconDp = NavStyle.INSTANCE.bannerIconDp() * f;
            float f5 = (width - bannerPadHDp) - bannerIconDp;
            float f6 = (height - bannerIconDp) / 2.0f;
            this.iconTile.setColor(this.arrived ? -15368131 : -890341);
            float bannerIconRadiusDp = NavStyle.INSTANCE.bannerIconRadiusDp() * f;
            canvas.drawRoundRect(f5, f6, f5 + bannerIconDp, f6 + bannerIconDp, bannerIconRadiusDp, bannerIconRadiusDp, this.iconTile);
            if (this.arrived) {
                float f7 = bannerIconDp / 2.0f;
                NavOverlay.drawArriveGlyph$default(this.this$0, canvas, f5 + f7, f6 + f7, bannerIconDp * 0.42f, false, 16, null);
            } else {
                float f8 = bannerIconDp / 2.0f;
                NavOverlay.drawTurnGlyph$default(this.this$0, canvas, this.step, f5 + f8, f6 + f8, f * 42.0f, false, 32, null);
            }
            float f9 = 14.0f * f;
            float f10 = f4 + f9;
            float f11 = f5 - f9;
            this.text.setTypeface(NavOverlay.access$getDigitsFace$p(this.this$0));
            this.text.setTextLocale(Locale.US);
            this.text.setColor(-1);
            this.text.setTextSize(NavStyle.INSTANCE.distanceTextSp() * f);
            this.text.setTextAlign(Paint.Align.RIGHT);
            float textSize = this.text.getTextSize() * 0.85f;
            float f12 = 0.29375f * textSize;
            float instructionLineDp = NavStyle.INSTANCE.instructionLineDp() * f;
            NavStyle.INSTANCE.instructionTextSp();
            float f13 = instructionLineDp * 0.0f;
            float instructionTextSp = NavStyle.INSTANCE.instructionTextSp() * f;
            float textSize2 = this.text.getTextSize();
            Typeface typeface = this.text.getTypeface();
            this.text.setTypeface(this.tf);
            this.text.setTextSize(instructionTextSp);
            float min = Math.min(-this.text.getFontMetrics().ascent, instructionTextSp * 0.82f);
            List wrapWith = wrapWith(this.text, this.instruction, f11 - f10);
            this.text.setTextSize(textSize2);
            this.text.setTypeface(typeface);
            float coerceAtLeast = RangesKt.coerceAtLeast((height - (((textSize + f12) + f13) + (instructionLineDp * wrapWith.size()))) / 2.0f, bannerPadVDp * 0.5f) + textSize;
            int indexOf$default = StringsKt.indexOf$default((CharSequence) this.distance, ' ', 0, false, 6, (Object) null);
            if (indexOf$default < 0) {
                canvas.drawText(this.distance, f11, coerceAtLeast, this.text);
            } else {
                String substring = this.distance.substring(0, indexOf$default);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                String substring2 = this.distance.substring(indexOf$default);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                float measureText = this.text.measureText(substring);
                this.text.setTypeface(this.tf);
                float measureText2 = this.text.measureText(substring2);
                this.text.setTypeface(NavOverlay.access$getDigitsFace$p(this.this$0));
                this.text.setTextAlign(Paint.Align.LEFT);
                float f14 = f11 - measureText;
                canvas.drawText(substring, f14, coerceAtLeast, this.text);
                this.text.setTypeface(this.tf);
                canvas.drawText(substring2, f14 - measureText2, coerceAtLeast, this.text);
                this.text.setTextAlign(Paint.Align.CENTER);
            }
            this.text.setTypeface(this.tf);
            this.text.setTextSize(NavStyle.INSTANCE.instructionTextSp() * f);
            this.text.setColor(dev.togo.rider.offlinemap.nav.NavStyle.INSTRUCTION_TEXT);
            this.text.setTextAlign(Paint.Align.RIGHT);
            float instructionLineDp2 = NavStyle.INSTANCE.instructionLineDp() * f;
            float f15 = coerceAtLeast + f12 + f13 + min;
            Iterator it = wrapWith.iterator();
            while (it.hasNext()) {
                canvas.drawText((String) it.next(), f11, f15, this.text);
                f15 += instructionLineDp2;
            }
        }

        public final int heightFor(int viewWidth, float basePx) {
            float f = getResources().getDisplayMetrics().density;
            float bannerPadHDp = NavStyle.INSTANCE.bannerPadHDp() * f;
            float f2 = 14.0f * f;
            float coerceAtLeast = RangesKt.coerceAtLeast((viewWidth - (((34.0f * f) + bannerPadHDp) + f2)) - ((bannerPadHDp + (NavStyle.INSTANCE.bannerIconDp() * f)) + f2), 1.0f);
            Paint paint = new Paint(1);
            paint.setTypeface(this.tf);
            paint.setTextSize(NavStyle.INSTANCE.instructionTextSp() * f);
            paint.setTextLocale(Locale.US);
            return (int) (basePx + (wrapWith(paint, this.instruction, coerceAtLeast).size() > 1 ? f * 12.0f : 0.0f));
        }

        private final List wrapWith(Paint p, String value, float maxWidth) {
            int i;
            String str = value;
            if (str.length() == 0) {
                return CollectionsKt.emptyList();
            }
            if (p.measureText(value) <= maxWidth) {
                return CollectionsKt.listOf(value);
            }
            List split$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
            int size = split$default.size();
            int i2 = 0;
            do {
                i = i2;
                if (i2 >= size) {
                    break;
                }
                i2++;
            } while (p.measureText(CollectionsKt.joinToString$default(split$default.subList(0, i2), " ", null, null, 0, null, null, 62, null)) <= maxWidth);
            if (i == 0) {
                int breakText = p.breakText(value, true, maxWidth - p.measureText("…"), null);
                if (breakText > 0) {
                    String substring = value.substring(0, breakText);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    return CollectionsKt.listOf(StringsKt.trimEnd((CharSequence) substring).toString() + "…");
                }
                return CollectionsKt.emptyList();
            }
            String joinToString$default = CollectionsKt.joinToString$default(split$default.subList(0, i), " ", null, null, 0, null, null, 62, null);
            String joinToString$default2 = CollectionsKt.joinToString$default(split$default.subList(i, split$default.size()), " ", null, null, 0, null, null, 62, null);
            if (p.measureText(joinToString$default2) > maxWidth) {
                int breakText2 = p.breakText(joinToString$default2, true, maxWidth - p.measureText("…"), null);
                if (breakText2 > 0) {
                    String substring2 = joinToString$default2.substring(0, breakText2);
                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                    joinToString$default2 = StringsKt.trimEnd((CharSequence) substring2).toString() + "…";
                } else {
                    joinToString$default2 = "";
                }
            }
            return joinToString$default2.length() == 0 ? CollectionsKt.listOf(joinToString$default) : CollectionsKt.listOf((Object[]) new String[]{joinToString$default, joinToString$default2});
        }

        private final List wrap(String value, float maxWidth) {
            if (value.length() == 0) {
                return CollectionsKt.emptyList();
            }
            if (this.text.measureText(value) <= maxWidth) {
                return CollectionsKt.listOf(value);
            }
            Paint paint = this.text;
            int breakText = paint.breakText(value, true, maxWidth - paint.measureText("…"), null);
            if (breakText <= 0) {
                return CollectionsKt.emptyList();
            }
            String substring = value.substring(0, breakText);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            return CollectionsKt.listOf(StringsKt.trimEnd((CharSequence) substring).toString() + "…");
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            Function0 function0;
            Intrinsics.checkNotNullParameter(event, "event");
            if (event.getAction() == 1 && this.closeRect.contains(event.getX(), event.getY()) && (function0 = this.onClose) != null) {
                function0.invoke();
            }
            return true;
        }
    }
    public static final class PillView extends View {

        private final Paint bg;
        private final Paint fg;
        private final Paint icon;
        private final Paint iconBg;
        private RouteStepView iconStep;
        private boolean navy;
        private String text;
        private Typeface tf;
        protected final NavOverlay this$0;
        private boolean warn;

        private final float iconSize(float d) {
            return d * 24.0f;
        }

            public PillView(NavOverlay navOverlay, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = navOverlay;
            Typeface DEFAULT = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            this.tf = DEFAULT;
            this.bg = new Paint(1);
            this.fg = new Paint(1);
            this.iconBg = new Paint(1);
            this.icon = new Paint(1);
        }

        public final RouteStepView getIconStep() {
            return this.iconStep;
        }

        public final void setIconStep(RouteStepView routeStepView) {
            this.iconStep = routeStepView;
        }

        public final Typeface getTf() {
            return this.tf;
        }

        public final void setTf(Typeface typeface) {
            Intrinsics.checkNotNullParameter(typeface, "<set-?>");
            this.tf = typeface;
        }

        public final boolean getNavy() {
            return this.navy;
        }

        public final void setNavy(boolean z) {
            this.navy = z;
        }

        public final String getText() {
            return this.text;
        }

        public final void setText(String str) {
            this.text = str;
            requestLayout();
            invalidate();
        }

        public final boolean getWarn() {
            return this.warn;
        }

        public final void setWarn(boolean z) {
            this.warn = z;
        }

        private final float textSize(float d) {
            if (this.navy) {
                return NavStyle.INSTANCE.altPillTextSp() * d;
            }
            return (this.warn ? 13.0f : 15.0f) * d;
        }

        private final float startPad(float d) {
            return this.navy ? NavStyle.INSTANCE.altPillPadStartDp() * d : 18.0f * d;
        }

        private final float endPad(float d) {
            return this.navy ? NavStyle.INSTANCE.altPillPadEndDp() * d : 18.0f * d;
        }

        private final float heightDp() {
            return this.navy ? NavStyle.INSTANCE.altPillHeightDp() : this.warn ? 22.0f : 34.0f;
        }

        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            float f = getResources().getDisplayMetrics().density;
            this.fg.setTypeface(Typeface.create(this.tf, 1));
            this.fg.setTextSize(textSize(f));
            Paint paint = this.fg;
            String str = this.text;
            if (str == null) {
                str = "";
            }
            float measureText = paint.measureText(str) + startPad(f) + endPad(f);
            if (this.navy) {
                measureText += iconSize(f) + (8.0f * f);
            }
            setMeasuredDimension(View.resolveSize((int) measureText, widthMeasureSpec), View.resolveSize((int) (heightDp() * f), heightMeasureSpec));
        }

        @Override
        protected void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float f = getResources().getDisplayMetrics().density;
            float height = getHeight();
            float f2 = height / 2.0f;
            int i = -1;
            this.bg.setColor(this.navy ? dev.togo.rider.offlinemap.nav.NavStyle.PILL_NAVY : this.warn ? dev.togo.rider.offlinemap.nav.NavStyle.STATUS_AMBER : -1);
            canvas.drawRoundRect(0.0f, 0.0f, getWidth(), height, f2, f2, this.bg);
            String str = this.text;
            if (str == null) {
                return;
            }
            float width = getWidth() - endPad(f);
            if (this.navy) {
                float iconSize = iconSize(f);
                float width2 = (getWidth() - startPad(f)) - iconSize;
                float f3 = (height - iconSize) / 2.0f;
                this.iconBg.setColor(dev.togo.rider.offlinemap.nav.NavStyle.PILL_ICON_BG);
                float f4 = f * 8.0f;
                canvas.drawRoundRect(width2, f3, width2 + iconSize, f3 + iconSize, f4, f4, this.iconBg);
                float f5 = iconSize / 2.0f;
                NavOverlay.drawTurnGlyph$default(this.this$0, canvas, this.iconStep, width2 + f5, f3 + f5, iconSize * 0.78f, false, 32, null);
                width = width2 - f4;
            }
            this.fg.setTypeface(Typeface.create(this.tf, 1));
            this.fg.setTextSize(textSize(f));
            Paint paint = this.fg;
            if (!this.navy && !this.warn) {
                i = -15785416;
            }
            paint.setColor(i);
            this.fg.setTextAlign(this.navy ? Paint.Align.RIGHT : Paint.Align.CENTER);
            float descent = f2 - ((this.fg.descent() + this.fg.ascent()) / 2.0f);
            if (!this.navy) {
                width = getWidth() / 2.0f;
            }
            canvas.drawText(str, width, descent, this.fg);
        }
    }
    public static final class ControlView extends View {

        private final float ICON_DP;
        private boolean active;
        private final Paint bg;
        private GradientDrawable bgDrawable101;
        private int downId101;
        private final Paint fg;
        private Drawable iconCache101;
        private int iconCacheRes101;
        private ControlKind kind;
        private boolean muted;
        private Function0 onTap;
        private final Paint ring;
        private String text;
        private Typeface tf;
        protected final NavOverlay this$0;

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.onTap == null) {
                return true;
            }
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                this.downId101 = event.getPointerId(event.getActionIndex());
                setScaleX(0.9689062f);
                setScaleY(0.9689062f);
                return true;
            }
            if (actionMasked == 5) {
                return true;
            }
            if (actionMasked != 6) {
                int i = this.downId101;
                if (i < 0 || event.getPointerId(event.getActionIndex()) != i) {
                    return true;
                }
                if (actionMasked == 1) {
                    float x = event.getX();
                    float y = event.getY();
                    if (x >= -50.0f && y >= -50.0f && x <= getWidth() + 50.0f && y <= getHeight() + 50.0f) {
                        setScaleX(1.0f);
                        setScaleY(1.0f);
                        this.downId101 = -1;
                        performClick();
                        return true;
                    }
                } else if (actionMasked == 2) {
                    float x2 = event.getX();
                    float y2 = event.getY();
                    if (x2 >= -50.0f && y2 >= -50.0f && x2 <= getWidth() + 50.0f && y2 <= getHeight() + 50.0f) {
                        setScaleX(0.9689062f);
                        setScaleY(0.9689062f);
                        return true;
                    }
                } else if (actionMasked != 3) {
                    return true;
                }
            } else if (event.getPointerId(event.getActionIndex()) != this.downId101) {
                return true;
            }
            this.downId101 = -1;
            setScaleX(1.0f);
            setScaleY(1.0f);
            return true;
        }

        @Override
        public boolean performClick() {
            super.performClick();
            Function0 function0 = this.onTap;
            if (function0 == null) {
                return true;
            }
            function0.invoke();
            return true;
        }

            public ControlView(NavOverlay navOverlay, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = navOverlay;
            this.kind = ControlKind.MUTE;
            Typeface DEFAULT = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            this.tf = DEFAULT;
            this.text = "0";
            this.bg = new Paint(1);
            this.fg = new Paint(1);
            this.ring = new Paint(1);
            float f = getContext().getResources().getDisplayMetrics().density;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(-1);
            this.bgDrawable101 = gradientDrawable;
            setBackground(gradientDrawable);
            setElevation(4.0f * f);
            this.downId101 = -1;
            this.ICON_DP = 20.0f;
        }

        public final ControlKind getKind() {
            return this.kind;
        }

        public final void setKind(ControlKind controlKind) {
            String str;
            boolean z;
            Intrinsics.checkNotNullParameter(controlKind, "<set-?>");
            this.kind = controlKind;
            if (controlKind == ControlKind.MUTE) {
                str = "صوت التوجيه";
                z = true;
            } else if (controlKind == ControlKind.SPEED) {
                str = "السرعة";
                z = false;
            } else {
                str = "الملاحة";
                z = true;
            }
            setContentDescription(str);
            setClickable(z);
            setFocusable(z);
            GradientDrawable gradientDrawable = this.bgDrawable101;
            if (gradientDrawable != null) {
                if (controlKind != ControlKind.SPEED) {
                    setBackground(gradientDrawable);
                } else {
                    int i = (int) (1.18f * getResources().getDisplayMetrics().density);
                    setBackground(new InsetDrawable((Drawable) this.bgDrawable101, i, i, i, i));
                }
            }
        }

        public final Typeface getTf() {
            return this.tf;
        }

        public final void setTf(Typeface typeface) {
            Intrinsics.checkNotNullParameter(typeface, "<set-?>");
            this.tf = typeface;
        }

        public final boolean getMuted() {
            return this.muted;
        }

        public final void setMuted(boolean z) {
            this.muted = z;
            invalidate();
        }

        public final boolean getActive() {
            return this.active;
        }

        public final void setActive(boolean z) {
            this.active = z;
            GradientDrawable gradientDrawable = this.bgDrawable101;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(z ? -890341 : -1);
            }
            invalidate();
        }

        public final String getText() {
            return this.text;
        }

        public final void setText(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.text = value;
            invalidate();
        }

        public final Function0 getOnTap() {
            return this.onTap;
        }

        public final void setOnTap(Function0 function0) {
            this.onTap = function0;
        }

        private final void drawIcon(Canvas canvas, int res, float cx, float cy, float sideDp, float d, int color) {
            Drawable drawable;
            Drawable drawable2;
            if (this.iconCacheRes101 != res || (drawable2 = this.iconCache101) == null) {
                this.iconCacheRes101 = res;
                drawable = ContextCompat.getDrawable(getContext(), res);
                this.iconCache101 = drawable;
            } else {
                drawable = drawable2;
            }
            if (drawable == null) {
                return;
            }
            float f = (sideDp * d) / 2.0f;
            drawable.setBounds((int) (cx - f), (int) (cy - f), (int) (cx + f), (int) (cy + f));
            drawable.setTint(color);
            drawable.draw(canvas);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float f = getResources().getDisplayMetrics().density;
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            float min = Math.min(width, height);
            this.bg.setColor(this.active ? -890341 : -1);
            Paint paint = this.bg;
            if (this.kind == ControlKind.SPEED) {
                min *= 0.94610167f;
            }
            canvas.drawCircle(width, height, min, paint);
            if (isFocused()) {
                Paint paint2 = this.ring;
                paint2.setColor(-890341);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(3.0f * f);
                canvas.drawCircle(width, height, min - (1.5f * f), paint2);
            }
            switch (this.kind) {
                case MUTE:
                    drawSpeaker(canvas, width, height, min * 0.45f, f);
                    return;
                case SPEED:
                    drawSpeed(canvas, width, height, min, f);
                    return;
                case FOLLOW:
                    drawFollow(canvas, width, height, min * 0.55f, f);
                    return;
                case OVERVIEW:
                    drawOverview(canvas, width, height, min * 0.55f, f);
                    return;
                case RECENTER:
                    drawRecenter(canvas, width, height, min * 0.55f, f);
                    return;
                default:
                    return;
            }
        }

        private final void drawSpeaker(Canvas canvas, float cx, float cy, float size, float d) {
            drawIcon(canvas, this.muted ? R.drawable.ic_nav_muted : R.drawable.ic_nav_speaker, cx, cy, this.ICON_DP, d, this.muted ? dev.togo.rider.offlinemap.nav.NavStyle.MUTED_RED : -15656921);
        }

        private int speedValue() {
            Integer value = StringsKt.toIntOrNull(this.text);
            return value != null ? value.intValue() : 0;
        }

        private final void drawSpeed(Canvas canvas, float cx, float cy, float radius, float d) {
            float f = d * 0.78571427f;
            float f2 = 24.0f * f;
            float f3 = 5.0f * f;
            this.ring.setColor(-890341);
            this.ring.setStyle(Paint.Style.STROKE);
            this.ring.setStrokeWidth(f3);
            this.ring.setStrokeCap(Paint.Cap.ROUND);
            this.ring.setColor(-1906448);
            canvas.drawCircle(cx, cy, f2, this.ring);
            this.ring.setColor(-890341);
            canvas.drawArc(new RectF(cx - f2, cy - f2, cx + f2, f2 + cy), -90.0f, (RangesKt.coerceIn(speedValue(), 0, 100) / 100.0f) * 360.0f, false, this.ring);
            this.fg.setColor(-15656921);
            this.fg.setTypeface(Typeface.create(this.tf, 1));
            this.fg.setTextSize(16.0f * f);
            this.fg.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(this.text, cx, (3.0f * f) + cy, this.fg);
            this.fg.setTypeface(Typeface.create(this.tf, 0));
            this.fg.setTextSize(8.0f * f);
            this.fg.setColor(-1508829145);
            canvas.drawText("كم/س", cx, cy + (f * 14.0f), this.fg);
        }

        private final void drawFollow(Canvas canvas, float cx, float cy, float size, float d) {
            drawIcon(canvas, R.drawable.ic_nav_arrow, cx, cy, 20.0f, d, this.active ? -1 : -15656921);
        }

        private final void drawOverview(Canvas canvas, float cx, float cy, float size, float d) {
            drawIcon(canvas, (this.active || Nav053.navPaused101) ? R.drawable.ic_nav_fit : R.drawable.ic_nav_arrow, cx, cy, this.ICON_DP, d, this.active ? -1 : -15656921);
        }

        private final void drawRecenter(Canvas canvas, float cx, float cy, float size, float d) {
            this.fg.setColor(-15656921);
            this.fg.setStyle(Paint.Style.STROKE);
            this.fg.setStrokeWidth(2.2f * d);
            this.fg.setStrokeCap(Paint.Cap.ROUND);
            canvas.drawCircle(cx, cy, 0.62f * size, this.fg);
            canvas.drawCircle(cx, cy, 0.2f * size, this.fg);
            for (int i = 0; i < 4; i++) {
                double radians = Math.toRadians((i * 90) + 45);
                double d2 = size;
                double d3 = 0.74f;
                canvas.drawLine(((float) (Math.cos(radians) * d2 * d3)) + cx, ((float) (Math.sin(radians) * d2 * d3)) + cy, ((float) (Math.cos(radians) * d2)) + cx, cy + ((float) (Math.sin(radians) * d2)), this.fg);
            }
            this.fg.setStyle(Paint.Style.FILL);
        }

        private final void drawCompass(Canvas canvas, float cx, float cy, float size, float d) {
            this.fg.setColor(-15656921);
            this.fg.setStyle(Paint.Style.FILL);
            Path path = new Path();
            path.moveTo(cx, cy - size);
            float f = 0.5f * size;
            float f2 = (0.6f * size) + cy;
            path.lineTo(cx + f, f2);
            path.lineTo(cx, cy + (size * 0.25f));
            path.lineTo(cx - f, f2);
            path.close();
            canvas.drawPath(path, this.fg);
        }
    }
    public static final class MarkersView extends View {

        private final Paint border;
        private final Paint fill;
        private final Paint number;
        private Function2 project;
        private NavState state;
        protected final NavOverlay this$0;

            public MarkersView(NavOverlay navOverlay, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = navOverlay;
            boolean z = false;
            this.state = new NavState(false, false, 0.0d, null, null, 0.0d, null, null, null, null, null, z, z, false, null, null, 0.0d, 0.0d, null, false, 0.0d, 2097151, null);
            this.fill = new Paint(1);
            this.border = new Paint(1);
            this.number = new Paint(1);
        }

        public final Function2 getProject() {
            return this.project;
        }

        public final void setProject(Function2 function2) {
            this.project = function2;
        }

        public final void apply(NavState s) {
            Intrinsics.checkNotNullParameter(s, "s");
            this.state = s;
            invalidate();
        }

        public final List screenPoints() {
            Function2 function2 = this.project;
            if (function2 == null) {
                return CollectionsKt.emptyList();
            }
            float f = getResources().getDisplayMetrics().density;
            float f2 = 34.0f * f;
            float bannerMarginTopDp = ((NavStyle.INSTANCE.bannerMarginTopDp() + NavStyle.INSTANCE.bannerHeightDp()) * f) + f2;
            List stations = this.state.getStations();
            ArrayList arrayList = new ArrayList();
            for (Object item : stations) {
                NavStation navStation = (NavStation) item;
                PointF invoke = (PointF) function2.invoke(Double.valueOf(navStation.getLat()), Double.valueOf(navStation.getLng()));
                PointF pointF = invoke == null ? null : new PointF(RangesKt.coerceIn(invoke.x, f2, RangesKt.coerceAtLeast(getWidth() - f2, f2)), RangesKt.coerceIn(invoke.y, bannerMarginTopDp, RangesKt.coerceAtLeast(getHeight() - f2, bannerMarginTopDp)));
                if (pointF != null) {
                    arrayList.add(pointF);
                }
            }
            return arrayList;
        }

        @Override
        protected void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float d = getResources().getDisplayMetrics().density;
            Function2 fn = this.project;
            if (fn == null) {
                return;
            }
            // 18384: stations drawn once by StopPins GL layer (fixed to
            // map, constant size) like 498 single marker. Canvas copy
            // here lagged a frame behind GL and shook. Always take
            // arrow-only branch (station loop is dead code in smali).
            this.state.getFollow();
            if (Double.isInfinite(this.state.getFixLat())
                    || Double.isNaN(this.state.getFixLat())
                    || Double.isInfinite(this.state.getFixLng())
                    || Double.isNaN(this.state.getFixLng())) {
                return;
            }
            PointF p = (PointF) fn.invoke(
                    Double.valueOf(this.state.getFixLat()),
                    Double.valueOf(this.state.getFixLng()));
            if (p == null) {
                return;
            }
            // 18385: one GL arrow (rotation/pitch alignment map, tilts
            // with pitch40 like 498 NAVSVG marker); Canvas copy only
            // as fallback until the GL layer is installed, never both.
            if (Nav053.arrowGl101) {
                return;
            }
            d = d * 48.0f / 48.0f;
            float strokeW = 3.0f * d;
            Paint halo = new Paint(1);
            halo.setColor(0x262563eb);
            halo.setStyle(Paint.Style.FILL);
            canvas.drawCircle(p.x, p.y, 22.0f * d, halo);
            double rotation;
            if (this.state.getHeadingUp()) {
                Double heading = this.state.getHeading();
                rotation = HeadingArrow.INSTANCE.rotationHeadingUp(
                        heading != null ? heading.doubleValue()
                                : this.state.getMapBearing(),
                        this.state.getMapBearing());
            } else {
                Double heading = this.state.getHeading();
                rotation = HeadingArrow.INSTANCE.rotationNorthUp(
                        heading != null ? heading.doubleValue() : 0.0d);
            }
            float smooth = NavOverlay.access$smoothRotation(
                    this.this$0, (float) rotation);
            canvas.save();
            canvas.rotate(smooth, p.x, p.y);
            Path path = new Path();
            path.moveTo(onDraw$ax(p, d, 24.0f), onDraw$ay(p, d, 5.0f));
            path.lineTo(onDraw$ax(p, d, 38.0f), onDraw$ay(p, d, 40.0f));
            path.lineTo(onDraw$ax(p, d, 24.0f), onDraw$ay(p, d, 33.0f));
            path.lineTo(onDraw$ax(p, d, 10.0f), onDraw$ay(p, d, 40.0f));
            path.close();
            float shadowDy = getResources().getDisplayMetrics().density
                    * 3.0f;
            canvas.translate(0.0f, shadowDy);
            this.fill.setColor(0x40000000);
            canvas.drawPath(path, this.fill);
            canvas.translate(0.0f, -shadowDy);
            this.fill.setColor(-0xd95e5);
            canvas.drawPath(path, this.fill);
            this.border.setColor(-1);
            this.border.setStyle(Paint.Style.STROKE);
            this.border.setStrokeWidth(strokeW);
            this.border.setStrokeJoin(Paint.Join.ROUND);
            canvas.drawPath(path, this.border);
            this.border.setStyle(Paint.Style.FILL);
            canvas.restore();
        }

        private static final float onDraw$ax(PointF pointF, float f, float f2) {
            return pointF.x + ((f2 - 24.0f) * f);
        }

        private static final float onDraw$ay(PointF pointF, float f, float f2) {
            return pointF.y + ((f2 - 24.0f) * f);
        }
    }
}
