package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.source18419.*;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class Tour extends FrameLayout {


            private static final List<Tour.Step> STEPS;
    private final LinearLayout card;
    private final TextView counter;
    private Rect hole;
    private final TextView iconView;
    private int index;
    private boolean menuOpen;
    private final TextView next;
    private Function0 onFinish;
    private Function1 onMenu;
    private final Paint scrim;
    private final TextView skip;
    private final String tag;
    private Function1 targetBounds;
    private final TextView textView;
    private final TextView titleView;

        public Tour(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tag = "RiderTour";
        Paint paint = new Paint(1);
        paint.setColor(-1290656196);
        this.scrim = paint;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(18.0f));
        gradientDrawable.setColor(-1);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(18.0f), dp(16.0f), dp(18.0f), dp(16.0f));
        linearLayout.setElevation(dp(12.0f));
        this.card = linearLayout;
        TextView textView = new TextView(context);
        textView.setTextSize(30.0f);
        this.iconView = textView;
        TextView textView2 = new TextView(context);
        textView2.setTextSize(17.0f);
        textView2.setTypeface(Typefaces.INSTANCE.bold());
        textView2.setTextColor(ProfilePage.Companion.getINK());
        textView2.setPadding(0, dp(8.0f), 0, 0);
        this.titleView = textView2;
        TextView textView3 = new TextView(context);
        textView3.setTextSize(14.0f);
        textView3.setTextColor(ProfilePage.Companion.getMUTED());
        textView3.setPadding(0, dp(8.0f), 0, 0);
        this.textView = textView3;
        TextView textView4 = new TextView(context);
        textView4.setTextSize(12.0f);
        textView4.setTextColor(ProfilePage.Companion.getMUTED());
        this.counter = textView4;
        TextView textView5 = new TextView(context);
        textView5.setTextSize(15.0f);
        textView5.setTypeface(Typefaces.INSTANCE.bold());
        textView5.setTextColor(-1);
        textView5.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(dp(12.0f));
        gradientDrawable2.setColor(ProfilePage.Companion.getORANGE());
        textView5.setBackground(gradientDrawable2);
        textView5.setPadding(0, dp(12.0f), 0, dp(12.0f));
        this.next = textView5;
        TextView textView6 = new TextView(context);
        textView6.setTextSize(14.0f);
        textView6.setTextColor(ProfilePage.Companion.getMUTED());
        textView6.setGravity(17);
        textView6.setPadding(0, dp(10.0f), 0, 0);
        this.skip = textView6;
        setVisibility(8);
        setWillNotDraw(false);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        linearLayout.addView(textView3);
        linearLayout.addView(textView4, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(14.0f);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(textView5, layoutParams);
        linearLayout.addView(textView6, new LinearLayout.LayoutParams(-1, -2));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 80;
        layoutParams2.setMarginStart(dp(14.0f));
        layoutParams2.setMarginEnd(dp(14.0f));
        layoutParams2.bottomMargin = dp(18.0f);
        Unit unit2 = Unit.INSTANCE;
        addView(linearLayout, layoutParams2);
        textView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Tour._init_$lambda$12(Tour.this, view);
            }
        });
        textView6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Tour._init_$lambda$13(Tour.this, view);
            }
        });
        setClickable(true);
    }

    static {
        int i = 16;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = false;
        STEPS = CollectionsKt.listOf((Object[]) new Tour.Step[]{new Tour.Step("🚚", "مرحبًا بك في ToGo", "شرح سريع لمهامك. يمكنك التخطي في أي وقت.", null, false, 24, null), new Tour.Step("📋", "طلبات اليوم", "اضغط العداد لترى ترتيب العملاء. الطلبات تأتي من الإدارة، ولا تضيفها أو تعدّلها من هنا.", "prog", false, 16, null), new Tour.Step("🔄", "تحديث الطلبات", "يجلب أحدث البيانات من الخادم دون تغيير ما تعمل عليه.", "rf", z, i, defaultConstructorMarker), new Tour.Step("📍", "موقعي", "يعيد الخريطة إليك. فعّل الموقع لاستخدام الملاحة وتأكيد الوصول.", "loc", z, i, defaultConstructorMarker), new Tour.Step("▶️", "ابدأ العمل", "ابدأ العمل ثم الملاحة. عند الاقتراب من العميل يظهر تسليم الطلب. راجع الفاتورة والتحصيل ثم أكّد التسليم؛ المحفظة تتحدث بعد نجاح التسجيل.", "sheet", z, i, defaultConstructorMarker), new Tour.Step("📦", "الطلبات", "المتبقي يعرض كل طلباتك النشطة مهما كان تاريخها. الأيام تخص سجل التسليم فقط. اضغط اسم العميل لتفتح التفاصيل في مكانها؛ ضغطة أخرى تغلقها.", "menu:orders", true), new Tour.Step("💰", "المحفظة", "دخلك ظاهر أولًا. اضغط ملخص الفترة أو حساب الشركة أو سجل الحركات لترى التفاصيل المؤكدة من النظام.", "menu:wallet", true), new Tour.Step("👤", "الملف الشخصي", "الاسم والرقم هنا يُحفظان على هاتفك فقط. بياناتك الرسمية وأجر المهمة تحددهما الإدارة.", "menu:profile", true), new Tour.Step("💬", "الدعم الفني", "راسل الدعم عند وجود مشكلة. راجع حالة إرسال الرسالة قبل الاعتماد على وصولها.", "menu:support", true), new Tour.Step("✅", "جاهز للعمل", "دون اتصال قد ترى بيانات قديمة. تأكيد التسليم والمحفظة يحتاجان اتصالًا وردًا ناجحًا من الخادم. يمكنك إعادة الشرح من القائمة.", null, false, 24, defaultConstructorMarker)});
    }

    public static final List access$getSTEPS$cp() {
        return STEPS;
    }

    public final Function1 getTargetBounds() {
        return this.targetBounds;
    }

    public final void setTargetBounds(Function1 function1) {
        this.targetBounds = function1;
    }

    public final Function1 getOnMenu() {
        return this.onMenu;
    }

    public final void setOnMenu(Function1 function1) {
        this.onMenu = function1;
    }

    public final Function0 getOnFinish() {
        return this.onFinish;
    }

    public final void setOnFinish(Function0 function0) {
        this.onFinish = function0;
    }

        public static final void _init_$lambda$12(Tour this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.step(this$0.index + 1);
    }

        public static final void _init_$lambda$13(Tour this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish(true);
    }

    public final void start() {
        this.index = 0;
        this.menuOpen = false;
        setVisibility(0);
        Log.i(this.tag, "tour-open steps=" + STEPS.size());
        step(0);
    }

    private final void step(final int at) {
        long j;
        List<Tour.Step> list = STEPS;
        if (at >= list.size()) {
            finish(false);
            return;
        }
        this.index = at;
        final Tour.Step step = list.get(at);
        this.iconView.setText(step.getIcon());
        this.titleView.setText(step.getTitle());
        this.textView.setText(step.getText());
        this.counter.setText((at + 1) + " من " + list.size());
        this.next.setText(at == list.size() + (-1) ? "تم" : "التالي");
        boolean z = this.menuOpen;
        Function1 function1 = this.onMenu;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(step.getMenu()));
        }
        this.menuOpen = step.getMenu();
        if (!step.getMenu() || z) {
            j = (step.getMenu() || !z) ? 0L : 400L;
        } else {
            j = 480;
        }
        final long j2 = j;
        postDelayed(new Runnable() {
            @Override
            public final void run() {
                Tour.step$lambda$15(Tour.this, at, step, j2);
            }
        }, j);
    }

        public static final void step$lambda$15(Tour this$0, int i, Tour.Step s, long j) {
        Function1 function1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(s, "$s");
        if (this$0.index == i && this$0.getVisibility() == 0) {
            String target = s.getTarget();
            Rect rect = null;
            if (target != null && (function1 = this$0.targetBounds) != null) {
                rect = (Rect) function1.invoke(target);
            }
            this$0.hole = rect;
            String str = this$0.tag;
            int i2 = i + 1;
            String target2 = s.getTarget();
            if (target2 == null) {
                target2 = "-";
            }
            Log.i(str, "tour-step n=" + i2 + " target=" + target2 + " found=" + (this$0.hole != null) + " wait=" + j);
            this$0.invalidate();
        }
    }

    private final void finish(boolean skipped) {
        setVisibility(8);
        getContext().getSharedPreferences("rider-tour", 0).edit().putBoolean("togo_tour", true).apply();
        Log.i(this.tag, "tour-done skipped=" + skipped + " step=" + (this.index + 1));
        Function0 function0 = this.onFinish;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.hole == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.scrim);
            return;
        }
        float dp = dp(6.0f);
        RectF rectF = new RectF(this.hole.left - dp, this.hole.top - dp, this.hole.right + dp, this.hole.bottom + dp);
        canvas.drawRect(0.0f, 0.0f, getWidth(), rectF.top, this.scrim);
        canvas.drawRect(0.0f, rectF.bottom, getWidth(), getHeight(), this.scrim);
        canvas.drawRect(0.0f, rectF.top, rectF.left, rectF.bottom, this.scrim);
        canvas.drawRect(rectF.right, rectF.top, getWidth(), rectF.bottom, this.scrim);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dp(2.0f));
        paint.setColor(ProfilePage.Companion.getORANGE());
        canvas.drawRoundRect(rectF, dp(12.0f), dp(12.0f), paint);
    }

    private final int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.Tour بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.Tour.Companion Companion = new dev.togo.rider.offlinemap.Tour.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void access$r8$lambda$_0CsiVTKx_kUEdm_Utk5hHz9UQc(dev.togo.rider.offlinemap.Tour a0, android.view.View a1) {
        _init_$lambda$12((dev.togo.rider.offlinemap.Tour) a0, a1);
        return;
    }
    public static void access$r8$lambda$R5p2uzOa_IPvA7ZMb9egoQ9eQ7A(dev.togo.rider.offlinemap.Tour a0, int a1, dev.togo.rider.offlinemap.Tour.Step a2, long a3) {
        step$lambda$15((dev.togo.rider.offlinemap.Tour) a0, a1, a2, a3);
        return;
    }
    public static void access$r8$lambda$lwQoFt_1v_PAr6U_uc_s7m0gX6s(dev.togo.rider.offlinemap.Tour a0, android.view.View a1) {
        _init_$lambda$13((dev.togo.rider.offlinemap.Tour) a0, a1);
        return;
    }
    public static final class Companion {

        private Companion() {
        }

        public final List<Tour.Step> getSTEPS() {
            return Tour.access$getSTEPS$cp();
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
    public static final class Step {

        protected final String icon;
        protected final String title;
        protected final String text;
        protected final String target;
        protected final boolean menu;

        public Step(String icon, String title, String text, String target, boolean menu) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            this.icon = icon;
            this.title = title;
            this.text = text;
            this.target = target;
            this.menu = menu;
        }

        public final String getIcon() { return icon; }
        public final String component1() { return icon; }
        public final String getTitle() { return title; }
        public final String component2() { return title; }
        public final String getText() { return text; }
        public final String component3() { return text; }
        public final String getTarget() { return target; }
        public final String component4() { return target; }
        public final boolean getMenu() { return menu; }
        public final boolean component5() { return menu; }
        public final Tour.Step copy(String icon, String title, String text, String target, boolean menu) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Tour.Step(icon, title, text, target, menu);
        }

        public static Tour.Step copy$default(Tour.Step self, String icon, String title, String text, String target, boolean menu,
                int mask, Object marker) {
            if ((mask & 1) != 0) icon = self.icon;
            if ((mask & 2) != 0) title = self.title;
            if ((mask & 4) != 0) text = self.text;
            if ((mask & 8) != 0) target = self.target;
            if ((mask & 16) != 0) menu = self.menu;
            return self.copy(icon, title, text, target, menu);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof Tour.Step)) return false;
            Tour.Step o = (Tour.Step) other;
            if (!Intrinsics.areEqual(icon, o.icon)) return false;
            if (!Intrinsics.areEqual(title, o.title)) return false;
            if (!Intrinsics.areEqual(text, o.text)) return false;
            if (!Intrinsics.areEqual(target, o.target)) return false;
            if (menu != o.menu) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = icon.hashCode();
            result = result * 31 + title.hashCode();
            result = result * 31 + text.hashCode();
            result = result * 31 + (target != null ? target.hashCode() : 0);
            result = result * 31 + Boolean.hashCode(menu);
            return result;
        }

        @Override public String toString() {
            return "Step(icon=" + icon
                + ", title=" + title
                + ", text=" + text
                + ", target=" + target
                + ", menu=" + menu
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.Tour.Step
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Step(java.lang.String a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, boolean a4, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, a1, a2, (mask & 8) != 0 ? null : a3, (mask & 16) != 0 ? false : a4);
        }
    }
}
