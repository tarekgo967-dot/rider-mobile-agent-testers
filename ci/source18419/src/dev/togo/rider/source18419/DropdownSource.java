package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Dropdown;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/**
 * 18456: نقل Dropdown (عنقود C2) من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا أي تغيير شكل أو أداء (مكوّن مشترك بصري لقائمة
 * التنقل والإشعارات والدعم وكبسولة الأوردرات): نفس الثوابت
 * والمقاسات والألوان واللوجات وفروع show/hide/onDraw/onLayout/
 * dispatchDraw. Dropdown في smali غلاف يرث هذا السورس وبيحتفظ
 * بـCompanion وclinit والكونستركتور؛ Pointer enum سورس بنفس
 * الاسم الكامل في classes5، وCardOutline غلاف smali يرث
 * CardOutline هنا، واللامبدتان الخارجيتان اتحذفتا وحلّت محلهما
 * لامبدا Java. jadx فشل في onLayout وshow فأُعيد بناؤهما من
 * smali حرفيًا، ومنه: fade/scrollIndicator دائمًا GONE في
 * الفرعين، وكتلة محاذاة UiPatch.pillView بعد return غير قابلة
 * للوصول فلم تُنقل، وscrim alpha صفر في الفرعين وalpha(0) في
 * الأنيميشن، وصفوف القائمة translationX=-dp(0) وتأخير i*0،
 * وonDraw يبني pointerPath ولا يرسمه أبدًا (لا drawPath في
 * الأصل)، وmeasureRow فحوص null معكوسة كما في الأصل حرفيًا
 * (لا يعمل إلا عند list==null فيرمي NPE؛ عيب أصلي محفوظ
 * وقرار إصلاحه لطارق، مثل RowTap في 18455).
 */
public class DropdownSource extends FrameLayout {
    public static final int BORDER_DP = 4;
    public static final int DURATION_MS = 400;
    public static final int GAP_DP = 14;
    public static final int INK = -15656921;
    public static final int INSET_DP = 16;
    public static final int ORIGIN_ABOVE_DP = 18;
    public static final int POINTER_H_DP = 16;
    public static final int POINTER_W_DP = 56;
    public static final int RADIUS_DP = 28;
    public static final int ROW_SLIDE_DP = -60;
    public static final float SCRIM_ALPHA = 0.45f;
    public static final int STAGGER_MS = 80;
    public static final float START_SCALE = 0.3f;
    public static final int START_TRANSLATE_DP = -30;

    private final View border;
    private final FrameLayout bottomSafety;
    private final LinearLayout card;
    private float[] curve;
    private final float density;
    private int durationMs;
    private final View fade;
    private final LinearLayout header;
    private final FrameLayout host;
    private int insetDp;
    private int lastOutlineBottom;
    private int lastPointerCentre;
    private final LinearLayout list;
    private Function0 onDismiss;
    private int pointerColor;
    private Dropdown.Pointer pointerKind;
    private int pointerLeftPx;
    private final Paint pointerPaint;
    private final Path pointerPath;
    private int radiusDp;
    private final View scrim;
    private boolean scrimOn;
    private int scrimTopPx;
    private final ScrollView scroll;
    private final FrameLayout scrollHost;
    private final View scrollIndicator;
    private boolean showBorder;
    private float startScale;
    private int topGapDp;

    public static class CardOutline extends ViewOutlineProvider {
        private final int radiusPx;

        public CardOutline(int radiusPx) {
            this.radiusPx = radiusPx;
        }

        @Override
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(),
                    view.getHeight(), (float) this.radiusPx);
        }
    }

    public DropdownSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setWillNotDraw(false);
        this.radiusDp = 28;
        this.insetDp = 15;
        this.pointerKind = Dropdown.Pointer.TRAPEZOID;
        this.pointerColor = -15656921;
        this.startScale = 0.3f;
        this.durationMs = 400;
        this.curve = new float[]{0.34f, 1.56f, 0.64f, 1.0f};
        this.topGapDp = 14;
        this.showBorder = true;
        this.scrimOn = true;
        this.density = getResources().getDisplayMetrics().density;
        View scrimView = new View(context);
        scrimView.setBackgroundColor(-15656921);
        scrimView.setAlpha(0.0f);
        scrimView.setClickable(true);
        this.scrim = scrimView;
        FrameLayout hostLayout = new FrameLayout(context);
        hostLayout.setClipChildren(false);
        hostLayout.setClipToPadding(false);
        this.host = hostLayout;
        LinearLayout cardLayout = new LinearLayout(context);
        cardLayout.setOrientation(1);
        cardLayout.setLayoutDirection(1);
        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setCornerRadius((float) dp(this.radiusDp));
        cardBg.setColor(-1);
        cardLayout.setBackground(cardBg);
        cardLayout.setElevation((float) dp(14));
        cardLayout.setClipToOutline(true);
        cardLayout.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        cardLayout.setClickable(true);
        this.card = cardLayout;
        LinearLayout headerLayout = new LinearLayout(context);
        headerLayout.setOrientation(0);
        headerLayout.setLayoutDirection(1);
        headerLayout.setGravity(15);
        this.header = headerLayout;
        LinearLayout listLayout = new LinearLayout(context);
        listLayout.setOrientation(1);
        listLayout.setLayoutDirection(1);
        this.list = listLayout;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(false);
        scrollView.setOverScrollMode(1);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addView(listLayout, new ViewGroup.LayoutParams(-1, -2));
        this.scroll = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        View fadeView = new View(context);
        fadeView.setVisibility(8);
        this.fade = fadeView;
        View indicatorView = new View(context);
        indicatorView.setVisibility(8);
        this.scrollIndicator = indicatorView;
        View borderView = new View(context);
        borderView.setVisibility(8);
        this.border = borderView;
        FrameLayout scrollHostLayout = new FrameLayout(context);
        this.scrollHost = scrollHostLayout;
        scrollHostLayout.addView(scrollView,
                new FrameLayout.LayoutParams(-1, -2));
        scrollHostLayout.addView(this.fade,
                new FrameLayout.LayoutParams(-1, dp(24), 80));
        scrollHostLayout.addView(this.scrollIndicator,
                new FrameLayout.LayoutParams(dp(4), -2, 21));
        cardLayout.addView(headerLayout,
                new LinearLayout.LayoutParams(-1, -2));
        cardLayout.addView(scrollHostLayout,
                new LinearLayout.LayoutParams(-1, -2));
        addView(scrimView, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout safetyLayout = new FrameLayout(context);
        GradientDrawable safetyBg = new GradientDrawable();
        float safetyRadius = (float) dp(18);
        safetyBg.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f,
                safetyRadius, safetyRadius, safetyRadius, safetyRadius});
        safetyBg.setColor(-1);
        safetyLayout.setBackground(safetyBg);
        safetyLayout.setVisibility(8);
        this.bottomSafety = safetyLayout;
        View handle = new View(context);
        GradientDrawable handleBg = new GradientDrawable();
        handleBg.setCornerRadius((float) dp(2));
        handleBg.setColor(-4602670);
        handle.setBackground(handleBg);
        safetyLayout.addView(handle,
                new FrameLayout.LayoutParams(dp(42), dp(4), 17));
        hostLayout.addView(cardLayout,
                new FrameLayout.LayoutParams(-1, -2));
        hostLayout.addView(this.border,
                new FrameLayout.LayoutParams(-1, -1));
        scrollHostLayout.addView(safetyLayout,
                new FrameLayout.LayoutParams(-1, dp(13), 80));
        FrameLayout.LayoutParams hostParams =
                new FrameLayout.LayoutParams(-1, -2);
        hostParams.setMarginStart(dp(16));
        hostParams.setMarginEnd(dp(16));
        addView(hostLayout, hostParams);
        scrimView.setOnClickListener(view -> {
            Log.i("RiderDropdown", "dropdown-close source=scrim");
            Function0 function0 = this.onDismiss;
            if (function0 != null) {
                function0.invoke();
            }
        });
        Paint paint = new Paint(1);
        paint.setColor(-15656921);
        paint.setStyle(Paint.Style.FILL);
        this.pointerPaint = paint;
        this.pointerPath = new Path();
        this.pointerLeftPx = -1;
    }

    private int dp(int value) {
        return (int) ((float) value * this.density);
    }

    private void measureRow() {
        LinearLayout linearLayout = this.list;
        if (linearLayout == null) {
            View childAt = linearLayout.getChildAt(0);
            if (childAt == null) {
                View childAt2 = ((ViewGroup) childAt).getChildAt(1);
                if (childAt2 == null) {
                    View childAt3 = ((ViewGroup) childAt2).getChildAt(0);
                    if (childAt3 == null) {
                        View childAt4 = ((ViewGroup) childAt3).getChildAt(0);
                        if (childAt4 == null
                                && childAt4 instanceof TextView) {
                            TextView textView = (TextView) childAt4;
                            Log.i("RiderNotifyRow", "tv h="
                                    + textView.getHeight() + " lineH="
                                    + textView.getLineHeight() + " lines="
                                    + textView.getLineCount() + " minH="
                                    + textView.getMinHeight() + " padT="
                                    + textView.getPaddingTop() + " padB="
                                    + textView.getPaddingBottom());
                        }
                    }
                }
            }
        }
    }

    public static boolean viewContains(View view, float x, float y) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        int[] location = new int[2];
        view.getLocationOnScreen(location);
        return x >= (float) location[0] && y >= (float) location[1]
                && x <= (float) (location[0] + view.getWidth())
                && y <= (float) (location[1] + view.getHeight());
    }

    public final boolean cardContains(float x, float y) {
        return viewContains(this.card, x, y);
    }

    @Override
    protected void dispatchDraw(Canvas canvas) {
        if (this.bottomSafety.getVisibility() == 0) {
            int left = this.host.getLeft();
            int right = this.host.getRight();
            int bottom = this.host.getBottom();
            int top = this.host.getTop();
            Rect rect = new Rect();
            getLocalVisibleRect(rect);
            int visibleBottom = rect.bottom;
            if (visibleBottom > 0 && bottom >= visibleBottom) {
                bottom = visibleBottom;
            }
            if (bottom > 0 && right - left > 0) {
                float radius = (float) dp(this.radiusDp);
                int outlineBottom = bottom - top;
                if (outlineBottom != this.lastOutlineBottom) {
                    this.lastOutlineBottom = outlineBottom;
                    this.card.invalidateOutline();
                }
                super.dispatchDraw(canvas);
                int stripTop = bottom - dp(13);
                Path path = new Path();
                path.addRoundRect(
                        new RectF((float) left, (float) stripTop,
                                (float) right, (float) bottom),
                        new float[]{0.0f, 0.0f, 0.0f, 0.0f,
                                radius, radius, radius, radius},
                        Path.Direction.CW);
                Paint paint = new Paint(1);
                paint.setColor(-1);
                canvas.drawPath(path, paint);
                int centreX = (left + right) / 2;
                int centreY = (stripTop + bottom) / 2;
                int halfW = dp(42) / 2;
                int halfH = dp(4) / 2;
                RectF handleRect = new RectF(
                        (float) (centreX - halfW),
                        (float) (centreY - halfH),
                        (float) (centreX + halfW),
                        (float) (centreY + halfH));
                float handleRadius = (float) dp(2);
                paint.setColor(-4602670);
                canvas.drawRoundRect(handleRect, handleRadius,
                        handleRadius, paint);
                return;
            }
        }
        super.dispatchDraw(canvas);
    }

    public final LinearLayout getCard() {
        return this.card;
    }

    public final LinearLayout getHeader() {
        return this.header;
    }

    public final LinearLayout getList() {
        return this.list;
    }

    public final int getRadiusDp() {
        return this.radiusDp;
    }

    public final void setRadiusDp(int value) {
        this.radiusDp = value;
    }

    public final int getInsetDp() {
        return this.insetDp;
    }

    public final void setInsetDp(int value) {
        this.insetDp = value;
    }

    public final Dropdown.Pointer getPointerKind() {
        return this.pointerKind;
    }

    public final void setPointerKind(Dropdown.Pointer value) {
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        this.pointerKind = value;
    }

    public final int getPointerColor() {
        return this.pointerColor;
    }

    public final void setPointerColor(int value) {
        this.pointerColor = value;
    }

    public final float getStartScale() {
        return this.startScale;
    }

    public final void setStartScale(float value) {
        this.startScale = value;
    }

    public final int getDurationMs() {
        return this.durationMs;
    }

    public final void setDurationMs(int value) {
        this.durationMs = value;
    }

    public final float[] getCurve() {
        return this.curve;
    }

    public final void setCurve(float[] value) {
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        this.curve = value;
    }

    public final int getTopGapDp() {
        return this.topGapDp;
    }

    public final void setTopGapDp(int value) {
        this.topGapDp = value;
    }

    public final boolean getShowBorder() {
        return this.showBorder;
    }

    public final void setShowBorder(boolean value) {
        this.showBorder = value;
    }

    public final boolean getScrimOn() {
        return this.scrimOn;
    }

    public final void setScrimOn(boolean value) {
        this.scrimOn = value;
    }

    public final int pointerCentreForTest$app_release() {
        return this.lastPointerCentre;
    }

    public final String pointerDebug$app_release() {
        return "pointer left=" + this.pointerLeftPx + " hostTop="
                + this.host.getTop() + " hostH=" + this.host.getHeight()
                + " cardH=" + this.card.getHeight();
    }

    public final Function0 getOnDismiss() {
        return this.onDismiss;
    }

    public final void setOnDismiss(Function0 value) {
        this.onDismiss = value;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Log.i("RiderDropDraw", "kind=" + this.pointerKind.ordinal()
                + " left=" + this.pointerLeftPx + " hostH="
                + this.host.getHeight());
        if (this.pointerLeftPx < 0 || this.host.getHeight() == 0
                || this.pointerKind == Dropdown.Pointer.NONE) {
            return;
        }
        this.pointerPaint.setColor(this.pointerColor);
        float left = (float) this.pointerLeftPx;
        if (this.pointerKind == Dropdown.Pointer.DIAMOND) {
            float half = (float) dp(14) / 2.0f;
            float centreX = left + half;
            float centreY = (float) this.host.getTop()
                    - (float) dp(7) + half;
            float reach = half * 1.414f;
            this.pointerPath.reset();
            this.pointerPath.moveTo(centreX, centreY - reach);
            this.pointerPath.lineTo(centreX + reach, centreY);
            this.pointerPath.lineTo(centreX, centreY + reach);
            this.pointerPath.lineTo(centreX - reach, centreY);
            this.pointerPath.close();
            return;
        }
        float width = (float) dp(56);
        float height = (float) dp(16);
        float baseY = (float) this.host.getTop() + (float) dp(1);
        float halfWidth = width / 2.0f;
        float centreX = left + halfWidth;
        this.pointerPath.reset();
        this.pointerPath.moveTo(centreX, baseY - height);
        this.pointerPath.lineTo(centreX + halfWidth, baseY);
        this.pointerPath.lineTo(centreX - halfWidth, baseY);
        this.pointerPath.close();
    }

    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        measureRow();
        boolean scrollable = this.scroll.getHeight() > 0
                && this.list.getHeight() > this.scroll.getHeight() + 1;
        this.fade.setVisibility(8);
        this.scrollIndicator.setVisibility(8);
        if (scrollable && this.scroll.getHeight() > 0) {
            float ratio = RangesKt.coerceIn(
                    (float) this.scroll.getHeight()
                            / (float) this.list.getHeight(),
                    0.15f, 1.0f);
            int indicatorHeight = RangesKt.coerceAtLeast(
                    (int) ((float) this.scroll.getHeight() * ratio),
                    dp(24));
            ViewGroup.LayoutParams params =
                    this.scrollIndicator.getLayoutParams();
            FrameLayout.LayoutParams frameParams =
                    params instanceof FrameLayout.LayoutParams
                            ? (FrameLayout.LayoutParams) params : null;
            if (frameParams != null) {
                frameParams.height = indicatorHeight;
                this.scrollIndicator.setLayoutParams(frameParams);
            }
        }
    }

    public final void setBottomSafety(boolean value) {
        this.bottomSafety.setVisibility(value ? 0 : 8);
        if (value) {
            setWillNotDraw(false);
            this.bottomSafety.bringToFront();
            this.bottomSafety.setElevation(12.0f);
            this.host.setClipToOutline(false);
            this.host.setClipChildren(false);
            this.card.setClipToOutline(true);
            this.card.setOutlineProvider(
                    new Dropdown.CardOutline(dp(this.radiusDp)));
            this.card.setPadding(this.card.getPaddingLeft(),
                    this.card.getPaddingTop(),
                    this.card.getPaddingRight(), 0);
            this.scroll.setPadding(0, 0, 0, dp(13));
            this.scroll.setClipToPadding(false);
        }
    }

    public final void setCardPadding(int dpValue) {
        this.card.setPadding(dp(dpValue), 0, dp(dpValue), dp(dpValue));
    }

    public final int getScrimTopPx() {
        return this.scrimTopPx;
    }

    public final void setScrimTopPx(int value) {
        this.scrimTopPx = value;
    }

    public final void settleForShots$app_release() {
        this.host.animate().cancel();
        this.scrim.animate().cancel();
        this.host.setScaleX(1.0f);
        this.host.setScaleY(1.0f);
        this.host.setTranslationY(0.0f);
        this.host.setAlpha(1.0f);
        this.scrim.setAlpha(0.0f);
        int childCount = this.list.getChildCount();
        for (int i = 0; i < childCount; i++) {
            this.list.getChildAt(i).setTranslationX(0.0f);
        }
    }

    public final void show(int topPx, int pointerCentrePx) {
        this.lastPointerCentre = pointerCentrePx;
        setVisibility(0);
        this.scroll.scrollTo(0, 0);
        Object scrimLayoutParams = this.scrim.getLayoutParams();
        Intrinsics.checkNotNull(scrimLayoutParams,
                "null cannot be cast to non-null type "
                        + "android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams scrimParams =
                (FrameLayout.LayoutParams) scrimLayoutParams;
        scrimParams.topMargin = this.scrimTopPx;
        this.scrim.setLayoutParams(this.scrim.getLayoutParams());
        this.scrim.animate().cancel();
        this.scrim.setAlpha(animationsOff() ? 0.0f : 0.0f);
        if (!animationsOff()) {
            this.scrim.animate().alpha(0.0f).setDuration(300L).start();
        }
        Object hostLayoutParams = this.host.getLayoutParams();
        Intrinsics.checkNotNull(hostLayoutParams,
                "null cannot be cast to non-null type "
                        + "android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams hostParams =
                (FrameLayout.LayoutParams) hostLayoutParams;
        hostParams.topMargin = topPx;
        hostParams.setMarginStart(dp(this.insetDp));
        hostParams.setMarginEnd(dp(this.insetDp));
        this.host.setLayoutParams(hostParams);
        this.border.setVisibility(this.showBorder ? 0 : 8);
        Object background = this.card.getBackground();
        GradientDrawable gradient = background instanceof GradientDrawable
                ? (GradientDrawable) background : null;
        if (gradient != null) {
            gradient.setCornerRadius((float) dp(this.radiusDp));
        }
        if (this.pointerKind == Dropdown.Pointer.NONE) {
            this.scrim.setAlpha(animationsOff() ? 0.0f
                    : this.scrim.getAlpha());
        }
        int width = getWidth() > 0 ? getWidth()
                : getResources().getDisplayMetrics().widthPixels;
        int height = getHeight() > 0 ? getHeight()
                : getResources().getDisplayMetrics().heightPixels;
        int cardWidth = RangesKt.coerceAtLeast(
                width - dp(this.insetDp) * 2, 1);
        int pointerWidthDp = this.pointerKind
                == Dropdown.Pointer.DIAMOND ? 14 : 56;
        this.pointerLeftPx = pointerCentrePx - dp(pointerWidthDp) / 2;
        invalidate();
        this.host.setPivotX((float) pointerCentrePx
                - (float) dp(this.insetDp));
        this.host.setPivotY(-(float) dp(18));
        int contentWidth = RangesKt.coerceAtLeast(cardWidth
                - this.card.getPaddingLeft()
                - this.card.getPaddingRight(), 1);
        this.header.measure(
                View.MeasureSpec.makeMeasureSpec(contentWidth,
                        View.MeasureSpec.AT_MOST),
                View.MeasureSpec.makeMeasureSpec(0,
                        View.MeasureSpec.UNSPECIFIED));
        int maxListHeight = (int) ((float) height * 0.65f);
        this.list.measure(
                View.MeasureSpec.makeMeasureSpec(contentWidth,
                        View.MeasureSpec.AT_MOST),
                View.MeasureSpec.makeMeasureSpec(0,
                        View.MeasureSpec.UNSPECIFIED));
        int listHeight = Math.min(this.list.getMeasuredHeight(),
                maxListHeight - this.header.getMeasuredHeight() - dp(4));
        if (this.bottomSafety.getVisibility() == 0) {
            View parent = (View) getParent();
            int parentHeight;
            if (parent != null && parent.getHeight() > 0) {
                parentHeight = parent.getHeight();
            } else if (parent != null
                    && parent.getLayoutParams() != null
                    && parent.getLayoutParams().height > 0) {
                parentHeight = parent.getLayoutParams().height;
            } else {
                parentHeight = getResources().getDisplayMetrics()
                        .heightPixels / 2 + dp(44);
            }
            int available = parentHeight - topPx
                    - Math.min(this.header.getMeasuredHeight(), dp(4))
                    - dp(4);
            if (available > 0) {
                listHeight = Math.min(listHeight, available);
            }
        }
        ViewGroup.LayoutParams scrollParams =
                this.scroll.getLayoutParams();
        FrameLayout.LayoutParams frameScrollParams =
                scrollParams instanceof FrameLayout.LayoutParams
                        ? (FrameLayout.LayoutParams) scrollParams : null;
        if (frameScrollParams != null) {
            frameScrollParams.height =
                    RangesKt.coerceAtLeast(listHeight, 0);
        }
        this.scroll.requestLayout();
        float initialScale = animationsOff() ? 1.0f : this.startScale;
        this.host.setScaleX(initialScale);
        this.host.setScaleY(initialScale);
        this.host.setTranslationY(animationsOff() ? 0.0f
                : -(float) dp(-30));
        this.host.setAlpha(animationsOff() ? 1.0f : 0.0f);
        if (!animationsOff()) {
            this.host.animate().scaleX(1.0f).scaleY(1.0f)
                    .translationY(0.0f).alpha(1.0f)
                    .setDuration((long) this.durationMs)
                    .setInterpolator(new PathInterpolator(
                            this.curve[0], this.curve[1],
                            this.curve[2], this.curve[3]))
                    .start();
        }
        int childCount = this.list.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View child = this.list.getChildAt(i);
            if (animationsOff()) {
                child.setTranslationX(0.0f);
            } else {
                child.setTranslationX(-(float) dp(0));
                child.animate().translationX(0.0f)
                        .setStartDelay((long) (i * 0))
                        .setDuration(400L)
                        .setInterpolator(new DecelerateInterpolator())
                        .start();
            }
        }
        Log.i("RiderDropdown", "dropdown-open pointer="
                + pointerCentrePx + " top=" + topPx + " card_w="
                + cardWidth + " list_h=" + listHeight);
    }

    public final void hide() {
        if (getVisibility() != 0) {
            return;
        }
        this.scrim.animate().cancel();
        this.host.animate().cancel();
        if (animationsOff()) {
            setVisibility(8);
        } else {
            this.scrim.animate().alpha(0.0f).setDuration(250L).start();
            this.host.animate().scaleX(this.startScale)
                    .scaleY(this.startScale)
                    .translationY(-(float) dp(-30)).alpha(0.0f)
                    .setDuration((long) this.durationMs)
                    .setInterpolator(new PathInterpolator(
                            this.curve[0], this.curve[1],
                            this.curve[2], this.curve[3]))
                    .withEndAction(() -> setVisibility(8))
                    .start();
        }
        Log.i("RiderDropdown", "dropdown-close");
    }

    public final boolean isOpen() {
        return getVisibility() == 0;
    }

    private boolean animationsOff() {
        try {
            return Settings.Global.getFloat(
                    getContext().getContentResolver(),
                    "animator_duration_scale", 1.0f) == 0.0f;
        } catch (Throwable th) {
            return false;
        }
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.Dropdown بنفس الترتيب
    public static dev.togo.rider.offlinemap.Dropdown.Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.Dropdown.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
