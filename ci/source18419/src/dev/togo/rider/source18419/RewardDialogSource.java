package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.Typefaces;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/**
 * 18447: نقل وحدة RewardDialog كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس card/density/onAcknowledge/onDetails/open/tag=RiderReward والنصوص والألوان والمقاسات وmoney (قرش←جنيه، %.2f عند الكسر) وفروع show/dismiss ولوجات reward-open/ok/details/outside-tap/close. jadx سمّى isDialogOpen باسم getOpen وثابت 300 باسم MapLibreConstants.ANIMATION_DURATION فأُعيدا حرفيًا من smali. الـ$r8$lambda الثلاثة فضلت في غلاف smali بتوقيعاتها لأن أسماءها فيها شرطة وتفوّض للامبدات هنا (وُسّع وصولها private←public ووسيط this$0 نوعه RewardDialogSource لأن الحقول الخاصة لا تُنال عبر نوع الغلاف في Java)، ولامبدات ExternalSynthetic اتحذفت.
 * RewardDialog في smali غلاف يرث RewardDialogSource وبيحتفظ بالكونستركتور
 * بنفس التوقيع الأصلي.
 */
/* loaded from: classes.dex */
public class RewardDialogSource extends FrameLayout {
    private final LinearLayout card;
    private final float density;
    private Function0<Unit> onAcknowledge;
    private Function0<Unit> onDetails;
    private boolean open;
    private final String tag;

        public RewardDialogSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tag = "RiderReward";
        this.density = getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(context);
        this.card = linearLayout;
        setVisibility(8);
        setBackgroundColor(-871689696);
        setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RewardDialogSource._init_$lambda$0(RewardDialogSource.this, view);
            }
        });
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        linearLayout.setGravity(1);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setPadding(dp(20), dp(22), dp(20), dp(18));
        linearLayout.setClickable(true);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dp(300), -2);
        layoutParams.gravity = 17;
        Unit unit = Unit.INSTANCE;
        addView(linearLayout, layoutParams);
    }

    private final int dp(int v) {
        return (int) (v * this.density);
    }

    public final Function0<Unit> getOnAcknowledge() {
        return this.onAcknowledge;
    }

    public final void setOnAcknowledge(Function0<Unit> function0) {
        this.onAcknowledge = function0;
    }

    public final Function0<Unit> getOnDetails() {
        return this.onDetails;
    }

    public final void setOnDetails(Function0<Unit> function0) {
        this.onDetails = function0;
    }

        public public static final void _init_$lambda$0(RewardDialogSource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.Log2("reward-outside-tap");
        this$0.dismiss(false);
    }

    private final int Log2(String m) {
        return Log.i(this.tag, m);
    }

        public final boolean isDialogOpen() {
        return this.open;
    }

    private final String money(Long minor) {
        if (minor == null) {
            return "";
        }
        double longValue = minor.longValue() / 100.0d;
        if (minor.longValue() % 100 == 0) {
            return ((int) longValue) + " جنيه";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(longValue)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format + " جنيه";
    }

    public final void show(NotificationCenter.Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.card.removeAllViews();
        LinearLayout linearLayout = this.card;
        TextView textView = new TextView(getContext());
        textView.setText("★");
        textView.setTextSize(44.0f);
        textView.setTextColor(-890341);
        textView.setGravity(17);
        linearLayout.addView(textView);
        LinearLayout linearLayout2 = this.card;
        TextView textView2 = new TextView(getContext());
        textView2.setText("مبروك!");
        textView2.setTextSize(22.0f);
        textView2.setTypeface(Typefaces.INSTANCE.bold());
        textView2.setTextColor(ProfilePage.Companion.getINK());
        textView2.setGravity(17);
        textView2.setPadding(0, dp(6), 0, 0);
        linearLayout2.addView(textView2);
        LinearLayout linearLayout3 = this.card;
        TextView textView3 = new TextView(getContext());
        textView3.setText("حصلت على حافز من الإدارة");
        textView3.setTextSize(15.0f);
        textView3.setTextColor(ProfilePage.Companion.getMUTED());
        textView3.setGravity(17);
        textView3.setPadding(0, dp(4), 0, 0);
        linearLayout3.addView(textView3);
        String money = money(item.getAmountMinor());
        if (money.length() <= 0) {
            money = null;
        }
        if (money != null) {
            LinearLayout linearLayout4 = this.card;
            TextView textView4 = new TextView(getContext());
            textView4.setText(money);
            textView4.setTextSize(26.0f);
            textView4.setTypeface(Typefaces.INSTANCE.bold());
            textView4.setTextColor(-890341);
            textView4.setGravity(17);
            textView4.setPadding(0, dp(10), 0, 0);
            linearLayout4.addView(textView4);
        }
        LinearLayout linearLayout5 = this.card;
        TextView textView5 = new TextView(getContext());
        textView5.setText("أُضيف إلى رصيدك في المحفظة");
        textView5.setTextSize(13.0f);
        textView5.setTextColor(ProfilePage.Companion.getMUTED());
        textView5.setGravity(17);
        textView5.setPadding(0, dp(4), 0, dp(12));
        linearLayout5.addView(textView5);
        LinearLayout linearLayout6 = this.card;
        TextView textView6 = new TextView(getContext());
        textView6.setText("حسنًا، شكرًا");
        textView6.setTextSize(15.0f);
        textView6.setTypeface(Typefaces.INSTANCE.bold());
        textView6.setTextColor(-1);
        textView6.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(14));
        gradientDrawable.setColor(-890341);
        textView6.setBackground(gradientDrawable);
        textView6.setPadding(dp(12), dp(12), dp(12), dp(12));
        textView6.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        textView6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RewardDialogSource.show$lambda$11$lambda$10(RewardDialogSource.this, view);
            }
        });
        linearLayout6.addView(textView6);
        LinearLayout linearLayout7 = this.card;
        TextView textView7 = new TextView(getContext());
        textView7.setText("التفاصيل");
        textView7.setTextSize(14.0f);
        textView7.setTextColor(ProfilePage.Companion.getMUTED());
        textView7.setGravity(17);
        textView7.setPadding(dp(12), dp(10), dp(12), dp(6));
        textView7.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        textView7.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RewardDialogSource.show$lambda$13$lambda$12(RewardDialogSource.this, view);
            }
        });
        linearLayout7.addView(textView7);
        this.open = true;
        setVisibility(0);
        String id = item.getId();
        Long amountMinor = item.getAmountMinor();
        Log2("reward-open id=" + id + " amount=" + (amountMinor != null ? amountMinor.longValue() : -1L));
    }

        public public static final void show$lambda$11$lambda$10(RewardDialogSource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.Log2("reward-ok one-tap");
        this$0.dismiss(true);
    }

        public public static final void show$lambda$13$lambda$12(RewardDialogSource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.Log2("reward-details one-tap");
        this$0.dismiss(false);
        Function0<Unit> function0 = this$0.onDetails;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void dismiss(boolean acknowledge) {
        Function0<Unit> function0;
        if (this.open) {
            this.open = false;
            setVisibility(8);
            if (acknowledge && (function0 = this.onAcknowledge) != null) {
                function0.invoke();
            }
            Log2("reward-close ack=" + acknowledge);
        }
    }
}
