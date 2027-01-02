package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda1;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda10;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda11;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda12;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda13;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda14;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda15;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda16;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda2;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda3;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda4;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda5;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda6;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda7;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda8;
import dev.togo.rider.offlinemap.HomeOverlay$3;
import dev.togo.rider.offlinemap.HomeOverlay$5;
import dev.togo.rider.offlinemap.HomeOverlay$alexandria900$2;
import dev.togo.rider.offlinemap.HomeOverlay$buildTopRow$bellBox$1$1;
import dev.togo.rider.offlinemap.HomeOverlay$buildTopRow$menuBtn$1;
import dev.togo.rider.offlinemap.HomeOverlay$buildTopRow$refresh$1;
import dev.togo.rider.offlinemap.HomeOverlay$clockTick$1;
import dev.togo.rider.offlinemap.HomeOverlay$ordersArabic500$2;
import dev.togo.rider.offlinemap.HomeOverlay$peek$1$1;
import dev.togo.rider.offlinemap.HomeOverlay$peek$1$2;
import dev.togo.rider.offlinemap.HomeOverlay$peek$1$3;
import dev.togo.rider.offlinemap.HomeOverlay$peek$1$4;
import dev.togo.rider.offlinemap.HomeOverlay$setHeldReturns$1;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$1;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$2;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$3;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$4;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$5;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$6;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$7;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$8;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$9;
import dev.togo.rider.offlinemap.HomeOverlay$showNoNextOrder$1;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Assignments;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.HomeOverlay$3;
import dev.togo.rider.offlinemap.HomeOverlay$5;
import dev.togo.rider.offlinemap.HomeOverlay$alexandria900$2;
import dev.togo.rider.offlinemap.HomeOverlay$buildTopRow$bellBox$1$1;
import dev.togo.rider.offlinemap.HomeOverlay$buildTopRow$menuBtn$1;
import dev.togo.rider.offlinemap.HomeOverlay$buildTopRow$refresh$1;
import dev.togo.rider.offlinemap.HomeOverlay$clockTick$1;
import dev.togo.rider.offlinemap.HomeOverlay$ordersArabic500$2;
import dev.togo.rider.offlinemap.HomeOverlay$peek$1$1;
import dev.togo.rider.offlinemap.HomeOverlay$peek$1$2;
import dev.togo.rider.offlinemap.HomeOverlay$peek$1$3;
import dev.togo.rider.offlinemap.HomeOverlay$peek$1$4;
import dev.togo.rider.offlinemap.HomeOverlay$setHeldReturns$1;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$1;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$2;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$3;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$4;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$5;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$6;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$7;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$8;
import dev.togo.rider.offlinemap.HomeOverlay$sheet$1$9;
import dev.togo.rider.offlinemap.HomeOverlay$showNoNextOrder$1;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda1;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda10;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda11;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda12;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda13;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda14;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda15;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda16;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda2;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda3;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda4;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda5;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda6;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda7;
import dev.togo.rider.offlinemap.HomeOverlay$$ExternalSyntheticLambda8;
import dev.togo.rider.offlinemap.MapSheet;
import dev.togo.rider.offlinemap.NextShift;
import dev.togo.rider.offlinemap.OrderCard;
import dev.togo.rider.offlinemap.OrdersPeek;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.ShiftCardText;
import dev.togo.rider.offlinemap.ShiftCounts;
import dev.togo.rider.offlinemap.ShiftSheetView;
import dev.togo.rider.offlinemap.ShiftState;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.Ui102;
import dev.togo.rider.offlinemap.UiPatch;
import dev.togo.rider.offlinemap.nav.NavStyle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/** 18469: نقل HomeOverlay الرئيسي حرفيًا (9,747 سطر smali في
 * tree168، 176 method) إلى سورس مترجم؛ الغلاف smali بنفس
 * الاسم public final وCompanion/clinit والثوابت والكونستركتور
 * و6 لامبدات $r8 ذات شرطة تفوّض للامبدات هنا. الممنوعات
 * (قائمة التنقل/كبسولة الأوردرات/الإشعارات/الرفريش/الخريطة/
 * بطاقة الدعم) داخل هذا الكلاس نقل حرفي بلا تغيير شكل أو
 * أداء مقصود. jadx فشل في الكونستركتور فأُعيد بـ--show-bad-code
 * وتقاطع مع smali؛ tourBounds/showNextStop أُعيدا من smali
 * (قلب equals وخلط ماسك $default). عيوب مرقّعة محفوظة وقرارها
 * لطارق: iconButton pad مهمل، applyInsets startNav
 * bottomMargin يُحسب ولا يُسند، dp(dp(12)) وsp(sp(..)) مزدوجان،
 * setHeldReturns visibility=8 دائمًا، setBellActive/
 * setDeliverVisible فارغتان. رفع علم فقط: لامبدات $lambda
 * وiconButton$default إلى public لعبور الباكدجة/الغلاف. */
public class HomeOverlaySource extends FrameLayout {
    public static final int CIRCLE = 44;
    public static final int ICON_CIRCLE_DP = 36;
    public static final int PILL_DP = 167;
    public static final int PILL_H_DP = 48;
    public static final int PILL_MIN_DP = 96;
    public static final int SHEET_APPROX = 190;
    public static final int TOP = 48;
    private final int CARD_STACK;

    private final Lazy alexandria900$delegate;
    private final TextView bellBadge;
    private View bellView;
    private int bottomInset;
    private final HomeOverlay$clockTick$1 clockTick;
    private final TextView coverageLine;
    private final float density;
    private final TextView endShiftButton;
    public boolean hasActiveOrders;
    private final LinearLayout heldCard;
    private final TextView heldNote;
    private final TextView heldTitle;
    private View locateView;
    private View menuView;
    private boolean navMode;
    private Function0 onBellClick;
    private Function0 onBreakEndClick;
    private Function0 onBreakStartClick;
    private Function1 onCallClick;
    private Function0 onDeliverClick;
    private Function0 onEndShift;
    private Function0 onHeldClick;
    private Function0 onLocateClick;
    private Function0 onMenuClick;
    private Function1 onPeekCall;
    private Function1 onPeekNumber;
    private Function1 onPeekRow;
    private Function1 onPeekWhatsApp;
    private Function0 onPillClick;
    private Function0 onPillLongClick;
    private Function0 onRefreshClick;
    private Function0 onShareClick;
    private Function0 onStartNavClick;
    private Function0 onStartWork;
    private Function0 onSupportClick;

    private final Lazy ordersArabic500$delegate;
    private final OrdersPeek peek;
    public boolean peekAutoOpened;
    private View pill;
    private FrameLayout pillArrowBox;
    private View pillArrowView;
    private final HomeOverlay.ProgressBar pillBar;
    private final TextView pillDone;
    private final Handler pillHandler;
    private final TextView pillOf;
    private final LinearLayout pillRow;
    private final TextView pillText;
    private final TextView pillTotal;
    private View pillView;
    private int pillWidthPx;
    private View refreshIcon;
    private View refreshView;
    private final Runnable restorePillBackground;
    private boolean serverShiftOpen;
    private final MapSheet sheet;
    private long shiftEndsAtMillis;
    private ShiftSheetView.Model shiftModel;
    private boolean shiftOpen;
    private long shiftStartsAtMillis;
    private final TextView startNav;
    private ShiftState state;
    private final LinearLayout stateStrip;
    private final TextView stripButton;
    private final TextView stripText;
    private Runnable toastHide;
    private Function0 toastLabelAction;
    private final TextView toastView;
    private int topInset;
    private final LinearLayout topRow;
    private boolean working;
    private static final int INK = -15656921; // Color.rgb(17,24,39) حرفيًا


    private final int dp(int value) {
        return (int) ((value * getResources().getDisplayMetrics().density) + 0.5f);
    }

    private final void refreshEndShift() {
        TextView textView = this.endShiftButton;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public final void closePeek() {
        OrdersPeek ordersPeek = this.peek;
        if (ordersPeek != null) {
            ordersPeek.close();
        }
    }

    public final boolean isNavMode() {
        return this.navMode;
    }

    public final boolean peekOutside(float f, float f2) {
        return this.peek.isOutsideCard(f, f2);
    }

    public final void setBellActive(boolean on) {
    }

    public final void setCapsuleError() {
        this.pillDone.setText(" تعذر التحميل");
        this.pillTotal.setText("");
        this.pillText.setText(" اضغط تحديث");
        this.pillBar.setVisibility(8);
    }

    public final void setCoverageLine(boolean on) {
        this.coverageLine.setVisibility(8);
    }

    public final void setDeliverVisible(boolean on, String label, boolean busy) {
    }

    public final void setHasActiveOrders(boolean z) {
        this.hasActiveOrders = z;
        updateLocate();
    }

    public final void toastEndNav(String str) {
        toast(str, null, null);
        ViewGroup.LayoutParams layoutParams = this.toastView.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 49;
            layoutParams2.topMargin = dp(124);
            layoutParams2.width = -2;
            layoutParams2.bottomMargin = 0;
            this.toastView.setLayoutParams(layoutParams2);
        }
    }

    public final void toastTop(String str) {
        toast(str, null, null);
        ViewGroup.LayoutParams layoutParams = this.toastView.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 49;
            layoutParams2.topMargin = dp(118);
            layoutParams2.bottomMargin = 0;
            this.toastView.setLayoutParams(layoutParams2);
        }
    }


    public HomeOverlaySource(Context context) {
        super(UiPatch.fitContext(context));
        final Context context2 = getContext();
        Intrinsics.checkNotNullParameter(context2, "context");
        float f = getResources().getDisplayMetrics().density;
        this.density = f;
        this.CARD_STACK = 124;
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(48);
        this.topRow = linearLayout;
        this.pillText = new TextView(context2);
        this.pillRow = new LinearLayout(context2);
        this.pillDone = new TextView(context2);
        this.pillOf = new TextView(context2);
        this.pillTotal = new TextView(context2);
        this.alexandria900$delegate = LazyKt.lazy(new HomeOverlay$alexandria900$2((HomeOverlay) this, context2));
        this.ordersArabic500$delegate = LazyKt.lazy(new HomeOverlay$ordersArabic500$2((HomeOverlay) this, context2));
        this.pillBar = new HomeOverlay.ProgressBar(context2);
        TextView textView = new TextView(context2);
        textView.setTextSize(1, UiPatch.sp(11.0f));
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setMinWidth(dp(18));
        textView.setMinimumHeight(dp(18));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(9));
        gradientDrawable.setColor(-1096636);
        textView.setBackground(gradientDrawable);
        int dp = dp(4);
        textView.setPadding(dp, 0, dp, 0);
        textView.setElevation(0.0f);
        textView.setVisibility(8);
        this.bellBadge = textView;
        MapSheet mapSheet = new MapSheet(context2);
        mapSheet.setOnDeliverClick(new HomeOverlay$sheet$1$1((HomeOverlay) this));
        mapSheet.setOnShareClick(new HomeOverlay$sheet$1$2((HomeOverlay) this));
        mapSheet.setOnSupportClick(new HomeOverlay$sheet$1$3((HomeOverlay) this));
        mapSheet.setOnCallClick(new HomeOverlay$sheet$1$4((HomeOverlay) this));
        mapSheet.setOnEndShiftClick(new HomeOverlay$sheet$1$5((HomeOverlay) this));
        mapSheet.setOnBreakStartClick(new HomeOverlay$sheet$1$6((HomeOverlay) this));
        mapSheet.setOnStartWorkClick(new HomeOverlay$sheet$1$7((HomeOverlay) this));
        mapSheet.setOnBreakEndClick(new HomeOverlay$sheet$1$8((HomeOverlay) this));
        mapSheet.setOnRefreshClick(new HomeOverlay$sheet$1$9((HomeOverlay) this));
        this.sheet = mapSheet;
        this.pillHandler = new Handler(Looper.getMainLooper());
        this.restorePillBackground = new HomeOverlay$$ExternalSyntheticLambda0((HomeOverlay) this);
        TextView textView2 = new TextView(context2);
        textView2.setVisibility(8);
        textView2.setTextSize(UiPatch.sp((textView2.getResources().getDisplayMetrics().density * 14.0f) / textView2.getResources().getDisplayMetrics().scaledDensity));
        textView2.setIncludeFontPadding(false);
        textView2.setTextColor(-1);
        textView2.setGravity(16);
        textView2.setPadding(dp(16), dp(0), dp(12), dp(0));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(dp(14));
        gradientDrawable2.setColor(INK);
        textView2.setBackground(gradientDrawable2);
        textView2.setElevation(dp(60));
        textView2.setMaxLines(6);
        textView2.setOnClickListener(new HomeOverlay$$ExternalSyntheticLambda8((HomeOverlay) this));
        this.toastView = textView2;
        int dp2 = dp(12);
        TextView textView3 = new TextView(context2);
        textView3.setText("إنهاء المناوبة");
        textView3.setTextSize(UiPatch.sp(14.0f));
        textView3.setTypeface(Typefaces.INSTANCE.regular());
        textView3.setGravity(17);
        textView3.setTextColor(-10193781);
        textView3.setMinHeight(dp(44));
        textView3.setPadding(0, dp(12), 0, dp(12));
        textView3.setVisibility(8);
        textView3.setClickable(true);
        textView3.setOnClickListener(new HomeOverlay$$ExternalSyntheticLambda10((HomeOverlay) this));
        this.endShiftButton = textView3;
        textView3.setVisibility(8);
        this.clockTick = new HomeOverlay$clockTick$1((HomeOverlay) this);
        TextView textView4 = new TextView(context2);
        textView4.setText("➤");
        textView4.setTextSize(UiPatch.sp(20.0f));
        textView4.setTypeface(Typefaces.INSTANCE.bold());
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(dp(22));
        gradientDrawable3.setColor(-1206967752);
        textView4.setBackground(gradientDrawable3);
        textView4.setPadding(dp(0), 0, dp(0), 0);
        textView4.setVisibility(8);
        textView4.setClickable(true);
        textView4.setOnClickListener(new HomeOverlay$$ExternalSyntheticLambda11((HomeOverlay) this));
        this.startNav = textView4;
        textView4.setRotation(-90.0f);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(dp(dp2), dp(10), dp(dp2), dp(10));
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setCornerRadius(dp(dp2));
        gradientDrawable4.setColor(-1);
        gradientDrawable4.setStroke(dp(1), -890341);
        linearLayout2.setBackground(gradientDrawable4);
        linearLayout2.setVisibility(8);
        linearLayout2.setClickable(true);
        linearLayout2.setOnClickListener(new HomeOverlay$$ExternalSyntheticLambda12((HomeOverlay) this));
        this.heldCard = linearLayout2;
        TextView textView5 = new TextView(context2);
        textView5.setTextSize(UiPatch.sp(14.0f));
        textView5.setTypeface(Typefaces.INSTANCE.bold());
        textView5.setTextColor(-15656921);
        textView5.setGravity(5);
        textView5.setTextDirection(4);
        this.heldTitle = textView5;
        TextView textView6 = new TextView(context2);
        textView6.setText("مرتجع موجود معك · بانتظار تسليم الشركة · عرض التفاصيل");
        textView6.setTextSize(UiPatch.sp(12.5f));
        textView6.setTextColor(-10193781);
        textView6.setGravity(5);
        textView6.setTextDirection(4);
        textView6.setPadding(0, dp(2), 0, 0);
        this.heldNote = textView6;
        TextView textView7 = new TextView(context2);
        float sp = UiPatch.sp(13.0f);
        textView7.setTextSize(1, sp);
        textView7.setTextColor(-8639214);
        textView7.setTypeface(Typefaces.INSTANCE.bold());
        textView7.setGravity(21);
        textView7.setTextDirection(4);
        textView7.setIncludeFontPadding(false);
        textView7.setLineSpacing(f * (-6.5f), 1.0f);
        this.stripText = textView7;
        TextView textView8 = new TextView(context2);
        textView8.setTextSize(1, UiPatch.sp(sp));
        textView8.setTextColor(-1);
        textView8.setTypeface(Typefaces.INSTANCE.bold());
        textView8.setGravity(17);
        textView8.setPadding(dp(12), 0, dp(12), 0);
        textView8.setMinimumHeight(0);
        textView8.setMinimumWidth(0);
        GradientDrawable gradientDrawable5 = new GradientDrawable();
        gradientDrawable5.setShape(0);
        gradientDrawable5.setCornerRadius(dp(9));
        gradientDrawable5.setColor(-429290);
        textView8.setBackground(gradientDrawable5);
        textView8.setVisibility(8);
        this.stripButton = textView8;
        LinearLayout linearLayout3 = new LinearLayout(context2);
        linearLayout3.setOrientation(0);
        linearLayout3.setLayoutDirection(1);
        linearLayout3.setGravity(16);
        linearLayout3.setPadding(dp(10), dp(8), dp(10), dp(8));
        GradientDrawable gradientDrawable6 = new GradientDrawable();
        gradientDrawable6.setShape(0);
        gradientDrawable6.setCornerRadius(dp(12));
        gradientDrawable6.setColor(-2067);
        linearLayout3.setBackground(gradientDrawable6);
        linearLayout3.setElevation(dp(70));
        linearLayout3.setVisibility(8);
        linearLayout3.addView(textView7, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, dp(32));
        layoutParams.setMarginStart(dp(8));
        Unit unit = Unit.INSTANCE;
        linearLayout3.addView(textView8, layoutParams);
        this.stateStrip = linearLayout3;
        TextView textView9 = new TextView(context2);
        textView9.setText("الخريطة في مصر فقط");
        textView9.setTextSize(UiPatch.sp(13.0f));
        textView9.setTextColor(-15656921);
        textView9.setGravity(17);
        textView9.setPadding(dp(10), dp(5), dp(10), dp(5));
        GradientDrawable gradientDrawable7 = new GradientDrawable();
        gradientDrawable7.setCornerRadius(dp(9));
        gradientDrawable7.setColor(-218103809);
        textView9.setBackground(gradientDrawable7);
        textView9.setVisibility(8);
        this.coverageLine = textView9;
        OrdersPeek ordersPeek = new OrdersPeek(context2);
        ordersPeek.setOnRowTap(new HomeOverlay$peek$1$1((HomeOverlay) this));
        ordersPeek.setOnNumberTap(new HomeOverlay$peek$1$2((HomeOverlay) this));
        ordersPeek.setOnCall(new HomeOverlay$peek$1$3((HomeOverlay) this));
        ordersPeek.setOnWhatsApp(new HomeOverlay$peek$1$4((HomeOverlay) this));
        this.peek = ordersPeek;
        this.state = ShiftState.NONE;
        setWillNotDraw(false);
        buildTopRow();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, dp(72));
        layoutParams2.gravity = 48;
        Unit unit2 = Unit.INSTANCE;
        addView(linearLayout, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 49;
        layoutParams3.topMargin = dp(72);
        Unit unit3 = Unit.INSTANCE;
        addView(textView9, layoutParams3);
        ordersPeek.setOnCardLayout(new HomeOverlay$3((HomeOverlay) this));
        View buildLocate = buildLocate();
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(dp(44), dp(44));
        layoutParams4.gravity = 85;
        layoutParams4.rightMargin = dp(16);
        layoutParams4.bottomMargin = dp(12);
        Unit unit4 = Unit.INSTANCE;
        addView(buildLocate, layoutParams4);
        mapSheet.setOnFoldChange(new HomeOverlay$5((HomeOverlay) this));
        mapSheet.addOnLayoutChangeListener(new HomeOverlay$$ExternalSyntheticLambda13((HomeOverlay) this));
        int dp3 = dp(44);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(dp3, dp3);
        layoutParams5.gravity = 85;
        layoutParams5.rightMargin = dp(74);
        layoutParams5.bottomMargin = dp(16) + dp(124);
        Unit unit5 = Unit.INSTANCE;
        addView(textView4, layoutParams5);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams6.gravity = 80;
        layoutParams6.setMarginStart(dp(0));
        layoutParams6.setMarginEnd(dp(0));
        layoutParams6.bottomMargin = 0;
        Unit unit6 = Unit.INSTANCE;
        addView(mapSheet, layoutParams6);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams7.gravity = 8388691;
        layoutParams7.setMarginStart(dp(16));
        layoutParams7.bottomMargin = dp(68) + dp(124);
        Unit unit7 = Unit.INSTANCE;
        addView(textView3, layoutParams7);
        linearLayout2.addView(textView5, new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.addView(textView6, new LinearLayout.LayoutParams(-1, -2));
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams8.gravity = 48;
        Unit unit8 = Unit.INSTANCE;
        addView(linearLayout2, layoutParams8);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams9.gravity = 48;
        Unit unit9 = Unit.INSTANCE;
        addView(ordersPeek, 0, layoutParams9);
        FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams10.gravity = 80;
        layoutParams10.bottomMargin = dp(92);
        layoutParams10.setMarginStart(dp(12));
        layoutParams10.setMarginEnd(dp(12));
        Unit unit10 = Unit.INSTANCE;
        addView(textView2, layoutParams10);
        FrameLayout.LayoutParams layoutParams11 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams11.gravity = 48;
        layoutParams11.setMarginStart(dp(8));
        layoutParams11.setMarginEnd(dp(8));
        Unit unit11 = Unit.INSTANCE;
        addView(linearLayout3, layoutParams11);
        render(ShiftState.NONE, null);
        renderShiftNow();
        setOnApplyWindowInsetsListener(new HomeOverlay$$ExternalSyntheticLambda14((HomeOverlay) this));
    }

    public static final void access$placeLocate(HomeOverlay homeOverlay) {
        UiPatch.overview = false;
        ((HomeOverlaySource) homeOverlay).placeLocate();
    }

    public static final void access$updateLocate(HomeOverlay homeOverlay) {
        ((HomeOverlaySource) homeOverlay).updateLocate();
    }

    public static final MapSheet access$getSheet$p(HomeOverlay homeOverlay) {
        return ((HomeOverlaySource) homeOverlay).sheet;
    }

    public static final OrdersPeek access$getPeek$p(HomeOverlay homeOverlay) {
        return ((HomeOverlaySource) homeOverlay).peek;
    }

    private final Typeface getAlexandria900() {
        return (Typeface) this.alexandria900$delegate.getValue();
    }

    private final Typeface getOrdersArabic500() {
        return (Typeface) this.ordersArabic500$delegate.getValue();
    }

    public final Function0 getOnMenuClick() {
        return this.onMenuClick;
    }

    public final void setOnMenuClick(Function0 function0) {
        this.onMenuClick = function0;
    }

    public final Function0 getOnStartWork() {
        return this.onStartWork;
    }

    public final void setOnStartWork(Function0 function0) {
        this.onStartWork = function0;
    }

    public final void setStartWorkBusy(boolean busy) {
        this.sheet.setStartWorkBusy(busy);
    }

    public final Function0 getOnRefreshClick() {
        return this.onRefreshClick;
    }

    public final void setOnRefreshClick(Function0 function0) {
        this.onRefreshClick = function0;
    }

    public final Function0 getOnLocateClick() {
        return this.onLocateClick;
    }

    public final void setOnLocateClick(Function0 function0) {
        this.onLocateClick = function0;
    }

    public final Rect tourBounds(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        View view;
        switch (key) {
            case "rf":
                view = this.refreshView;
                break;
            case "loc":
                view = this.locateView;
                break;
            case "prog":
                view = this.pillView;
                break;
            case "sheet":
                view = this.sheet.getVisibility() == 0 ? this.sheet : null;
                break;
            default:
                view = null;
                break;
        }
        if (view == null || view.getWidth() == 0
                || view.getHeight() == 0 || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new Rect(iArr[0], iArr[1],
                view.getWidth() + iArr[0], view.getHeight() + iArr[1]);
    }

    public final Function0 getOnStartNavClick() {
        return this.onStartNavClick;
    }

    public final void setOnStartNavClick(Function0 function0) {
        this.onStartNavClick = function0;
    }

    public final Function0 getOnBellClick() {
        return this.onBellClick;
    }

    public final void setOnBellClick(Function0 function0) {
        this.onBellClick = function0;
    }

    public final void setRefreshSpinning(boolean on) {
        final View view = this.refreshIcon;
        if (view == null) {
            return;
        }
        if (on) {
            view.animate().setInterpolator(new LinearInterpolator()).setDuration(800L).rotationBy(-360.0f).withEndAction(new HomeOverlay$$ExternalSyntheticLambda3(view)).start();
        } else {
            view.animate().cancel();
            view.setRotation(0.0f);
        }
    }

    public static final void setRefreshSpinning$lambda$4(View icon) {
        Intrinsics.checkNotNullParameter(icon, "$icon");
        if (icon.getRotation() <= -360.0f || icon.getRotation() >= 360.0f) {
            icon.setRotation(0.0f);
        }
    }

    public final Integer bellCentreX() {
        View view = this.bellView;
        if (view == null || view.getWidth() == 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return Integer.valueOf(iArr[0] + (view.getWidth() / 2));
    }

    public final void shakeBell() {
        View view = this.bellView;
        if (view != null && getVisibility() == 0) {
            view.setPivotX(view.getWidth() / 2.0f);
            view.setPivotY(view.getHeight() * 0.1f);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (android.util.Property<View, Float>) View.ROTATION, 0.0f, 16.0f, -13.0f, 8.0f, -4.0f, 0.0f);
            ofFloat.setDuration(1000L);
            ofFloat.setRepeatCount(1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.start();
            Log.i("RiderOverlay", "bell-shake");
        }
    }

    public final void setTopBarVisible(boolean visible) {
        this.topRow.setVisibility(visible ? 0 : 4);
        Log.i("RiderOverlay", "topbar-visible=" + visible);
    }

    public final void setBellBadge(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.bellBadge.bringToFront();
        this.bellBadge.setTranslationY(0.0f);
        this.bellBadge.setTranslationX(0.0f);
        String str = text;
        this.bellBadge.setText(str);
        this.bellBadge.post(new HomeOverlay$$ExternalSyntheticLambda6((HomeOverlay) this));
        this.bellBadge.setVisibility(StringsKt.isBlank(str) ? 8 : 0);
    }

    public static final void setBellBadge$lambda$7(HomeOverlaySource this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        this$0.bellBadge.getLocationOnScreen(iArr);
        View textView = this$0.bellView;
        if (textView == null) {
            textView = this$0.bellBadge;
        }
        textView.getLocationOnScreen(iArr2);
        int i = iArr[0];
        Log.i("RiderOverlay", "bell-badge box=" + i + "," + iArr[1] + " drawn=" + ((int) (i + this$0.bellBadge.getTranslationX())) + "," + ((int) (iArr[1] + this$0.bellBadge.getTranslationY())) + " bell=" + iArr2[0] + "," + iArr2[1] + " tx=" + this$0.bellBadge.getTranslationX() + " ty=" + this$0.bellBadge.getTranslationY());
    }

    public final Function0 getOnHeldClick() {
        return this.onHeldClick;
    }

    public final void setOnHeldClick(Function0 function0) {
        this.onHeldClick = function0;
    }

    public final boolean isWorking() {
        return this.working;
    }

    public final void setWorking(boolean on) {
        this.working = on;
        renderShiftNow();
        setEndShiftVisible(on);
    }

    public final Function1 getOnCallClick() {
        return this.onCallClick;
    }

    public final void setOnCallClick(Function1 function1) {
        this.onCallClick = function1;
    }

    public final Function0 getOnBreakStartClick() {
        return this.onBreakStartClick;
    }

    public final void setOnBreakStartClick(Function0 function0) {
        this.onBreakStartClick = function0;
    }

    public final Function0 getOnBreakEndClick() {
        return this.onBreakEndClick;
    }

    public final void setOnBreakEndClick(Function0 function0) {
        this.onBreakEndClick = function0;
    }

    public final void showNextStop(String name, String eta, String phone, String address, String building, String apartment, String invoice, String dueText, boolean cash, String orderDetails, boolean near, boolean busy, boolean pickup, String holdStatus, String waitUntil, String waitReason, String notBefore) {
        String str = eta;
        Intrinsics.checkNotNullParameter(name, "name");
        if (str == null) {
            str = "—";
        }
        Intrinsics.checkNotNullParameter(dueText, "dueText");
        MapSheet.showNext$default(this.sheet, name, str, phone, address, building, apartment, invoice, dueText, cash, orderDetails, near, busy, pickup, holdStatus, waitUntil, waitReason, notBefore, Assignments.currentAdminNote91, false, 0x40000, null);
        refreshEndShift();
    }

    public final void showBreakCard() {
        this.sheet.showBreak();
        setTopBarVisible(true);
        clearStateStrip();
        refreshEndShift();
    }

    public final void showShiftCard() {
        renderShiftNow();
        MapSheet mapSheet = this.sheet;
        ShiftSheetView.Model model = this.shiftModel;
        if (model == null) {
            model = ShiftCardText.INSTANCE.build(System.currentTimeMillis(), this.shiftStartsAtMillis, this.shiftEndsAtMillis, this.working);
        }
        mapSheet.showShift(model);
    }

    private final GradientDrawable pillClosedBackground() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp(48) / 2.0f);
        gradientDrawable.setColor(INK);
        return gradientDrawable;
    }

    private final void applyPillSurface(boolean open) {
        View view = this.pill;
        if (view == null) {
            return;
        }
        this.pillHandler.removeCallbacks(this.restorePillBackground);
        if (open) {
            view.setBackground(null);
        } else {
            this.pillHandler.postDelayed(this.restorePillBackground, 420L);
        }
    }

    public static final void restorePillBackground$lambda$10(HomeOverlaySource this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View view = this$0.pill;
        if (view == null) {
            return;
        }
        view.setBackground(this$0.pillClosedBackground());
    }

    public final void showNextShiftCard(NextShift model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.sheet.showNextShift(model);
    }

    public final void showNoShiftCard() {
        this.sheet.showNoShiftAssigned();
    }

    public final void showNoLocationCard(int left) {
        this.sheet.showNoLocation(left);
    }

    public final void showLockGapCard() {
        this.sheet.showOrderLockGap();
    }

    public final void showReturnPointCard(String eta) {
        Intrinsics.checkNotNullParameter(eta, "eta");
        this.sheet.showReturnPoint(eta);
    }

    public final void showPreparingCard(int count) {
        this.sheet.showPreparing(count);
    }

    public final void showDoneCard(boolean z) {
        this.sheet.showDone(z, new HomeOverlay$showNoNextOrder$1((HomeOverlay) this));
        refreshEndShift();
        UiPatch.doneGate(this);
    }

    public final void showNoNextOrder(boolean gate) {
        this.sheet.showNoNextOrder(gate, new HomeOverlay$showNoNextOrder$1((HomeOverlay) this));
    }

    public final void hideMapSheet() {
        this.sheet.hide();
        post(new HomeOverlay$$ExternalSyntheticLambda5((HomeOverlay) this));
    }

    public static final void hideMapSheet$lambda$11(HomeOverlaySource this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateLocate();
    }

    public static void toggleOrdersPeek$default(HomeOverlay homeOverlay, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        homeOverlay.toggleOrdersPeek(list, z);
    }

    public final void toggleOrdersPeek(List<OrdersPeek.Row> rows, boolean pending) {
        int i;
        Intrinsics.checkNotNullParameter(rows, "rows");
        this.peek.setPillFraction(RangesKt.coerceIn(this.pillWidthPx / RangesKt.coerceAtLeast(getWidth() - dp(24), 1), 0.2f, 1.0f));
        OrdersPeek ordersPeek = this.peek;
        View view = this.pill;
        if (view != null) {
            View view2 = view;
            int i2 = 0;
            while (view2 != null && view2 != this) {
                i2 += view2.getLeft();
                Object parent = view2.getParent();
                view2 = parent instanceof View ? (View) parent : null;
            }
            i = i2 + (view.getWidth() / 2);
        } else {
            i = -1;
        }
        ordersPeek.setStartCentrePx(i);
        boolean z = this.peek.toggle(rows, pending);
        turnPillArrow(z);
        this.pillBar.setVisibility(0);
        View view3 = this.pill;
        if (view3 != null) {
            view3.setElevation(z ? 0.0f : dp(4));
        }
        applyPillSurface(false);
        updateLocate();
    }

    public final View pillForShots$app_release() {
        return this.pill;
    }

    public final View refreshForShots$app_release() {
        return this.refreshView;
    }

    public final View bellBadgeForShots$app_release() {
        return this.bellBadge;
    }

    public final Pair pillCountsForShots$app_release() {
        return TuplesKt.to(this.pillDone.getText().toString(), this.pillTotal.getText().toString());
    }

    public final List<View> topBarIconsForShots$app_release() {
        return CollectionsKt.listOfNotNull((Object[]) new View[]{this.menuView, this.bellView, this.refreshView});
    }

    public final View sheetForShots$app_release() {
        return this.sheet;
    }

    public final String cardBoxesForShots$app_release() {
        return this.sheet.cardBoxesForShots$app_release();
    }

    public final String toastBoxForShots$app_release() {
        return this.toastView.getVisibility() + "@" + this.toastView.getLeft() + "," + this.toastView.getTop() + " " + this.toastView.getWidth() + "x" + this.toastView.getHeight();
    }

    public final void hideToastForShots$app_release() {
        this.toastView.setVisibility(8);
    }

    public final boolean toastVisibleForShots$app_release() {
        return this.toastView.getVisibility() == 0;
    }

    public final View locateForShots$app_release() {
        return this.locateView;
    }

    public static final void toastView$lambda$15$lambda$14(HomeOverlaySource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hideToast("tap");
    }

    public static void toast$default(HomeOverlay homeOverlay, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        homeOverlay.toast(str, str2, function0);
    }

    public final void toast(String message, String label, Function0 onLabel) {
        long j;
        Intrinsics.checkNotNullParameter(message, "message");
        String str = message;
        if (StringsKt.isBlank(str)) {
            return;
        }
        this.toastView.setText(str);
        this.toastLabelAction = onLabel;
        this.toastView.setVisibility(0);
        this.toastView.bringToFront();
        ViewGroup.LayoutParams layoutParams = this.toastView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.bottomMargin = (getHeight() - (this.sheet.getTop() + ((int) this.sheet.getTranslationY()))) + dp(12);
            layoutParams2.width = -2;
            layoutParams2.gravity = 81;
            layoutParams2.setMarginStart(dp(12));
            layoutParams2.setMarginEnd(dp(12));
            this.toastView.setLayoutParams(layoutParams2);
        }
        Runnable runnable = this.toastHide;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        if (label != null) {
            j = 5000;
        } else {
            j = message.length() > 36 ? 3200L : 1400L;
        }
        HomeOverlayExternalSyntheticLambda4Source homeOverlayExternalSyntheticLambda4Source = new HomeOverlay$$ExternalSyntheticLambda4((HomeOverlay) this);
        this.toastHide = homeOverlayExternalSyntheticLambda4Source;
        postDelayed(homeOverlayExternalSyntheticLambda4Source, j);
        Log.i("RiderOverlay", "toast shown ms=" + j + " label=" + (label != null) + " text=" + message);
    }

    public static final void toast$lambda$18(HomeOverlaySource this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hideToast("timeout");
    }

    private final void hideToast(String why) {
        if (this.toastView.getVisibility() != 0) {
            return;
        }
        this.toastView.setVisibility(8);
        Log.i("RiderOverlay", "toast hidden source=" + why);
    }

    public final List<TextView> peekNotesForShots$app_release() {
        return this.peek.getNoteViews$app_release();
    }

    public final List<TextView> peekNamesForShots$app_release() {
        return this.peek.getNameViews$app_release();
    }

    public final List<View> peekRowsForShots$app_release() {
        return this.peek.rowViews$app_release();
    }

    public final void refreshOrdersPeek(List<OrdersPeek.Row> rows, boolean pending) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        if (isOrdersPeekOpen()) {
            this.peek.show(rows, pending);
        }
    }

    public static void closeOrdersPeek$default(HomeOverlay homeOverlay, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "app";
        }
        homeOverlay.closeOrdersPeek(str);
    }

    public final void closeOrdersPeek(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.peek.isTargetOpen()) {
            Log.i("RiderHome", "peek-close skip source=" + source + " already-closed=true");
            return;
        }
        this.peek.close();
        turnPillArrow(false);
        this.pillBar.setVisibility(0);
        View view = this.pill;
        if (view != null) {
            view.setElevation(dp(4));
        }
        applyPillSurface(false);
        updateLocate();
        Log.i("RiderHome", "peek-close source=" + source);
    }

    public final boolean isOrdersPeekOpen() {
        return this.peek.isTargetOpen();
    }

    public final void applyNavCap(Integer floorPx) {
        this.sheet.applyNavCap(floorPx != null ? Float.valueOf(floorPx.intValue()) : null);
    }

    public final Float sheetTopDp() {
        if (this.sheet.getHeight() <= 0) {
            return null;
        }
        float top = this.sheet.getTop() + this.sheet.getTranslationY();
        if (top <= 0.0f) {
            return null;
        }
        return Float.valueOf(top / getResources().getDisplayMetrics().density);
    }

    public final Function0 getOnDeliverClick() {
        return this.onDeliverClick;
    }

    public final void setOnDeliverClick(Function0 function0) {
        this.onDeliverClick = function0;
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

    public static void setDeliverVisible$default(HomeOverlay homeOverlay, boolean z, String str, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "تسليم الطلب";
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        homeOverlay.setDeliverVisible(z, str, z2);
    }

    public final Function0 getOnEndShift() {
        return this.onEndShift;
    }

    public final void setOnEndShift(Function0 function0) {
        this.onEndShift = function0;
    }

    public static final void endShiftButton$lambda$23$lambda$22(HomeOverlaySource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onEndShift;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setEndShiftVisible(boolean on) {
        this.shiftOpen = on;
        refreshEndShift();
    }

    public final void setShiftOpen(boolean open) {
        if (this.serverShiftOpen == open) {
            return;
        }
        this.serverShiftOpen = open;
        Log.i("RiderShift", "shift-open-flag open=" + open);
        renderShiftNow();
    }

    public final void renderShiftNow() {
        ShiftSheetView.Model build = ShiftCardText.INSTANCE.build(System.currentTimeMillis(), this.shiftStartsAtMillis, this.shiftEndsAtMillis, this.working || this.serverShiftOpen);
        this.shiftModel = build;
        if (sheetState() == MapSheet.State.SHIFT) {
            this.sheet.showShift(build);
        }
    }

    public final MapSheet.State sheetState() {
        return this.sheet.currentState();
    }

    public final void setShiftFacts(long startsAtMillis, long endsAtMillis) {
        this.shiftStartsAtMillis = startsAtMillis;
        this.shiftEndsAtMillis = endsAtMillis;
        renderShiftNow();
    }

    public static final void startNav$lambda$26$lambda$25(HomeOverlaySource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onStartNavClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void heldCard$lambda$29$lambda$28(HomeOverlaySource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onHeldClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setHeldReturns(List<Pair> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.heldCard.setVisibility((items.isEmpty() || this.navMode) ? 8 : 8);
        if (items.isEmpty()) {
            return;
        }
        this.heldTitle.setText(CollectionsKt.joinToString$default(items, "، ", null, null, 0, null, HomeOverlay$setHeldReturns$1.INSTANCE, 30, null));
    }

    public final void setStartNavVisible(boolean on) {
        if (this.navMode) {
            on = false;
        }
        this.startNav.setVisibility(on ? 0 : 8);
    }

    public static void setStateStrip$default(HomeOverlay homeOverlay, HomeOverlay.Strip strip, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        homeOverlay.setStateStrip(strip, str, str2, function0);
    }

    public final void setStateStrip(final HomeOverlay.Strip kind, String message, final String action, final Function0 onAction) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(message, "message");
        this.stripText.setText(message);
        this.stateStrip.setBackground(Ui102.bg(getContext(), -2067, 12));
        this.stripText.setTextColor(-8639214);
        this.stripText.setTextSize(UiPatch.sp(13.0f));
        this.stateStrip.setElevation(Ui102.dp(getContext(), 6));
        String str = action;
        if (str == null || StringsKt.isBlank(str)) {
            this.stripButton.setVisibility(8);
            this.stripButton.setOnClickListener(null);
        } else {
            this.stripButton.setVisibility(0);
            this.stripButton.setText(str);
            this.stripButton.setOnClickListener(new HomeOverlay$$ExternalSyntheticLambda2(kind, action, onAction));
        }
        this.stateStrip.setVisibility(0);
        Log.i("RiderOverlay", "state-strip on kind=" + kind + " text=" + message + " action=" + action);
    }

    public static final void setStateStrip$lambda$38(HomeOverlay.Strip kind, String str, Function0 function0, View view) {
        Intrinsics.checkNotNullParameter(kind, "$kind");
        Log.i("RiderOverlay", "state-strip action kind=" + kind + " label=" + str);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void clearStateStrip() {
        if (this.stateStrip.getVisibility() == 8) {
            return;
        }
        this.stateStrip.setVisibility(8);
        Log.i("RiderOverlay", "state-strip off");
    }

    public final View stateStripForShots$app_release() {
        return this.stateStrip;
    }

    public final TextView stripTextForShots$app_release() {
        return this.stripText;
    }

    public final TextView stripButtonForShots$app_release() {
        return this.stripButton;
    }

    public final Function0 getOnPillClick() {
        return this.onPillClick;
    }

    public final void setOnPillClick(Function0 function0) {
        this.onPillClick = function0;
    }

    public final Function0 getOnPillLongClick() {
        return this.onPillLongClick;
    }

    public final void setOnPillLongClick(Function0 function0) {
        this.onPillLongClick = function0;
    }

    public final Function1 getOnPeekRow() {
        return this.onPeekRow;
    }

    public final void setOnPeekRow(Function1 function1) {
        this.onPeekRow = function1;
    }

    public final Function1 getOnPeekNumber() {
        return this.onPeekNumber;
    }

    public final void setOnPeekNumber(Function1 function1) {
        this.onPeekNumber = function1;
    }

    public final Function1 getOnPeekCall() {
        return this.onPeekCall;
    }

    public final void setOnPeekCall(Function1 function1) {
        this.onPeekCall = function1;
    }

    public final Function1 getOnPeekWhatsApp() {
        return this.onPeekWhatsApp;
    }

    public final void setOnPeekWhatsApp(Function1 function1) {
        this.onPeekWhatsApp = function1;
    }

    public final int topInsetPx() {
        return this.topInset;
    }

    public static final void _init_$lambda$45(HomeOverlaySource this$0, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i6 == this$0.sheet.getTop() && i8 == this$0.sheet.getBottom()) {
            return;
        }
        this$0.updateLocate();
    }

    public static final WindowInsets _init_$lambda$54(HomeOverlaySource this$0, View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        this$0.applyInsets(insets);
        return insets;
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        fitPillToScreen(View.MeasureSpec.getSize(widthMeasureSpec));
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    private final void fitPillToScreen(int screenPx) {
        View view = this.pill;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        Integer valueOf = Integer.valueOf(screenPx);
        Integer num = valueOf.intValue() > 0 ? valueOf : null;
        int intValue = num != null ? num.intValue() : getResources().getDisplayMetrics().widthPixels;
        int dp = ((intValue - (dp(12) * 2)) - (dp(48) * 3)) - (dp(8) * 3);
        int coerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(dp, dp(220)), dp(96));
        if (layoutParams2.width != coerceAtLeast) {
            layoutParams2.width = coerceAtLeast;
            layoutParams2.weight = 0.0f;
            view.setLayoutParams(layoutParams2);
            Log.i("RiderOverlay", "topbar pill-width=" + coerceAtLeast + " screen=" + intValue + " avail=" + dp);
        }
    }

    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        ViewGroup.LayoutParams layoutParams = this.stateStrip.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).topMargin = this.topInset + dp(54);
        super.onLayout(changed, l, t, r, b);
        View view = this.pill;
        this.pillWidthPx = view != null ? view.getWidth() : 0;
        this.peek.place((int) (this.topInset / getResources().getDisplayMetrics().density));
        updateLocate();
    }

    @Override
    protected void dispatchDraw(Canvas canvas) {
        int height;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        View view = this.locateView;
        if (view != null && view.getVisibility() == 0) {
            int top = (int) (this.sheet.getTop() + this.sheet.getTranslationY());
            if (this.sheet.getHeight() > 0 && top > 0 && top < getHeight()) {
                height = (top - dp(12)) - view.getHeight();
            } else {
                height = ((getHeight() - dp(12)) - this.bottomInset) - view.getHeight();
            }
            float top2 = height - view.getTop();
            if (view.getTranslationY() != top2) {
                view.setTranslationY(top2);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.clockTick);
        postDelayed(this.clockTick, 60000L);
    }

    @Override
    protected void onDetachedFromWindow() {
        removeCallbacks(this.clockTick);
        super.onDetachedFromWindow();
    }

    private final void applyInsets(WindowInsets insets) {
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        Insets insets2 = insets.getInsets(WindowInsets.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        Insets insets3 = insets.getInsets(WindowInsets.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
        Insets insets4 = insets.getInsets(WindowInsets.Type.mandatorySystemGestures());
        Intrinsics.checkNotNullExpressionValue(insets4, "getInsets(...)");
        int max = Math.max(insets2.top, insets3.top);
        this.topInset = max;
        UiPatch.headerBottom = dp(72) + max;
        int i = insets2.top;
        int i2 = insets3.top;
        int i3 = this.topInset;
        Log.i("RiderOverlay", "top-inset bars=" + i + " cut=" + i2 + " px=" + i3 + " dp=" + (i3 / getResources().getDisplayMetrics().density) + " gap_dp=10 top=" + ((this.topInset / getResources().getDisplayMetrics().density) + 10));
        this.bottomInset = Math.max(insets2.bottom, insets4.bottom);
        ViewGroup.LayoutParams layoutParams = this.topRow.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).topMargin = this.topInset;
        this.topRow.requestLayout();
        ViewGroup.LayoutParams layoutParams2 = this.coverageLine.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        int dp = this.topInset + dp(72);
        ((FrameLayout.LayoutParams) layoutParams2).topMargin = dp;
        UiPatch.headerBottom = dp;
        this.peek.requestLayout();
        UiPatch.peekPlaced = false;
        this.coverageLine.requestLayout();
        this.peek.place((int) (this.topInset / getResources().getDisplayMetrics().density));
        if (this.locateView == null) {
            return;
        }
        placeLocate();
        ViewGroup.LayoutParams layoutParams3 = this.startNav.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        int dp2 = dp(16) + dp(this.CARD_STACK) + this.bottomInset;
        this.startNav.requestLayout();
        ViewGroup.LayoutParams layoutParams4 = this.endShiftButton.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams4).bottomMargin = dp(68) + dp(this.CARD_STACK) + this.bottomInset;
        this.endShiftButton.requestLayout();
        this.sheet.applySafeInsets(this.bottomInset, Math.max(insets2.left, insets2.right));
        ViewGroup.LayoutParams layoutParams5 = this.heldCard.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams5).topMargin = this.topInset + dp(82);
        ViewGroup.LayoutParams layoutParams6 = this.stateStrip.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams6).topMargin = this.topInset + dp(54);
        this.stateStrip.requestLayout();
        ViewGroup.LayoutParams layoutParams7 = this.heldCard.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams7).setMarginStart(dp(16));
        ViewGroup.LayoutParams layoutParams8 = this.heldCard.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams8).setMarginEnd(dp(16));
        this.heldCard.requestLayout();
    }

    private final GradientDrawable circle(int sizeDp) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-1);
        gradientDrawable.setSize(dp(sizeDp), dp(sizeDp));
        return gradientDrawable;
    }

    private final View iconButton(int res, final Function0 onClick, int pad) {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(res);
        imageView.setColorFilter(INK);
        imageView.setBackground(circle(58));
        imageView.setElevation(dp(4));
        imageView.setPadding(dp(12), dp(12), dp(12), dp(12));
        imageView.setLayoutParams(new LinearLayout.LayoutParams(dp(58), dp(58)));
        if (onClick != null) {
            imageView.setOnClickListener(new HomeOverlay$$ExternalSyntheticLambda15(onClick));
        }
        return imageView;
    }

    public static View iconButton$default(HomeOverlay homeOverlay, int i, Function0 function0, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function0 = null;
        }
        if ((i3 & 4) != 0) {
            i2 = 12;
        }
        return ((HomeOverlaySource) homeOverlay).iconButton(i, function0, i2);
    }

    private final void buildTopRow() {
        View view;
        this.topRow.setLayoutDirection(1);
        View iconButton$default = iconButton$default((HomeOverlay) this, R.drawable.ic_menu, new HomeOverlay$buildTopRow$menuBtn$1((HomeOverlay) this), 0, 4, null);
        this.menuView = iconButton$default;
        this.topRow.addView(iconButton$default, new LinearLayout.LayoutParams(dp(48), dp(48)));
        View buildPill = buildPill();
        this.pill = buildPill;
        UiPatch.pillView = buildPill;
        LinearLayout linearLayout = this.topRow;
        linearLayout.setGravity(16);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        LinearLayout linearLayout2 = this.topRow;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, dp(48));
        layoutParams.weight = 1.0f;
        layoutParams.setMarginStart(dp(8));
        Unit unit = Unit.INSTANCE;
        linearLayout2.addView(buildPill, layoutParams);
        this.topRow.addView(new View(getContext()), new LinearLayout.LayoutParams(0, dp(1), 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.addView(iconButton(R.drawable.ic_bell, new HomeOverlay$buildTopRow$bellBox$1$1((HomeOverlay) this), 11), new FrameLayout.LayoutParams(dp(48), dp(48)));
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        TextView textView = this.bellBadge;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, dp(18));
        layoutParams2.gravity = 51;
        int dp = dp(4);
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = dp;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = dp;
        Unit unit2 = Unit.INSTANCE;
        frameLayout.addView(textView, layoutParams2);
        FrameLayout frameLayout2 = frameLayout;
        this.bellView = frameLayout2;
        LinearLayout linearLayout3 = this.topRow;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dp(48), dp(48));
        layoutParams3.setMarginStart(dp(8));
        Unit unit3 = Unit.INSTANCE;
        linearLayout3.addView(frameLayout2, layoutParams3);
        View iconButton = iconButton(R.drawable.ic_autorenew, new HomeOverlay$buildTopRow$refresh$1((HomeOverlay) this), 9);
        this.refreshView = iconButton;
        ViewGroup viewGroup = iconButton instanceof ViewGroup ? (ViewGroup) iconButton : null;
        if (viewGroup == null || (view = viewGroup.getChildAt(0)) == null) {
            view = iconButton;
        }
        this.refreshIcon = view;
        LinearLayout linearLayout4 = this.topRow;
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(dp(48), dp(48));
        layoutParams4.setMarginStart(dp(8));
        Unit unit4 = Unit.INSTANCE;
        linearLayout4.addView(iconButton, layoutParams4);
        this.topRow.setPadding(dp(12), dp(12), dp(12), dp(12));
        Log.i("RiderOverlay", "topbar order=menu,pill,bell,refresh direction=rtl");
    }

    private final View buildPill() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        FrameLayout frameLayout2 = frameLayout;
        this.pillView = frameLayout2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp(48) / 2.0f);
        gradientDrawable.setColor(INK);
        frameLayout.setBackground(gradientDrawable);
        TextView textView = this.pillText;
        textView.setTextDirection(4);
        textView.setTextColor(-1);
        textView.setTextSize(UiPatch.sp(22.0f));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setGravity(17);
        this.pillBar.setProgress(0);
        this.pillRow.setOrientation(0);
        this.pillRow.setLayoutDirection(1);
        this.pillRow.setGravity(17);
        for (Object item : CollectionsKt.listOf((Object[]) new TextView[]{this.pillDone, this.pillOf, this.pillTotal})) {
            TextView textView2 = (TextView) item;
            textView2.setGravity(16);
            textView2.setIncludeFontPadding(false);
        }
        TextView textView3 = this.pillDone;
        float sp = UiPatch.sp(20.0f);
        textView3.setTextSize(sp);
        Typeface alexandria900 = getAlexandria900();
        if (alexandria900 == null) {
            alexandria900 = Typefaces.INSTANCE.bold();
        }
        textView3.setTypeface(alexandria900);
        textView3.setTextColor(-1);
        textView3.setTextDirection(3);
        TextView textView4 = this.pillOf;
        textView4.setText("من");
        textView4.setTextSize(UiPatch.sp(20.0f));
        Typeface alexandria9002 = getAlexandria900();
        if (alexandria9002 == null) {
            alexandria9002 = Typefaces.INSTANCE.regular();
        }
        textView4.setTypeface(alexandria9002);
        textView4.setTextColor(-1);
        textView4.setPadding(dp(5), 0, dp(5), 0);
        TextView textView5 = this.pillTotal;
        textView5.setTextSize(UiPatch.sp(sp));
        Typeface alexandria9003 = getAlexandria900();
        if (alexandria9003 == null) {
            alexandria9003 = Typefaces.INSTANCE.bold();
        }
        textView5.setTypeface(alexandria9003);
        textView5.setTextColor(-1);
        textView5.setTextDirection(3);
        this.pillRow.addView(this.pillDone);
        this.pillRow.addView(this.pillOf);
        this.pillRow.addView(this.pillTotal);
        LinearLayout linearLayout = this.pillRow;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        layoutParams.gravity = 17;
        Unit unit = Unit.INSTANCE;
        frameLayout.addView(linearLayout, layoutParams);
        FrameLayout pillArrow = pillArrow();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dp(32), dp(32));
        layoutParams2.gravity = 8388629;
        Unit unit2 = Unit.INSTANCE;
        frameLayout.addView(pillArrow, layoutParams2);
        HomeOverlay.ProgressBar progressBar = this.pillBar;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, dp(3));
        layoutParams3.gravity = 80;
        layoutParams3.setMarginStart(dp(17));
        layoutParams3.setMarginEnd(dp(17));
        layoutParams3.bottomMargin = dp(7);
        Unit unit3 = Unit.INSTANCE;
        frameLayout.addView(progressBar, layoutParams3);
        frameLayout.setElevation(dp(6));
        frameLayout.setClickable(true);
        frameLayout.setContentDescription("الطلبات: افتح قائمة الطلبات");
        frameLayout.setOnLongClickListener(new HomeOverlay$$ExternalSyntheticLambda16((HomeOverlay) this));
        frameLayout.setOnClickListener(new HomeOverlay$$ExternalSyntheticLambda1((HomeOverlay) this));
        UiPatch.addOrdersLabel(frameLayout);
        return frameLayout2;
    }

    public static final boolean buildPill$lambda$74(HomeOverlaySource this$0, View view) {
        OrderCard.showFirst(view.getContext());
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onPillLongClick;
        if (function0 == null) {
            return false;
        }
        Log.i("RiderOrdersPeek", "peek-long-press");
        function0.invoke();
        return true;
    }

    public static final void buildPill$lambda$75(HomeOverlaySource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i("RiderOrdersPeek", "peek-toggle from=pill");
        Function0 function0 = this$0.onPillClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean foldSheet() {
        if (this.sheet.getVisibility() != 0 || this.sheet.getHeight() <= 0 || this.sheet.isCollapsed()) {
            return false;
        }
        Log.i("RiderOverlay", "sheet-fold source=map-tap");
        this.sheet.settle(false, true, "map-tap");
        return true;
    }

    private final void updateLocate() {
        View view = this.locateView;
        if (view == null) {
            return;
        }
        view.getVisibility();
        int visibility = this.sheet.getVisibility();
        if (this.navMode) {
            visibility = 8;
        }
        view.setVisibility(visibility);
        view.bringToFront();
        boolean z = this.navMode;
        boolean z2 = z ? false : true;
        view.setClickable(z2);
        if (this.sheet.getVisibility() == 0) {
            z = z2;
        }
        Log.i("RiderOverlay", "locate-visible=true sheet=" + z);
        placeLocate();
    }

    private final void placeLocate() {
        int dp;
        View view = this.locateView;
        if (view == null) {
            return;
        }
        int cardBottomPx = this.peek.cardBottomPx();
        int top = (int) (this.sheet.getTop() + this.sheet.getTranslationY());
        boolean z = this.sheet.getHeight() > 0 && top > 0 && top < getHeight();
        if (z) {
            dp = RangesKt.coerceAtMost((getHeight() - top) + dp(12), (getHeight() - dp(72)) - dp(12));
        } else if (cardBottomPx > 0) {
            dp = RangesKt.coerceAtLeast((getHeight() - cardBottomPx) - dp(56), dp(12) + this.bottomInset);
        } else {
            dp = dp(12) + this.bottomInset;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = dp;
        view.requestLayout();
        TextView textView = this.startNav;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).bottomMargin = dp;
        textView.requestLayout();
        textView.setClickable(true);
        textView.bringToFront();
        Log.i("RiderOverlay", "locate-place sheetVis=" + (this.sheet.getVisibility() == 0) + " sheetTop=" + top + " sheetH=" + this.sheet.getHeight() + " open=" + z + " cardBottom=" + cardBottomPx + " margin=" + dp + " vis=" + view.getVisibility());
    }

    private final View buildLocate() {
        TextView textView = new TextView(getContext());
        textView.setText("◎");
        textView.setTextSize(UiPatch.sp(24.0f));
        textView.setGravity(17);
        textView.setTextColor(-15656921);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-1);
        textView.setBackground(gradientDrawable);
        textView.setElevation(dp(6));
        textView.setIncludeFontPadding(false);
        textView.setTag("loc-on");
        textView.setContentDescription("موقعي");
        textView.setClickable(true);
        textView.setOnClickListener(new HomeOverlay$$ExternalSyntheticLambda7((HomeOverlay) this));
        TextView textView2 = textView;
        this.locateView = textView2;
        textView2.setVisibility(8);
        return textView2;
    }

    public static final void buildLocate$lambda$78$lambda$77(HomeOverlaySource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onLocateClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setNavMode(boolean on) {
        this.navMode = on;
        NavStyle.INSTANCE.setCompact(on);
        NavStyle navStyle = NavStyle.INSTANCE;
        String str = on ? "on" : "off";
        Log.i("RiderOverlay", "nav-compact " + str + " height_dp=" + navStyle.bannerHeightDp() + " icon_dp=" + navStyle.bannerIconDp() + " top_dp=" + navStyle.bannerMarginTopDp() + " dist_sp=" + navStyle.distanceTextSp());
        this.topRow.setVisibility(on ? 8 : 0);
        View view = this.locateView;
        if (view != null) {
            view.setVisibility(on ? 8 : 0);
            view.setClickable(!on);
        }
        this.startNav.setVisibility(on ? 8 : 0);
        LinearLayout linearLayout = this.heldCard;
        linearLayout.setVisibility(on ? 8 : linearLayout.getVisibility());
        this.sheet.setNavMode(on);
        if (!on) {
            if (this.sheet.getVisibility() != 0) {
                this.sheet.setVisibility(0);
            }
        } else {
            if (this.sheet.currentState() == MapSheet.State.NONE) {
                Log.i("RiderOverlay", "sheet-shown blocked reason=empty-state-none");
                return;
            }
            this.sheet.setVisibility(0);
            this.sheet.settle(false, false, "nav-mode");
            Log.i("RiderOverlay", "sheet-shown reason=nav-mode-peek");
        }
    }

    private final FrameLayout pillArrow() {
        FrameLayout frameLayout = this.pillArrowBox;
        if (frameLayout == null) {
            frameLayout = new FrameLayout(getContext());
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(-14735049);
            frameLayout.setBackground(gradientDrawable);
            ImageView imageView = new ImageView(frameLayout.getContext());
            imageView.setImageResource(R.drawable.ic_chevron_down);
            imageView.setContentDescription("طلبات");
            ImageView imageView2 = imageView;
            frameLayout.addView(imageView2, new FrameLayout.LayoutParams(-1, -1));
            this.pillArrowView = imageView2;
            this.pillArrowBox = frameLayout;
        }
        frameLayout.setVisibility(8);
        return frameLayout;
    }

    private final void turnPillArrow(boolean open) {
        View view = this.pillArrowView;
        if (view != null) {
            view.setRotation(open ? 180.0f : 0.0f);
        }
        Log.i("RiderOrdersPeek", "pill-arrow open=" + open);
    }

    public final void render(ShiftState next, ShiftCounts counts) {
        Intrinsics.checkNotNullParameter(next, "next");
        this.state = next;
        if (counts == null) {
            this.pillDone.setText("0");
            this.pillTotal.setText("0");
            this.pillRow.setVisibility(0);
            this.pillBar.setVisibility(0);
            View view = this.pill;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.locateView;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        if (counts.getTotal() == 0) {
            View view3 = this.locateView;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        } else {
            View view4 = this.locateView;
            if (view4 != null) {
                view4.setVisibility(!this.navMode ? 0 : 8);
            }
        }
        View view5 = this.pill;
        if (view5 != null) {
            view5.setVisibility(0);
        }
        this.pillRow.setVisibility(0);
        this.pillBar.setVisibility(0);
        String valueOf = String.valueOf(counts.getDoneToday());
        String valueOf2 = String.valueOf(counts.getTotal());
        this.pillDone.setText(valueOf);
        this.pillTotal.setText(valueOf2);
        View view6 = this.pill;
        if (view6 != null) {
            view6.setContentDescription("الطلبات: " + valueOf + " من " + valueOf2 + " — افتح قائمة الطلبات");
        }
        this.pillText.setText("\u200f" + valueOf + " من " + valueOf2);
        this.pillBar.setProgress(counts.getPercent());
        this.peek.setProgress(counts.getPercent());
    }

    public static void showNextStop$default(HomeOverlay self, String name,
            String eta, String phone, String address, String building,
            String apartment, String invoice, String dueText,
            boolean cash, String orderDetails, boolean near,
            boolean busy, boolean pickup, String holdStatus,
            String waitUntil, String waitReason, String notBefore,
            int mask, Object marker) {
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
        self.showNextStop(name, eta, phone, address, building,
                apartment, invoice, dueText, cash, orderDetails, near,
                busy, pickup, holdStatus, waitUntil, waitReason,
                notBefore);
    }

    public static final void iconButton$lambda$58$lambda$57(
            Function0 onClick, View view) {
        onClick.invoke();
    }

    public static void $r8$lambda$6hbZoekHZN4BURZvXy3fkvQUiqU(
            HomeOverlay self, View view, int left, int top, int right,
            int bottom, int oldLeft, int oldTop, int oldRight,
            int oldBottom) {
        _init_$lambda$45((HomeOverlaySource) self, view, left, top,
                right, bottom, oldLeft, oldTop, oldRight, oldBottom);
    }

    public static void $r8$lambda$6xxi_WMsjqpYuiRaMrz1XVkOM3E(
            HomeOverlay self, View view) {
        toastView$lambda$15$lambda$14((HomeOverlaySource) self, view);
    }

    public static void $r8$lambda$CGM_y6W92kSdpzR_gglESMHt6Uo(
            HomeOverlay self, View view) {
        startNav$lambda$26$lambda$25((HomeOverlaySource) self, view);
    }

    public static void $r8$lambda$Wmw3jrptAAqi6CmTIICXUUfotCE(
            HomeOverlay self) {
        hideMapSheet$lambda$11((HomeOverlaySource) self);
    }

    public static void $r8$lambda$cObVgxCNAd0vguaZR_I410vJYa4(View view) {
        setRefreshSpinning$lambda$4(view);
    }

    public static boolean $r8$lambda$kRR7spwmG0stcaYiaiRrzMReClg(
            HomeOverlay self, View view) {
        return buildPill$lambda$74((HomeOverlaySource) self, view);
    }

    public static void $r8$lambda$lC0Tu3dVotxZfbKzOtSETGUdMx8(
            HomeOverlay.Strip strip, String text, Function0 onAction,
            View view) {
        setStateStrip$lambda$38(strip, text, onAction, view);
    }

    public static void $r8$lambda$duSU1wetJya_bsMKsXtzzdVNimU(
            HomeOverlay self, View view) {
        heldCard$lambda$29$lambda$28((HomeOverlaySource) self, view);
    }

    public static void $r8$lambda$oIRKqOp5NimPGGwJqZGpbFQzI5E(
            Function0 onClick, View view) {
        iconButton$lambda$58$lambda$57(onClick, view);
    }

    public static void $r8$lambda$zIPnDQNIXkSmOIWbNXGe57eoeNw(
            HomeOverlay self) {
        toast$lambda$18((HomeOverlaySource) self);
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.HomeOverlay بنفس الترتيب
    public static dev.togo.rider.offlinemap.HomeOverlay.Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.HomeOverlay.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
