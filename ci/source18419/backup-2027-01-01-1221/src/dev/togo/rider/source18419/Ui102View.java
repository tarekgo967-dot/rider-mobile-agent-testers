package dev.togo.rider.source18419;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

/**
 * 18424: نقل وحدة Ui102 كلها تقريبًا من smali (classes2) إلى سورس Java
 * مترجم: bg/bgStroke/dp/lp/toast/tv وبناء بطاقة sheet كاملة بمستمع
 * أزرارها. تكافؤ سطر بسطر مع أجسام smali المحذوفة، صفر تغيير مرئي
 * مقصود؛ بطاقة الدعم في قالبنا الخاص زي ما هي، لا AlertDialog.
 * غلافات smali بتمرر Typefaces.bold() وسيطًا أخيرًا لأن Typefaces
 * كلاس تطبيق مش في android.jar، وباقي الوسائط بنفس الترتيب والقيم.
 */
public final class Ui102View {
    private Ui102View() {}

    // أعلام sheet كما في smali حرفيًا
    public static final int FLAG_ROW_BUTTONS = 0x1;
    public static final int FLAG_NO_TOUCH_OUTSIDE = 0x2;
    public static final int FLAG_KEEP_OPEN = 0x4;
    public static final int FLAG_NO_SAVING_TEXT = 0x8;
    public static final int FLAG_COMPACT = 0x10;

    public static int padTopDp(int flags) { return (flags & FLAG_COMPACT) != 0 ? 18 : 20; }
    public static int padBottomDp(int flags) { return (flags & FLAG_COMPACT) != 0 ? 22 : 16; }
    public static int cornerDp(int flags) { return (flags & FLAG_COMPACT) != 0 ? 20 : 24; }
    public static float titleSp(int flags) { return (flags & FLAG_COMPACT) != 0 ? 18f : 22f; }
    public static int titleColor(int flags) {
        return (flags & FLAG_COMPACT) != 0 ? -0x46e3e4 : -0xeee7d9;
    }
    public static float dimAmount(int flags) { return (flags & FLAG_COMPACT) != 0 ? 0.8f : 0.67f; }
    public static boolean canceledOnTouchOutside(int flags) {
        return (flags & FLAG_NO_TOUCH_OUTSIDE) == 0;
    }
    public static boolean keepOpen(int flags) { return (flags & FLAG_KEEP_OPEN) != 0; }

    /** نفس Ui102.dp في smali. */
    public static int dp(Context context, int value) {
        return UiButtonView.dpPx(
            context.getResources().getDisplayMetrics().density, value);
    }

    /** نفس Ui102.bg في smali. */
    public static GradientDrawable bg(Context context, int color, int cornerDp) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(0);
        drawable.setColor(color);
        drawable.setCornerRadius((float) dp(context, cornerDp));
        return drawable;
    }

    /** نفس Ui102.bgStroke في smali: bg ثم setStroke(dp(widthDp), color). */
    public static GradientDrawable bgStroke(Context context, int color, int cornerDp,
                                            int strokeColor, int strokeWidthDp) {
        GradientDrawable drawable = bg(context, color, cornerDp);
        drawable.setStroke(dp(context, strokeWidthDp), strokeColor);
        return drawable;
    }

    /** نفس Ui102.lp في smali. */
    public static LinearLayout.LayoutParams lp(int width, int height) {
        return new LinearLayout.LayoutParams(width, height);
    }

    /** نفس Ui102.toast في smali. */
    public static void toast(Context context, String text) {
        Toast.makeText(context, text, 0).show();
    }

    /** نفس Ui102.tv في smali: خط bold بس لو bold=true، جاذبية 0x800003. */
    public static TextView tv(Context context, String text, float textSp,
                              int textColor, boolean bold, Typeface boldTypeface) {
        TextView view = new TextView(context);
        view.setText(text);
        view.setTextSize(textSp);
        view.setTextColor(textColor);
        if (bold) view.setTypeface(boldTypeface);
        view.setGravity(0x800003);
        return view;
    }

    /** منطق Ui102.onCancel في smali. */
    public static void handleCancel(DialogInterface.OnClickListener cancelL,
                                    DialogInterface dialog) {
        if (cancelL != null) cancelL.onClick(dialog, -2);
    }

    /** منطق Ui102.onClick في smali: action=1 تأكيد، غيره إلغاء. */
    public static void handleClick(int action, int flags, TextView btn,
                                   DialogInterface.OnClickListener okL,
                                   DialogInterface.OnClickListener cancelL,
                                   Dialog dlg, boolean keepOpen) {
        if (action == 1) {
            if ((flags & FLAG_NO_SAVING_TEXT) == 0 && btn != null) {
                btn.setText("جاري التسجيل…");
                btn.setEnabled(false);
            }
            if (okL != null) okL.onClick(dlg, -1);
            if (!keepOpen && dlg != null) dlg.dismiss();
        } else {
            if (cancelL != null) cancelL.onClick(dlg, -2);
            if (dlg != null) dlg.dismiss();
        }
    }

    /** بديل نسخ Ui102 المستمعة في sheet: نفس الحقول والسلوك. */
    static final class Listener implements View.OnClickListener,
            DialogInterface.OnCancelListener {
        final int action;
        Dialog dlg;
        TextView btn;
        DialogInterface.OnClickListener okL;
        DialogInterface.OnClickListener cancelL;
        int flags;
        boolean keepOpen;

        Listener(int action) { this.action = action; }

        @Override public void onClick(View view) {
            handleClick(action, flags, btn, okL, cancelL, dlg, keepOpen);
        }

        @Override public void onCancel(DialogInterface dialog) {
            handleCancel(cancelL, dialog);
        }
    }

    /**
     * نفس Ui102.sheet في smali: بطاقة سفلية بيضاء بزوايا علوية مدوّرة،
     * عنوان اختياري، محتوى في ScrollView، زرا تأكيد/إلغاء صفًا أو
     * عمودًا حسب FLAG_ROW_BUTTONS، تعتيم، وانزلاق صاعد 500ms.
     */
    public static Dialog sheet(Context context, String title, View content,
                               String okText,
                               DialogInterface.OnClickListener okL,
                               String cancelText,
                               DialogInterface.OnClickListener cancelL,
                               int okColor, int flags, Typeface boldTypeface) {
        Dialog dlg = new Dialog(context);
        dlg.requestWindowFeature(1);
        LinearLayout root = new LinearLayout(context);
        root.setOrientation(1);
        root.setLayoutDirection(1);
        int padH = dp(context, 16);
        int padTop = dp(context, padTopDp(flags));
        Resources resources = context.getResources();
        int navId = resources.getIdentifier(
            "navigation_bar_height", "dimen", "android");
        int nav = 0;
        if (navId > 0) nav = resources.getDimensionPixelSize(navId);
        int padBottom = (flags & FLAG_COMPACT) != 0
            ? dp(context, padBottomDp(flags)) + nav : padH + nav;
        root.setPadding(padH, padTop, padH, padBottom);
        GradientDrawable background = new GradientDrawable();
        background.setShape(0);
        background.setColor(-1);
        float radius = (float) dp(context, cornerDp(flags));
        float[] radii = new float[8];
        radii[0] = radius;
        radii[1] = radius;
        radii[2] = radius;
        radii[3] = radius;
        background.setCornerRadii(radii);
        root.setBackground(background);
        if (title != null) {
            TextView titleView = tv(context, title, titleSp(flags),
                titleColor(flags), true, boldTypeface);
            LinearLayout.LayoutParams titleLp = lp(-1, -2);
            titleLp.bottomMargin = dp(context, 6);
            root.addView(titleView, titleLp);
        }
        if (content != null) {
            ScrollView scroll = new ScrollView(context);
            scroll.addView(content);
            root.addView(scroll, lp(-1, -2));
        }
        if ((flags & FLAG_ROW_BUTTONS) != 0) {
            LinearLayout row = new LinearLayout(context);
            row.setOrientation(0);
            row.setLayoutDirection(1);
            LinearLayout.LayoutParams rowLp = lp(-1, -2);
            rowLp.topMargin = dp(context, 14);
            root.addView(row, rowLp);
            if (cancelText != null) {
                TextView cancelBtn = UiButtonView.button(context, cancelText,
                    -0x110e11, -0xeee7d9, 48, 8, 16f, boldTypeface);
                Listener listener = new Listener(2);
                listener.dlg = dlg;
                listener.cancelL = cancelL;
                cancelBtn.setOnClickListener(listener);
                LinearLayout.LayoutParams cancelLp = lp(0, -2);
                cancelLp.weight = 1.0f;
                cancelLp.leftMargin = dp(context, 8);
                row.addView(cancelBtn, cancelLp);
            }
            if (okText != null) {
                TextView okBtn = UiButtonView.button(context, okText,
                    okColor, -1, 48, 8, 16f, boldTypeface);
                Listener listener = new Listener(1);
                listener.dlg = dlg;
                listener.okL = okL;
                listener.btn = okBtn;
                listener.flags = flags;
                listener.keepOpen = keepOpen(flags);
                okBtn.setOnClickListener(listener);
                LinearLayout.LayoutParams okLp = lp(0, -2);
                okLp.weight = 1.0f;
                row.addView(okBtn, okLp);
            }
        } else {
            if (okText != null) {
                TextView okBtn = UiButtonView.button(context, okText,
                    okColor, -1, 52, 16, 17f, boldTypeface);
                Listener listener = new Listener(1);
                listener.dlg = dlg;
                listener.okL = okL;
                listener.btn = okBtn;
                listener.flags = flags;
                listener.keepOpen = keepOpen(flags);
                okBtn.setOnClickListener(listener);
                LinearLayout.LayoutParams okLp = lp(-1, -2);
                okLp.topMargin = dp(context, 14);
                root.addView(okBtn, okLp);
            }
            if (cancelText != null) {
                TextView cancelBtn = UiButtonView.button(context, cancelText,
                    -0x110e11, -0xeee7d9, 52, 14, 17f, boldTypeface);
                Listener listener = new Listener(2);
                listener.dlg = dlg;
                listener.cancelL = cancelL;
                cancelBtn.setOnClickListener(listener);
                LinearLayout.LayoutParams cancelLp = lp(-1, -2);
                cancelLp.topMargin = dp(context, 8);
                root.addView(cancelBtn, cancelLp);
            }
        }
        dlg.setContentView(root);
        Listener cancelListener = new Listener(3);
        cancelListener.cancelL = cancelL;
        dlg.setOnCancelListener(cancelListener);
        dlg.setCanceledOnTouchOutside(canceledOnTouchOutside(flags));
        Window window = dlg.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(0x50);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(dimAmount(flags));
        }
        dlg.show();
        root.setTranslationY(
            context.getResources().getDisplayMetrics().heightPixels / 2.0f);
        root.animate().translationY(0f).setDuration(500)
            .setInterpolator(new DecelerateInterpolator());
        return dlg;
    }
}
