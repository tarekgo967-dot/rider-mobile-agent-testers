package dev.togo.rider.source18419;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.Safe114;
import dev.togo.rider.offlinemap.Typefaces;
import kotlin.jvm.functions.Function0;

/**
 * 18447: نقل وحدة RatingPage كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس الحقول (column/onBack/onRetry) والنصوص والألوان والمقاسات وفروع setData حرفيًا بما فيها شرط بطاقة «كيف يُحسب التقييم» عندما يكون الوسيط الثالث null كما في smali (if-nez) بلا إصلاح، وheader/row/txt/card/addCard/dp وopen/close/setOnBack. لامبدا ExternalSyntheticLambda0 اتحذفت من smali لأن مرجعها الوحيد كان الجسم القديم والجسم الجديد فيه anonymous بنفس السلوك.
 * RatingPage في smali غلاف يرث RatingPageSource وبيحتفظ بالكونستركتور
 * بنفس التوقيع الأصلي.
 */
/* loaded from: classes.dex */
public class RatingPageSource extends FrameLayout {
    private final LinearLayout column;
    private Function0 onBack;
    private Function0 onRetry;

    public RatingPageSource(Context context) {
        super(context);
        setBackgroundColor(ProfilePage.Companion.getBG());
        setLayoutDirection(1);
        setVisibility(8);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.column = linearLayout;
        int dp = dp(16);
        linearLayout.setPadding(dp, 0, dp, dp(24));
        scrollView.addView(linearLayout);
        addView(scrollView);
        addView(header());
        Safe114.attach(this);
    }

    private final void addCard(LinearLayout linearLayout) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(8);
        this.column.addView(linearLayout, layoutParams);
    }

    private final LinearLayout card() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(ProfilePage.Companion.getFIELD_BG());
        linearLayout.setPadding(dp(14), 14, dp(14), 14);
        return linearLayout;
    }

    private final int dp(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    private final View header() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        dp(0);
        int dp = dp(12);
        int dp2 = dp(8);
        linearLayout.setPadding(dp, dp2, dp, dp2);
        TextView textView = new TextView(getContext());
        textView.setText("رجوع");
        textView.setTextColor(ProfilePage.Companion.getORANGE());
        textView.setTextSize(14.0f);
        textView.setTypeface(Typefaces.INSTANCE.medium());
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RatingPageSource.header$lambda$0(RatingPageSource.this, view);
            }
        });
        linearLayout.addView(textView);
        TextView textView2 = new TextView(getContext());
        textView2.setText("التقييم");
        textView2.setTextColor(ProfilePage.Companion.getINK());
        textView2.setTextSize(18.0f);
        textView2.setTypeface(Typefaces.INSTANCE.medium());
        textView2.setPadding(dp(16), 0, 0, 0);
        linearLayout.addView(textView2);
        return linearLayout;
    }

        static final void header$lambda$0(RatingPageSource ratingPage, View view) {
        Function0 function0 = ratingPage.onBack;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final View row(String str, String str2) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(0);
        linearLayout.addView(txt(14.0f, ProfilePage.Companion.getMUTED(), str));
        linearLayout.addView(txt(14.0f, ProfilePage.Companion.getINK(), str2));
        return linearLayout;
    }

    private final TextView txt(float f, int i, String str) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextSize(f);
        textView.setTextColor(i);
        textView.setTypeface(Typefaces.INSTANCE.regular());
        return textView;
    }

    public final void close() {
        setVisibility(8);
    }

    public final void open() {
        setVisibility(0);
    }

    public final void setData(String str, String str2, String str3, String str4, String str5, boolean z, String str6) {
        LinearLayout linearLayout = this.column;
        while (linearLayout.getChildCount() > 0) {
            linearLayout.removeViewAt(0);
        }
        LinearLayout card = card();
        if (str6 != null) {
            card.addView(txt(15.0f, ProfilePage.Companion.getDANGER(), str6));
            addCard(card);
            return;
        }
        if (z) {
            card.addView(txt(12.0f, ProfilePage.Companion.getMUTED(), "تقييم الأسبوع"));
            card.addView(txt(24.0f, ProfilePage.Companion.getINK(), str));
            addCard(card);
            LinearLayout card2 = card();
            card2.addView(txt(12.0f, ProfilePage.Companion.getMUTED(), "الأسبوع"));
            card2.addView(txt(14.0f, ProfilePage.Companion.getINK(), str2));
            addCard(card2);
        } else {
            card.addView(txt(12.0f, ProfilePage.Companion.getMUTED(), "التقييم"));
            card.addView(txt(20.0f, ProfilePage.Companion.getINK(), "يظهر بعد نهاية الأسبوع"));
            card.addView(txt(12.0f, ProfilePage.Companion.getMUTED(), "الأسبوع الحالي قياس فقط"));
            addCard(card);
        }
        if (str3 == null) {
            LinearLayout card3 = card();
            card3.addView(txt(12.0f, ProfilePage.Companion.getMUTED(), "كيف يُحسب التقييم"));
            card3.addView(row("بداية الشفت", str3));
            card3.addView(row("تنفيذ العمل المخطط", str4));
            card3.addView(row("دقة التسجيل", str5));
            card3.addView(txt(11.0f, ProfilePage.Companion.getMUTED(), "التقييم أسبوعي"));
            addCard(card3);
        }
    }

    public final void setOnBack(Function0 function0) {
        this.onBack = function0;
    }
}
