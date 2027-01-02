package dev.togo.rider.offlinemap;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Insets;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.UpdateController;
import dev.togo.rider.source18419.*;
import kotlin.jvm.functions.Function0;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class AboutPage extends FrameLayout {

    private final String SHARE_URL =
        "https://backend-control.togo-rider.pages.dev/install.html";
    private final String TAG = "RiderAbout";
    private final LinearLayout column;
    private final float density;
    private View headerView;
    private int insetTop;
    private Function0 onCheckUpdate;
    private Function0 onClose;
    private Function0 onStartTour;
    private boolean open;
    private TextView statusLine;
    private String version = "";

    public AboutPage(Context context) {
        super(context);
        if (context == null) throw new NullPointerException("context");
        density = getResources().getDisplayMetrics().density;
        column = new LinearLayout(context);
        setBackgroundColor(-1);
        setVisibility(8);
        LinearLayout root = new LinearLayout(context);
        root.setOrientation(1);
        root.setBackgroundColor(-1);
        headerView = header();
        root.addView(headerView, new LinearLayout.LayoutParams(-1, dp(64)));
        ScrollView scroll = new ScrollView(context);
        scroll.setFillViewport(true);
        column.setOrientation(1);
        column.setPadding(dp(14), dp(6), dp(14), dp(24));
        scroll.addView(column, new FrameLayout.LayoutParams(-1, -2));
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        addView(root, new FrameLayout.LayoutParams(-1, -1));
        build();
    }

    private int dp(int value) {
        return (int) (value * density);
    }

    private void applyInsetsNow() {
        if (Build.VERSION.SDK_INT < 30) return;
        WindowInsets insets = getRootWindowInsets();
        if (insets == null) return;
        Insets bars = insets.getInsets(
            WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
        if (bars == null) return;
        insetTop = bars.top;
        if (headerView != null) {
            LinearLayout.LayoutParams lp =
                (LinearLayout.LayoutParams) headerView.getLayoutParams();
            if (lp == null) throw new NullPointerException(
                "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            lp.height = dp(64) + insetTop;
            headerView.setLayoutParams(lp);
            headerView.setPadding(0, insetTop, 0, 0);
        }
        column.setPadding(dp(14), dp(6), dp(14), dp(24) + bars.bottom);
    }

    public final void open() {
        open = true;
        setVisibility(0);
        requestApplyInsets();
        applyInsetsNow();
        setAlpha(0f);
        animate().alpha(1.0f).setDuration(140).start();
    }

    public final void close() {
        open = false;
        animate().alpha(0f).setDuration(120).withEndAction(new Runnable() {
            @Override
            public void run() {
                if (!open) setVisibility(8);
            }
        }).start();
    }

    public final boolean isPageOpen() {
        return open;
    }

    public final Function0 getOnClose() {
        return onClose;
    }

    public final void setOnClose(Function0 value) {
        onClose = value;
    }

    public final Function0 getOnCheckUpdate() {
        return onCheckUpdate;
    }

    public final void setOnCheckUpdate(Function0 value) {
        onCheckUpdate = value;
    }

    public final Function0 getOnStartTour() {
        return onStartTour;
    }

    public final void setOnStartTour(Function0 value) {
        onStartTour = value;
    }

    public final void setVersion(String value) {
        if (value == null) throw new NullPointerException("value");
        version = value;
        build();
    }

    public final void setUpdateStatus(String text) {
        if (statusLine != null) {
            statusLine.setText(text != null ? text : "");
        }
        if (statusLine != null) {
            statusLine.setVisibility(
                text != null && text.length() != 0 ? 0 : 8);
        }
    }

    private void build() {
        while (column.getChildCount() > 0) column.removeViewAt(0);
        column.addView(updateRow());
        column.addView(tourRow());
        column.addView(shareRow());
        TextView status = txt(13.0f, ProfilePage.Companion.getMUTED(), "", false);
        status.setGravity(0x11);
        status.setVisibility(8);
        status.setPadding(0, dp(10), 0, 0);
        statusLine = status;
        column.addView(status);
        column.addView(section(
            "\u062d\u0642\u0648\u0642 \u0627\u0644\u062e\u0631\u0627\u0626\u0637",
            credits(), true));
        column.addView(section(
            "\u0645\u0639\u0644\u0648\u0645\u0627\u062a \u0627\u0644\u062a\u0637\u0628\u064a\u0642",
            appInfo(), true));
    }

    private View row(String title, String subtitle, OnClickListener click,
                     boolean chevron) {
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(0);
        row.setLayoutDirection(1);
        GradientDrawable bg = new GradientDrawable();
        bg.setShape(0);
        bg.setCornerRadius(dp(14));
        bg.setColor(ProfilePage.Companion.getFIELD_BG());
        row.setBackground(bg);
        row.setPadding(dp(14), dp(14), dp(14), dp(14));
        row.setClickable(true);
        row.setOnClickListener(click);
        LinearLayout.LayoutParams rowLp = new LinearLayout.LayoutParams(-1, -2);
        rowLp.topMargin = dp(8);
        row.setLayoutParams(rowLp);
        LinearLayout texts = new LinearLayout(row.getContext());
        texts.setOrientation(1);
        texts.addView(txt(15.0f, ProfilePage.Companion.getINK(), title, true));
        TextView sub = txt(12.0f, ProfilePage.Companion.getMUTED(), subtitle, false);
        sub.setPadding(0, dp(4), 0, 0);
        texts.addView(sub);
        row.addView(texts, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (chevron) {
            ImageView icon = new ImageView(row.getContext());
            icon.setImageResource(R.drawable.ic_chevron_left);
            icon.setColorFilter(ProfilePage.Companion.getMUTED());
            icon.setScaleType(ImageView.ScaleType.CENTER);
            row.addView(icon, new LinearLayout.LayoutParams(dp(24), -2));
        }
        return row;
    }

    private View tourRow() {
        return row("\u0634\u0631\u062d \u0627\u0644\u062a\u0637\u0628\u064a\u0642",
            "\u062c\u0648\u0644\u0629 \u0633\u0631\u064a\u0639\u0629 \u0641\u064a \u0634\u0627\u0634\u0627\u062a \u0627\u0644\u062a\u0637\u0628\u064a\u0642",
            new OnClickListener() {
                @Override
                public void onClick(View v) {
                    Log.i(TAG, "about-tour tapped");
                    if (onStartTour != null) onStartTour.invoke();
                }
            }, false);
    }

    private View shareRow() {
        return row("\u0645\u0634\u0627\u0631\u0643\u0629 \u062a\u0637\u0628\u064a\u0642 ToGo",
            "\u0623\u0631\u0633\u0644 \u0631\u0627\u0628\u0637 \u0627\u0644\u062a\u0637\u0628\u064a\u0642 \u0644\u063a\u064a\u0631\u0643",
            new OnClickListener() {
                @Override
                public void onClick(View v) {
                    shareApp();
                }
            }, false);
    }

    private void shareApp() {
        String url = SHARE_URL;
        String text = "\u062c\u0631\u0651\u0628 \u062a\u0637\u0628\u064a\u0642 ToGo \ud83d\ude9a \u2014 \u062a\u0637\u0628\u064a\u0642 \u0644\u0644\u0645\u0646\u0627\u062f\u064a\u0628 \u064a\u0646\u0638\u0651\u0645 \u0645\u0633\u0627\u0631 \u0627\u0644\u062a\u0648\u0635\u064a\u0644 \u0648\u064a\u062d\u0633\u0628 \u0645\u0633\u062a\u062d\u0642\u0627\u062a\u0643:\n" + url;
        Log.i(TAG, "about-share url=" + url);
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.SUBJECT",
                "\u062a\u0637\u0628\u064a\u0642 ToGo");
            intent.putExtra("android.intent.extra.TEXT", text);
            getContext().startActivity(Intent.createChooser(intent,
                "\u0645\u0634\u0627\u0631\u0643\u0629 \u062a\u0637\u0628\u064a\u0642 ToGo"));
        } catch (Throwable e) {
            Object service = getContext().getSystemService("clipboard");
            ClipboardManager clipboard = service instanceof ClipboardManager
                ? (ClipboardManager) service : null;
            if (clipboard != null) {
                clipboard.setPrimaryClip(ClipData.newPlainText("ToGo", url));
            }
            Log.i(TAG, "about-share fallback=clipboard ok=" + (clipboard != null));
            Toast.makeText(getContext(),
                "\u0646\u064f\u0633\u062e \u0631\u0627\u0628\u0637 \u0627\u0644\u062a\u0637\u0628\u064a\u0642",
                1).show();
        }
    }

    private View updateRow() {
        return row("\u0641\u062d\u0635 \u062a\u062d\u062f\u064a\u062b \u0627\u0644\u062a\u0637\u0628\u064a\u0642",
            "\u0627\u0628\u062d\u062b \u0639\u0646 \u0646\u0633\u062e\u0629 \u062c\u062f\u064a\u062f\u0629 \u0648\u062d\u062f\u0651\u062b \u0628\u0623\u0645\u0627\u0646",
            new OnClickListener() {
                @Override
                public void onClick(View v) {
                    setUpdateStatus(
                        "\u062c\u0627\u0631\u064d \u0627\u0644\u0628\u062d\u062b \u0639\u0646 \u062a\u062d\u062f\u064a\u062b\u2026");
                    if (onCheckUpdate != null) onCheckUpdate.invoke();
                }
            }, true);
    }

    private View section(String title, String body, boolean linked) {
        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        GradientDrawable bg = new GradientDrawable();
        bg.setShape(0);
        bg.setCornerRadius(dp(14));
        bg.setColor(-1);
        bg.setStroke(dp(1), -0x1b1712);
        box.setBackground(bg);
        box.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = dp(10);
        box.setLayoutParams(lp);
        box.addView(txt(13.5f, ProfilePage.Companion.getINK(), title, true));
        TextView bodyView = txt(12.5f, ProfilePage.Companion.getMUTED(), "", false);
        bodyView.setText(linked ? Html.fromHtml(body, 0) : body);
        if (linked) {
            bodyView.setMovementMethod(LinkMovementMethod.getInstance());
            bodyView.setLinkTextColor(ProfilePage.Companion.getORANGE());
        }
        bodyView.setPadding(0, dp(8), 0, 0);
        box.addView(bodyView);
        return box;
    }

    private String credits() {
        return "\u0628\u064a\u0627\u0646\u0627\u062a \u0627\u0644\u062e\u0631\u064a\u0637\u0629 \u00a9 \u0645\u0633\u0627\u0647\u0645\u0648 <a href=\"https://www.openstreetmap.org/copyright\">OpenStreetMap</a>\u060c \u0645\u062a\u0627\u062d\u0629 \u062a\u062d\u062a \u0631\u062e\u0635\u0629 <a href=\"https://opendatacommons.org/licenses/odbl/1-0/\">ODbL</a>.<br>\u0627\u0644\u0628\u0644\u0627\u0637\u0627\u062a: <a href=\"https://openfreemap.org\">OpenFreeMap</a> \u00b7 <a href=\"https://www.openmaptiles.org/\">OpenMapTiles</a>.";
    }

    private static String ltr(String s) {
        return "\u202a" + s + "\u202c";
    }

    private static String substringAfter(String s, String delimiter) {
        int idx = s.indexOf(delimiter);
        return idx < 0 ? s : s.substring(idx + delimiter.length());
    }

    private static String substringBefore(String s, String delimiter) {
        int idx = s.indexOf(delimiter);
        return idx < 0 ? s : s.substring(0, idx);
    }

    private String appInfo() {
        String v = version.length() == 0
            ? "\u063a\u064a\u0631 \u0645\u062a\u0627\u062d" : version;
        String channel = substringBefore(
            substringAfter(UpdateController.Companion.getCHANNEL(), "://"), "/");
        return "\u0627\u0644\u0625\u0635\u062f\u0627\u0631: " + ltr(v)
            + "<br>\u0642\u0646\u0627\u0629 \u0627\u0644\u062a\u062d\u062f\u064a\u062b: "
            + ltr(channel);
    }

    private View header() {
        FrameLayout bar = new FrameLayout(getContext());
        bar.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(48)));
        bar.setBackgroundColor(-0x8bea);
        TextView title = txt(19.0f, -1,
            "\u0639\u0646 \u0627\u0644\u062a\u0637\u0628\u064a\u0642", true);
        title.setGravity(0x11);
        bar.addView(title, new FrameLayout.LayoutParams(-1, -1));
        TextView back = new TextView(bar.getContext());
        back.setText("\u2192");
        back.setTextSize(22.0f);
        back.setTextColor(-1);
        back.setGravity(0x11);
        GradientDrawable circle = new GradientDrawable();
        circle.setShape(1);
        circle.setColor(ProfilePage.Companion.getFIELD_BG());
        back.setBackground(circle);
        back.setClickable(true);
        back.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (onClose != null) onClose.invoke();
            }
        });
        FrameLayout.LayoutParams backLp =
            new FrameLayout.LayoutParams(dp(40), dp(40));
        backLp.gravity = 0x15;
        bar.addView(back, backLp);
        return bar;
    }

    private TextView txt(float size, int color, String text, boolean bold) {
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
}
