package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.PeriodList;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.WalletRefreshClick;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class WalletPage extends FrameLayout {

    private final LinearLayout column;
    private WalletPage.Period currentPeriod;
    private final float density;
    private View headerView;
    private int insetBottom;
    private int insetTop;
    private final Map<String, String> kinds;
    private WalletPage.Summary lastSummary;
    private boolean ledgerOpen;
    private Function0 onBack;
    private Function1 onPeriod;
    private Function0 onPickDay;
    private Function0 onRetry;
    private boolean open;
    private View sheet;

    public WalletPage(Context context) {
        super(context);
        if (context == null) throw new NullPointerException("context");
        density = getResources().getDisplayMetrics().density;
        column = new LinearLayout(context);
        currentPeriod = WalletPage.Period.MONTH;
        kinds = new LinkedHashMap<String, String>();
        kinds.put("base", "قاعدة الشهر");
        kinds.put("extra", "طلبات زائدة");
        kinds.put("bonus", "حافز");
        kinds.put("deduction", "خصم");
        kinds.put("advance", "سلفة");
        kinds.put("payout", "صرف");
        kinds.put("settlement", "تسوية");
        kinds.put("history_carry_in", "رصيد سابق");
        kinds.put("history_payout", "صرف سابق");
        setBackgroundColor(ProfilePage.Companion.getBG());
        setVisibility(8);
        LinearLayout root = new LinearLayout(context);
        root.setOrientation(1);
        root.setBackgroundColor(ProfilePage.Companion.getBG());
        headerView = header();
        root.addView(headerView,
            new LinearLayout.LayoutParams(-1, dp(64)));
        ScrollView scroll = new ScrollView(context);
        scroll.setFillViewport(true);
        column.setOrientation(1);
        column.setPadding(dp(14), dp(10), dp(14), dp(24));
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
                column.setPadding(dp(14), dp(10), dp(14),
                                  dp(24) + insetBottom);
            }
        }
    }

    private View archiveSection() {
        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        box.setPadding(0, dp(8), 0, 0);
        box.addView(txt(12.0f, ProfilePage.Companion.getMUTED(),
                        "الفترة الحالية والأرشيف", false));
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(0);
        row.addView(txt(14.0f, ProfilePage.Companion.getORANGE(),
                        "الفترة الحالية", false));
        TextView archive = txt(14.0f, ProfilePage.Companion.getMUTED(),
                               "أرشيف", false);
        archive.setPadding(dp(16), 0, 0, 0);
        row.addView(archive);
        box.addView(row);
        box.addView(txt(12.0f, ProfilePage.Companion.getMUTED(),
            "قراءة فقط للشهر المقفول. الأرصدة المتبقية لم تُحذف.", false));
        String text = PeriodList.getText();
        if (text != null) text = "لا توجد شهور مقفولة في الأرشيف بعد.";
        box.addView(txt(12.0f, ProfilePage.Companion.getMUTED(),
                        text, false));
        String detail = PeriodList.getDetail();
        if (detail != null) {
            box.addView(txt(12.0f, ProfilePage.Companion.getMUTED(),
                            "أرصدة مرحّلة للشهر التالي", false));
            box.addView(txt(12.0f, ProfilePage.Companion.getMUTED(),
                            detail, false));
        }
        return box;
    }

    private GradientDrawable block(int color, float radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(0);
        drawable.setCornerRadius((float) dp((int) radius));
        drawable.setColor(color);
        return drawable;
    }

    private String dayKey(Calendar calendar) {
        String formatted = String.format(Locale.US, "%04d-%02d-%02d",
            Integer.valueOf(calendar.get(1)),
            Integer.valueOf(calendar.get(2) + 1),
            Integer.valueOf(calendar.get(5)));
        if (formatted == null) throw new NullPointerException("format(...)");
        return formatted;
    }

    private int dp(int value) {
        return (int) (value * density);
    }

    private String egp(long minor) {
        String sign = minor < 0L ? "−" : "";
        long abs = Math.abs(minor);
        String formatted = String.format(Locale.US, "%,d.%02d",
            Long.valueOf(abs / 100L), Long.valueOf(abs % 100L));
        if (formatted == null) throw new NullPointerException("format(...)");
        return sign + formatted + " ج.م";
    }

    private View errorCard(String error) {
        boolean permission = error != null && error.contains("صلاحية");
        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        box.setBackground(block(0, 16.0f));
        box.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams boxLp =
            new LinearLayout.LayoutParams(-1, -2);
        boxLp.topMargin = dp(10);
        box.setLayoutParams(boxLp);
        box.addView(txt(15.0f, ProfilePage.Companion.getINK(),
                        "تعذّر التحميل", true));
        TextView message = txt(13.0f, ProfilePage.Companion.getMUTED(),
                               error, false);
        message.setPadding(0, dp(6), 0, 0);
        if (permission) message.setVisibility(8);
        box.addView(message);
        TextView retry = txt(14.0f, -1, "إعادة المحاولة", true);
        retry.setGravity(0x11);
        retry.setBackground(block(ProfilePage.Companion.getORANGE(),
                                  12.0f));
        retry.setPadding(0, dp(10), 0, dp(10));
        retry.setClickable(true);
        retry.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (onRetry != null) onRetry.invoke();
            }
        });
        LinearLayout.LayoutParams retryLp =
            new LinearLayout.LayoutParams(-1, -2);
        retryLp.topMargin = dp(12);
        retry.setLayoutParams(retryLp);
        box.addView(retry);
        return box;
    }

    private View header() {
        FrameLayout frame = new FrameLayout(getContext());
        frame.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(48)));
        frame.setBackgroundColor(-1);
        TextView title = txt(19.0f, -0x1000000, "المحفظة", true);
        title.setGravity(0x11);
        frame.addView(title, new FrameLayout.LayoutParams(-1, -1));
        TextView back = new TextView(frame.getContext());
        back.setText("→");
        back.setTextSize(22.0f);
        back.setTextColor(-0x1000000);
        back.setGravity(0x11);
        back.setBackground(null);
        back.setClickable(true);
        back.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (onBack != null) onBack.invoke();
            }
        });
        FrameLayout.LayoutParams backLp =
            new FrameLayout.LayoutParams(dp(40), dp(40));
        backLp.gravity = 0x15;
        frame.addView(back, backLp);
        TextView refresh = new TextView(getContext());
        refresh.setText("⟳");
        refresh.setTextSize(22.0f);
        refresh.setTextColor(-0x1000000);
        refresh.setGravity(0x11);
        refresh.setBackground(null);
        refresh.setClickable(true);
        // الكائن الفعلي WalletPage (الغلاف)؛ التحويل بيحفظ توقيع المرجع
        refresh.setOnClickListener(
            new WalletRefreshClick((WalletPage) (Object) this));
        FrameLayout.LayoutParams refreshLp =
            new FrameLayout.LayoutParams(dp(40), dp(40));
        refreshLp.gravity = 0x13;
        frame.addView(refresh, refreshLp);
        return frame;
    }

    private View hero(WalletPage.Summary summary) {
        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        box.setBackground(block(-1, 22.0f));
        box.setPadding(dp(24), dp(24), dp(24), dp(24));
        LinearLayout.LayoutParams boxLp =
            new LinearLayout.LayoutParams(-1, -2);
        boxLp.topMargin = dp(16);
        boxLp.bottomMargin = dp(20);
        box.setLayoutParams(boxLp);
        android.widget.ImageView icon =
            new android.widget.ImageView(getContext());
        icon.setImageResource(R.drawable.ic_wallet_cash);
        LinearLayout.LayoutParams iconLp =
            new LinearLayout.LayoutParams(dp(15), dp(15));
        iconLp.gravity = 1;
        box.addView(icon, iconLp);
        TextView label = txt(12.0f, -0xa69a89, "المتبقي للصرف", false);
        label.setGravity(1);
        box.addView(label);
        Long value;
        if (summary != null && summary.getClosing() != null) {
            value = summary.getClosing();
        } else if (summary != null && summary.getOpening() != null
                && summary.getTotalDue() != null) {
            value = Long.valueOf(summary.getOpening().longValue()
                + summary.getTotalDue().longValue());
        } else if (summary != null) {
            value = summary.getPayable();
        } else value = null;
        TextView valueView;
        if (value != null && value.longValue() < 0L) {
            valueView = txt(24.0f, -0x1000000,
                "عليك مبلغ " + egp(-value.longValue()), true);
        } else {
            valueView = txt(28.0f, -0x1000000,
                value == null ? "غير متاح" : egp(value.longValue()), true);
        }
        valueView.setGravity(1);
        valueView.setPadding(0, dp(6), 0, 0);
        box.addView(valueView);
        Long net;
        if (summary == null) net = null;
        else if (summary.getClosing() != null
                && summary.getOpening() != null) {
            net = Long.valueOf(summary.getClosing().longValue()
                - summary.getOpening().longValue());
        } else net = summary.getTotalDue();
        if (net != null) {
            TextView netView = txt(13.0f, -0x1000000,
                "صافي الشهر " + egp(net.longValue()), false);
            netView.setGravity(1);
            netView.setPadding(0, dp(6), 0, 0);
            box.addView(netView);
        }
        if (summary != null && summary.getOpening() != null
                && summary.getOpening().longValue() != 0L) {
            long opening = summary.getOpening().longValue();
            String openingText = opening < 0L
                ? "الرصيد القديم عليك مبلغ " + egp(-opening)
                : "الرصيد القديم " + egp(opening);
            TextView openingView = txt(12.0f, -0xa69a89,
                                       openingText, false);
            openingView.setGravity(1);
            openingView.setPadding(0, dp(4), 0, 0);
            box.addView(openingView);
        }
        if (summary != null && summary.getTotalDue() != null) {
            long paidOut = summary.getPaidOut() != null
                ? summary.getPaidOut().longValue() : 0L;
            String dueText = "المستحق "
                + egp(summary.getTotalDue().longValue())
                + " − المسحوبات " + egp(paidOut) + " = "
                + (value == null ? "غير متاح" : egp(value.longValue()));
            TextView dueView = txt(10.5f, -0xa69a89, dueText, false);
            dueView.setGravity(1);
            dueView.setPadding(0, dp(6), 0, 0);
            box.addView(dueView);
        }
        String payMode = summary != null ? summary.getPayMode() : null;
        String mode;
        if ("per_order".equals(payMode)) mode = "بالطلب";
        else if ("monthly".equals(payMode)) mode = "شهري";
        else mode = "";
        String trips = "غير متاح";
        if (summary != null && summary.getTrips() != null) {
            trips = summary.getTrips().intValue() + " مهمة";
        }
        List<String> parts = new ArrayList<String>();
        if (mode.length() > 0) parts.add(mode);
        if (trips != null) parts.add(trips);
        StringBuilder joined = new StringBuilder();
        for (int i = 0; i < parts.size(); i++) {
            if (i > 0) joined.append(" · ");
            joined.append(parts.get(i));
        }
        TextView modeView = txt(12.0f, -0xa69a89,
                                joined.toString(), false);
        modeView.setGravity(1);
        modeView.setPadding(0, dp(6), 0, 0);
        box.addView(modeView);
        if (summary != null && summary.getFrom() != null) {
            String to = summary.getTo() != null
                ? summary.getTo() : summary.getFrom();
            TextView range = txt(11.0f, -0x948d80,
                heroFmt(summary.getFrom()) + " ← " + heroFmt(to), false);
            range.setGravity(1);
            range.setTextDirection(3);
            range.setPadding(0, dp(4), 0, 0);
            box.addView(range);
        }
        return box;
    }

    private static String heroFmt(String date) {
        String[] parts = date.split("-", -1);
        if (parts.length == 3) {
            return parts[2] + "/" + parts[1] + "/" + parts[0];
        }
        return date;
    }

    private View ledger(final List<WalletPage.Entry> entries) {
        final LinearLayout card = new LinearLayout(getContext());
        card.setOrientation(1);
        card.setBackground(block(-1, 16.0f));
        card.setPadding(dp(14), dp(12), dp(14), dp(12));
        card.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        LinearLayout head = new LinearLayout(getContext());
        head.setOrientation(0);
        head.setLayoutDirection(1);
        head.setClickable(true);
        head.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ledgerOpen = !ledgerOpen;
                rebuildLedger(card, entries);
            }
        });
        LinearLayout titles = new LinearLayout(getContext());
        titles.setOrientation(1);
        titles.addView(txt(14.0f, ProfilePage.Companion.getINK(),
                           "تفاصيل كل طلب", true));
        titles.addView(txt(11.5f, ProfilePage.Companion.getMUTED(),
                           entries.size() + " حركات", false));
        head.addView(titles,
            new LinearLayout.LayoutParams(0, -2, 1.0f));
        head.addView(txt(14.0f, ProfilePage.Companion.getINK(),
            entries.isEmpty() ? "—"
                : egp(entries.get(entries.size() - 1).getBalance()),
            true));
        card.addView(head);
        if (ledgerOpen) card.addView(ledgerBody(entries));
        return card;
    }

    private View ledgerBody(List<WalletPage.Entry> entries) {
        LinearLayout body = new LinearLayout(getContext());
        body.setOrientation(1);
        body.setPadding(0, dp(10), 0, 0);
        if (entries.isEmpty()) {
            body.addView(txt(13.0f, ProfilePage.Companion.getMUTED(),
                "لا توجد حركات مسجلة في الفترة المختارة.", false));
            return body;
        }
        for (WalletPage.Entry entry : entries) {
            LinearLayout row = new LinearLayout(getContext());
            row.setOrientation(0);
            row.setLayoutDirection(1);
            row.setPadding(0, dp(8), 0, dp(8));
            LinearLayout texts = new LinearLayout(getContext());
            texts.setOrientation(1);
            String kind = kinds.get(entry.getKind());
            if (kind == null) kind = entry.getKind();
            texts.addView(txt(13.0f, ProfilePage.Companion.getINK(),
                kind + (entry.getHistorical() ? " · تاريخي" : ""), false));
            texts.addView(txt(11.5f, ProfilePage.Companion.getMUTED(),
                              entry.getDay(), false));
            row.addView(texts,
                new LinearLayout.LayoutParams(0, -2, 1.0f));
            int color = entry.getAmount() < 0L ? -0x4bdce8 : -0xe99acc;
            String sign = entry.getAmount() < 0L ? "" : "+";
            row.addView(txt(13.0f, color,
                            sign + egp(entry.getAmount()), true));
            body.addView(row);
        }
        return body;
    }

    private View monthLine(WalletPage.Summary summary) {
        if (summary.getTotalDue() == null
                && summary.getIncome() == null) return null;
        List<String> parts = new ArrayList<String>(4);
        if (summary.getTotalDue() != null) {
            parts.add("إجمالي الشهر "
                + egp(summary.getTotalDue().longValue()));
        }
        if (summary.getIncome() != null) {
            String label = "monthly".equals(summary.getPayMode())
                ? "الراتب الشهري الأساسي" : "دخلك من المهام";
            parts.add(label + " " + egp(summary.getIncome().longValue()));
        }
        if (summary.getBonus() != null) {
            parts.add("حوافز " + egp(summary.getBonus().longValue()));
        }
        if (summary.getDeductions() != null
                && summary.getDeductions().longValue() != 0L) {
            parts.add("خصومات "
                + egp(summary.getDeductions().longValue()));
        }
        if (parts.isEmpty()) return null;
        StringBuilder joined = new StringBuilder();
        for (int i = 0; i < parts.size(); i++) {
            if (i > 0) joined.append(" · ");
            joined.append(parts.get(i));
        }
        TextView view = txt(10.0f, ProfilePage.Companion.getMUTED(),
                            joined.toString(), false);
        view.setPadding(0, dp(10), 0, 0);
        return view;
    }

    private View openingRow(long opening) {
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(0);
        row.setLayoutDirection(1);
        row.setBackground(block(-1, 12.0f));
        row.setPadding(dp(12), dp(10), dp(12), dp(10));
        LinearLayout.LayoutParams rowLp =
            new LinearLayout.LayoutParams(-1, -2);
        rowLp.bottomMargin = dp(8);
        row.setLayoutParams(rowLp);
        row.addView(txt(13.0f, ProfilePage.Companion.getMUTED(),
                        "رصيد افتتاحي مرحّل", false),
            new LinearLayout.LayoutParams(0, -2, 1.0f));
        row.addView(txt(13.0f, ProfilePage.Companion.getINK(),
                        egp(opening), true));
        return row;
    }

    private View periodBar(WalletPage.Period selected) {
        LinearLayout bar = new LinearLayout(getContext());
        bar.setOrientation(0);
        bar.setLayoutDirection(1);
        LinearLayout.LayoutParams barLp =
            new LinearLayout.LayoutParams(-1, -2);
        barLp.topMargin = dp(10);
        bar.setLayoutParams(barLp);
        for (final WalletPage.Period period
                : WalletPage.Period.values()) {
            boolean active = period == selected;
            TextView chip = txt(12.5f,
                active ? -1 : ProfilePage.Companion.getINK(),
                period.getLabel(), true);
            chip.setGravity(0x11);
            chip.setBackground(block(
                active ? ProfilePage.Companion.getORANGE() : -1, 12.0f));
            chip.setPadding(dp(10), dp(9), dp(10), dp(9));
            chip.setClickable(true);
            chip.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (period == WalletPage.Period.DAY) {
                        if (onPickDay != null) onPickDay.invoke();
                    } else if (onPeriod != null) {
                        onPeriod.invoke(period);
                    }
                }
            });
            LinearLayout.LayoutParams chipLp =
                new LinearLayout.LayoutParams(-2, -2);
            chipLp.setMarginEnd(dp(6));
            bar.addView(chip, chipLp);
        }
        return bar;
    }

    private void rebuildLedger(LinearLayout card,
                               List<WalletPage.Entry> entries) {
        while (card.getChildCount() > 1) card.removeViewAt(1);
        if (ledgerOpen) card.addView(ledgerBody(entries));
    }

    private View sheetLine(String label, String value) {
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(0);
        row.setLayoutDirection(1);
        row.setPadding(0, dp(12), 0, 0);
        row.addView(txt(13.0f, ProfilePage.Companion.getMUTED(),
                        label, false),
            new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView valueView = txt(13.0f, ProfilePage.Companion.getINK(),
                                 value, true);
        valueView.setTextDirection(3);
        row.addView(valueView);
        return row;
    }

    private void showSheet(String kind) {
        WalletPage.Summary summary = lastSummary;
        if (summary == null) return;
        String payMode = summary.getPayMode();
        String mode;
        if ("per_order".equals(payMode)) mode = "بالطلب";
        else if ("monthly".equals(payMode)) mode = "شهري";
        else mode = "";
        Long value;
        String title;
        String subtitle;
        if ("custody".equals(kind)) {
            value = summary.getCustody();
            long custody = value != null ? value.longValue() : 0L;
            subtitle = custody > 0L ? "نقد محصّل لم يُسلَّم" : "لا عهدة";
            title = "النقدية في عهدتك";
        } else if ("net".equals(kind)) {
            Long net = summary.getNet();
            value = net == null ? null
                : Long.valueOf(Math.max(net.longValue(), 0L));
            if (net == null) subtitle = "غير متاح";
            else if (net.longValue() > 0L) subtitle = "العهدة وحدها";
            else if (net.longValue() < 0L) {
                subtitle = "مستحق لك " + egp(-net.longValue());
            } else subtitle = "لا شيء عليك";
            title = "صافي المطلوب تسليمه";
        } else if ("collection".equals(kind)) {
            value = summary.getCollection();
            title = "نقدية حُصّلت";
            subtitle = "الفترة المختارة";
        } else return;
        dismissSheet("outside");
        FrameLayout overlay = new FrameLayout(getContext());
        overlay.setBackgroundColor(0x66000000);
        overlay.setClickable(true);
        overlay.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                dismissSheet("outside");
            }
        });
        LinearLayout panel = new LinearLayout(getContext());
        panel.setOrientation(1);
        GradientDrawable panelBg = new GradientDrawable();
        panelBg.setShape(0);
        float corner = (float) dp(20);
        panelBg.setCornerRadii(new float[] {
            corner, corner, corner, corner, 0.0f, 0.0f, 0.0f, 0.0f});
        panelBg.setColor(-1);
        panel.setBackground(panelBg);
        panel.setPadding(dp(18), dp(8), dp(18), dp(18) + insetBottom);
        panel.setClickable(true);
        panel.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) { }
        });
        View handle = new View(getContext());
        GradientDrawable handleBg = new GradientDrawable();
        handleBg.setShape(0);
        handleBg.setCornerRadius((float) dp(2));
        handleBg.setColor(-0x27221c);
        handle.setBackground(handleBg);
        LinearLayout.LayoutParams handleLp =
            new LinearLayout.LayoutParams(dp(40), dp(4));
        handleLp.gravity = 1;
        handleLp.topMargin = dp(4);
        panel.addView(handle, handleLp);
        TextView titleView = txt(16.0f, ProfilePage.Companion.getINK(),
                                 title, true);
        titleView.setGravity(1);
        titleView.setPadding(0, dp(14), 0, 0);
        panel.addView(titleView);
        TextView valueView = txt(26.0f, ProfilePage.Companion.getINK(),
            value == null ? "غير متاح" : egp(value.longValue()), true);
        valueView.setGravity(1);
        valueView.setTextDirection(3);
        valueView.setPadding(0, dp(6), 0, 0);
        panel.addView(valueView);
        TextView subtitleView = txt(12.5f,
            ProfilePage.Companion.getMUTED(), subtitle, false);
        subtitleView.setGravity(1);
        subtitleView.setPadding(0, dp(4), 0, 0);
        panel.addView(subtitleView);
        String name = RiderName.INSTANCE.clean(
            RiderProfile.INSTANCE.name(getContext()));
        if (name == null) name = "ToGo";
        panel.addView(sheetLine(name, mode));
        panel.addView(sheetLine("العهدة",
            summary.getCustody() == null ? "غير متاح"
                : egp(summary.getCustody().longValue())));
        Long remain;
        if (summary.getClosing() != null) remain = summary.getClosing();
        else if (summary.getOpening() != null
                && summary.getTotalDue() != null) {
            remain = Long.valueOf(summary.getOpening().longValue()
                + summary.getTotalDue().longValue());
        } else remain = summary.getPayable();
        panel.addView(sheetLine("المتبقي للصرف",
            remain == null ? "غير متاح" : egp(remain.longValue())));
        TextView close = txt(14.0f, -1, "إغلاق", true);
        close.setGravity(0x11);
        close.setBackground(block(ProfilePage.Companion.getORANGE(),
                                  12.0f));
        close.setClickable(true);
        close.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                dismissSheet("outside");
            }
        });
        LinearLayout.LayoutParams closeLp =
            new LinearLayout.LayoutParams(-1, dp(46));
        closeLp.topMargin = dp(16);
        panel.addView(close, closeLp);
        overlay.addView(panel,
            new FrameLayout.LayoutParams(-1, -2, 0x50));
        addView(overlay, new FrameLayout.LayoutParams(-1, -1));
        sheet = overlay;
        Log.i("RiderWallet", "wallet-tile-sheet open kind=" + kind);
    }

    private View stopBanner(long blockAmount) {
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(0);
        row.setLayoutDirection(1);
        row.setBackground(block(-0xc18, 12.0f));
        row.setPadding(dp(12), dp(10), dp(12), dp(10));
        LinearLayout.LayoutParams rowLp =
            new LinearLayout.LayoutParams(-1, -2);
        rowLp.bottomMargin = dp(8);
        row.setLayoutParams(rowLp);
        row.addView(txt(13.0f, -0x65bef6, "الصرف موقوف", true),
            new LinearLayout.LayoutParams(0, -2, 1.0f));
        row.addView(txt(13.0f, -0x65bef6,
                        "عهدة " + egp(blockAmount), true));
        return row;
    }

    private View tile(String label, Long value, String subtitle,
                      final Function0 onClick) {
        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        GradientDrawable bg = new GradientDrawable();
        bg.setShape(0);
        bg.setCornerRadius((float) dp(10));
        bg.setColor(-1);
        bg.setStroke(dp(1), -0x27221c);
        box.setBackground(bg);
        box.setPadding(dp(10), dp(11), dp(10), dp(11));
        box.addView(txt(11.5f, ProfilePage.Companion.getSECTION(),
                        label, false));
        TextView valueView = txt(17.0f, ProfilePage.Companion.getINK(),
            value == null ? "غير متاح" : egp(value.longValue()), true);
        valueView.setPadding(0, dp(4), 0, 0);
        box.addView(valueView);
        TextView subtitleView = txt(11.0f,
            ProfilePage.Companion.getMUTED(), subtitle, false);
        subtitleView.setPadding(0, dp(4), 0, 0);
        box.addView(subtitleView);
        box.setTag(label);
        if (onClick != null) {
            box.setClickable(true);
            box.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    onClick.invoke();
                }
            });
        }
        return box;
    }

    private View tiles(WalletPage.Summary summary) {
        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        LinearLayout.LayoutParams boxLp =
            new LinearLayout.LayoutParams(-1, -2);
        boxLp.topMargin = dp(14);
        box.setLayoutParams(boxLp);
        List<View> tiles = new ArrayList<View>();
        tiles.add(tile("نقدية حُصّلت", summary.getCollection(),
            "الفترة المختارة", new Function0() {
                public Object invoke() {
                    showSheet("collection");
                    return null;
                }
            }));
        String custodySubtitle;
        if (summary.getCustody() == null) custodySubtitle = "غير متاح";
        else if (summary.getCustody().longValue() > 0L) {
            custodySubtitle = "تُسلَّم عند إقفال المناوبة";
        } else custodySubtitle = "لا عهدة";
        tiles.add(tile("عهدة نقدية معك", summary.getCustody(),
            custodySubtitle, new Function0() {
                public Object invoke() {
                    showSheet("custody");
                    return null;
                }
            }));
        boolean skipNet = summary.getNet() != null
            && summary.getCustody() != null
            && Math.abs(summary.getNet().longValue())
                == Math.abs(summary.getCustody().longValue());
        if (!skipNet) {
            Long net = summary.getNet();
            String netSubtitle;
            if (net == null) netSubtitle = "غير متاح";
            else if (net.longValue() > 0L) netSubtitle = "العهدة وحدها";
            else if (net.longValue() < 0L) {
                netSubtitle = "مستحق لك " + egp(-net.longValue());
            } else netSubtitle = "لا شيء عليك";
            Long netValue = net == null ? null
                : Long.valueOf(Math.max(net.longValue(), 0L));
            tiles.add(tile("صافي المطلوب تسليمه", netValue, netSubtitle,
                new Function0() {
                    public Object invoke() {
                        showSheet("net");
                        return null;
                    }
                }));
        }
        for (int start = 0; start < tiles.size(); start += 2) {
            LinearLayout row = new LinearLayout(getContext());
            row.setOrientation(0);
            row.setLayoutDirection(1);
            LinearLayout.LayoutParams rowLp =
                new LinearLayout.LayoutParams(-1, -2);
            rowLp.bottomMargin = dp(8);
            row.setLayoutParams(rowLp);
            for (int i = 0; i < 2; i++) {
                int index = start + i;
                View child = index < tiles.size()
                    ? tiles.get(index) : null;
                if (child != null) {
                    LinearLayout.LayoutParams childLp =
                        new LinearLayout.LayoutParams(0, -2, 1.0f);
                    if (i == 0) childLp.setMarginEnd(dp(8));
                    row.addView(child, childLp);
                } else {
                    row.addView(new View(getContext()),
                        new LinearLayout.LayoutParams(0, dp(1), 1.0f));
                }
            }
            box.addView(row);
        }
        return box;
    }

    private TextView txt(float size, int color, String text,
                         boolean bold) {
        TextView view = new TextView(getContext());
        view.setText(text);
        view.setTextSize(size);
        view.setTypeface(bold ? Typefaces.INSTANCE.bold()
                              : Typefaces.INSTANCE.regular());
        view.setTextColor(color);
        view.setGravity(5);
        view.setIncludeFontPadding(false);
        return view;
    }

    public void close() {
        dismissSheet("outside");
        open = false;
        animate().alpha(0.0f).setDuration(120L)
            .withEndAction(new Runnable() {
                public void run() {
                    if (!open) setVisibility(8);
                }
            }).start();
    }

    public boolean dismissSheet(String source) {
        if (source == null) throw new NullPointerException("source");
        View current = sheet;
        if (current == null) return false;
        sheet = null;
        removeView(current);
        Log.i("RiderWallet",
              "wallet-tile-sheet close source=" + source);
        return true;
    }

    public WalletPage.Period getCurrentPeriod() { return currentPeriod; }
    public Function0 getOnBack() { return onBack; }
    public Function1 getOnPeriod() { return onPeriod; }
    public Function0 getOnPickDay() { return onPickDay; }
    public Function0 getOnRetry() { return onRetry; }

    public boolean isPageOpen() {
        return open;
    }

    public boolean isSheetOpen() {
        return sheet != null;
    }

    public void open() {
        open = true;
        setVisibility(0);
        requestApplyInsets();
        applyInsetsNow();
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(140L).start();
    }

    public void render(WalletPage.Summary summary,
                       WalletPage.Period period, String error,
                       Calendar day) {
        if (period == null) throw new NullPointerException("period");
        currentPeriod = period;
        lastSummary = summary;
        while (column.getChildCount() > 0) column.removeViewAt(0);
        column.addView(hero(summary));
        Double rate = RiderProfile.INSTANCE.rate(getContext());
        if (rate != null && rate.doubleValue() > 0.0) {
            column.addView(sheetLine("سعر الطلب",
                egp((long) rate.doubleValue())));
            if (summary.getTrips() != null) {
                column.addView(sheetLine("طلبات سُلّمت",
                    summary.getTrips().toString()));
            }
        }
        if (summary.getCollection() != null) {
            column.addView(sheetLine("نقدية حُصّلت",
                egp(summary.getCollection().longValue())));
        }
        if (summary.getTotalDue() != null) {
            column.addView(sheetLine("المطلوب تسليمه للشركة",
                egp(summary.getTotalDue().longValue())));
        }
        if (error != null) column.addView(errorCard(error));
        column.addView(periodBar(period));
        if (error != null) return;
        if (summary == null) return;
        if (day != null && period == WalletPage.Period.DAY) {
            TextView dayView = txt(13.0f,
                ProfilePage.Companion.getMUTED(), dayKey(day), false);
            dayView.setPadding(0, dp(8), 0, 0);
            column.addView(dayView);
        }
        column.addView(tiles(summary));
        View month = monthLine(summary);
        if (month != null) column.addView(month);
        if (summary.getBlockAmount() != null
                && summary.getBlockAmount().longValue() > 0L) {
            column.addView(
                stopBanner(summary.getBlockAmount().longValue()));
        }
        if (summary.getOpening() != null
                && summary.getOpening().longValue() != 0L) {
            column.addView(
                openingRow(summary.getOpening().longValue()));
        }
        column.addView(ledger(summary.getEntries()));
        Double rateAgain = RiderProfile.INSTANCE.rate(getContext());
        if (rateAgain == null || rateAgain.doubleValue() <= 0.0) {
            column.addView(txt(11.0f, ProfilePage.Companion.getMUTED(),
                "حدّد سعر الطلب من «الملف الشخصي» ليُحتسب أجرك.",
                false));
        }
        column.addView(archiveSection());
    }

    public void setOnBack(Function0 value) { onBack = value; }
    public void setOnPeriod(Function1 value) { onPeriod = value; }
    public void setOnPickDay(Function0 value) { onPickDay = value; }
    public void setOnRetry(Function0 value) { onRetry = value; }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.WalletPage بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.WalletPage.Companion Companion = new dev.togo.rider.offlinemap.WalletPage.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static boolean dismissSheet$default(dev.togo.rider.offlinemap.WalletPage a0, java.lang.String a1, int a2, java.lang.Object a3) {
        boolean v0 = dev.togo.rider.source18419.RemainingDefaults18482Source.WalletPageDefault.dismissSheet$default(a0, a1, a2, a3);
        return v0;
    }
    public static void render$default(dev.togo.rider.offlinemap.WalletPage a0, dev.togo.rider.offlinemap.WalletPage.Summary a1, dev.togo.rider.offlinemap.WalletPage.Period a2, java.lang.String a3, java.util.Calendar a4, int a5, java.lang.Object a6) {
        dev.togo.rider.source18419.RemainingDefaults18482Source.WalletPageDefault.render$default(a0, a1, a2, a3, a4, a5, a6);
        return;
    }
    public static final class Companion {

        private Companion() {
        }

        private static final Long parse$money(JSONObject json, String key) {
            if (!json.has(key) || json.isNull(key)) {
                return null;
            }
            try {
                return Long.valueOf(json.getLong(key));
            } catch (Throwable th) {
                return null;
            }
        }

        public final WalletPage.Summary parse(JSONObject summary,
                JSONObject ledger) {
            if (summary == null) {
                return null;
            }
            JSONObject block = summary.optJSONObject("block");
            Long blockAmount;
            if (block != null) {
                if (!block.has("custody_minor") || block.isNull("custody_minor")) {
                    blockAmount = null;
                } else {
                    try {
                        blockAmount = Long.valueOf(block.getLong("custody_minor"));
                    } catch (Throwable th) {
                        blockAmount = null;
                    }
                }
            } else {
                blockAmount = null;
            }
            ArrayList entries = new ArrayList();
            JSONArray array = ledger != null ? ledger.optJSONArray("entries") : null;
            if (array != null) {
                int length = array.length();
                for (int i = 0; i < length; i++) {
                    JSONObject row = array.optJSONObject(i);
                    if (row != null) {
                        String date = row.optString("date");
                        if (date == null) {
                            date = "";
                        }
                        String kind = row.optString("kind");
                        if (kind == null) {
                            kind = "";
                        }
                        boolean historical = row.optBoolean("historical");
                        String day = "";
                        if (date.length() >= 10) {
                            String dd = date.substring(8, 10);
                            Intrinsics.checkNotNullExpressionValue(dd,
                                    "substring(...)");
                            String mm = date.substring(5, 7);
                            Intrinsics.checkNotNullExpressionValue(mm,
                                    "substring(...)");
                            day = dd + "/" + mm;
                        }
                        long amount;
                        try {
                            amount = row.getLong("amount_minor");
                        } catch (Throwable th) {
                            amount = 0L;
                        }
                        long balance;
                        try {
                            balance = row.getLong("balance_minor");
                        } catch (Throwable th) {
                            balance = 0L;
                        }
                        entries.add(new WalletPage.Entry(kind, historical, day,
                                amount, balance));
                    }
                }
            }
            String fromRaw = summary.optString("from");
            String from = fromRaw.length() >= 10 ? fromRaw : null;
            String toRaw = summary.optString("to");
            String to = toRaw.length() >= 10 ? toRaw : null;
            Integer trips = (!summary.has("trips") || summary.isNull("trips"))
                    ? null : Integer.valueOf(summary.optInt("trips"));
            String payModeRaw = summary.optString("pay_mode");
            Intrinsics.checkNotNull(payModeRaw);
            String payMode = (payModeRaw.length() <= 0
                    || Intrinsics.areEqual(payModeRaw, "null")) ? null : payModeRaw;
            return new WalletPage.Summary(from, to,
                    parse$money(summary, "income_minor"),
                    parse$money(summary, "bonus_minor"),
                    parse$money(summary, "paid_out_minor"),
                    parse$money(summary, "settlement_minor"),
                    parse$money(summary, "collection_minor"),
                    parse$money(summary, "custody_minor"),
                    parse$money(summary, "net_minor"),
                    parse$money(summary, "opening_minor"),
                    parse$money(summary, "closing_minor"),
                    parse$money(summary, "total_due_minor"),
                    parse$money(summary, "payable_minor"),
                    trips, blockAmount, payMode,
                    parse$money(summary, "deductions_minor"), entries);
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
        public static enum Period {
            TODAY("today", "اليوم"),
            YESTERDAY("yesterday", "أمس"),
            WEEK("week", "هذا الأسبوع"),
            MONTH("month", "هذا الشهر"),
            DAY("day", "يوم محدد");
            private final String key;
            private final String label;
            Period(String key, String label) {
                this.key = key;
                this.label = label;
            }
            public final String getKey() { return key; }
            public final String getLabel() { return label; }
            private static final kotlin.enums.EnumEntries $ENTRIES =
                kotlin.enums.EnumEntriesKt.enumEntries(values());
            public static kotlin.enums.EnumEntries getEntries() {
                return $ENTRIES;
            }
        }
    public static final class Entry {

        protected final String kind;
        protected final boolean historical;
        protected final String day;
        protected final long amount;
        protected final long balance;

        public Entry(String kind, boolean historical, String day, long amount, long balance) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(day, "day");
            this.kind = kind;
            this.historical = historical;
            this.day = day;
            this.amount = amount;
            this.balance = balance;
        }

        public final String getKind() { return kind; }
        public final String component1() { return kind; }
        public final boolean getHistorical() { return historical; }
        public final boolean component2() { return historical; }
        public final String getDay() { return day; }
        public final String component3() { return day; }
        public final long getAmount() { return amount; }
        public final long component4() { return amount; }
        public final long getBalance() { return balance; }
        public final long component5() { return balance; }
        public final WalletPage.Entry copy(String kind, boolean historical, String day, long amount, long balance) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(day, "day");
            return new WalletPage.Entry(kind, historical, day, amount, balance);
        }

        public static WalletPage.Entry copy$default(WalletPage.Entry self, String kind, boolean historical, String day, long amount, long balance,
                int mask, Object marker) {
            if ((mask & 1) != 0) kind = self.kind;
            if ((mask & 2) != 0) historical = self.historical;
            if ((mask & 4) != 0) day = self.day;
            if ((mask & 8) != 0) amount = self.amount;
            if ((mask & 16) != 0) balance = self.balance;
            return self.copy(kind, historical, day, amount, balance);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof WalletPage.Entry)) return false;
            WalletPage.Entry o = (WalletPage.Entry) other;
            if (!Intrinsics.areEqual(kind, o.kind)) return false;
            if (historical != o.historical) return false;
            if (!Intrinsics.areEqual(day, o.day)) return false;
            if (amount != o.amount) return false;
            if (balance != o.balance) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = kind.hashCode();
            result = result * 31 + Boolean.hashCode(historical);
            result = result * 31 + day.hashCode();
            result = result * 31 + Long.hashCode(amount);
            result = result * 31 + Long.hashCode(balance);
            return result;
        }

        @Override public String toString() {
            return "Entry(kind=" + kind
                + ", historical=" + historical
                + ", day=" + day
                + ", amount=" + amount
                + ", balance=" + balance
                + ")";
        }
    }
    public static final class Summary {

        protected final String from;
        protected final String to;
        protected final Long income;
        protected final Long bonus;
        protected final Long paidOut;
        protected final Long settlement;
        protected final Long collection;
        protected final Long custody;
        protected final Long net;
        protected final Long opening;
        protected final Long closing;
        protected final Long totalDue;
        protected final Long payable;
        protected final Integer trips;
        protected final Long blockAmount;
        protected final String payMode;
        protected final Long deductions;
        protected final List entries;

        public Summary(String from, String to, Long income, Long bonus, Long paidOut, Long settlement, Long collection, Long custody, Long net, Long opening, Long closing, Long totalDue, Long payable, Integer trips, Long blockAmount, String payMode, Long deductions, List entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.from = from;
            this.to = to;
            this.income = income;
            this.bonus = bonus;
            this.paidOut = paidOut;
            this.settlement = settlement;
            this.collection = collection;
            this.custody = custody;
            this.net = net;
            this.opening = opening;
            this.closing = closing;
            this.totalDue = totalDue;
            this.payable = payable;
            this.trips = trips;
            this.blockAmount = blockAmount;
            this.payMode = payMode;
            this.deductions = deductions;
            this.entries = entries;
        }

        public final String getFrom() { return from; }
        public final String component1() { return from; }
        public final String component2() { return to; }
        public final Long component3() { return income; }
        public final Long component4() { return bonus; }
        public final Long component5() { return paidOut; }

        public final String getTo() { return to; }

        public final Long getIncome() { return income; }

        public final Long getBonus() { return bonus; }

        public final Long getPaidOut() { return paidOut; }

        public final Long getSettlement() { return settlement; }
        public final Long component6() { return settlement; }
        public final Long getCollection() { return collection; }
        public final Long component7() { return collection; }
        public final Long getCustody() { return custody; }
        public final Long component8() { return custody; }
        public final Long getNet() { return net; }
        public final Long component9() { return net; }
        public final Long getOpening() { return opening; }
        public final Long component10() { return opening; }
        public final Long getClosing() { return closing; }
        public final Long component11() { return closing; }
        public final Long getTotalDue() { return totalDue; }
        public final Long component12() { return totalDue; }
        public final Long getPayable() { return payable; }
        public final Long component13() { return payable; }
        public final Integer getTrips() { return trips; }
        public final Integer component14() { return trips; }
        public final Long getBlockAmount() { return blockAmount; }
        public final Long component15() { return blockAmount; }
        public final String getPayMode() { return payMode; }
        public final String component16() { return payMode; }
        public final Long getDeductions() { return deductions; }
        public final Long component17() { return deductions; }
        public final List getEntries() { return entries; }
        public final List component18() { return entries; }
        public final WalletPage.Summary copy(String from, String to, Long income, Long bonus, Long paidOut, Long settlement, Long collection, Long custody, Long net, Long opening, Long closing, Long totalDue, Long payable, Integer trips, Long blockAmount, String payMode, Long deductions, List entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new WalletPage.Summary(from, to, income, bonus, paidOut, settlement, collection, custody, net, opening, closing, totalDue, payable, trips, blockAmount, payMode, deductions, entries);
        }

        public static WalletPage.Summary copy$default(WalletPage.Summary self, String from, String to, Long income, Long bonus, Long paidOut, Long settlement, Long collection, Long custody, Long net, Long opening, Long closing, Long totalDue, Long payable, Integer trips, Long blockAmount, String payMode, Long deductions, List entries,
                int mask, Object marker) {
            if ((mask & 1) != 0) from = self.from;
            if ((mask & 2) != 0) to = self.to;
            if ((mask & 4) != 0) income = self.income;
            if ((mask & 8) != 0) bonus = self.bonus;
            if ((mask & 16) != 0) paidOut = self.paidOut;
            if ((mask & 32) != 0) settlement = self.settlement;
            if ((mask & 64) != 0) collection = self.collection;
            if ((mask & 128) != 0) custody = self.custody;
            if ((mask & 256) != 0) net = self.net;
            if ((mask & 512) != 0) opening = self.opening;
            if ((mask & 1024) != 0) closing = self.closing;
            if ((mask & 2048) != 0) totalDue = self.totalDue;
            if ((mask & 4096) != 0) payable = self.payable;
            if ((mask & 8192) != 0) trips = self.trips;
            if ((mask & 16384) != 0) blockAmount = self.blockAmount;
            if ((mask & 32768) != 0) payMode = self.payMode;
            if ((mask & 65536) != 0) deductions = self.deductions;
            if ((mask & 131072) != 0) entries = self.entries;
            return self.copy(from, to, income, bonus, paidOut, settlement, collection, custody, net, opening, closing, totalDue, payable, trips, blockAmount, payMode, deductions, entries);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof WalletPage.Summary)) return false;
            WalletPage.Summary o = (WalletPage.Summary) other;
            if (!Intrinsics.areEqual(from, o.from)) return false;
            if (!Intrinsics.areEqual(to, o.to)) return false;
            if (!Intrinsics.areEqual(income, o.income)) return false;
            if (!Intrinsics.areEqual(bonus, o.bonus)) return false;
            if (!Intrinsics.areEqual(paidOut, o.paidOut)) return false;
            if (!Intrinsics.areEqual(settlement, o.settlement)) return false;
            if (!Intrinsics.areEqual(collection, o.collection)) return false;
            if (!Intrinsics.areEqual(custody, o.custody)) return false;
            if (!Intrinsics.areEqual(net, o.net)) return false;
            if (!Intrinsics.areEqual(opening, o.opening)) return false;
            if (!Intrinsics.areEqual(closing, o.closing)) return false;
            if (!Intrinsics.areEqual(totalDue, o.totalDue)) return false;
            if (!Intrinsics.areEqual(payable, o.payable)) return false;
            if (!Intrinsics.areEqual(trips, o.trips)) return false;
            if (!Intrinsics.areEqual(blockAmount, o.blockAmount)) return false;
            if (!Intrinsics.areEqual(payMode, o.payMode)) return false;
            if (!Intrinsics.areEqual(deductions, o.deductions)) return false;
            if (!Intrinsics.areEqual(entries, o.entries)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = (from != null ? from.hashCode() : 0);
            result = result * 31 + (to != null ? to.hashCode() : 0);
            result = result * 31 + (income != null ? income.hashCode() : 0);
            result = result * 31 + (bonus != null ? bonus.hashCode() : 0);
            result = result * 31 + (paidOut != null ? paidOut.hashCode() : 0);
            result = result * 31 + (settlement != null ? settlement.hashCode() : 0);
            result = result * 31 + (collection != null ? collection.hashCode() : 0);
            result = result * 31 + (custody != null ? custody.hashCode() : 0);
            result = result * 31 + (net != null ? net.hashCode() : 0);
            result = result * 31 + (opening != null ? opening.hashCode() : 0);
            result = result * 31 + (closing != null ? closing.hashCode() : 0);
            result = result * 31 + (totalDue != null ? totalDue.hashCode() : 0);
            result = result * 31 + (payable != null ? payable.hashCode() : 0);
            result = result * 31 + (trips != null ? trips.hashCode() : 0);
            result = result * 31 + (blockAmount != null ? blockAmount.hashCode() : 0);
            result = result * 31 + (payMode != null ? payMode.hashCode() : 0);
            result = result * 31 + (deductions != null ? deductions.hashCode() : 0);
            result = result * 31 + entries.hashCode();
            return result;
        }

        @Override public String toString() {
            return "Summary(from=" + from
                + ", to=" + to
                + ", income=" + income
                + ", bonus=" + bonus
                + ", paidOut=" + paidOut
                + ", settlement=" + settlement
                + ", collection=" + collection
                + ", custody=" + custody
                + ", net=" + net
                + ", opening=" + opening
                + ", closing=" + closing
                + ", totalDue=" + totalDue
                + ", payable=" + payable
                + ", trips=" + trips
                + ", blockAmount=" + blockAmount
                + ", payMode=" + payMode
                + ", deductions=" + deductions
                + ", entries=" + entries
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.WalletPage.Summary
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Summary(java.lang.String a0, java.lang.String a1, java.lang.Long a2, java.lang.Long a3, java.lang.Long a4, java.lang.Long a5, java.lang.Long a6, java.lang.Long a7, java.lang.Long a8, java.lang.Long a9, java.lang.Long a10, java.lang.Long a11, java.lang.Long a12, java.lang.Integer a13, java.lang.Long a14, java.lang.String a15, java.lang.Long a16, java.util.List a17, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this((mask & 1) != 0 ? null : a0, (mask & 2) != 0 ? null : a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3, (mask & 16) != 0 ? null : a4, (mask & 32) != 0 ? null : a5, (mask & 64) != 0 ? null : a6, (mask & 128) != 0 ? null : a7, (mask & 256) != 0 ? null : a8, (mask & 512) != 0 ? null : a9, (mask & 1024) != 0 ? null : a10, (mask & 2048) != 0 ? null : a11, (mask & 4096) != 0 ? null : a12, (mask & 8192) != 0 ? null : a13, (mask & 16384) != 0 ? null : a14, (mask & 32768) != 0 ? null : a15, (mask & 65536) != 0 ? null : a16, (mask & 131072) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a17);
        }
        public Summary() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x3ffff, null);
        }
    }
}
