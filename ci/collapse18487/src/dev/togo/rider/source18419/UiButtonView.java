package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;

/**
 * 18423: نقل رسم زر Ui102.button من smali (classes2) إلى سورس Java مترجم.
 * تكافؤ سطر بسطر مع جسم smali المحذوف، صفر تغيير مرئي مقصود:
 * TextView جديد، نص، حجم خط sp، لون نص، خط bold (يمرره غلاف smali من
 * Typefaces.INSTANCE.bold() كما كان)، جاذبية 0x11 (CENTER)، خلفية
 * GradientDrawable شكل 0 (RECTANGLE) بلون الخلفية وزاوية dp(cornerDp)،
 * أقل ارتفاع dp(minHeightDp)، حشوة أفقية dp(16) وصفر رأسيًا،
 * clickable وfocusable. ترتيب الوسائط نفس ترتيب Ui102.button الأصلي
 * (context, text, bgColor, textColor, minHeightDp, cornerDp, textSp)
 * والخط وسيط أخير لأن Typefaces كلاس تطبيق لا يوجد في android.jar.
 */
public final class UiButtonView {
    private UiButtonView() {}

    /** 0x11 في smali: Gravity.CENTER. */
    public static final int GRAVITY_CENTER = 0x11;
    /** الحشوة الأفقية الثابتة في smali: dp(16) يمينًا ويسارًا. */
    public static final int HORIZONTAL_PADDING_DP = 16;
    /** شكل الخلفية في smali: setShape(0) أي GradientDrawable.RECTANGLE. */
    public static final int BACKGROUND_SHAPE = 0;

    /** نفس Ui102.dp في smali: (int)(value * density + 0.5f). */
    public static int dpPx(float density, int value) {
        return (int) (value * density + 0.5f);
    }

    private static int dp(Context context, int value) {
        return dpPx(context.getResources().getDisplayMetrics().density, value);
    }

    /** نفس Ui102.bg في smali كما كان يستخدمه الزر. */
    private static GradientDrawable bg(Context context, int color, int cornerDp) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(BACKGROUND_SHAPE);
        drawable.setColor(color);
        drawable.setCornerRadius((float) dp(context, cornerDp));
        return drawable;
    }

    public static TextView button(Context context, String text, int bgColor,
                                  int textColor, int minHeightDp, int cornerDp,
                                  float textSp, Typeface boldTypeface) {
        TextView view = new TextView(context);
        view.setText(text);
        view.setTextSize(textSp);
        view.setTextColor(textColor);
        view.setTypeface(boldTypeface);
        view.setGravity(GRAVITY_CENTER);
        view.setBackground(bg(context, bgColor, cornerDp));
        view.setMinHeight(dp(context, minHeightDp));
        int padding = dp(context, HORIZONTAL_PADDING_DP);
        view.setPadding(padding, 0, padding, 0);
        view.setClickable(true);
        view.setFocusable(true);
        return view;
    }
}
