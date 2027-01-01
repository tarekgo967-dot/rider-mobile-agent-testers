package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.ShiftSheetView;
import dev.togo.rider.offlinemap.Typefaces;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18448: نقل وحدة ShiftSheetView كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس الحقول (CTA/INK/MUT/NAVY/RED وappointment/clock/heading/status/startButton وdensity وphase وsidePad/bottomPad) والنصوص والألوان والمقاسات وrender/tick/hide/specHeight/applyInsets/dp وget/setOnStartWorkClick بنفس التوقيعات؛ الوارد من HomeOverlay وMapSheet بتوقيعات حرفية. jadx سمّى ثابت MUT باسم ProfileView.MUTED فأُعيد حرفيًا (-10193781) من smali. Model فضلت غلاف سورس 18440 وPhase enum اتنقلت سورس بنفس الاسم الكامل ShiftSheetView$Phase (في stub ShiftSheetView وتُdex صراحة)؛ الـ$r8$lambda الاثنتان فضلتا في غلاف smali بتوقيعاتهما لأن أسماءهما فيها شرطة وتفوّضان للامبدات هنا (وصولها public ووسيط this$0 نوعه ShiftSheetViewSource)، ولامبدات ExternalSynthetic اتحذفت لأن مرجعها الوحيد كان الجسم القديم.
 * ShiftSheetView في smali غلاف يرث ShiftSheetViewSource وبيحتفظ بالكونستركتور
 * بنفس التوقيع الأصلي.
 */
/* loaded from: classes.dex */
public class ShiftSheetViewSource extends LinearLayout {
    private final int CTA;
    private final int INK;
    private final int MUT;
    private final int NAVY;
    private final int RED;
    private final TextView appointmentView;
    private int bottomPad;
    private final SimpleDateFormat clockFormat;
    private final TextView clockView;
    private final float density;
    private final TextView heading;
    private Function0 onStartWorkClick;
    private ShiftSheetView.Phase phase;
    private int sidePad;
    private final TextView startButton;
    private final TextView statusView;

            public ShiftSheetViewSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = getResources().getDisplayMetrics().density;
        this.INK = -15656921;
        this.NAVY = -15783614;
        this.MUT = -10193781;
        this.RED = -5366756;
        this.CTA = -890341;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("h:mm a", Locale.forLanguageTag("ar-EG-u-nu-latn"));
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Africa/Cairo"));
        this.clockFormat = simpleDateFormat;
        TextView textView = new TextView(context);
        textView.setText("المناوبة اليوم");
        textView.setTextSize(20.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(-15656921);
        textView.setGravity(5);
        textView.setTextDirection(4);
        textView.setIncludeFontPadding(false);
        this.heading = textView;
        TextView textView2 = new TextView(context);
        textView2.setTextSize(15.0f);
        textView2.setTypeface(Typefaces.INSTANCE.semiBold());
        textView2.setTextColor(-15783614);
        textView2.setGravity(5);
        textView2.setTextDirection(4);
        textView2.setIncludeFontPadding(false);
        this.statusView = textView2;
        TextView textView3 = new TextView(context);
        textView3.setTextSize(15.0f);
        textView3.setTypeface(Typefaces.INSTANCE.semiBold());
        textView3.setTextColor(-15783614);
        textView3.setGravity(3);
        textView3.setTextDirection(3);
        textView3.setIncludeFontPadding(false);
        this.clockView = textView3;
        TextView textView4 = new TextView(context);
        textView4.setTextSize(13.0f);
        textView4.setTypeface(Typefaces.INSTANCE.regular());
        textView4.setTextColor(-10193781);
        textView4.setGravity(5);
        textView4.setTextDirection(4);
        textView4.setIncludeFontPadding(false);
        this.appointmentView = textView4;
        TextView textView5 = new TextView(context);
        textView5.setText("ابدأ العمل");
        textView5.setTextSize(15.0f);
        textView5.setTypeface(Typefaces.INSTANCE.semiBold());
        textView5.setTextColor(-1);
        textView5.setGravity(17);
        textView5.setTextDirection(4);
        textView5.setIncludeFontPadding(false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(12.0f));
        gradientDrawable.setColor(-890341);
        textView5.setBackground(gradientDrawable);
        textView5.setClickable(true);
        textView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ShiftSheetViewSource.startButton$lambda$7$lambda$6(ShiftSheetViewSource.this, view);
            }
        });
        this.startButton = textView5;
        this.phase = ShiftSheetView.Phase.BEFORE;
        setOrientation(1);
        setLayoutDirection(1);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadii(new float[]{dp(13.0f), dp(13.0f), dp(13.0f), dp(13.0f), 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable2.setColor(-1);
        setBackground(gradientDrawable2);
        setElevation(dp(8.0f));
        setClipToPadding(false);
        this.sidePad = dp(16.0f);
        this.bottomPad = dp(35.0f);
        setPadding(this.sidePad, dp(32.0f), this.sidePad, this.bottomPad);
        addView(textView, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        linearLayout.setGravity(16);
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textView3, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(20.0f);
        Unit unit = Unit.INSTANCE;
        addView(linearLayout, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(8.0f);
        Unit unit2 = Unit.INSTANCE;
        addView(textView4, layoutParams2);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, dp(19.5f));
        layoutParams3.topMargin = dp(20.0f);
        Unit unit3 = Unit.INSTANCE;
        addView(view, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, dp(54.0f));
        layoutParams4.topMargin = dp(16.0f);
        Unit unit4 = Unit.INSTANCE;
        addView(textView5, layoutParams4);
        setVisibility(8);
        setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @Override
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                WindowInsets _init_$lambda$14;
                _init_$lambda$14 = ShiftSheetViewSource._init_$lambda$14(ShiftSheetViewSource.this, view2, windowInsets);
                return _init_$lambda$14;
            }
        });
    }

                private final int dp(float v) {
        return (int) ((v * this.density) + 0.5f);
    }

    public final Function0 getOnStartWorkClick() {
        return this.onStartWorkClick;
    }

    public final void setOnStartWorkClick(Function0 function0) {
        this.onStartWorkClick = function0;
    }

        public public static final void startButton$lambda$7$lambda$6(ShiftSheetViewSource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onStartWorkClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

        public public static final WindowInsets _init_$lambda$14(ShiftSheetViewSource this$0, View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        this$0.applyInsets(insets);
        return insets;
    }

    private final void applyInsets(WindowInsets insets) {
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        Insets insets2 = insets.getInsets(WindowInsets.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        Insets insets3 = insets.getInsets(WindowInsets.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
        int max = Math.max(insets2.top, insets3.top);
        int max2 = Math.max(insets2.bottom, insets3.bottom);
        this.sidePad = Math.max(dp(16.0f), Math.max(Math.max(insets2.left, insets3.left), Math.max(insets2.right, insets3.right)));
        this.bottomPad = Math.max(dp(35.0f), max2 + dp(16.0f));
        setPadding(this.sidePad, max + dp(32.0f), this.sidePad, this.bottomPad);
        requestLayout();
    }

    public final void render(ShiftSheetView.Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.phase = model.getPhase();
        this.statusView.setText(model.getStatus());
        this.statusView.setTextColor(model.getPhase() == ShiftSheetView.Phase.LATE ? this.RED : this.NAVY);
        this.appointmentView.setText(model.getAppointment());
        this.startButton.setVisibility(model.getPhase() == ShiftSheetView.Phase.RUNNING ? 8 : 0);
        tick();
        setVisibility(0);
    }

    public final void tick() {
        this.clockView.setText(this.clockFormat.format(new Date()));
    }

    public final void hide() {
        setVisibility(8);
    }

    public final int specHeight() {
        int dp = dp(32.0f) + dp(26.0f) + dp(20.0f) + dp(21.0f) + dp(8.0f) + dp(19.5f) + dp(20.0f) + dp(19.5f);
        if (this.phase != ShiftSheetView.Phase.RUNNING) {
            dp = dp + dp(16.0f) + dp(54.0f);
        }
        return dp + this.bottomPad;
    }
}
