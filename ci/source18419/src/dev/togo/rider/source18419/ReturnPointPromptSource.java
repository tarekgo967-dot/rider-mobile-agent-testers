package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.Typefaces;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18447: نقل وحدة ReturnPointPrompt كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس density/onContinue/onGoNow والنصوص من ReturnPointObjectSource (TITLE/QUESTION/CONTINUE/GO_NOW) والألوان والمقاسات ولوجات RiderReturn (shown/answer=continue/answer=go-now) وshow/hide/dp/dpf/button بنفس التوقيعات؛ $r8$lambda فضلت في غلاف smali بتوقيعها لأن اسمها فيه شرطة وتفوّض لـbutton$lambda$10$lambda$9 هنا، و$4/$5 وExternalSyntheticLambda0 اتحذفت لأن مرجعها الوحيد كان الجسم القديم والجسم الجديد فيه anonymous بنفس السلوك.
 * ReturnPointPrompt في smali غلاف يرث ReturnPointPromptSource وبيحتفظ بالكونستركتور
 * بنفس التوقيع الأصلي.
 */
/* loaded from: classes.dex */
public class ReturnPointPromptSource extends FrameLayout {
    private final float density;
    private Function0 onContinue;
    private Function0 onGoNow;

        public ReturnPointPromptSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = getResources().getDisplayMetrics().density;
        setVisibility(8);
        setLayoutDirection(1);
        setBackgroundColor(-871225796);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dpf(16.0f));
        gradientDrawable.setColor(-1);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(18), dp(18), dp(18), dp(18));
        linearLayout.setLayoutDirection(1);
        TextView textView = new TextView(context);
        textView.setText(ReturnPointObjectSource.TITLE);
        textView.setTextSize(17.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(ProfilePage$Companion.getINK());
        textView.setGravity(5);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        textView2.setText(ReturnPointObjectSource.QUESTION);
        textView2.setTextSize(13.5f);
        textView2.setTypeface(Typefaces.INSTANCE.regular());
        textView2.setTextColor(ProfilePage$Companion.getMUTED());
        textView2.setGravity(5);
        textView2.setLineSpacing(dpf(4.0f), 1.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(8);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(textView2, layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        linearLayout2.addView(button(ReturnPointObjectSource.CONTINUE, false, new Function0() { // from class: dev.togo.rider.offlinemap.ReturnPointPrompt.4
            @Override
            public Unit invoke() {
                Log.i("RiderReturn", "ret-prompt answer=continue");
                ReturnPointPromptSource.this.hide();
                Function0 onContinue = ReturnPointPromptSource.this.getOnContinue();
                if (onContinue != null) {
                    onContinue.invoke();
                }
                return Unit.INSTANCE;
            }
        }), new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView button = button(ReturnPointObjectSource.GO_NOW, true, new Function0() { // from class: dev.togo.rider.offlinemap.ReturnPointPrompt.5
            @Override
            public Unit invoke() {
                Log.i("RiderReturn", "ret-prompt answer=go-now");
                ReturnPointPromptSource.this.hide();
                Function0 onGoNow = ReturnPointPromptSource.this.getOnGoNow();
                if (onGoNow != null) {
                    onGoNow.invoke();
                }
                return Unit.INSTANCE;
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginStart(dp(8));
        Unit unit2 = Unit.INSTANCE;
        linearLayout2.addView(button, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = dp(16);
        Unit unit3 = Unit.INSTANCE;
        linearLayout.addView(linearLayout2, layoutParams3);
        addView(linearLayout, new FrameLayout.LayoutParams(dp(320), -2, 17));
    }

    private final int dp(int value) {
        return (int) (value * this.density);
    }

    public final Function0 getOnContinue() {
        return this.onContinue;
    }

    public final void setOnContinue(Function0 function0) {
        this.onContinue = function0;
    }

    public final Function0 getOnGoNow() {
        return this.onGoNow;
    }

    public final void setOnGoNow(Function0 function0) {
        this.onGoNow = function0;
    }

    private final float dpf(float value) {
        return value * this.density;
    }

    private final TextView button(String text, boolean primary, final Function0 action) {
        TextView textView = new TextView(getContext());
        textView.setText(text);
        textView.setTextSize(15.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setGravity(17);
        textView.setTextColor(primary ? -1 : ProfilePage$Companion.getINK());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dpf(12.0f));
        gradientDrawable.setColor(primary ? ProfilePage$Companion.getORANGE() : ProfilePage$Companion.getFIELD_BG());
        textView.setBackground(gradientDrawable);
        textView.setPadding(0, dp(13), 0, dp(13));
        textView.setClickable(true);
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ReturnPointPromptSource.button$lambda$10$lambda$9(action, view);
            }
        });
        return textView;
    }

        public static final void button$lambda$10$lambda$9(Function0 action, View view) {
        Intrinsics.checkNotNullParameter(action, "$action");
        action.invoke();
    }

    public final void show() {
        setVisibility(0);
        Log.i("RiderReturn", "ret-prompt shown question=هل تتجه إلى نقطة الرجوع الآن أم تتابع إلى الطلب التالي؟");
    }

    public final void hide() {
        setVisibility(8);
    }
}
