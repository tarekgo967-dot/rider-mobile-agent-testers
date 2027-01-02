package dev.togo.rider.offlinemap;

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import dev.togo.rider.offlinemap.FlowRow;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.NextShift;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.SheetDrag;
import dev.togo.rider.offlinemap.ShiftCardText;
import dev.togo.rider.offlinemap.ShiftSheetView;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.UiPatch;
import dev.togo.rider.offlinemap.nav.NavStyle;
import dev.togo.rider.source18419.*;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
@dalvik.annotation.MemberClasses({dev.togo.rider.offlinemap.MapSheet.Companion.class, dev.togo.rider.offlinemap.MapSheet.State.class, dev.togo.rider.offlinemap.MapSheet.TrimTopText.class})
public final class MapSheet extends LinearLayout {

    private static final String TAG = "RiderSheet";
    public static String invNow;
    private final int BG;
    private final int INK;
    private final int LINE;
    private final int MUT;
    private final int NAVY;
    private final int OK;
    private final int PRI;
    private ValueAnimator animator;
    private float baseY;
    private boolean collapsed;
    private final LinearLayout content;
    private final float density;
    private boolean detScrollMode90;
    private View detView;
    private long downAtMs;
    private float downRawY;
    private float downScrollY90;
    private boolean dragging;
    private final View grabView;
    private int lastBottomInset;
    private float lastRawY91;
    private TextView navAddrView;
    private boolean navCash498;
    private TextView navDeliverView;
    private TextView navEtaView;
    private boolean navMode;
    private TextView navNameView;
    private Function0 onBreakEndClick;
    private Function0 onBreakStartClick;
    private Function1 onCallClick;
    private Function0 onDeliverClick;
    private Function0 onEndShiftClick;
    private Function0 onFoldChange;
    private Function0 onRefreshClick;
    private Function0 onShareClick;
    private Function0 onStartWorkClick;
    private Function0 onSupportClick;
    private View preScroll90;
    private int snapTarget;
    private TextView startButton;
    private boolean startedInDet;
    private MapSheet.State state;
    private VelocityTracker tracker;





    private static boolean blank498(String str) {
        return FoldedCardRules.clean(str).length() == 0;
    }

    private static final String dayLabel(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        Date date;
        try {
            date = (str == null || str.length() <= 0)
                    ? new Date() : simpleDateFormat.parse(str);
        } catch (java.text.ParseException e) {
            // الأصل Kotlin: ParseException تنتشر بلا فحص
            throw new RuntimeException(e);
        }
        if (date == null) {
            date = new Date();
        }
        return new SimpleDateFormat("EEEE", new Locale("ar")).format(date) + " " + simpleDateFormat.format(date);
    }

    private void factSwap498(ViewGroup viewGroup, String str, String str2, String str3, String str4, Boolean bool, boolean z, int i) {
        CharSequence text;
        if (viewGroup != null) {
            int i2 = -1;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) childAt;
                    if (viewGroup2.getChildCount() > 0) {
                        View childAt2 = viewGroup2.getChildAt(0);
                        if ((childAt2 instanceof TextView) && (text = ((TextView) childAt2).getText()) != null) {
                            String charSequence = text.toString();
                            if (str.equals(charSequence) || (str2 != null && str2.equals(charSequence))) {
                                i2 = i3;
                                break;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            if (i2 >= 0) {
                viewGroup.removeView(viewGroup.getChildAt(i2));
                i = i2;
            }
            if (blank498(str4)) {
                return;
            }
            View fact = fact(str3, str4, bool, false, z);
            rowWeight98(fact, "فاتورة".equals(str3) ? FoldedCardRules.INVOICE_WEIGHT : 1.0f);
            int childCount2 = viewGroup.getChildCount();
            if (i > childCount2) {
                i = childCount2;
            }
            if (i < 0) {
                i = 0;
            }
            viewGroup.addView(fact, i);
        }
    }

    private static ViewGroup findFlow498(View view) {
        if (view == null) {
            return null;
        }
        if (!"row91".equals(view.getTag()) && !(view instanceof FlowRow)) {
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                ViewGroup findFlow498 = findFlow498(viewGroup.getChildAt(i));
                if (findFlow498 != null) {
                    return findFlow498;
                }
            }
            return null;
        }
        return (ViewGroup) view;
    }

    private static View findTag498(View view, String str) {
        if (view == null) {
            return null;
        }
        if (str.equals(view.getTag())) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View findTag498 = findTag498(viewGroup.getChildAt(i), str);
            if (findTag498 != null) {
                return findTag498;
            }
        }
        return null;
    }

    private final void linkifyPhones90(TextView textView, CharSequence charSequence) {
        String obj = charSequence.toString();
        SpannableString spannableString = new SpannableString(obj);
        Context context = getContext();
        Matcher matcher = Pattern.compile("(?<!\\d)(?:(?:\\+20|0020)1[0125]\\d{8}|01[0125]\\d{8})(?!\\d)").matcher(obj);
        while (matcher.find()) {
            String group = matcher.group();
            spannableString.setSpan(new MapSheet.PhoneSpan(context, group, true), matcher.start(), matcher.end(), 33);
        }
        Matcher matcher2 = Pattern.compile("تليفون بديل\\s*:\\s*([+0-9][0-9 \\-]{6,}[0-9])").matcher(obj);
        while (matcher2.find()) {
            String group2 = matcher2.group(1);
            int start = matcher2.start(1);
            int end = matcher2.end(1);
            if (spannableString.getSpans(start, end, MapSheet.PhoneSpan.class).length <= 0) {
                spannableString.setSpan(new MapSheet.PhoneSpan(context, group2, true), start, end, 33);
            }
        }
        Matcher matcher3 = Pattern.compile("\\d[\\d,\\.]*\\d|\\d+").matcher(obj);
        while (matcher3.find()) {
            String group3 = matcher3.group();
            if (group3.length() >= 3) {
                int start2 = matcher3.start();
                int end2 = matcher3.end();
                if (spannableString.getSpans(start2, end2, MapSheet.PhoneSpan.class).length <= 0) {
                    spannableString.setSpan(new MapSheet.PhoneSpan(context, group3, false), start2, end2, 33);
                }
            }
        }
        textView.setText(spannableString);
        textView.setMovementMethod(new MapSheet.NoteMovement());
        textView.setHighlightColor(0);
        textView.setClickable(true);
        textView.setFocusable(true);
    }

    private void publishSheetTop101() {
        int top = getTop() + ((int) getTranslationY());
        if (top > 0) {
            NavStyle.INSTANCE.setSheetTopPx(top);
        }
    }

    private final void removeBreakLink(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if ("استراحة".equals(textView.getText())) {
                    viewGroup.removeView(textView);
                }
            } else if (childAt instanceof ViewGroup) {
                removeBreakLink((ViewGroup) childAt);
            }
        }
    }

    private final void rowChip91(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).setMarginEnd(dp(i));
        }
    }

    private final void rowWeight91(View view) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        layoutParams.setMarginEnd(dp(6));
        view.setLayoutParams(layoutParams);
    }

    private final void rowWeight98(View view, float f) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, f);
        layoutParams.setMarginEnd(dp(6));
        view.setLayoutParams(layoutParams);
    }

    private final TextView secondary(String str) {
        TextView text = text(20.0f, this.INK, true);
        text.setText(str);
        text.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(18));
        gradientDrawable.setColor(-1);
        gradientDrawable.setStroke(dp(1), this.LINE);
        text.setBackground(gradientDrawable);
        text.setMinHeight(dp(64));
        text.setPadding(dp(16), dp(14), dp(16), dp(14));
        text.setClickable(true);
        return text;
    }

    private static void swapTag498(View view, String str, View view2, ViewGroup viewGroup, int i) {
        View findTag498 = findTag498(view, str);
        if (findTag498 != null) {
            ViewParent parent = findTag498.getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup2 = (ViewGroup) parent;
                i = viewGroup2.indexOfChild(findTag498);
                viewGroup2.removeView(findTag498);
                viewGroup = viewGroup2;
            }
        }
        if (view2 == null || viewGroup == null) {
            return;
        }
        view2.setTag(str);
        int childCount = viewGroup.getChildCount();
        if (i > childCount) {
            i = childCount;
        }
        if (i < 0) {
            i = 0;
        }
        viewGroup.addView(view2, i);
    }

    private void updateDet498a(String str, String str2, String str3, String str4, String str5, boolean z, String str6, boolean z2) {
        TextView textView;
        View findTag498;
        LinearLayout linearLayout = this.content;
        this.navCash498 = z;
        TextView textView2 = this.navNameView;
        ViewGroup viewGroup = null;
        if (textView2 != null) {
            ViewParent parent = textView2.getParent();
            if (parent instanceof ViewGroup) {
                ViewParent parent2 = ((ViewGroup) parent).getParent();
                if (parent2 instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent2;
                }
            }
        }
        swapTag498(linearLayout, "call498", !blank498(str) ? callButton(str) : null, viewGroup, 127);
        invNow = str4;
        ViewGroup findFlow498 = findFlow498(this.detView);
        factSwap498(findFlow498, "عمارة", null, "عمارة", str2, null, false, 0);
        factSwap498(findFlow498, "شقة", null, "شقة", str3, null, false, 1);
        factSwap498(findFlow498, "فاتورة", null, "فاتورة", str4, null, true, 2);
        String paymentTitle = FoldedCardRules.paymentTitle();
        factSwap498(findFlow498, "نقدًا", paymentTitle, paymentTitle, str5, Boolean.valueOf(z), true, 3);
        View view = this.detView;
        ViewGroup viewGroup2 = null;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup3 = (ViewGroup) view;
            if (viewGroup3.getChildCount() > 0) {
                View childAt = viewGroup3.getChildAt(0);
                if (childAt instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) childAt;
                }
            }
        }
        if (blank498(str6)) {
            textView = null;
        } else {
            textView = text(14.0f, this.MUT, false);
            textView.setText(str6);
            textView.setPadding(0, dp(10), 0, 0);
        }
        int i = 127;
        if (viewGroup2 != null && (findTag498 = findTag498(viewGroup2, "box498")) != null) {
            i = viewGroup2.indexOfChild(findTag498);
        }
        swapTag498(linearLayout, "ord498", textView, viewGroup2, i);
        TextView textView3 = this.navDeliverView;
        if (textView3 != null) {
            if (!z2) {
                textView3.setEnabled(true);
                textView3.setAlpha(1.0f);
            } else {
                textView3.setText("جاري التسجيل…");
                textView3.setEnabled(false);
                textView3.setAlpha(0.45f);
            }
        }
    }

    // أعيد بناؤها من smali: jadx قلب شروط adminNote/approx/
    // deliver وكرر الذيل (انظر gen171.py)
    private void updateDet498b(boolean pickup, String holdStatus,
            String waitUntil, String waitReason, String notBefore,
            String adminNote, boolean near, boolean nearApprox) {
        LinearLayout linearLayout = this.content;
        swapTag498(linearLayout, "hold498",
                !blank498(holdStatus) ? holdBanner(holdStatus) : null,
                linearLayout, 0);
        TextView textView;
        if (!blank498(waitUntil)) {
            StringBuilder append = new StringBuilder("⏳ الانتظار حتى ")
                    .append(clockText(waitUntil));
            if (!blank498(waitReason)) {
                append.append(" — ").append(waitReason);
            }
            textView = waitNote(append.toString());
        } else if (!blank498(notBefore) && !isPast(notBefore)) {
            textView = waitNote("يستلم بعد " + clockText(notBefore)
                    + " · قد يتطلب انتظارًا حتى الموعد");
        } else {
            textView = null;
        }
        swapTag498(linearLayout, "wait498", textView, linearLayout, 1);
        TextView textView2 = null;
        if (near && nearApprox) {
            textView2 = text(12.5f, -4959479, false);
            textView2.setText("المسافة تقريبية (خط مباشر)");
            textView2.setPadding(0, dp(8), 0, 0);
        }
        int i = 127;
        TextView textView3 = this.navDeliverView;
        if (textView3 != null
                && (i = linearLayout.indexOfChild(textView3)) < 0) {
            i = 127;
        }
        swapTag498(linearLayout, "approx498", textView2, linearLayout, i);
        View view = this.detView;
        ViewGroup viewGroup = null;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            if (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                if (childAt instanceof ViewGroup) {
                    viewGroup = (ViewGroup) childAt;
                }
            }
        }
        swapTag498(linearLayout, "box498",
                !blank498(adminNote) ? adminNoteBox(adminNote)
                        : readyBox(this.navCash498),
                viewGroup, 127);
        TextView textView4 = this.navDeliverView;
        if (textView4 != null && textView4.isEnabled()) {
            textView4.setText(pickup ? "تأكيد استلام المرتجع"
                    : "تسليم الطلب");
            textView4.setAlpha(1.0f);
        }
    }

    public final int foldOffset() {
        View view = this.detView;
        if (view != null) {
            return view.getHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
        }
        return 0;
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        View view;
        ScrollView scrollView;
        View childAt;
        int height;
        View childAt2;
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            float rawY = event.getRawY();
            this.downRawY = rawY;
            this.lastRawY91 = rawY;
            this.downAtMs = SystemClock.uptimeMillis();
            this.baseY = getTranslationY();
            boolean z = false;
            this.dragging = false;
            this.detScrollMode90 = false;
            View view2 = this.preScroll90;
            if (view2 != null) {
                this.downScrollY90 = view2.getScrollY();
                Rect rect = new Rect();
                if (view2.getGlobalVisibleRect(rect) && rect.contains((int) event.getRawX(), (int) event.getRawY())) {
                    z = true;
                }
            }
            this.startedInDet = z;
            cancelAnimation();
            VelocityTracker velocityTracker = this.tracker;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker obtain = VelocityTracker.obtain();
            obtain.addMovement(event);
            this.tracker = obtain;
            return false;
        }
        if (actionMasked != 2 || foldOffset() <= 0) {
            return false;
        }
        if (this.dragging) {
            return true;
        }
        if (!this.detScrollMode90) {
            float rawY2 = event.getRawY() - this.downRawY;
            if (Math.abs(rawY2) <= 6.0f) {
                return false;
            }
            if (!this.collapsed && getTranslationY() <= 0.5f && this.startedInDet && (view = this.preScroll90) != null && (view instanceof ScrollView) && (childAt = (scrollView = (ScrollView) view).getChildAt(0)) != null && (height = childAt.getHeight() - scrollView.getHeight()) > 2) {
                float f = height;
                float f2 = this.downScrollY90 - rawY2;
                if (f2 > 0.0f && f2 < f) {
                    this.detScrollMode90 = true;
                    return false;
                }
            }
            this.dragging = true;
            return true;
        }
        float rawY3 = event.getRawY();
        float f3 = this.lastRawY91;
        this.lastRawY91 = rawY3;
        float f4 = rawY3 - f3;
        View view3 = this.preScroll90;
        if (view3 != null && (view3 instanceof ScrollView)) {
            ScrollView scrollView2 = (ScrollView) view3;
            int scrollY = scrollView2.getScrollY();
            if (f4 <= 0.0f ? !(0.0f <= f4 || (childAt2 = scrollView2.getChildAt(0)) == null || scrollY < childAt2.getHeight() - scrollView2.getHeight()) : scrollY <= 0) {
                this.detScrollMode90 = false;
                this.dragging = true;
                this.downRawY = rawY3;
                this.baseY = getTranslationY();
                return true;
            }
        }
        return false;
    }

    @Override
    public void setTranslationY(float f) {
        int foldOffset;
        super.setTranslationY(f);
        publishSheetTop101();
        View view = this.detView;
        if (view == null || (foldOffset = foldOffset()) <= 0) {
            return;
        }
        if (f >= foldOffset - 1.0f) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
    }

    public final void showBreak() {
        MapSheet.State state = this.state;
        if (state == MapSheet.State.BREAK) {
            setVisibility(0);
            return;
        }
        boolean wasNext = state == MapSheet.State.NEXT; // محسوب ومهمل في smali، محفوظ
        this.state = MapSheet.State.BREAK;
        this.grabView.setVisibility(0);
        setPadding(dp(16), 0, dp(16), Math.max(dp(35), this.lastBottomInset + dp(16)));
        this.content.removeAllViews();
        this.content.addView(heading("في استراحة", true));
        this.content.addView(note("مناوبتك شغالة وطلباتك محفوظة حتى ترجع.", true));
        LinearLayout linearLayout = this.content;
        TextView primary$default = primary$default((MapSheet) this, "إنهاء الاستراحة", 0, 2, null);
        primary$default.setOnClickListener(new MapSheet$$ExternalSyntheticLambda4((MapSheet) this));
        linearLayout.addView(primary$default);
        setVisibility(0);
        Log.i(TAG, "map-card state=break");
    }


    public MapSheet(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = getResources().getDisplayMetrics().density;
        this.INK = -15656921;
        this.MUT = dev.togo.rider.offlinemap.ProfilePage.MUTED;
        this.LINE = -1709585;
        this.BG = -920328;
        this.PRI = -890341;
        this.OK = -15368131;
        this.NAVY = -15783614;
        View grab = grab();
        this.grabView = grab;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        this.content = linearLayout;
        setOrientation(1);
        setLayoutDirection(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(new float[]{dp(24), dp(24), dp(24), dp(24), 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(-1);
        setBackground(gradientDrawable);
        setElevation(dp(12));
        setPadding(dp(16), 0, dp(16), dp(16));
        addView(grab);
        addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        setVisibility(8);
        this.snapTarget = -1;
        this.state = MapSheet.State.NONE;
    }

    public final boolean getNavMode() {
        return this.navMode;
    }

    public final void setNavMode(boolean z) {
        this.navMode = z;
    }

    @Override
    public void setVisibility(int visibility) {
        if (visibility == 0 && this.state != MapSheet.State.NEXT) {
            cancelAnimation();
            this.collapsed = false;
            setTranslationY(0.0f);
        }
        super.setVisibility(visibility);
    }

    private final int dp(int v) {
        return (int) (v * this.density);
    }

    private final int dpf(float v) {
        return (int) ((v * this.density) + 0.5f);
    }

    public final Function1 getOnCallClick() {
        return this.onCallClick;
    }

    public final void setOnCallClick(Function1 function1) {
        this.onCallClick = function1;
    }

    public final Function0 getOnDeliverClick() {
        return this.onDeliverClick;
    }

    public final void setOnDeliverClick(Function0 function0) {
        this.onDeliverClick = function0;
    }

    public final Function0 getOnBreakEndClick() {
        return this.onBreakEndClick;
    }

    public final void setOnBreakEndClick(Function0 function0) {
        this.onBreakEndClick = function0;
    }

    public final Function0 getOnBreakStartClick() {
        return this.onBreakStartClick;
    }

    public final void setOnBreakStartClick(Function0 function0) {
        this.onBreakStartClick = function0;
    }

    public final Function0 getOnEndShiftClick() {
        return this.onEndShiftClick;
    }

    public final void setOnEndShiftClick(Function0 function0) {
        this.onEndShiftClick = function0;
    }

    public final Function0 getOnRefreshClick() {
        return this.onRefreshClick;
    }

    public final void setOnRefreshClick(Function0 function0) {
        this.onRefreshClick = function0;
    }

    public final Function0 getOnStartWorkClick() {
        return this.onStartWorkClick;
    }

    public final void setOnStartWorkClick(Function0 function0) {
        this.onStartWorkClick = function0;
    }

    public final void setStartWorkBusy(boolean busy) {
        TextView textView = this.startButton;
        if (textView != null) {
            if ((textView != null ? textView.getParent() : null) == null) {
                this.startButton = null;
            }
        }
        TextView textView2 = this.startButton;
        if (textView2 == null) {
            Log.i(TAG, "start-busy busy=" + busy + " button=absent");
            return;
        }
        textView2.setClickable(!busy);
        textView2.setEnabled(!busy);
        textView2.setAlpha(busy ? 0.6f : 1.0f);
        textView2.setText(busy ? "جارٍ فتح المناوبة…" : "ابدأ العمل");
        Log.i(TAG, "start-busy busy=" + busy);
    }

    public final Function0 getOnShareClick() {
        return this.onShareClick;
    }

    public final void setOnShareClick(Function0 function0) {
        this.onShareClick = function0;
    }

    public final Function0 getOnSupportClick() {
        return this.onSupportClick;
    }

    public final void setOnSupportClick(Function0 function0) {
        this.onSupportClick = function0;
    }

    private final View grab() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(22)));
        View view = new View(linearLayout.getContext());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(4));
        gradientDrawable.setColor(-3156257);
        view.setBackground(gradientDrawable);
        view.setLayoutParams(new LinearLayout.LayoutParams(dp(40), dp(4)));
        linearLayout.addView(view);
        return linearLayout;
    }

    public static /* synthetic */ TextView text$default(MapSheet mapSheet, float f, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return ((MapSheet) mapSheet).text(f, i, z);
    }

    private final TextView text(float size, int color, boolean bold) {
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, UiPatch.sp(size));
        Typefaces typefaces = Typefaces.INSTANCE;
        textView.setTypeface(bold ? typefaces.bold() : typefaces.regular());
        textView.setTextColor(color);
        textView.setGravity(5);
        textView.setTextDirection(4);
        textView.setIncludeFontPadding(false);
        tightLines(textView, 1.35f);
        return textView;
    }

    private final TextView heading(String text, boolean center) {
        TextView text2 = text(18.0f, this.INK, true);
        text2.setText(text);
        text2.setGravity(center ? 17 : 5);
        text2.setMaxLines(1);
        text2.setEllipsize(TextUtils.TruncateAt.END);
        text2.setPadding(0, 0, 0, dp(10));
        return text2;
    }

    public static /* synthetic */ TextView heading$default(MapSheet mapSheet, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return ((MapSheet) mapSheet).heading(str, z);
    }

    private final TextView note(String text, boolean center) {
        TextView text$default = text$default((MapSheet) this, 14.0f, this.MUT, false, 4, null);
        text$default.setText(text);
        text$default.setGravity(center ? 17 : 5);
        text$default.setPadding(0, 0, 0, dp(10));
        return text$default;
    }

    public static /* synthetic */ TextView note$default(MapSheet mapSheet, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return ((MapSheet) mapSheet).note(str, z);
    }

    private final TextView primary(String text, int colour) {
        TextView text2 = text(17.0f, -1, true);
        text2.setText(text);
        text2.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(18));
        gradientDrawable.setColor(colour);
        text2.setBackground(gradientDrawable);
        text2.setMinHeight(dp(52));
        text2.setPadding(dp(16), dp(14), dp(16), dp(14));
        text2.setClickable(true);
        return text2;
    }

    public static /* synthetic */ TextView primary$default(MapSheet mapSheet, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = ((MapSheet) mapSheet).PRI;
        }
        return ((MapSheet) mapSheet).primary(str, i);
    }

    private final TextView link(String text) {
        TextView text$default = text$default((MapSheet) this, 14.0f, this.MUT, false, 4, null);
        text$default.setText(text);
        text$default.setGravity(17);
        text$default.setMinHeight(dp(44));
        text$default.setPadding(0, dp(12), 0, dp(12));
        text$default.setClickable(true);
        return text$default;
    }

    private final TextView number(String value) {
        TextView text = text(20.0f, -1, true);
        text.setText(value);
        text.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp(14));
        gradientDrawable.setColor(this.PRI);
        text.setBackground(gradientDrawable);
        text.setMinimumHeight(0);
        text.setMinimumWidth(0);
        text.setPadding(0, 0, 0, 0);
        text.setLayoutParams(new LinearLayout.LayoutParams(dp(44), dp(44)));
        return text;
    }

    private final View callButton(final String phone) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp(12));
        gradientDrawable.setColor(-15309516);
        frameLayout.setBackground(gradientDrawable);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(dp(52), dp(52)));
        frameLayout.setClickable(true);
        frameLayout.setOnClickListener(new MapSheet$$ExternalSyntheticLambda2(phone, (MapSheet) this));
        ImageView imageView = new ImageView(frameLayout.getContext());
        imageView.setImageResource(R.drawable.ic_call);
        imageView.setColorFilter(-1);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(dp(22), dp(22), 17));
        return frameLayout;
    }

    public static final void callButton$lambda$16$lambda$14(String phone, MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(phone, "$phone");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(TAG, "map-card call tapped digits=" + phone.length());
        Function1 function1 = this$0.onCallClick;
        if (function1 != null) {
            function1.invoke(phone);
        }
    }

    public static /* synthetic */ View fact$default(MapSheet mapSheet, String str, String str2, Boolean bool, boolean z, boolean z2, int i, Object obj) {
        return ((MapSheet) mapSheet).fact(str, str2, bool, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }

    private final View fact(String label, String value, Boolean cash, boolean wide, boolean noBorder) {
        int i;
        if (value == null || value.length() == 0 || (label != null && label.equals(value))) {
            View view = new View(getContext());
            view.setVisibility(8);
            return view;
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(12));
        if (Intrinsics.areEqual((Object) cash, (Object) true)) {
            i = -3608;
        } else if (Intrinsics.areEqual((Object) cash, (Object) false)) {
            i = -1511170;
        } else {
            if (cash != null) {
                throw new NoWhenBranchMatchedException();
            }
            i = this.BG;
        }
        gradientDrawable.setColor(i);
        if (!noBorder) {
            gradientDrawable.setStroke(dp(1), this.LINE);
        }
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(5), dp(6), dp(5), dp(6));
        linearLayout.setMinimumHeight(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(wide ? -1 : -2, -2);
        int i2 = 0;
        layoutParams.setMarginEnd(dp(0));
        linearLayout.setLayoutParams(layoutParams);
        TextView text$default = text$default((MapSheet) this, 12.0f, this.MUT, false, 4, null);
        text$default.setText(label);
        text$default.setIncludeFontPadding(true);
        text$default.setGravity(8388627);
        text$default.setMinimumHeight(dp(17));
        text$default.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(text$default);
        TextView text = text(20.0f, Intrinsics.areEqual((Object) cash, (Object) true) ? -5223925 : Intrinsics.areEqual((Object) cash, (Object) false) ? -14856488 : this.INK, true);
        String str = value;
        text.setText(str);
        int i3 = 0;
        while (true) {
            if (i3 >= str.length()) {
                break;
            }
            if (Character.isDigit(str.charAt(i3))) {
                i2 = 3;
                break;
            }
            i3++;
        }
        text.setTextDirection(i2);
        text.setIncludeFontPadding(true);
        text.setGravity(8388611);
        text.setMinimumHeight(dp(34));
        text.setMaxLines(1);
        text.setSingleLine(true);
        int length = value.length();
        float f = 14.5f;
        if (length > 8) {
            f = 13.0f;
            if (length > 10) {
                f = 12.0f;
                if (length > 15) {
                    f = 10.5f;
                    if (length > 18) {
                        f = 9.0f;
                    }
                }
            }
        }
        text.setTextSize(1, UiPatch.sp(f));
        text.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(text);
        return linearLayout;
    }

    private final View shareChip() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        linearLayout.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(12));
        gradientDrawable.setColor(-3610);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(2), dp(6), dp(2), dp(6));
        linearLayout.setMinimumHeight(dp(62));
        int dp2 = dp(44);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp2, -1);
        layoutParams.setMarginEnd(0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setMinimumWidth(dp2);
        ImageView imageView = new ImageView(linearLayout.getContext());
        imageView.setImageResource(R.drawable.ic_share);
        imageView.setColorFilter(-6601968);
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(dp(20), dp(20)));
        TextView text = text(9.0f, -6601968, true);
        text.setText("مشاركة");
        text.setIncludeFontPadding(dp(62) != 0);
        text.setMaxLines(1);
        linearLayout.addView(text);
        linearLayout.setClickable(true);
        linearLayout.setOnClickListener(new MapSheet$$ExternalSyntheticLambda5((MapSheet) this));
        return linearLayout;
    }

    public static final void shareChip$lambda$28$lambda$27(MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(TAG, "map-card share tapped");
        Function0 function0 = this$0.onShareClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final View supportChip() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        linearLayout.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(12));
        gradientDrawable.setColor(-3610);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(2), dp(6), dp(2), dp(6));
        linearLayout.setMinimumHeight(dp(62));
        int dp = dp(44);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp, -1);
        layoutParams.setMarginEnd(0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setMinimumWidth(dp);
        ImageView imageView = new ImageView(linearLayout.getContext());
        imageView.setImageResource(R.drawable.ic_headset);
        imageView.setColorFilter(-6601968);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(dp(20), dp(20)));
        linearLayout.addView(imageView);
        TextView text = text(9.0f, -6601968, true);
        text.setText("دعم");
        text.setIncludeFontPadding(false);
        text.setMaxLines(1);
        linearLayout.addView(text);
        linearLayout.setClickable(true);
        linearLayout.setOnClickListener(new MapSheet$$ExternalSyntheticLambda3((MapSheet) this));
        return linearLayout;
    }

    public static final void supportChip$lambda$33$lambda$32(MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(TAG, "map-card support tapped");
        Function0 function0 = this$0.onSupportClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final View adminNoteBox(String note) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(16));
        gradientDrawable.setColor(this.BG);
        gradientDrawable.setStroke(dp(1), this.LINE);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(16), dp(10), dp(16), dp(10));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(10);
        linearLayout.setLayoutParams(layoutParams);
        int i = this.INK;
        TextView text = text(14.0f, i, true);
        text.setText("ملاحظة من الإدارة");
        text.setPadding(0, 0, 0, dp(8));
        linearLayout.addView(text);
        int length = note.length();
        float f = 13.0f;
        if (length >= 220) {
            f = 12.0f;
            if (length >= 300) {
                f = 11.0f;
                if (length >= 420) {
                    f = 10.5f;
                }
            }
        }
        TextView text2 = text(f, i, true);
        linkifyPhones90(text2, note);
        linearLayout.addView(text2);
        return linearLayout;
    }

    private final View readyBox(boolean cash) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(10));
        gradientDrawable.setColor(this.BG);
        gradientDrawable.setStroke(dp(1), this.LINE);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(10), dp(10), dp(10), dp(10));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(10);
        linearLayout.setLayoutParams(layoutParams);
        TextView text = text(14.0f, this.INK, true);
        text.setText("قبل التسليم");
        text.setPadding(0, 0, 0, dp(4));
        linearLayout.addView(text);
        TextView text$default = text$default((MapSheet) this, 13.0f, this.MUT, false, 4, null);
        text$default.setText("· طابق الطلب مع الفاتورة");
        text$default.setPadding(0, dp(6), 0, 0);
        linearLayout.addView(text$default);
        if (cash) {
            TextView text$default2 = text$default((MapSheet) this, 13.0f, this.MUT, false, 4, null);
            text$default2.setText("· عدّ النقدية قبل تأكيد التسليم");
            text$default2.setPadding(0, dp(6), 0, 0);
            linearLayout.addView(text$default2);
        }
        TextView text$default3 = text$default((MapSheet) this, 13.0f, this.MUT, false, 4, null);
        text$default3.setText("· اتصل بالعميل عند الوصول");
        text$default3.setPadding(0, dp(6), 0, 0);
        linearLayout.addView(text$default3);
        return linearLayout;
    }

    public final void showNext(String name, String eta, String phone, String address, String building, String apartment, String invoice, String dueText, boolean cash, String orderDetails, boolean near, boolean busy, boolean pickup, String holdStatus, String waitUntil, String waitReason, String notBefore, String adminNote, boolean nearApprox) {
        String str;
        LinearLayout linearLayout;
        String str2;
        String str3;
        LinearLayout linearLayout2;
        TextView textView;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(eta, "eta");
        Intrinsics.checkNotNullParameter(dueText, "dueText");
        if (this.navMode && this.state == MapSheet.State.NEXT && this.content.getChildCount() > 0 && (textView = this.navNameView) != null) {
            textView.setText(name);
            TextView textView2 = this.navAddrView;
            if (textView2 != null) {
                if (address == null || StringsKt.isBlank(address)) {
                    textView2.setText("بدون عنوان");
                } else {
                    textView2.setText(address);
                }
            }
            if (this.navEtaView != null || StringsKt.isBlank(eta)) {
                updateDet498a(phone, building, apartment, invoice, dueText, cash, orderDetails, busy);
                updateDet498b(pickup, holdStatus, waitUntil, waitReason, notBefore, adminNote, near, nearApprox);
                TextView textView3 = this.navDeliverView;
                if (textView3 == null) {
                    return;
                }
                Nav053.registerSheetViews(this.navEtaView, textView3);
                if (near) {
                    textView3.setVisibility(0);
                    return;
                } else {
                    textView3.setVisibility(8);
                    return;
                }
            }
        }
        this.navEtaView = null;
        this.navNameView = null;
        this.navDeliverView = null;
        this.navAddrView = null;
        if (this.state != MapSheet.State.NEXT || getVisibility() != 0) {
            cancelAnimation();
            this.collapsed = true;
            setTranslationY(0.0f);
        }
        this.state = MapSheet.State.NEXT;
        this.content.removeAllViews();
        this.grabView.setVisibility(0);
        String str4 = holdStatus;
        if (str4 != null && !StringsKt.isBlank(str4)) {
            LinearLayout linearLayout3 = this.content;
            View holdBanner = holdBanner(holdStatus);
            holdBanner.setTag("hold498");
            linearLayout3.addView(holdBanner);
        }
        String str5 = waitUntil;
        if (str5 != null && !StringsKt.isBlank(str5)) {
            String str6 = waitReason;
            str = "⏳ الانتظار حتى " + clockText(waitUntil) + ((str6 == null || StringsKt.isBlank(str6)) ? "" : " — " + waitReason);
        } else {
            String str7 = notBefore;
            str = (str7 == null || StringsKt.isBlank(str7) || isPast(notBefore)) ? null : "يستلم بعد " + clockText(notBefore) + " · قد يتطلب انتظارًا حتى الموعد";
        }
        if (str != null) {
            LinearLayout linearLayout4 = this.content;
            TextView waitNote = waitNote(str);
            waitNote.setTag("wait498");
            linearLayout4.addView(waitNote);
        }
        LinearLayout linearLayout5 = new LinearLayout(getContext());
        linearLayout5.setOrientation(0);
        linearLayout5.setLayoutDirection(1);
        linearLayout5.setGravity(16);
        linearLayout5.setPadding(0, 0, 0, dp(10));
        linearLayout5.addView(number("1"));
        LinearLayout linearLayout6 = new LinearLayout(getContext());
        linearLayout6.setOrientation(1);
        linearLayout6.setLayoutDirection(1);
        linearLayout6.setPadding(dp(12), 0, dp(12), 0);
        TextView text = text(18.0f, this.INK, true);
        String str8 = name;
        text.setText(str8);
        this.navNameView = text;
        text.setMaxLines(1);
        text.setEllipsize(TextUtils.TruncateAt.END);
        text.setGravity(21);
        text.setMinimumHeight(0);
        text.setLayoutParams(new LinearLayout.LayoutParams(-1, inkHeight(text)));
        linearLayout6.addView(text);
        String str9 = eta;
        if (StringsKt.isBlank(str9)) {
            linearLayout = linearLayout6;
            str2 = str8;
        } else {
            str2 = str8;
            TextView text$default = text$default((MapSheet) this, 14.0f, this.MUT, false, 4, null);
            text$default.setText(str9);
            this.navEtaView = text$default;
            text$default.setGravity(21);
            text$default.setMinimumHeight(0);
            text$default.setLayoutParams(new LinearLayout.LayoutParams(-1, inkHeight(text$default)));
            linearLayout = linearLayout6;
            linearLayout.addView(text$default);
        }
        linearLayout5.addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        String str10 = phone;
        if (str10 != null && !StringsKt.isBlank(str10)) {
            View callButton = callButton(phone);
            callButton.setTag("call498");
            linearLayout5.addView(callButton);
        }
        this.content.addView(linearLayout5);
        if (near && nearApprox) {
            LinearLayout linearLayout7 = this.content;
            TextView text$default2 = text$default((MapSheet) this, 12.5f, dev.togo.rider.offlinemap.nav.NavStyle.STATUS_AMBER, false, 4, null);
            text$default2.setText("المسافة تقريبية (خط مباشر)");
            text$default2.setPadding(0, dp(8), 0, 0);
            TextView textView4 = text$default2;
            textView4.setTag("approx498");
            linearLayout7.addView(textView4);
        }
        LinearLayout linearLayout8 = this.content;
        TextView primary = primary(busy ? "جاري التسجيل…" : pickup ? "تأكيد استلام المرتجع" : "تسليم الطلب", this.OK);
        this.navDeliverView = primary;
        Nav053.registerSheetViews(this.navEtaView, primary);
        primary.setEnabled(!busy);
        primary.setAlpha(busy ? 0.45f : 1.0f);
        primary.setOnClickListener(new MapSheet$$ExternalSyntheticLambda12((MapSheet) this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = dp(12);
        primary.setLayoutParams(layoutParams);
        TextView textView5 = primary;
        linearLayout8.addView(textView5);
        if (!near) {
            textView5.setVisibility(8);
        }
        LinearLayout linearLayout9 = new LinearLayout(getContext());
        linearLayout9.setOrientation(1);
        linearLayout9.setLayoutDirection(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(18));
        gradientDrawable.setColor(-1);
        linearLayout9.setBackground(gradientDrawable);
        linearLayout9.setPadding(0, 0, 0, dp(16));
        str3 = (address != null && !StringsKt.isBlank(address))
                ? address : "بدون عنوان";
        if (apartment != null) {
            int length = apartment.length();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < length && sb.length() < 6; i++) {
                char charAt = apartment.charAt(i);
                if (Character.isDigit(charAt)) {
                    sb.append(charAt);
                }
            }
            if (sb.length() != 0 && !str3.contains("شقة")) {
                str3 = str3 + "، شقة " + sb.toString();
            }
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MapSheet.TrimTopText trimTopText = new MapSheet.TrimTopText(context);
        trimTopText.setTextSize(1, 18.0f);
        trimTopText.setTypeface(Typefaces.INSTANCE.bold());
        trimTopText.setTextColor(this.INK);
        trimTopText.setGravity(5);
        trimTopText.setTextDirection(4);
        trimTopText.setIncludeFontPadding(true);
        trimTopText.setText(str3);
        this.navAddrView = trimTopText;
        trimTopText.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        trimTopText.setMaxLines(2);
        trimTopText.setEllipsize(TextUtils.TruncateAt.END);
        tightLines(trimTopText, 1.9f);
        int dp = dp(3);
        trimTopText.setPadding(0, dp, 0, dp);
        trimTopText.setTrimTop(0);
        linearLayout9.addView(trimTopText);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, invoice);
        LinearLayout linearLayout10 = new LinearLayout(context2);
        linearLayout10.setOrientation(0);
        linearLayout10.setLayoutDirection(1);
        linearLayout10.setTag("row91");
        linearLayout10.setPadding(0, dp(4), 0, 0);
        fact$default((MapSheet) this, "الهاتف", phone, null, false, false, 24, null);
        String str11 = building;
        if (str11 == null || StringsKt.isBlank(str11)) {
            linearLayout2 = linearLayout10;
        } else {
            linearLayout2 = linearLayout10;
            View fact$default = fact$default((MapSheet) this, "عمارة", building, null, false, false, 24, null);
            rowWeight91(fact$default);
            linearLayout2.addView(fact$default);
        }
        String str12 = invoice;
        if (str12 != null && !StringsKt.isBlank(str12)) {
            View fact$default2 = fact$default((MapSheet) this, "فاتورة", invoice, null, false, true, 8, null);
            rowWeight98(fact$default2, FoldedCardRules.INVOICE_WEIGHT);
            linearLayout2.addView(fact$default2);
        }
        View fact$default3 = fact$default((MapSheet) this, FoldedCardRules.paymentTitle(), dueText, Boolean.valueOf(cash), false, true, 8, null);
        rowWeight91(fact$default3);
        linearLayout2.addView(fact$default3);
        OrdersPage.Order order = MainActivity.currentOrder;
        if (false) {
            // كتلة ميتة في smali بعد goto (fact الموعد) محفوظة حرفيًا
            View fact$default4 = fact$default((MapSheet) this, "الموعد",
                    dayLabel(order.getDeliveryDate()), null, false,
                    false, 24, null);
            rowWeight91(fact$default4);
            linearLayout2.addView(fact$default4);
        }
        View shareChip = shareChip();
        shareChip.setTag("share498");
        rowChip91(shareChip, 6);
        linearLayout2.addView(shareChip);
        View supportChip = supportChip();
        supportChip.setTag("support498");
        linearLayout2.addView(supportChip);
        linearLayout9.addView(linearLayout2);
        String str13 = orderDetails;
        if (str13 != null && !StringsKt.isBlank(str13)) {
            TextView text$default3 = text$default((MapSheet) this, 14.0f, this.MUT, false, 4, null);
            text$default3.setText(str13);
            text$default3.setPadding(0, dp(10), 0, 0);
            TextView textView6 = text$default3;
            textView6.setTag("ord498");
            linearLayout9.addView(textView6);
        }
        View readyBox = blank498(adminNote) ? readyBox(cash) : adminNoteBox(adminNote);
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.setFillViewport(false);
        scrollView.addView(readyBox);
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.preScroll90 = scrollView;
        scrollView.setTag("box498");
        linearLayout9.addView(scrollView);
        TextView link = link("استراحة");
        link.setOnClickListener(new MapSheet$$ExternalSyntheticLambda13((MapSheet) this));
        linearLayout9.addView(link);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(8);
        linearLayout9.setLayoutParams(layoutParams2);
        linearLayout9.setPadding(0, 0, 0, dp(6));
        LinearLayout linearLayout11 = linearLayout9;
        this.content.addView(linearLayout11);
        this.detView = linearLayout11;
        setVisibility(0);
        Log.i(TAG, "map-card state=next name=" + (StringsKt.isBlank(str2) ? "-" : "present") + " near=" + near + " cash=" + cash + " facts=" + linearLayout2.getChildCount());
        LinearLayout linearLayout12 = this.content;
        linearLayout12.requestLayout();
        linearLayout12.invalidate();
        requestLayout();
        invalidate();
    }

    public static final void showNext$lambda$52$lambda$51(MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onDeliverClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void showNext$lambda$61$lambda$60(MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(TAG, "map-card break tapped");
        Function0 function0 = this$0.onBreakStartClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final View holdBanner(String status) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(10));
        gradientDrawable.setColor(-2843);
        gradientDrawable.setStroke(dp(1), -2512562);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(12), dp(10), dp(12), dp(10));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(8);
        layoutParams.bottomMargin = dp(8);
        linearLayout.setLayoutParams(layoutParams);
        Map mapOf = MapsKt.mapOf(new kotlin.Pair[]{TuplesKt.to("postponed_pending_review", "العميل طلب التأجيل — البلاغ بانتظار مراجعة الدعم"), TuplesKt.to("absent_pending_review", "العميل لم يرد — البلاغ بانتظار مراجعة الدعم"), TuplesKt.to("escalated_pending_review", "الطلب مُصعّد — بانتظار مراجعة الدعم"), TuplesKt.to("unknown_pending_review", "البلاغ بانتظار مراجعة الدعم")});
        TextView text = text(14.0f, -11914752, true);
        text.setText("طلب معلّق بانتظار الدعم");
        text.setGravity(17);
        linearLayout.addView(text);
        TextView text$default = text$default((MapSheet) this, 13.0f, -10796544, false, 4, null);
        String str = (String) mapOf.get(status);
        if (str == null) {
            str = "تم الإبلاغ عن هذا الطلب ولن يتقدم الترتيب حتى يراجعه الدعم.";
        }
        text$default.setText(str);
        text$default.setGravity(17);
        text$default.setPadding(0, dp(4), 0, 0);
        linearLayout.addView(text$default);
        Log.i(TAG, "map-card hold status=" + status);
        return linearLayout;
    }

    private final TextView waitNote(String value) {
        TextView text$default = text$default((MapSheet) this, 13.0f, -5366756, false, 4, null);
        text$default.setText(value);
        text$default.setGravity(17);
        text$default.setPadding(0, dp(4), 0, dp(4));
        Log.i(TAG, "map-card wait=" + value);
        return text$default;
    }

    private final String clockText(String iso) {
        try {
            String format = Instant.parse(iso)
                    .atZone(ZoneId.of("Africa/Cairo"))
                    .format(DateTimeFormatter.ofPattern(
                            "h:mm a", Locale.US));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return StringsKt.replace$default(
                    StringsKt.replace$default(format, "AM", "ص",
                            false, 4, (Object) null),
                    "PM", "م", false, 4, (Object) null);
        } catch (Throwable th) {
            return iso;
        }
    }

    private final boolean isPast(String iso) {
        try {
            return Instant.parse(iso).toEpochMilli()
                    <= System.currentTimeMillis();
        } catch (Throwable th) {
            return true;
        }
    }

    public static final void showBreak$lambda$73$lambda$72(MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onBreakEndClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void showPreparing(int count) {
        this.state = MapSheet.State.PREPARING;
        this.grabView.setVisibility(0);
        setPadding(dp(16), 0, dp(16), Math.max(dp(35), this.lastBottomInset + dp(16)));
        this.content.removeAllViews();
        this.content.addView(heading("جارٍ تجهيز ترتيب المشوار…", true));
        this.content.addView(note("لديك " + count + " " + (count == 1 ? "طلب" : "طلبات") + " من الإدارة لم يُضَف إلى مناوبتك بعد. جارٍ التحديث تلقائيًا.", true));
        LinearLayout linearLayout = this.content;
        TextView primary$default = primary$default((MapSheet) this, "تحديث الطلبات", 0, 2, null);
        primary$default.setOnClickListener(new MapSheet$$ExternalSyntheticLambda10((MapSheet) this));
        linearLayout.addView(primary$default);
        LinearLayout linearLayout2 = this.content;
        TextView link = link("إنهاء المناوبة");
        link.setOnClickListener(new MapSheet$$ExternalSyntheticLambda11((MapSheet) this));
        linearLayout2.addView(link);
        setVisibility(0);
        Log.i(TAG, "map-card state=preparing count=" + count);
    }

    public static final void showPreparing$lambda$75$lambda$74(MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onRefreshClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void showPreparing$lambda$77$lambda$76(MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onEndShiftClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void showShift(ShiftSheetView.Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.state = MapSheet.State.SHIFT;
        this.content.removeAllViews();
        this.grabView.setVisibility(0);
        setPadding(dp(16), dp(32) - dp(22), dp(16), Math.max(dp(35), this.lastBottomInset + dp(16)));
        LinearLayout linearLayout = this.content;
        TextView text = text(20.0f, this.INK, true);
        text.setText("المناوبة اليوم");
        text.setGravity(5);
        text.setTextDirection(4);
        linearLayout.addView(text);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        linearLayout2.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(20);
        linearLayout2.setLayoutParams(layoutParams);
        TextView text2 = text(15.0f, model.getPhase() == ShiftSheetView.Phase.LATE ? -5366756 : this.NAVY, true);
        text2.setText(model.getStatus());
        text2.setGravity(5);
        text2.setTextDirection(4);
        linearLayout2.addView(text2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView text3 = text(15.0f, this.NAVY, true);
        text3.setText(ShiftCardText.INSTANCE.clock(System.currentTimeMillis()));
        text3.setGravity(3);
        text3.setTextDirection(3);
        linearLayout2.addView(text3, new LinearLayout.LayoutParams(-2, -2));
        this.content.addView(linearLayout2);
        LinearLayout linearLayout3 = this.content;
        TextView text$default = text$default((MapSheet) this, 13.0f, this.MUT, false, 4, null);
        text$default.setText(model.getAppointment());
        text$default.setGravity(5);
        text$default.setTextDirection(4);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(8);
        text$default.setLayoutParams(layoutParams2);
        linearLayout3.addView(text$default);
        LinearLayout linearLayout4 = this.content;
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, dpf(19.5f));
        layoutParams3.topMargin = dp(20);
        Unit unit = Unit.INSTANCE;
        linearLayout4.addView(view, layoutParams3);
        if (model.getPhase() != ShiftSheetView.Phase.RUNNING) {
            LinearLayout linearLayout5 = this.content;
            TextView text4 = text(15.0f, -1, true);
            text4.setText("ابدأ العمل");
            text4.setGravity(17);
            text4.setTextDirection(4);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(dp(12));
            gradientDrawable.setColor(this.PRI);
            GradientDrawable gradientDrawable2 = gradientDrawable;
            text4.setBackground(gradientDrawable2);
            String status = model.getStatus();
            if ("انتهت المناوبة".equals(status) || "لا توجد مناوبة مجدولة حاليًا".equals(status)) {
                gradientDrawable2.setColor(-9735552);
                text4.setClickable(false);
                text4.setEnabled(false);
                text4.setAlpha(0.55f);
            } else {
                text4.setClickable(true);
                text4.setOnClickListener(new MapSheet$$ExternalSyntheticLambda6((MapSheet) this));
            }
            this.startButton = text4;
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, dp(54));
            layoutParams4.topMargin = dp(16);
            Unit unit2 = Unit.INSTANCE;
            linearLayout5.addView(text4, layoutParams4);
        }
        setVisibility(0);
        Log.i(TAG, "map-card state=shift phase=" + model.getPhase());
    }

    public static final void showShift$lambda$88$lambda$87(MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onStartWorkClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void showNextShift(NextShift model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.state = MapSheet.State.NO_SHIFT;
        this.grabView.setVisibility(0);
        setPadding(dp(16), 0, dp(16), Math.max(dp(35), this.lastBottomInset + dp(16)));
        this.content.removeAllViews();
        this.content.addView(heading(NextShift.TITLE, true));
        LinearLayout linearLayout = this.content;
        TextView text$default = text$default((MapSheet) this, 13.0f, -9735552, false, 4, null);
        text$default.setText(model.getDateLine());
        text$default.setGravity(17);
        text$default.setTextDirection(4);
        text$default.setPadding(0, dp(6), 0, 0);
        linearLayout.addView(text$default, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = this.content;
        TextView text = text(15.0f, model.getLate() ? dev.togo.rider.offlinemap.nav.NavStyle.STATUS_AMBER : this.INK, true);
        text.setText(model.getLateLine());
        text.setGravity(17);
        text.setTextDirection(3);
        text.setPadding(0, dp(8), 0, 0);
        linearLayout2.addView(text, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout3 = this.content;
        View view = new View(getContext());
        view.setBackgroundColor(-1710101);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(1));
        layoutParams.topMargin = dp(12);
        layoutParams.bottomMargin = dp(12);
        Unit unit = Unit.INSTANCE;
        linearLayout3.addView(view, layoutParams);
        LinearLayout linearLayout4 = this.content;
        TextView text$default2 = text$default((MapSheet) this, 13.0f, -9735552, false, 4, null);
        text$default2.setText(model.getOrdersLine());
        text$default2.setGravity(17);
        text$default2.setTextDirection(4);
        linearLayout4.addView(text$default2, new LinearLayout.LayoutParams(-1, -2));
        TextView text2 = text(15.0f, -1, true);
        text2.setText("ابدأ العمل");
        text2.setGravity(17);
        text2.setTextDirection(4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(12));
        gradientDrawable.setColor(model.getLate() ? this.PRI : -6511697);
        text2.setBackground(gradientDrawable);
        text2.setClickable(model.getLate());
        text2.setEnabled(model.getLate());
        if (model.getLate()) {
            text2.setOnClickListener(new MapSheet$$ExternalSyntheticLambda1((MapSheet) this));
        }
        this.startButton = text2;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, dp(54));
        layoutParams2.topMargin = dp(16);
        Unit unit2 = Unit.INSTANCE;
        this.content.addView(text2, layoutParams2);
        setVisibility(0);
        Log.i(TAG, "map-card state=next-shift late=" + model.getLate() + " date=" + model.getDateLine());
    }

    public static final void showNextShift$lambda$97$lambda$96(MapSheet this$0, View view) {
        Log.i("RiderOverlay", "ns-click");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onStartWorkClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void showNoShiftAssigned() {
        this.state = MapSheet.State.NO_SHIFT;
        this.grabView.setVisibility(0);
        setPadding(dp(16), 0, dp(16), Math.max(dp(35), this.lastBottomInset + dp(16)));
        this.content.removeAllViews();
        this.content.addView(heading("انتهت المناوبة", true));
        this.content.addView(note("لا توجد مناوبة مجدولة حاليًا", true));
        LinearLayout linearLayout = this.content;
        TextView primary$default = primary$default((MapSheet) this, "ابدأ العمل", -9735552, 0, null);
        primary$default.setClickable(false);
        primary$default.setEnabled(false);
        primary$default.setAlpha(0.55f);
        this.startButton = primary$default;
        setVisibility(0);
        Log.i(TAG, "map-card state=no-shift");
    }

    public static final void showNoShiftAssigned$lambda$100$lambda$99(MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onStartWorkClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void showNoLocation(int left) {
        this.state = MapSheet.State.NO_LOCATION;
        this.grabView.setVisibility(0);
        setPadding(dp(16), 0, dp(16), Math.max(dp(35), this.lastBottomInset + dp(16)));
        this.content.removeAllViews();
        this.content.addView(heading("المواقع غير محددة لطلبات متبقية", true));
        this.content.addView(note("تبقى " + left + " " + (left == 1 ? "طلب" : "طلبات") + " بلا موقع محدد — تواصل مع الإدارة قبل التوجّه.", true));
        setVisibility(0);
        Log.i(TAG, "map-card state=no-location left=" + left);
    }

    public final void showOrderLockGap() {
        this.state = MapSheet.State.LOCK_GAP;
        this.grabView.setVisibility(0);
        setPadding(dp(16), 0, dp(16), Math.max(dp(35), this.lastBottomInset + dp(16)));
        this.content.removeAllViews();
        this.content.addView(heading("تعذر تجهيز الترتيب المعتمد", true));
        this.content.addView(note("الترتيب المعتمد لا يطابق طلبات اليوم — راجع الإدارة.", true));
        setVisibility(0);
        Log.i(TAG, "map-card state=lock-gap");
    }

    public final void showReturnPoint(String eta) {
        Intrinsics.checkNotNullParameter(eta, "eta");
        this.state = MapSheet.State.RETURN_POINT;
        this.grabView.setVisibility(0);
        setPadding(dp(16), 0, dp(16), Math.max(dp(35), this.lastBottomInset + dp(16)));
        this.content.removeAllViews();
        this.content.addView(heading$default((MapSheet) this, dev.togo.rider.offlinemap.ReturnPoint.TITLE, false, 2, null));
        this.content.addView(note$default((MapSheet) this, eta, false, 2, null));
        setVisibility(0);
        Log.i(TAG, "map-card state=return-point eta=" + eta);
    }

    public final void applySafeInsets(int bottomInset, int sideInset) {
        this.lastBottomInset = bottomInset;
        int max = Math.max(dp(16), sideInset);
        setPadding(max, 0, max, Math.max(dp(14), bottomInset + dp(14)));
        requestLayout();
    }

    public final void showNoNextOrder(boolean gate, Function0 onGate) {
        this.state = MapSheet.State.NO_NEXT_ORDER;
        this.grabView.setVisibility(0);
        setPadding(dp(16), 0, dp(16), Math.max(dp(35), this.lastBottomInset + dp(16)));
        this.content.removeAllViews();
        this.content.addView(heading$default((MapSheet) this, "لا يوجد طلب تالٍ", false, 2, null));
        if (gate) {
            LinearLayout linearLayout = this.content;
            TextView primary$default = primary$default((MapSheet) this, "التوجه إلى مكان الرجوع", 0, 2, null);
            primary$default.setOnClickListener(new MapSheet$$ExternalSyntheticLambda7(onGate));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = dp(8);
            primary$default.setLayoutParams(layoutParams);
            linearLayout.addView(primary$default);
        }
        LinearLayout linearLayout2 = this.content;
        TextView link = link("إنهاء المناوبة");
        link.setOnClickListener(new MapSheet$$ExternalSyntheticLambda8((MapSheet) this));
        linearLayout2.addView(link);
        setVisibility(0);
        Log.i(TAG, "map-card state=no-next-order gate=" + gate);
    }

    public static final void showNoNextOrder$lambda$103$lambda$101(Function0 function0, View view) {
        Log.i(TAG, "map-card gate tapped");
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void showNoNextOrder$lambda$105$lambda$104(MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(TAG, "map-card end-shift tapped");
        Function0 function0 = this$0.onEndShiftClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void showDone(boolean z, Function0 function0) {
        this.state = MapSheet.State.DONE;
        this.grabView.setVisibility(0);
        setPadding(dp(16), 0, dp(16), Math.max(dp(35), this.lastBottomInset + dp(16)));
        this.content.removeAllViews();
        this.content.addView(heading("أحسنت، أنجزت كل المطلوب منك اليوم", true));
        this.content.addView(note("هل تريد إنهاء المناوبة الآن؟", true));
        if (z) {
            LinearLayout linearLayout = this.content;
            TextView primary$default = primary$default((MapSheet) this, "التوجه إلى مكان الرجوع", 0, 2, null);
            primary$default.setOnClickListener(new MapSheet$$ExternalSyntheticLambda7(function0));
            linearLayout.addView(primary$default);
        }
        LinearLayout linearLayout2 = this.content;
        TextView secondary = z ? secondary("إنهاء المناوبة") : primary$default((MapSheet) this, "إنهاء المناوبة", 0, 2, null);
        secondary.setOnClickListener(new MapSheet$$ExternalSyntheticLambda14((MapSheet) this));
        linearLayout2.addView(secondary);
        setVisibility(0);
        Log.i(TAG, "map-card state=done");
    }

    public static final void showDone$lambda$107$lambda$106(MapSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onEndShiftClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void hide() {
        if (this.navMode && this.state == MapSheet.State.NEXT) {
            Log.i(TAG, "sheet-hide blocked reason=nav-peek-498");
            return;
        }
        cancelAnimation();
        this.state = MapSheet.State.NONE;
        this.content.removeAllViews();
        this.detView = null;
        this.collapsed = false;
        setTranslationY(0.0f);
        setVisibility(8);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        View view = this.detView;
        if (view != null && view.getLayoutParams().height != (i = ((int) (getResources().getDisplayMetrics().heightPixels * FoldedCardRules.DET_CAP_FRACTION)) - ((int) (39 * getResources().getDisplayMetrics().density)))) {
            view.measure(View.MeasureSpec.makeMeasureSpec(RangesKt.coerceAtLeast((View.MeasureSpec.getSize(widthMeasureSpec) - getPaddingLeft()) - getPaddingRight(), 1), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            if (view.getMeasuredHeight() > i) {
                view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                int snapToLineBoundary = snapToLineBoundary(view, i);
                if (view.getLayoutParams().height != snapToLineBoundary) {
                    view.getLayoutParams().height = snapToLineBoundary;
                }
            }
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    private final int trimAbove(CharSequence t) {
        TextView textView = new TextView(getContext());
        textView.setTextSize(UiPatch.sp(20.0f));
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setIncludeFontPadding(false);
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        Rect rect = new Rect();
        String obj = t.toString();
        if (obj.length() > 0) {
            textView.getPaint().getTextBounds(obj, 0, obj.length(), rect);
        }
        return RangesKt.coerceAtLeast(((int) ((-fontMetrics.ascent) + rect.top)) - dp(1), 0);
    }

    private final int inkBox(TextView tv, CharSequence t) {
        if (t == null) {
            return 0;
        }
        if (t.length() == 0) {
            return inkHeight(tv);
        }
        Rect rect = new Rect();
        tv.getPaint().getTextBounds(t.toString(), 0, t.length(), rect);
        return rect.height() + dp(4);
    }

    private final int inkHeight(TextView tv) {
        Paint.FontMetrics fontMetrics = tv.getPaint().getFontMetrics();
        return ((int) Math.ceil(fontMetrics.descent - fontMetrics.ascent)) + dp(2);
    }

    private final void tightLines(TextView tv, float mult) {
        Paint.FontMetrics fontMetrics = tv.getPaint().getFontMetrics();
        float f = (fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading;
        if (f <= 0.0f) {
            return;
        }
        tv.setLineSpacing(0.0f, (mult * tv.getPaint().getTextSize()) / f);
    }

    private final int textLines(View v) {
        if (v instanceof TextView) {
            Layout layout = ((TextView) v).getLayout();
            if (layout != null) {
                return layout.getLineCount();
            }
            return 1;
        }
        ViewGroup viewGroup = v instanceof ViewGroup ? (ViewGroup) v : null;
        if (viewGroup == null) {
            return 0;
        }
        int childCount = viewGroup.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            i += textLines(childAt);
        }
        return i;
    }

    private final boolean hasText(View v) {
        if (v instanceof TextView) {
            return true;
        }
        ViewGroup viewGroup = v instanceof ViewGroup ? (ViewGroup) v : null;
        if (viewGroup == null) {
            return false;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (hasText(childAt)) {
                return true;
            }
        }
        return false;
    }

    private final int firstTextTop(View v, int oy) {
        TextView textView = v instanceof TextView ? (TextView) v : null;
        if (textView != null) {
            int paddingTop = oy + textView.getPaddingTop();
            Layout layout = textView.getLayout();
            return paddingTop + (layout != null ? layout.getLineTop(0) : 0);
        }
        ViewGroup viewGroup = v instanceof ViewGroup ? (ViewGroup) v : null;
        if (viewGroup == null) {
            return oy;
        }
        int childCount = viewGroup.getChildCount();
        int i = Integer.MAX_VALUE;
        int r2 = 0;
        while (r2 < childCount) {
            View childAt = viewGroup.getChildAt(r2);
            if (childAt.getVisibility() != 8) {
                Intrinsics.checkNotNull(childAt);
                i = Math.min(i, firstTextTop(childAt, childAt.getTop() + oy));
            }
            r2++;
        }
        return i == Integer.MAX_VALUE ? oy : i;
    }

    private final int snapToLineBoundary(View root, int cap) {
        int height;
        ArrayList arrayList = new ArrayList();
        int i = (int) (8 * getResources().getDisplayMetrics().density);
        int i2 = (int) (100 * getResources().getDisplayMetrics().density);
        snapToLineBoundary$walk(arrayList, this, i2, root, 0);
        ViewGroup viewGroup = root instanceof ViewGroup ? (ViewGroup) root : null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt.getVisibility() != 8 && 1 <= (height = childAt.getHeight()) && height <= i2) {
                    arrayList.add(new int[]{childAt.getTop(), childAt.getTop() + childAt.getHeight(), 1});
                }
            }
        }
        if (arrayList.isEmpty()) {
            return cap;
        }
        int i4 = cap;
        int i5 = 0;
        boolean z = true;
        while (z) {
            int i6 = i5 + 1;
            if (i5 >= 40) {
                break;
            }
            Iterator it = arrayList.iterator();
            int i7 = i4;
            boolean z2 = false;
            while (it.hasNext()) {
                int[] iArr = (int[]) it.next();
                int i8 = iArr[0];
                if (i8 < i7 && iArr[1] > i7) {
                    if (iArr[2] != 1) {
                        i8 -= i;
                    }
                    i7 = i8;
                    z2 = true;
                }
            }
            i5 = i6;
            z = z2;
            i4 = i7;
        }
        System.out.println((Object) ("SNAP cap=" + cap + " snap=" + i4 + " h=" + root.getHeight() + " " + CollectionsKt.joinToString$default(CollectionsKt.sortedWith(arrayList, new MapSheet$snapToLineBoundary$$inlined$sortedBy$1()), " ", null, null, 0, null, MapSheet$snapToLineBoundary$3.INSTANCE, 30, null)));
        return i4 < cap / 2 ? cap : i4;
    }

    private static final void snapToLineBoundary$walk(ArrayList<int[]> arrayList, MapSheet mapSheet, int i, View view, int i2) {
        TextView textView = view instanceof TextView ? (TextView) view : null;
        Layout layout = textView != null ? textView.getLayout() : null;
        if (textView != null && layout != null) {
            if (textView.getBackground() != null && layout.getLineCount() <= 1) {
                arrayList.add(new int[]{i2, ((TextView) view).getHeight() + i2, 1});
            }
            int paddingTop = textView.getPaddingTop() + i2;
            int lineCount = layout.getLineCount();
            for (int i3 = 0; i3 < lineCount; i3++) {
                arrayList.add(new int[]{layout.getLineTop(i3) + paddingTop, layout.getLineBottom(i3) + paddingTop, 0});
            }
        }
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            if (textView == null) {
                arrayList.add(new int[]{i2, view.getHeight() + i2, 1});
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) view;
        if (viewGroup2.getBackground() != null) {
            if (!mapSheet.hasText(view) || viewGroup2.getHeight() <= i) {
                arrayList.add(new int[]{i2, viewGroup2.getHeight() + i2, 1});
            } else {
                arrayList.add(new int[]{i2, mapSheet.firstTextTop(view, i2), 1});
            }
        }
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                Intrinsics.checkNotNull(childAt);
                snapToLineBoundary$walk(arrayList, mapSheet, i, childAt, childAt.getTop() + i2);
            }
        }
    }

    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        ValueAnimator valueAnimator;
        StringBuilder append;
        StringBuilder append2;
        ValueAnimator valueAnimator2;
        View view;
        super.onLayout(changed, l, t, r, b);
        int height = this.content.getHeight();
        if (height > 0 && ((view = this.detView) == null || (height = height - view.getHeight()) > 0)) {
            NavStyle.INSTANCE.setPeekHeightPx(height + dp(46));
        }
        publishSheetTop101();
        if (this.collapsed) {
            if (!this.dragging && (((valueAnimator = this.animator) == null || !valueAnimator.isRunning()) && this.detView != null)) {
                setTranslationY(foldOffset());
            }
        } else if (!this.dragging && ((valueAnimator2 = this.animator) == null || !valueAnimator2.isRunning())) {
            setTranslationY(0.0f);
        }
        StringBuilder append3 = new StringBuilder("sheet-layout collapsed=").append(this.collapsed).append(" nav=").append(this.navMode).append(" h=").append(getHeight()).append(" trans=").append(getTranslationY()).append(" contentTop=").append(this.content.getTop()).append(" contentH=").append(this.content.getHeight()).append(" children=").append(this.content.getChildCount()).append(" detH=");
        View view2 = this.detView;
        StringBuilder append4 = append3.append(view2 != null ? view2.getHeight() : -1).append(" cVis=").append(this.content.getVisibility()).append(" cAlpha=").append(this.content.getAlpha()).append(" child0=");
        if (this.content.getChildCount() > 0) {
            View childAt = this.content.getChildAt(0);
            append = append4.append(childAt.getTop()).append("/").append(childAt.getHeight()).append("/vis").append(childAt.getVisibility()).append("/a").append(childAt.getAlpha());
        } else {
            append = append4.append("none");
        }
        StringBuilder append5 = append.append(" child1=");
        if (this.content.getChildCount() > 1) {
            View childAt2 = this.content.getChildAt(1);
            append2 = append5.append(childAt2.getTop()).append("/").append(childAt2.getHeight()).append("/vis").append(childAt2.getVisibility());
        } else {
            append2 = append5.append("none");
        }
        if (this.navMode) {
            bringToFront();
            LinearLayout linearLayout = this.content;
            linearLayout.setVisibility(0);
            linearLayout.setAlpha(1.0f);
            linearLayout.invalidate();
            invalidate();
        }
        Log.i("RiderNav053", append2.toString());
    }

    public final boolean isCollapsed() {
        return this.collapsed;
    }

    private final int lastFullBottom(View v, int limit, int y) {
        ViewGroup viewGroup = v instanceof ViewGroup ? (ViewGroup) v : null;
        if (viewGroup == null) {
            if (v.getMeasuredHeight() + y <= limit) {
                return y + v.getMeasuredHeight();
            }
            return 0;
        }
        int paddingTop = y + ((ViewGroup) v).getPaddingTop();
        int childCount = viewGroup.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i3 = paddingTop + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
                Intrinsics.checkNotNull(childAt);
                i = Math.max(i, lastFullBottom(childAt, limit, i3));
                paddingTop = i3 + childAt.getMeasuredHeight() + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
            }
        }
        return i;
    }

    private final int deepestBottomWithin(View v, int limit, int offset) {
        ViewGroup viewGroup = v instanceof ViewGroup ? (ViewGroup) v : null;
        if (viewGroup == null) {
            return v.getBottom() + offset <= limit ? offset + v.getBottom() : offset;
        }
        int childCount = viewGroup.getChildCount();
        int i = offset;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                int top = childAt.getTop() + offset;
                if (childAt.getHeight() + top <= limit) {
                    i = Math.max(i, childAt.getHeight() + top);
                }
                if (childAt instanceof ViewGroup) {
                    i = Math.max(i, deepestBottomWithin(childAt, limit, top));
                }
            }
        }
        return i;
    }

    public final String cardBoxesForShots$app_release() {
        View childAt = this.content.getChildAt(0);
        View childAt2 = this.content.getChildAt(1);
        ScrollView scrollView = childAt2 instanceof ScrollView ? (ScrollView) childAt2 : null;
        View childAt3 = scrollView != null ? scrollView.getChildAt(0) : null;
        return "head=" + cardBoxesForShots$box(childAt) + " scroll=" + cardBoxesForShots$box(childAt2) + " det=" + cardBoxesForShots$box(childAt3) + " contentH=" + this.content.getHeight() + " sheetH=" + getHeight();
    }

    private static final String cardBoxesForShots$box(View view) {
        if (view == null) {
            return "-";
        }
        return view.getTop() + "+" + view.getHeight();
    }

    public final int cardBottomForShots$app_release() {
        View childAt = this.content.getChildAt(1);
        int bottom = childAt.getBottom();
        Object parent = childAt.getParent();
        View view = parent instanceof View ? (View) parent : null;
        while (view != null && view != this) {
            bottom += view.getTop();
            Object parent2 = view.getParent();
            view = parent2 instanceof View ? (View) parent2 : null;
        }
        return bottom;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        String str;
        View view;
        View childAt;
        int height;
        View view2;
        Intrinsics.checkNotNullParameter(event, "event");
        int foldOffset = foldOffset();
        VelocityTracker velocityTracker = this.tracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(event);
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (foldOffset <= 0) {
                    return false;
                }
                float rawY = event.getRawY() - this.downRawY;
                if (this.detScrollMode90 && (view2 = this.preScroll90) != null) {
                    float f = this.downScrollY90 - rawY;
                    if (f >= 0.0f) {
                        boolean z = view2 instanceof ScrollView;
                        View view3 = view2;
                        if (z) {
                            ScrollView scrollView = (ScrollView) view2;
                            View childAt2 = scrollView.getChildAt(0);
                            view3 = scrollView;
                            if (childAt2 != null) {
                                float height2 = childAt2.getHeight() - scrollView.getHeight();
                                view3 = scrollView;
                                if (f > height2) {
                                    f = height2;
                                    view3 = scrollView;
                                }
                            }
                        }
                        view3.scrollTo(0, (int) f);
                        return true;
                    }
                    this.detScrollMode90 = false;
                    this.dragging = true;
                    this.downRawY += rawY;
                    this.baseY = getTranslationY();
                    rawY = 0.0f;
                }
                if (!this.dragging) {
                    if (Math.abs(rawY) <= 6.0f) {
                        return true;
                    }
                    if (!this.collapsed && this.startedInDet && (view = this.preScroll90) != null && (view instanceof ScrollView)) {
                        ScrollView scrollView2 = (ScrollView) view;
                        float f2 = this.downScrollY90 - rawY;
                        if (f2 > 0.0f && (childAt = scrollView2.getChildAt(0)) != null && (height = childAt.getHeight() - scrollView2.getHeight()) > 2 && f2 < height) {
                            this.detScrollMode90 = true;
                            scrollView2.scrollTo(0, (int) f2);
                            return true;
                        }
                    }
                }
                this.dragging = true;
                setTranslationY(SheetDrag.INSTANCE.clampY(this.baseY, rawY, foldOffset));
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                return true;
            }
            if (actionMasked != 3) {
                return true;
            }
        }
        if (this.detScrollMode90) {
            this.detScrollMode90 = false;
            return true;
        }
        if (foldOffset <= 0) {
            return false;
        }
        float translationY = getTranslationY();
        long uptimeMillis = SystemClock.uptimeMillis() - this.downAtMs;
        if (uptimeMillis < 1) {
            uptimeMillis = 1;
        }
        float rawY2 = (event.getRawY() - this.downRawY) / uptimeMillis;
        VelocityTracker velocityTracker2 = this.tracker;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
        }
        this.tracker = null;
        boolean z2 = Math.abs(event.getRawY() - this.downRawY) > 6.0f;
        if (!this.dragging && !z2) {
            if (Math.abs(translationY - (this.collapsed ? foldOffset : 0.0f)) > 2.0f) {
                settle(!this.collapsed, true, "resume88");
                return true;
            }
            if (!this.startedInDet) {
                settle(!this.collapsed, true, "tap");
            }
            return true;
        }
        boolean z3 = SheetDrag.INSTANCE.settleOpen(rawY2, translationY, foldOffset);
        if (rawY2 < -0.3f || rawY2 > 0.3f) {
            str = "velocity";
        } else {
            str = "midpoint";
        }
        Log.i(TAG, SheetDrag.INSTANCE.line(rawY2, translationY, foldOffset, z3, str));
        settle(z3, true, str);
        this.dragging = false;
        return true;
    }

    public static /* synthetic */ void settle$default(MapSheet mapSheet, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "api";
        }
        mapSheet.settle(z, z2, str);
    }

    public final void settle(boolean open, boolean animate, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int foldOffset = foldOffset();
        this.collapsed = !open;
        float f = open ? 0.0f : foldOffset;
        cancelAnimation();
        if (!animate) {
            setTranslationY(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(getTranslationY(), f);
            ofFloat.setDuration(550L);
            ofFloat.setInterpolator(new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f));
            ofFloat.addUpdateListener(new MapSheet$$ExternalSyntheticLambda9((MapSheet) this));
            ofFloat.start();
            this.animator = ofFloat;
        }
        Log.i(TAG, "map-sheet fold open=" + open + " source=" + source + " from=" + ((int) getTranslationY()) + " to=" + ((int) f) + " dur=550");
        Function0 function0 = this.onFoldChange;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void settle$lambda$115$lambda$114(MapSheet this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.setTranslationY(((Float) animatedValue).floatValue());
    }

    public final void applyNavCap(Float floorPx) {
        if (this.detView == null) {
            return;
        }
        int i = getResources().getDisplayMetrics().heightPixels;
        int i2 = (int) (i * FoldedCardRules.DET_CAP_FRACTION);
        if (floorPx == null || getHeight() < dp(10)) {
            setDetCap(i2);
            return;
        }
        int floatValue = ((int) floorPx.floatValue()) + dp(8);
        int i3 = i - floatValue;
        if (i3 < 120) {
            setDetCap(i2);
            return;
        }
        int max = Math.max(dp(80), i3 - RangesKt.coerceAtLeast(getHeight() - foldOffset(), 0));
        float top = getTop() + getTranslationY();
        if (top > 0.0f) {
            float f = floatValue;
            if (top < f) {
                max = Math.max(dp(80), max - ((int) (f - top)));
            }
        }
        setDetCap(FoldedCardRules.detHeight(i2, max));
    }

    private final void setDetCap(int px) {
        View view = this.detView;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        int width = getWidth();
        if (width <= 0) {
            width = getResources().getDisplayMetrics().widthPixels;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = view.getMeasuredHeight();
        if (measuredHeight > 0) {
            px = FoldedCardRules.detHeight(px, measuredHeight);
        }
        if (layoutParams2.height == px) {
            return;
        }
        layoutParams2.height = px;
        view.requestLayout();
        Log.i(TAG, "map-sheet det-cap=" + px);
    }

    public final Function0 getOnFoldChange() {
        return this.onFoldChange;
    }

    public final void setOnFoldChange(Function0 function0) {
        this.onFoldChange = function0;
    }

    private final void cancelAnimation() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
    }

    public final MapSheet.State currentState() {
        return this.state;
    }

    public static int access$dp(MapSheet sheet, int v) {
        return ((MapSheet) sheet).dp(v);
    }

    public static void $r8$lambda$7zelp1GFH2MjgYgV1zafpPKTk6k(
            MapSheet sheet, View view) {
        showNextShift$lambda$97$lambda$96(sheet, view);
    }

    public static void $r8$lambda$I64uOwOSj1ryuLyDBvjsum9JWKo(
            MapSheet sheet, View view) {
        supportChip$lambda$33$lambda$32(sheet, view);
    }

    public static void $r8$lambda$RcMhRHjZgWddPTk8ZF6n7XxW89o(
            MapSheet sheet, View view) {
        showPreparing$lambda$75$lambda$74(sheet, view);
    }

    public static void $r8$lambda$a26_sC_h7IuMmv_gPqDSAKyuW_E(
            MapSheet sheet, View view) {
        shareChip$lambda$28$lambda$27(sheet, view);
    }

    public static void $r8$lambda$a3TuhUmTBFgLzyTysdwriz1xyIQ(
            MapSheet sheet, View view) {
        showNext$lambda$61$lambda$60(sheet, view);
    }

    public static void $r8$lambda$bvVu0MWgdAVYTWbtPJygVSNbbnU(
            String phone, MapSheet sheet, View view) {
        callButton$lambda$16$lambda$14(phone, sheet, view);
    }

    public static void $r8$lambda$ceZuFRkIlk8qkzGAdYcJHy4teWE(
            MapSheet sheet, View view) {
        showNext$lambda$52$lambda$51(sheet, view);
    }

    public static void $r8$lambda$kXeqcfUYu1GPZ13r1WByOWoPPi8(
            MapSheet sheet, View view) {
        showBreak$lambda$73$lambda$72(sheet, view);
    }

    // من smali: mask 0x2000/0x4000/0x8000/0x10000/0x20000 يصفّر
    // holdStatus/waitUntil/waitReason/notBefore/adminNote،
    // و0x40000 يصفّر nearApprox، ثم تفويض كامل
    public static void showNext$default(MapSheet sheet, String name,
            String eta, String phone, String address, String building,
            String apartment, String invoice, String dueText,
            boolean cash, String orderDetails, boolean near,
            boolean busy, boolean pickup, String holdStatus,
            String waitUntil, String waitReason, String notBefore,
            String adminNote, boolean nearApprox, int mask,
            Object marker) {
        if ((mask & 0x2000) != 0) {
            holdStatus = null;
        }
        if ((mask & 0x4000) != 0) {
            waitUntil = null;
        }
        if ((mask & 0x8000) != 0) {
            waitReason = null;
        }
        if ((mask & 0x10000) != 0) {
            notBefore = null;
        }
        if ((mask & 0x20000) != 0) {
            adminNote = null;
        }
        if ((mask & 0x40000) != 0) {
            nearApprox = false;
        }
        sheet.showNext(name, eta, phone, address, building, apartment,
                invoice, dueText, cash, orderDetails, near, busy,
                pickup, holdStatus, waitUntil, waitReason, notBefore,
                adminNote, nearApprox);
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.MapSheet بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.MapSheet.Companion Companion = new dev.togo.rider.offlinemap.MapSheet.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void access$r8$lambda$dFkY4w_Z2QEfpYNbF_7K0xnW9uk(dev.togo.rider.offlinemap.MapSheet a0, android.view.View a1) {
        showNoShiftAssigned$lambda$100$lambda$99((dev.togo.rider.offlinemap.MapSheet) a0, a1);
        return;
    }
    public static void access$r8$lambda$vlndvR_4GriLnVZj9__KeToKI9U(dev.togo.rider.offlinemap.MapSheet a0, android.view.View a1) {
        showPreparing$lambda$77$lambda$76((dev.togo.rider.offlinemap.MapSheet) a0, a1);
        return;
    }
    public static void access$r8$lambda$itXfU_jXhiorid_S7wnmzvBfNKU(dev.togo.rider.offlinemap.MapSheet a0, android.view.View a1) {
        showDone$lambda$107$lambda$106((dev.togo.rider.offlinemap.MapSheet) a0, a1);
        return;
    }
    public static void access$r8$lambda$3lE7_9r_pNU0_tuRUoDOZnlWEQc(dev.togo.rider.offlinemap.MapSheet a0, android.view.View a1) {
        showShift$lambda$88$lambda$87((dev.togo.rider.offlinemap.MapSheet) a0, a1);
        return;
    }
    public static void access$r8$lambda$Xp_c4NvO7J5_lr1KdGItfuTlwHg(kotlin.jvm.functions.Function0 a0, android.view.View a1) {
        showNoNextOrder$lambda$103$lambda$101(a0, a1);
        return;
    }
    public static void access$r8$lambda$MfJrrLDQVcGJEu9ruQfe_rZOhn0(dev.togo.rider.offlinemap.MapSheet a0, android.view.View a1) {
        showNoNextOrder$lambda$105$lambda$104((dev.togo.rider.offlinemap.MapSheet) a0, a1);
        return;
    }
    public static void access$r8$lambda$qM__fatRwubgy0qvmQnF_0tQoQA(dev.togo.rider.offlinemap.MapSheet a0, android.animation.ValueAnimator a1) {
        settle$lambda$115$lambda$114((dev.togo.rider.offlinemap.MapSheet) a0, a1);
        return;
    }
        public enum State {
            NONE, NEXT, BREAK, PREPARING, DONE, NO_NEXT_ORDER, NO_SHIFT,
            NO_LOCATION, LOCK_GAP, RETURN_POINT, SHIFT;
            private static final kotlin.enums.EnumEntries $ENTRIES =
                kotlin.enums.EnumEntriesKt.enumEntries(values());
            public static kotlin.enums.EnumEntries getEntries() {
                return $ENTRIES;
            }
        }
    public final class Companion {

        private Companion() {
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
    public final class TrimTopText extends TextView {

        private int trimTop;

        public TrimTopText(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public final int getTrimTop() {
            return this.trimTop;
        }

        public final void setTrimTop(int v) {
            this.trimTop = v;
            requestLayout();
        }

        @Override
        protected void onMeasure(int widthMeasureSpec,
                int heightMeasureSpec) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            if (this.trimTop > 0) {
                setMeasuredDimension(getMeasuredWidth(),
                        RangesKt.coerceAtLeast(
                                getMeasuredHeight() - this.trimTop, 1));
            }
        }

        @Override
        protected void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if (this.trimTop <= 0) {
                super.onDraw(canvas);
                return;
            }
            canvas.save();
            canvas.translate(0.0f, -this.trimTop);
            super.onDraw(canvas);
            canvas.restore();
        }
    }
    public final class PhoneClick implements View.OnClickListener {

        private final Context ctx;
        private final String num;

        public PhoneClick(Context ctx, String num) {
            this.ctx = ctx;
            this.num = num;
        }

        @Override
        public void onClick(View view) {
            ((ClipboardManager) this.ctx.getSystemService("clipboard"))
                    .setPrimaryClip(ClipData.newPlainText("phone", this.num));
            Toast.makeText(this.ctx,
                    "\u0627\u062a\u0646\u0633\u062e \u0627\u0644\u0631\u0642\u0645",
                    0).show();
        }
    }
    public final class PhoneSpan extends ClickableSpan {

        private final Context ctx;
        private final String num;
        public final boolean isPhone;

        public PhoneSpan(Context ctx, String num,
                boolean isPhone) {
            this.ctx = ctx;
            this.num = num;
            this.isPhone = isPhone;
        }

        public void copyNumber() {
            ((ClipboardManager) this.ctx.getSystemService("clipboard"))
                    .setPrimaryClip(ClipData.newPlainText("phone", this.num));
            Toast.makeText(this.ctx,
                    "\u0627\u062a\u0646\u0633\u062e \u0627\u0644\u0631\u0642\u0645",
                    0).show();
        }

        @Override
        public void onClick(View view) {
            if (!this.isPhone) {
                copyNumber();
                return;
            }
            try {
                this.ctx.startActivity(new Intent(
                        "android.intent.action.DIAL",
                        Uri.parse("tel:" + this.num.replaceAll(
                                "[^0-9+]", ""))));
            } catch (Exception e) {
                copyNumber();
            }
        }

        @Override
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(-14856488);
            textPaint.setUnderlineText(false);
        }
    }
    public final class NoteMovement extends LinkMovementMethod {

        private long downTime;
        private MapSheet.PhoneSpan downSpan;

        public NoteMovement() {
        }

        private MapSheet.PhoneSpan spanAt(TextView textView,
                Spannable spannable, MotionEvent motionEvent) {
            Layout layout = textView.getLayout();
            if (layout == null) {
                return null;
            }
            int x = ((int) motionEvent.getX())
                    - textView.getTotalPaddingLeft()
                    + textView.getScrollX();
            int y = ((int) motionEvent.getY())
                    - textView.getTotalPaddingTop()
                    + textView.getScrollY();
            int offset = layout.getOffsetForHorizontal(
                    layout.getLineForVertical(y), x);
            Object[] spans = spannable.getSpans(offset, offset,
                    MapSheet.PhoneSpan.class);
            if (spans.length <= 0) {
                return null;
            }
            return (MapSheet.PhoneSpan) spans[0];
        }

        @Override
        public boolean onTouchEvent(TextView textView,
                Spannable spannable, MotionEvent motionEvent) {
            int action = motionEvent.getActionMasked();
            if (action == 0) {
                this.downTime = motionEvent.getEventTime();
                this.downSpan = spanAt(textView, spannable, motionEvent);
            } else if (action == 1 && this.downSpan != null
                    && this.downSpan.isPhone
                    && motionEvent.getEventTime() - this.downTime >= 500) {
                this.downSpan.copyNumber();
                this.downSpan = null;
                return true;
            }
            return super.onTouchEvent(textView, spannable, motionEvent);
        }
    }
}
