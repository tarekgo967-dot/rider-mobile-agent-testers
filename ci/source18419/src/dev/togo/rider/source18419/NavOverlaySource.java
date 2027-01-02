package dev.togo.rider.source18419;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.nav.ControlKind;
import dev.togo.rider.offlinemap.nav.ManeuverTypeNames;
import dev.togo.rider.offlinemap.nav.NavOverlay;
import dev.togo.rider.offlinemap.nav.NavState;
import dev.togo.rider.offlinemap.nav.NavStyle;
import dev.togo.rider.offlinemap.nav.RouteStepView;
import dev.togo.rider.offlinemap.nav.StatusStrip;
import dev.togo.rider.offlinemap.nav.TurnIcon;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.TurnSide;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/**
 * 18464: نقل NavOverlay الرئيسي (واجهة ملاحة من الممنوعات
 * شكلًا وأداءً: بانر/بيل بديل وحالة/أزرار تحكم/دبابيس وبيل
 * شارع وترتيب أطفال) من smali إلى سورس Java مترجم، نقل حرفي
 * بلا أي تغيير: نفس المقاسات والألوان والنصوص وترتيب الإضافة
 * والرسم واللمس. الغلاف NavOverlay في smali بنفس الاسم
 * public final والكونستركتور (Context) ويرث هذا السورس؛
 * Views الداخلية غلافات 18463 كما هي (رُفع علم وصولها إلى
 * public فقط لأن السورس في باكدج أخرى، وManeuverTypeNames
 * كذلك). لا INSTANCE/Companion/clinit في الرئيسي أصلًا.
 * access$ وdraw$default و$r8$lambda بنفس التوقيعات موروثة
 * من هنا. jadx فكّ الجسم واتحقق ضد smali tree163؛ update
 * فشلت في jadx فأُعيد بناؤها من smali حرفيًا، وaccess$
 * getDigitsFace$p/getState$p و$r8 غائبة من jadx فأُضيفت
 * من smali، وأسماء currentDistance/currentInstruction/
 * distanceDigitsFace من smali لا أسماء jadx المعاد تسميتها.
 * لامبدات $1/$2/$3 وExternalSyntheticLambda0/1 يتامى
 * العنقود بعد النقل فيُحذفون ويحل محلهم مجهولات Java
 * بنفس السلوك (إغلاق/كتم/نظرة عامة 18380/نقر بديل/دوران).
 */
public class NavOverlaySource extends FrameLayout {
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
    protected NavOverlaySource(Context context) {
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
                Function0 fn = NavOverlaySource.this.getOnClose();
                if (fn != null) {
                    fn.invoke();
                }
                return Unit.INSTANCE;
            }
        });
        controlView.setOnTap(new Function0() {
            public Object invoke() {
                Function0 fn = NavOverlaySource.this.getOnMuteToggle();
                if (fn != null) {
                    fn.invoke();
                }
                return Unit.INSTANCE;
            }
        });
        controlView3.setOnTap(new Function0() {
            public Object invoke() {
                Function1 fn = NavOverlaySource.this.getOnFollowMode();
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
        return ((NavOverlaySource) navOverlay).typeface;
    }

    public static final float access$smoothRotation(NavOverlay navOverlay, float f) {
        return ((NavOverlaySource) navOverlay).smoothRotation(f);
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
                        renderAlternatives$lambda$5$lambda$4$lambda$3((NavOverlay) NavOverlaySource.this, index, view);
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
        Function1 function1 = ((NavOverlaySource) this$0).onAlternative;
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
                smoothRotation$lambda$8$lambda$7((NavOverlay) NavOverlaySource.this, f2, valueAnimator2);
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
        ((NavOverlaySource) this$0).shownRotation = f + ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    public static void drawTurnGlyph$default(NavOverlay navOverlay, Canvas canvas, RouteStepView routeStepView, float f, float f2, float f3, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            z = false;
        }
        ((NavOverlaySource) navOverlay).drawTurnGlyph(canvas, routeStepView, f, f2, f3, z);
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
        ((NavOverlaySource) navOverlay).drawArriveGlyph(canvas, f, f2, f3, z);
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
        return ((NavOverlaySource) navOverlay).digitsFace;
    }

    public static final NavState access$getState$p(NavOverlay navOverlay) {
        return ((NavOverlaySource) navOverlay).state;
    }

    public static void $r8$lambda$EICURzJOFoajhcLaZo4bP67TkDA(
            NavOverlay navOverlay, int i, View view) {
        renderAlternatives$lambda$5$lambda$4$lambda$3(navOverlay, i, view);
    }

    public static void $r8$lambda$NNsnL7O22yhG156rl1gUM_G2r_k(
            NavOverlay navOverlay, float f, ValueAnimator a) {
        smoothRotation$lambda$8$lambda$7(navOverlay, f, a);
    }
}
