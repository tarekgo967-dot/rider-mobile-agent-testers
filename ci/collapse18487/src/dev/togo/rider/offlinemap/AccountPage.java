package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.source18419.*;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class AccountPage extends FrameLayout {

    private static final int BG = Color.rgb(242, 245, 248);
    private static final int CHIP = Color.rgb(242, 245, 248);
    private static final int INK = Color.rgb(16, 23, 34);
    private static final int MUT = Color.rgb(89, 101, 119);
    private static final int ORANGE = Color.rgb(242, 106, 27);

    private final LinearLayout column;
    private final float density;
    private View headerView;
    private int insetBottom;
    private int insetTop;
    private final String[] months;
    private Function0 onBack;
    private Function0 onRetry;
    private boolean open;
    private String riderName;

    public AccountPage(Context context) {
        super(context);
        if (context == null) throw new NullPointerException("context");
        density = getResources().getDisplayMetrics().density;
        column = new LinearLayout(context);
        riderName = "";
        months = new String[] {"يناير", "فبراير", "مارس", "أبريل", "مايو",
            "يونيو", "يوليو", "أغسطس", "سبتمبر", "أكتوبر", "نوفمبر",
            "ديسمبر"};
        setBackgroundColor(BG);
        setVisibility(8);
        LinearLayout root = new LinearLayout(context);
        root.setOrientation(1);
        root.setBackgroundColor(BG);
        headerView = header();
        root.addView(headerView,
            new LinearLayout.LayoutParams(-1, dp(64)));
        ScrollView scroll = new ScrollView(context);
        scroll.setFillViewport(true);
        column.setOrientation(1);
        column.setPadding(dp(16), dp(0), dp(16), dp(26));
        scroll.addView(column, new FrameLayout.LayoutParams(-1, -2));
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        addView(root, new FrameLayout.LayoutParams(-1, -1));
    }

    private void applyInsetsNow() {
        if (Build.VERSION.SDK_INT < 30) return;
        WindowInsets insets = getRootWindowInsets();
        if (insets != null) {
            Insets bars = insets.getInsets(
                WindowInsets.Type.systemBars()
                    | WindowInsets.Type.displayCutout());
            if (bars != null) {
                insetTop = bars.top;
                insetBottom = bars.bottom;
                if (headerView != null) {
                    ViewGroup.LayoutParams raw =
                        headerView.getLayoutParams();
                    if (raw == null) throw new NullPointerException(
                        "null cannot be cast to non-null type "
                            + "android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams lp =
                        (LinearLayout.LayoutParams) raw;
                    lp.height = dp(64) + insetTop;
                    headerView.setLayoutParams(lp);
                    headerView.setPadding(0, insetTop, 0, 0);
                }
                column.setPadding(dp(16), dp(0), dp(16),
                                  dp(26) + insetBottom);
            }
        }
    }

    private GradientDrawable block(int color, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(0);
        drawable.setCornerRadius((float) dp(radius));
        drawable.setColor(color);
        return drawable;
    }

    private View card(String[][] rows) {
        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        box.setBackground(block(-1, 18));
        box.setPadding(dp(11), dp(10), dp(11), dp(10));
        LinearLayout.LayoutParams boxLp =
            new LinearLayout.LayoutParams(-1, -2);
        boxLp.bottomMargin = dp(12);
        box.setLayoutParams(boxLp);
        for (String[] row : rows) {
            LinearLayout chip = new LinearLayout(box.getContext());
            chip.setOrientation(0);
            chip.setLayoutDirection(1);
            chip.setGravity(0x10);
            chip.setBackground(block(CHIP, 11));
            chip.setPadding(dp(11), dp(9), dp(11), dp(9));
            LinearLayout.LayoutParams chipLp =
                new LinearLayout.LayoutParams(-1, -2);
            chipLp.bottomMargin = dp(6);
            chip.setLayoutParams(chipLp);
            chip.addView(txt(11.5f, INK, row[0], true),
                new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView value = txt(12.5f, INK, row[1], true);
            value.setTextDirection(3);
            chip.addView(value);
            box.addView(chip);
        }
        return box;
    }

    private int dp(int value) {
        return (int) (value * density);
    }

    private View header() {
        FrameLayout frame = new FrameLayout(getContext());
        frame.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(64)));
        frame.setBackgroundColor(-1);
        TextView refresh = new TextView(frame.getContext());
        refresh.setText("↻");
        refresh.setTextSize(20.0f);
        refresh.setTextColor(INK);
        refresh.setGravity(0x11);
        GradientDrawable oval = new GradientDrawable();
        oval.setShape(1);
        oval.setColor(-1);
        oval.setStroke(dp(1), -0x1c1711);
        refresh.setBackground(oval);
        refresh.setElevation((float) dp(3));
        refresh.setClickable(true);
        refresh.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Log.i("rider-account", "account-refresh tap");
                if (onRetry != null) onRetry.invoke();
            }
        });
        FrameLayout.LayoutParams refreshLp =
            new FrameLayout.LayoutParams(dp(44), dp(44));
        refreshLp.gravity = 0x13;
        refreshLp.leftMargin = dp(12);
        frame.addView(refresh, refreshLp);
        ImageView back = new ImageView(frame.getContext());
        back.setImageResource(R.drawable.ic_chevron_right);
        back.setColorFilter(INK);
        back.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        back.setClickable(true);
        back.setContentDescription("رجوع");
        back.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Log.i("rider-account", "account-back tap");
                if (onBack != null) onBack.invoke();
            }
        });
        FrameLayout.LayoutParams backLp =
            new FrameLayout.LayoutParams(dp(38), dp(44));
        backLp.gravity = 0x15;
        backLp.rightMargin = dp(6);
        frame.addView(back, backLp);
        return frame;
    }

    private View hero(WalletPage.Summary summary, boolean failed) {
        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        box.setBackground(block(-1, 14));
        box.setPadding(dp(16), dp(16), dp(16), dp(14));
        LinearLayout.LayoutParams boxLp =
            new LinearLayout.LayoutParams(-1, -2);
        boxLp.topMargin = dp(10);
        boxLp.bottomMargin = dp(12);
        box.setLayoutParams(boxLp);
        String payMode = summary != null ? summary.getPayMode() : null;
        String suffix;
        if ("per_order".equals(payMode)) suffix = " · بالطلب";
        else if ("monthly".equals(payMode)) suffix = " · شهري";
        else suffix = "";
        String title = failed ? "حسابي" : riderName + suffix;
        TextView titleView = txt(11.5f, MUT, title, true);
        titleView.setGravity(5);
        box.addView(titleView);
        Long value = failed ? null : heroValue(summary);
        String valueText;
        if (failed) valueText = "—";
        else if (value == null) valueText = "غير متاح";
        else if (value.longValue() < 0L) {
            valueText = "عليك مبلغ "
                + money(Long.valueOf(-value.longValue()));
        } else valueText = money(value);
        TextView valueView = txt(31.0f, INK, valueText, true);
        valueView.setGravity(5);
        valueView.setTextDirection(3);
        valueView.setPadding(0, dp(8), 0, dp(2));
        box.addView(valueView);
        if (failed) {
            TextView fail = txt(11.0f, INK, "تعذّر التحميل", true);
            fail.setGravity(5);
            box.addView(fail);
            return box;
        }
        String month = monthText(summary);
        String monthSuffix = month.length() == 0 ? "" : " · " + month;
        TextView remain = txt(11.0f, INK,
            "المتبقي للصرف" + monthSuffix, true);
        remain.setGravity(5);
        box.addView(remain);
        String range = rangeText(summary);
        if (range.length() > 0) {
            TextView rangeView = txt(9.5f, INK, range, false);
            rangeView.setGravity(5);
            rangeView.setAlpha(0.6f);
            rangeView.setPadding(0, dp(6), 0, 0);
            box.addView(rangeView);
        }
        return box;
    }

    private Long heroValue(WalletPage.Summary summary) {
        if (summary == null) return null;
        if (summary.getClosing() != null) return summary.getClosing();
        if (summary.getOpening() != null
                && summary.getTotalDue() != null) {
            return Long.valueOf(summary.getOpening().longValue()
                + summary.getTotalDue().longValue());
        }
        return summary.getPayable();
    }

    private String money(Long minor) {
        if (minor == null) return "غير متاح";
        String sign = minor.longValue() < 0L ? "−" : "";
        long abs = Math.abs(minor.longValue());
        String formatted = String.format(Locale.US, "%,d.%02d",
            Long.valueOf(abs / 100L), Long.valueOf(abs % 100L));
        if (formatted == null) throw new NullPointerException("format(...)");
        return sign + formatted + " ج.م";
    }

    private String monthText(WalletPage.Summary summary) {
        String from = summary != null ? summary.getFrom() : null;
        if (from == null) from = "";
        if (from.length() < 7) return "";
        Integer month;
        try {
            month = Integer.valueOf(from.substring(5, 7));
        } catch (NumberFormatException e) {
            month = null;
        }
        if (month == null) return "";
        int index = month.intValue() - 1;
        if (index < 0) index = 0;
        if (index > 11) index = 11;
        return "شهر " + months[index] + " " + from.substring(0, 4);
    }

    private String rangeText(WalletPage.Summary summary) {
        String from = summary != null ? summary.getFrom() : null;
        if (from == null) from = "";
        if (from.length() < 10) return "";
        String to = null;
        if (summary != null && summary.getTo() != null
                && summary.getTo().length() >= 10) {
            to = summary.getTo();
        }
        if (to == null) to = from;
        return rangePart(from) + " ← " + rangePart(to);
    }

    private static String rangePart(String date) {
        return date.substring(8, 10) + "/" + date.substring(5, 7)
            + "/" + date.substring(0, 4);
    }

    private View retryButton() {
        TextView view = txt(12.5f, -1, "إعادة المحاولة", true);
        view.setGravity(0x11);
        view.setBackground(block(ORANGE, 12));
        view.setClickable(true);
        view.setPadding(dp(22), dp(12), dp(22), dp(12));
        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-2, dp(42));
        lp.gravity = 1;
        lp.topMargin = dp(10);
        view.setLayoutParams(lp);
        view.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Log.i("rider-account", "account-retry tap");
                if (onRetry != null) onRetry.invoke();
            }
        });
        return view;
    }

    private float sp(float value) {
        return value;
    }

    private TextView txt(float size, int color, String text, boolean bold) {
        TextView view = new TextView(getContext());
        view.setText(text);
        view.setTextSize(sp(size));
        view.setTypeface(bold ? Typefaces.INSTANCE.bold()
                              : Typefaces.INSTANCE.regular());
        view.setTextColor(color);
        view.setGravity(5);
        view.setIncludeFontPadding(false);
        return view;
    }

    public void close() {
        open = false;
        animate().alpha(0.0f).setDuration(120L)
            .withEndAction(new Runnable() {
                public void run() {
                    if (!open) setVisibility(8);
                }
            }).start();
    }

    public Function0 getOnBack() { return onBack; }
    public Function0 getOnRetry() { return onRetry; }
    public String getRiderName() { return riderName; }

    public boolean isPageOpen() {
        return open;
    }

    public void open() {
        open = true;
        setVisibility(0);
        requestApplyInsets();
        applyInsetsNow();
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(140L).start();
    }

    public void render(WalletPage.Summary summary, String error) {
        while (column.getChildCount() > 0) column.removeViewAt(0);
        if (error == null && summary != null) {
            column.addView(hero(summary, false));
            column.addView(card(new String[][] {
                {"الدخل", money(summary.getIncome())},
                {"الحوافز", money(summary.getBonus())},
                {"إجمالي الشهر", money(summary.getTotalDue())},
                {"المصروف", money(summary.getPaidOut())},
                {"التسوية", money(summary.getSettlement())},
                {"رصيد أول الشهر", money(summary.getOpening())},
                {"الرصيد الختامي", money(summary.getClosing())},
            }));
            String trips;
            if (summary.getTrips() != null) {
                trips = String.format(Locale.US, "%d", summary.getTrips());
                if (trips == null)
                    throw new NullPointerException("format(...)");
            } else trips = "غير متاح";
            column.addView(card(new String[][] {
                {"مهام الشهر", trips},
                {"النقدية في عهدتك", money(summary.getCustody())},
            }));
            TextView readOnly = txt(10.0f, INK, "قراءة فقط", false);
            readOnly.setGravity(1);
            readOnly.setAlpha(0.6f);
            readOnly.setPadding(0, dp(8), 0, 0);
            column.addView(readOnly);
        } else {
            column.addView(hero(null, true));
            column.addView(retryButton());
        }
    }

    public void setOnBack(Function0 value) { onBack = value; }
    public void setOnRetry(Function0 value) { onRetry = value; }

    public void setRiderName(String value) {
        if (value == null) throw new NullPointerException("<set-?>");
        riderName = value;
    }
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final java.lang.String NA = "\u063a\u064a\u0631 \u0645\u062a\u0627\u062d";
    public static final java.lang.String TAG = "rider-account";
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void render$default(dev.togo.rider.offlinemap.AccountPage a0, dev.togo.rider.offlinemap.WalletPage.Summary a1, java.lang.String a2, int a3, java.lang.Object a4) {
        dev.togo.rider.source18419.RemainingDefaults18482Source.AccountPageDefault.render$default(a0, a1, a2, a3, a4);
        return;
    }
}
