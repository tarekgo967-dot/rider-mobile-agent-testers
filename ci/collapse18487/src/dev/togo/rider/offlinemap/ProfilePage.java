package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.DownloadGuard;
import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.ProfileData;
import dev.togo.rider.offlinemap.ProfileRefreshClick;
import dev.togo.rider.offlinemap.ProfileStyle;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.RatingTint;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.SessionGate;
import dev.togo.rider.offlinemap.ShiftCounts;
import dev.togo.rider.offlinemap.ShiftWindow;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.source18419.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class ProfilePage extends FrameLayout {

    public static final int AVATAR_BG = 0xffff6b12;
    public static final int BG = 0xfff2f5f8;
    public static final int DANGER = 0xffbd3b43;
    public static final int FIELD_BG = 0xfffff5f8;
    public static final int IC_BG = 0xfffff5f8;
    public static final int IC_INK = 0xff354052;
    public static final int INK = 0xff111827;
    public static final int LINE = 0xffd0d6e0;
    public static final int MUTED = 0xff64748b;
    public static final int ORANGE = 0xfff26a1b;
    public static final int SECTION = 0xff7b8796;
    public static final int SHIFT_BG = 0xfff4f5f6;
    public static final int SHUT_BG = 0xffe7e9ee;
    public static final int SHUT_INK = 0xff9aa3af;
    public static final int SUCCESS_INK = 0xff5c4400;

    private final float density;
    private final Typeface digitsFace;
    private int insetBottom;
    private int insetTop;
    private Function0 onBack;
    private Function0 onDelete;
    private Function0 onOpenSettings;
    private Function0 onSave;
    private boolean open;
    private boolean ordersOnRight;
    private final ProfileStyle style;

    public ProfilePage(Context context, ProfileStyle style) {
        super(context);
        if (context == null) throw new NullPointerException("context");
        if (style == null) throw new NullPointerException("style");
        this.style = style;
        density = getResources().getDisplayMetrics().density;
        digitsFace = Typeface.create(Typeface.SANS_SERIF, 1);
        if (digitsFace == null) throw new NullPointerException("create(...)");
        ordersOnRight = true;
        setBackgroundColor(BG);
        setVisibility(8);
        setLayoutDirection(1);
        setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                if (v == null)
                    throw new NullPointerException("<anonymous parameter 0>");
                if (insets == null) throw new NullPointerException("insets");
                if (Build.VERSION.SDK_INT >= 30) {
                    Insets bars = insets.getInsets(
                        WindowInsets.Type.systemBars()
                            | WindowInsets.Type.displayCutout());
                    if (bars == null)
                        throw new NullPointerException("getInsets(...)");
                    setInsets(bars.top, bars.bottom);
                }
                return insets;
            }
        });
    }

    private void addScroll(LinearLayout column, int top, int side) {
        ScrollView scroll = new ScrollView(getContext());
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setOverScrollMode(2);
        column.setPadding(dp(side), dp(12), dp(side), dp(28));
        scroll.addView(column, new FrameLayout.LayoutParams(-1, -2));
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(-1, -1);
        lp.topMargin = dp(top);
        addView(scroll, lp);
    }

    private TextView avatar(String name, int size, float textSize,
                            int bg, int fg) {
        TextView t = txt(textSize, fg, RiderName.INSTANCE.initial(name), true);
        t.setGravity(17);
        t.setBackground(circle(bg, size));
        return t;
    }

    private View backButton(int bg, int tint, int size) {
        ImageView iv = new ImageView(getContext());
        iv.setImageResource(R.drawable.ic_back);
        iv.setColorFilter(tint);
        iv.setScaleX(-1.0f);
        iv.setBackground(circle(bg, size));
        iv.setPadding(dp(10), dp(10), dp(10), dp(10));
        iv.setContentDescription("رجوع");
        iv.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (onBack != null) onBack.invoke();
            }
        });
        return iv;
    }

    private View backButton(int bg, int tint) {
        return backButton(bg, tint, 44);
    }

    private GradientDrawable block(int color, float radius, float[] radii) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(0);
        if (radii != null) {
            d.setCornerRadii(radii);
        } else {
            d.setCornerRadius(dpf(radius));
        }
        d.setColor(color);
        return d;
    }

    private GradientDrawable block(int color, float radius) {
        return block(color, radius, null);
    }

    private View boxedField(String label, String value, boolean ltr) {
        LinearLayout col = new LinearLayout(getContext());
        col.setOrientation(1);
        col.addView(txt(12.0f, SECTION, label, true), matchWrap());
        TextView v = txt(16.0f, INK, value, false);
        v.setTypeface(Typefaces.INSTANCE.medium());
        v.setGravity(21);
        v.setBackground(block(FIELD_BG, 14.0f));
        v.setPadding(dp(16), 0, dp(16), 0);
        if (ltr) v.setTextDirection(3);
        LinearLayout.LayoutParams lp = matchWrap(6);
        lp.height = dp(52);
        col.addView(v, lp);
        return col;
    }

    private GradientDrawable circle(int color, int size) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(1);
        d.setColor(color);
        d.setSize(dp(size), dp(size));
        return d;
    }

    private String clock(long millis) {
        TimeZone tz = TimeZone.getTimeZone("Africa/Cairo");
        SimpleDateFormat fmt = new SimpleDateFormat("h:mm", Locale.US);
        fmt.setTimeZone(tz);
        Calendar cal = Calendar.getInstance(tz);
        cal.setTimeInMillis(millis);
        int hour = cal.get(11);
        String base = fmt.format(new Date(millis));
        return base + " " + (hour < 12 ? "ص" : "م");
    }

    private TextView clockLine(long start, long end) {
        String a = clock(start);
        String b = clock(end);
        String text = a + " إلى " + b;
        SpannableString span = new SpannableString(text);
        span.setSpan(new NumSpan(digitsFace, dpf(17.0f)), 0, a.length(), 33);
        span.setSpan(new NumSpan(digitsFace, dpf(17.0f)),
                     a.length() + 5, text.length(), 33);
        TextView t = txt(14.0f, INK, "", true);
        t.setText(span);
        t.setGravity(5);
        t.setTextDirection(4);
        return t;
    }

    private TextView countLine(int count) {
        String n = String.valueOf(count);
        SpannableString span = new SpannableString(n + " طلبًا");
        span.setSpan(new NumSpan(digitsFace, dpf(15.0f)), 0, n.length(), 33);
        TextView t = txt(13.0f, MUTED, "", true);
        t.setText(span);
        t.setGravity(5);
        t.setTextDirection(4);
        return t;
    }

    private TextView countsText(ShiftCounts counts, float numSize,
                                float textSize, int color) {
        String done = String.valueOf(counts.getDoneToday());
        String total = String.valueOf(counts.getTotal());
        String text = done + " من " + total + " طلبات";
        SpannableString span = new SpannableString(text);
        float px = dpf(numSize);
        int i1 = text.indexOf(done);
        span.setSpan(new NumSpan(digitsFace, px), i1, i1 + done.length(), 33);
        int i2 = text.indexOf(total, i1 + done.length());
        span.setSpan(new NumSpan(digitsFace, px), i2, i2 + total.length(), 33);
        TextView t = txt(textSize, color, "", true);
        t.setText(span);
        t.setGravity(17);
        t.setTextDirection(4);
        return t;
    }

    private TextView deleteButton(String label, int color, Integer bg) {
        TextView t = txt(14.0f, color, label, true);
        t.setGravity(17);
        if (bg != null) t.setBackground(block(bg.intValue(), 14.0f));
        t.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (onDelete != null) onDelete.invoke();
            }
        });
        return t;
    }

    private int dp(int v) {
        return (int) (v * density);
    }

    private float dpf(float v) {
        return v * density;
    }

    private View header(int titleColor, int backTint, int backBg) {
        FrameLayout bar = new FrameLayout(getContext());
        bar.setBackgroundColor(ORANGE);
        View spacer = new View(getContext());
        FrameLayout.LayoutParams slp =
            new FrameLayout.LayoutParams(dp(44), dp(44));
        slp.gravity = 19;
        slp.setMarginStart(dp(16));
        bar.addView(spacer, slp);
        FrameLayout.LayoutParams blp =
            new FrameLayout.LayoutParams(dp(44), dp(44));
        blp.gravity = 21;
        blp.setMarginEnd(dp(16));
        bar.addView(backButton(backBg, backTint), blp);
        TextView title = txt(18.0f, titleColor, "الملف الشخصي", true);
        title.setTextColor(-1);
        title.setGravity(17);
        bar.addView(title, new FrameLayout.LayoutParams(-1, -1));
        return bar;
    }

    private View iconRow(int icon, String label, String value) {
        FrameLayout frame = new FrameLayout(getContext());
        ImageView iv = new ImageView(getContext());
        iv.setImageResource(icon);
        iv.setColorFilter(IC_INK);
        iv.setBackground(block(IC_BG, 11.0f));
        iv.setPadding(dp(9), dp(9), dp(9), dp(9));
        FrameLayout.LayoutParams ilp =
            new FrameLayout.LayoutParams(dp(38), dp(38));
        ilp.gravity = 21;
        frame.addView(iv, ilp);
        TextView lab = txt(15.0f, INK, label, false);
        lab.setGravity(21);
        FrameLayout.LayoutParams llp =
            new FrameLayout.LayoutParams(-1, dp(52));
        llp.setMarginEnd(dp(52));
        frame.addView(lab, llp);
        TextView val = num(17.0f, INK, value);
        val.setGravity(19);
        FrameLayout.LayoutParams vlp =
            new FrameLayout.LayoutParams(-2, dp(52));
        vlp.gravity = 3;
        frame.addView(val, vlp);
        return frame;
    }

    private TextView idName(float size) {
        return txt(size, INK, "", true);
    }

    private TextView idPhone(float size) {
        TextView t = txt(size, MUTED, "", false);
        t.setTextDirection(3);
        return t;
    }

    private View infoLine(String label, String value) {
        FrameLayout frame = new FrameLayout(getContext());
        TextView lab = txt(14.0f, MUTED, label, false);
        lab.setGravity(21);
        frame.addView(lab, new FrameLayout.LayoutParams(-1, dp(46)));
        TextView val = num(14.0f, INK, value);
        val.setGravity(19);
        FrameLayout.LayoutParams vlp =
            new FrameLayout.LayoutParams(-2, dp(46));
        vlp.gravity = 3;
        frame.addView(val, vlp);
        return frame;
    }

    private String mapSize(long bytes) {
        return DownloadGuard.INSTANCE.mb(bytes) + " م.ب";
    }

    private LinearLayout.LayoutParams matchWrap(int top) {
        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = dp(top);
        return lp;
    }

    private LinearLayout.LayoutParams matchWrap() {
        return matchWrap(0);
    }

    private TextView num(float size, int color, String text) {
        TextView t = new TextView(getContext());
        t.setText(text);
        t.setTextSize(size);
        t.setTypeface(digitsFace);
        t.setTextColor(color);
        t.setTextDirection(3);
        t.setIncludeFontPadding(false);
        return t;
    }

    private TextView numberLine(String number, String label,
                                float numSize, float textSize, int color) {
        SpannableString span = new SpannableString(number + " " + label);
        span.setSpan(new NumSpan(digitsFace, dpf(numSize)),
                     0, number.length(), 33);
        TextView t = txt(textSize, color, "", true);
        t.setText(span);
        t.setGravity(17);
        t.setTextDirection(4);
        return t;
    }

    private LinearLayout row(int gravity) {
        LinearLayout r = new LinearLayout(getContext());
        r.setOrientation(0);
        r.setLayoutDirection(1);
        r.setGravity(gravity);
        return r;
    }

    private LinearLayout row() {
        return row(16);
    }

    private View rule() {
        View v = new View(getContext());
        v.setBackgroundColor(LINE);
        return v;
    }

    private LinearLayout.LayoutParams ruleLp(int top) {
        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1, dp(1));
        lp.topMargin = dp(top);
        return lp;
    }

    private LinearLayout.LayoutParams ruleLp() {
        return ruleLp(0);
    }

    private View ruledRow(String label, String value, boolean ltr) {
        LinearLayout col = new LinearLayout(getContext());
        col.setOrientation(1);
        col.addView(txt(12.0f, SECTION, label, true), matchWrap());
        TextView v = txt(17.0f, INK, value, false);
        v.setTypeface(Typefaces.INSTANCE.medium());
        if (ltr) v.setTextDirection(3);
        LinearLayout.LayoutParams lp = matchWrap(6);
        lp.height = dp(36);
        col.addView(v, lp);
        col.addView(rule(), ruleLp());
        return col;
    }

    private TextView saveButton(boolean enabled) {
        TextView t = txt(16.0f, enabled ? -1 : SHUT_INK, "حفظ", true);
        t.setGravity(17);
        t.setBackground(block(enabled ? ORANGE : SHUT_BG, 14.0f));
        t.setClickable(enabled);
        t.setEnabled(enabled);
        t.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (onSave != null) onSave.invoke();
                View found = findViewWithTag("rate");
                if (found != null) {
                    String text = ((EditText) found).getText().toString();
                    Double rate = toDoubleOrNull(text);
                    if (rate != null) {
                        RiderProfile.INSTANCE.saveRate(
                            getContext(), rate.doubleValue());
                    }
                }
                new Thread(new Runnable() {
                    public void run() {
                        pushProfile();
                    }
                }).start();
            }
        });
        return t;
    }

    private static Double toDoubleOrNull(String s) {
        try {
            return Double.valueOf(s);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private View scoreCell(Integer rating) {
        LinearLayout col = new LinearLayout(getContext());
        col.setOrientation(1);
        col.setGravity(17);
        TextView lab = txt(12.0f, SECTION, "تقييمك", true);
        lab.setGravity(17);
        col.addView(lab, matchWrap());
        col.addView(scoreValue(rating), matchWrap(2));
        return col;
    }

    private View scoreRow(Integer rating, Integer total, Integer month) {
        LinearLayout r = row(17);
        r.setLayoutDirection(0);
        View success = null;
        if (total != null && month != null) {
            success = successCard(total.intValue(), month.intValue());
        }
        View cell = scoreCell(rating);
        if (success != null) {
            LinearLayout.LayoutParams half =
                new LinearLayout.LayoutParams(0, -2, 1.0f);
            half.gravity = 16;
            r.addView(success, half);
            View ruleView = new View(getContext());
            ruleView.setBackgroundColor(LINE);
            r.addView(ruleView, new LinearLayout.LayoutParams(dp(1), -1));
            LinearLayout.LayoutParams half2 =
                new LinearLayout.LayoutParams(0, -2, 1.0f);
            half2.gravity = 16;
            r.addView(cell, half2);
        } else {
            LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(-2, -2);
            lp.gravity = 17;
            r.addView(cell, lp);
        }
        return r;
    }

    private TextView scoreValue(Integer rating) {
        if (rating != null) {
            TextView t = num(26.0f, RatingTint.INSTANCE.of(rating),
                             rating + "%");
            t.setGravity(17);
            return t;
        }
        TextView t = txt(15.0f, RatingTint.INSTANCE.getUNKNOWN(),
                         "غير متاح", true);
        t.setGravity(17);
        return t;
    }

    private TextView sectionLabel(String text) {
        TextView t = txt(12.0f, SECTION, text, true);
        t.setPadding(dp(4), 0, dp(4), 0);
        return t;
    }

    private View shiftBlock(ShiftWindow shift) {
        LinearLayout col = new LinearLayout(getContext());
        col.setOrientation(1);
        col.setGravity(16);
        col.setBackground(block(SHIFT_BG, 12.0f));
        col.setPadding(dp(14), dp(12), dp(14), dp(12));
        col.setMinimumHeight(dp(92));
        col.addView(txt(12.0f, SECTION, "المناوبة", true), matchWrap());
        if (shift != null) {
            col.addView(clockLine(shift.getStartsAtMillis(),
                                  shift.getEndsAtMillis()), matchWrap(4));
            col.addView(countLine(shift.getOrderCount()), matchWrap(2));
        } else {
            col.addView(txt(15.0f, MUTED,
                            "لا توجد مناوبة مجدولة حاليًا", true),
                        matchWrap(6));
        }
        return col;
    }

    private View spacer(int height) {
        View v = new View(getContext());
        v.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(height)));
        return v;
    }

    private View successCard(int total, int month) {
        LinearLayout col = new LinearLayout(getContext());
        col.setOrientation(1);
        col.setGravity(1);
        GradientDrawable bg = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[] { -0x820, -0x1248 });
        bg.setCornerRadius(dpf(12.0f));
        col.setBackground(bg);
        col.setPadding(dp(14), dp(10), dp(14), dp(10));
        col.addView(numberLine(String.valueOf(total), "طلب ناجح",
                               16.0f, 14.0f, SUCCESS_INK), matchWrap());
        col.addView(numberLine(String.valueOf(month), "هذا الشهر",
                               13.0f, 10.0f, -0xedd9c4), matchWrap(4));
        return col;
    }

    private TextView txt(float size, int color, String text, boolean bold) {
        TextView t = new TextView(getContext());
        t.setText(text);
        t.setTextSize(size);
        t.setTypeface(bold ? Typefaces.INSTANCE.bold()
                           : Typefaces.INSTANCE.regular());
        t.setTextColor(color);
        t.setGravity(5);
        t.setIncludeFontPadding(false);
        return t;
    }

    public static final class Bar extends View {
        private final float density;
        private int fill;
        private float fraction;
        private int gap;
        private final Paint paint;
        private int track;

        public Bar(Context context) {
            super(context);
            if (context == null) throw new NullPointerException("context");
            paint = new Paint(1);
            density = getResources().getDisplayMetrics().density;
            track = 0x33000000;
            fill = -0x1000000;
            gap = -0x1000000;
        }

        public int getFill() { return fill; }
        public float getFraction() { return fraction; }
        public int getGap() { return gap; }
        public int getTrack() { return track; }
        public void setFill(int fill) { this.fill = fill; }
        public void setFraction(float fraction) { this.fraction = fraction; }
        public void setGap(int gap) { this.gap = gap; }
        public void setTrack(int track) { this.track = track; }

        protected void onDraw(Canvas canvas) {
            if (canvas == null) throw new NullPointerException("canvas");
            float height = getHeight();
            float radius = height / 2.0f;
            paint.setColor(track);
            canvas.drawRoundRect(
                new RectF(0.0f, 0.0f, getWidth(), height),
                radius, radius, paint);
            if (fraction <= 0.0f) return;
            float gapWidth = density * 3.0f;
            float fillWidth = getWidth() * fraction;
            if (fillWidth < 0.0f) fillWidth = 0.0f;
            if (fillWidth > getWidth()) fillWidth = getWidth();
            float left = getWidth() - fillWidth;
            paint.setColor(fill);
            canvas.drawRoundRect(
                new RectF(left, 0.0f, getWidth(), height),
                radius, radius, paint);
            if (fillWidth > gapWidth * 2.0f && fillWidth < getWidth()) {
                paint.setColor(gap);
                canvas.drawRect(
                    new RectF(left - gapWidth, 0.0f, left, height), paint);
            }
        }
    }

    public static final class NumSpan extends MetricAffectingSpan {
        private final Typeface face;
        private final float sizePx;

        public NumSpan(Typeface face, float sizePx) {
            if (face == null) throw new NullPointerException("face");
            this.face = face;
            this.sizePx = sizePx;
        }

        public void updateDrawState(TextPaint tp) {
            if (tp == null) throw new NullPointerException("tp");
            tp.setTypeface(face);
            tp.setTextSize(sizePx);
        }

        public void updateMeasureState(TextPaint tp) {
            if (tp == null) throw new NullPointerException("tp");
            tp.setTypeface(face);
            tp.setTextSize(sizePx);
        }
    }

    private void buildHero(ProfileData data, boolean saveEnabled) {
        LinearLayout hero = new LinearLayout(getContext());
        hero.setOrientation(1);
        hero.setBackground(block(ORANGE, 0.0f));
        hero.setPadding(dp(20), 0, dp(20), dp(28));
        LinearLayout.LayoutParams headerLp = matchWrap();
        headerLp.height = dp(56);
        hero.addView(header(-1, 0x33ffffff, -1), headerLp);
        LinearLayout.LayoutParams avatarLp =
            new LinearLayout.LayoutParams(dp(84), dp(84));
        avatarLp.gravity = 5;
        avatarLp.topMargin = dp(18);
        hero.addView(avatar(data.getName(), 84, 34.0f, 0x33ffffff, -1),
                     avatarLp);
        TextView name = idName(27.0f);
        name.setText(data.getName());
        name.setTextColor(-1);
        hero.addView(name, matchWrap(14));
        String phone = data.getPhone();
        if (phone != null && phone.length() == 0) phone = null;
        if (phone != null) {
            TextView phoneView = idPhone(15.0f);
            phoneView.setText(phone);
            phoneView.setTextColor(-0x26000001);
            hero.addView(phoneView, matchWrap(4));
        }
        ShiftCounts counts = data.getCounts();
        if (counts != null) {
            LinearLayout countsRow = new LinearLayout(getContext());
            countsRow.setOrientation(0);
            countsRow.setGravity(85);
            countsRow.addView(num(62.0f, -1,
                                  String.valueOf(counts.getDoneToday())),
                              new LinearLayout.LayoutParams(-2, -2));
            TextView total = txt(17.0f, -0x19000001,
                                 " من " + counts.getTotal() + " طلبات",
                                 true);
            total.setGravity(80);
            LinearLayout.LayoutParams totalLp =
                new LinearLayout.LayoutParams(-2, -2);
            totalLp.bottomMargin = dp(10);
            totalLp.setMarginStart(dp(6));
            countsRow.addView(total, totalLp);
            hero.addView(countsRow, matchWrap(22));
            Bar bar = new Bar(getContext());
            bar.setFraction(counts.getPercent() / 100.0f);
            bar.setTrack(0x33ffffff);
            bar.setFill(-1);
            bar.setGap(ORANGE);
            LinearLayout.LayoutParams barLp =
                new LinearLayout.LayoutParams(-1, dp(8));
            barLp.topMargin = dp(12);
            hero.addView(bar, barLp);
            hero.addView(txt(12.0f, -0x33000001,
                             "منتهي النهارده من إجمالي المناوبة", false),
                         matchWrap(8));
        }
        LinearLayout card = new LinearLayout(getContext());
        card.setOrientation(1);
        float r = dpf(24.0f);
        card.setBackground(block(-1, 0.0f,
            new float[] { r, r, 0.0f, 0.0f, 0.0f, 0.0f, r, r }));
        card.setPadding(dp(20), dp(22), dp(20), dp(24));
        card.addView(sectionLabel("بياناتك"), matchWrap());
        card.addView(boxedField("الاسم", data.getName(), false),
                     matchWrap(10));
        String phone2 = data.getPhone();
        if (phone2 != null && phone2.length() == 0) phone2 = null;
        if (phone2 != null) {
            card.addView(boxedField("رقم الهاتف", phone2, true),
                         matchWrap(12));
        }
        card.addView(txt(12.0f, MUTED,
                         "تعديلاتك هنا على هذا الهاتف فقط.", false),
                     matchWrap(12));
        LinearLayout.LayoutParams rateLabelLp =
            new LinearLayout.LayoutParams(-1, -2);
        rateLabelLp.topMargin = dp(8);
        card.addView(txt(12.0f, MUTED,
                         "سعر الطلب الذي تتقاضاه من الشركة (ج.م)", false),
                     rateLabelLp);
        EditText rate = new EditText(getContext());
        rate.setTag("rate");
        rate.setHint("سعر الطلب الذي تتقاضاه من الشركة (ج.م)");
        rate.setTextColor(INK);
        rate.setTextSize(14.0f);
        rate.setGravity(5);
        rate.setInputType(0x2002);
        rate.setMaxLines(1);
        Double savedRate = RiderProfile.INSTANCE.rate(getContext());
        if (savedRate != null) rate.setText(String.valueOf(savedRate));
        LinearLayout.LayoutParams rateLp =
            new LinearLayout.LayoutParams(-1, dp(52));
        rateLp.topMargin = dp(6);
        card.addView(rate, rateLp);
        LinearLayout.LayoutParams saveLp = matchWrap(14);
        saveLp.height = dp(52);
        card.addView(saveButton(saveEnabled), saveLp);
        List<String[]> info = new ArrayList<String[]>();
        if (data.getBuildNumber() != null) {
            info.add(new String[] { "إصدار التطبيق",
                String.valueOf(data.getBuildNumber().longValue()) });
        }
        Long mapBytes = data.getMapBytes();
        if (mapBytes != null && mapBytes.longValue() <= 0L) mapBytes = null;
        if (mapBytes != null) {
            info.add(new String[] { "الخريطة على الجهاز",
                mapSize(mapBytes.longValue()) });
        }
        if (!info.isEmpty()) {
            card.addView(spacer(18));
            for (int i = 0; i < info.size(); i++) {
                if (i > 0) card.addView(rule(), ruleLp());
                card.addView(infoLine(info.get(i)[0], info.get(i)[1]),
                             matchWrap());
            }
        }
        card.addView(rule(), matchWrap(info.isEmpty() ? 18 : 0));
        LinearLayout.LayoutParams deleteLp = matchWrap(16);
        deleteLp.height = dp(50);
        card.addView(deleteButton("حذف الحساب", DANGER,
                                  Integer.valueOf(-0x41212)), deleteLp);
        LinearLayout root = new LinearLayout(getContext());
        root.setOrientation(1);
        root.addView(hero, new LinearLayout.LayoutParams(-1, -2));
        root.addView(card, new LinearLayout.LayoutParams(-1, -2));
        ScrollView scroll = new ScrollView(getContext());
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setOverScrollMode(2);
        scroll.addView(root, new FrameLayout.LayoutParams(-1, -2));
        addView(scroll, new FrameLayout.LayoutParams(-1, -1));
    }

    private void buildMinimal(ProfileData data, boolean saveEnabled) {
        FrameLayout.LayoutParams headerLp =
            new FrameLayout.LayoutParams(-1, dp(56));
        headerLp.gravity = 48;
        addView(header(INK, -1, INK), headerLp);
        LinearLayout column = new LinearLayout(getContext());
        column.setOrientation(1);
        LinearLayout identity = new LinearLayout(getContext());
        identity.setOrientation(1);
        identity.setGravity(1);
        identity.setPadding(dp(8), dp(8), dp(8), dp(8));
        identity.addView(avatar(data.getName(), 96, 38.0f, AVATAR_BG, -1),
                         new LinearLayout.LayoutParams(dp(96), dp(96)));
        TextView name = idName(26.0f);
        name.setText(data.getName());
        name.setGravity(17);
        identity.addView(name, matchWrap(12));
        String phone = data.getPhone();
        if (phone != null && phone.length() == 0) phone = null;
        if (phone != null) {
            TextView phoneView = idPhone(15.0f);
            phoneView.setText(phone);
            phoneView.setGravity(17);
            identity.addView(phoneView, matchWrap(6));
        }
        identity.addView(scoreRow(data.getRating(), data.getTotalSuccess(),
                                  data.getMonthSuccess()), matchWrap(24));
        if (data.getShift() != null) {
            identity.addView(shiftBlock(data.getShift()), matchWrap(18));
        }
        column.addView(identity, matchWrap());
        column.addView(spacer(12));
        column.addView(sectionLabel("بياناتك"), matchWrap());
        column.addView(rule(), ruleLp());
        column.addView(ruledRow("الاسم", data.getName(), false));
        String phone2 = data.getPhone();
        if (phone2 != null && phone2.length() == 0) phone2 = null;
        if (phone2 != null) {
            column.addView(ruledRow("رقم الهاتف", phone2, true));
        }
        column.addView(rule(), ruleLp());
        column.addView(txt(12.0f, MUTED,
                           "تعديلاتك هنا على هذا الهاتف فقط.", false),
                       matchWrap(14));
        LinearLayout.LayoutParams saveLp = matchWrap(18);
        saveLp.height = dp(54);
        column.addView(saveButton(saveEnabled), saveLp);
        List<String> info = new ArrayList<String>();
        if (data.getBuildNumber() != null) {
            info.add(String.valueOf(data.getBuildNumber().longValue()));
        }
        Long mapBytes = data.getMapBytes();
        if (mapBytes != null && mapBytes.longValue() <= 0L) mapBytes = null;
        if (mapBytes != null) {
            info.add(mapSize(mapBytes.longValue()));
        }
        if (!info.isEmpty()) {
            LinearLayout infoRow = row(17);
            StringBuilder joined = new StringBuilder();
            for (int i = 0; i < info.size(); i++) {
                if (i > 0) joined.append("  \u00b7  ");
                joined.append(info.get(i));
            }
            infoRow.addView(num(13.0f, SECTION, joined.toString()),
                            new LinearLayout.LayoutParams(-2, -2));
            column.addView(infoRow, matchWrap(32));
        }
        column.addView(spacer(28));
        column.addView(txt(12.0f, MUTED,
                           "حذف الحساب لا يمحو سجلات الشركة.", false),
                       matchWrap());
        LinearLayout.LayoutParams deleteLp = matchWrap(6);
        deleteLp.height = dp(48);
        column.addView(deleteButton("حذف الحساب", DANGER, null), deleteLp);
        addScroll(column, 56, 20);
    }

    private void buildStructured(ProfileData data, boolean saveEnabled) {
        FrameLayout.LayoutParams headerLp =
            new FrameLayout.LayoutParams(-1, dp(56));
        headerLp.gravity = 48;
        addView(header(INK, -1, INK), headerLp);
        LinearLayout column = new LinearLayout(getContext());
        column.setOrientation(1);
        FrameLayout identity = new FrameLayout(getContext());
        identity.setBackground(block(-1, 20.0f));
        identity.setPadding(dp(16), dp(14), dp(16), dp(14));
        identity.setMinimumHeight(dp(92));
        FrameLayout.LayoutParams avatarLp =
            new FrameLayout.LayoutParams(dp(60), dp(60));
        avatarLp.gravity = 21;
        identity.addView(avatar(data.getName(), 60, 26.0f, AVATAR_BG, -1),
                         avatarLp);
        LinearLayout identityText = new LinearLayout(getContext());
        identityText.setOrientation(1);
        identityText.setGravity(5);
        TextView name = idName(19.0f);
        name.setText(data.getName());
        identityText.addView(name, matchWrap());
        String phone = data.getPhone();
        if (phone != null && phone.length() == 0) phone = null;
        if (phone != null) {
            TextView phoneView = idPhone(13.0f);
            phoneView.setText(phone);
            identityText.addView(phoneView, matchWrap(8));
        }
        FrameLayout.LayoutParams textLp =
            new FrameLayout.LayoutParams(-1, -2);
        textLp.gravity = 21;
        textLp.setMarginEnd(dp(74));
        identity.addView(identityText, textLp);
        column.addView(identity, matchWrap());
        ShiftCounts counts = data.getCounts();
        if (counts != null) {
            column.addView(sectionLabel("المناوبة"), matchWrap(22));
            LinearLayout countsCard = new LinearLayout(getContext());
            countsCard.setOrientation(1);
            countsCard.setBackground(block(-1, 20.0f));
            countsCard.setPadding(dp(16), dp(4), dp(16), dp(4));
            countsCard.addView(iconRow(R.drawable.ic_orders,
                "منتهي النهارده",
                String.valueOf(counts.getDoneToday())));
            countsCard.addView(rule(), ruleLp());
            countsCard.addView(iconRow(R.drawable.ic_check,
                "إجمالي المناوبة",
                String.valueOf(counts.getTotal())));
            column.addView(countsCard, matchWrap(8));
        }
        column.addView(sectionLabel("بياناتك"), matchWrap(22));
        LinearLayout dataCard = new LinearLayout(getContext());
        dataCard.setOrientation(1);
        dataCard.setBackground(block(-1, 20.0f));
        dataCard.setPadding(dp(16), dp(16), dp(16), dp(16));
        dataCard.addView(boxedField("الاسم", data.getName(), false),
                         matchWrap());
        String phone2 = data.getPhone();
        if (phone2 != null && phone2.length() == 0) phone2 = null;
        if (phone2 != null) {
            dataCard.addView(boxedField("رقم الهاتف", phone2, true),
                             matchWrap(12));
        }
        dataCard.addView(txt(12.0f, MUTED,
                             "تعديلاتك هنا على هذا الهاتف فقط.", false),
                         matchWrap(12));
        LinearLayout.LayoutParams saveLp = matchWrap(14);
        saveLp.height = dp(52);
        dataCard.addView(saveButton(saveEnabled), saveLp);
        column.addView(dataCard, matchWrap(8));
        List<Object[]> info = new ArrayList<Object[]>();
        if (data.getBuildNumber() != null) {
            info.add(new Object[] { Integer.valueOf(R.drawable.ic_about),
                "إصدار التطبيق",
                String.valueOf(data.getBuildNumber().longValue()) });
        }
        Long mapBytes = data.getMapBytes();
        if (mapBytes != null && mapBytes.longValue() <= 0L) mapBytes = null;
        if (mapBytes != null) {
            info.add(new Object[] { Integer.valueOf(R.drawable.ic_locate),
                "الخريطة على الجهاز", mapSize(mapBytes.longValue()) });
        }
        if (!info.isEmpty()) {
            column.addView(sectionLabel("معلومات"), matchWrap(22));
            LinearLayout infoCard = new LinearLayout(getContext());
            infoCard.setOrientation(1);
            infoCard.setBackground(block(-1, 20.0f));
            infoCard.setPadding(dp(16), dp(4), dp(16), dp(4));
            for (int i = 0; i < info.size(); i++) {
                if (i > 0) infoCard.addView(rule(), ruleLp());
                infoCard.addView(iconRow(
                    ((Integer) info.get(i)[0]).intValue(),
                    (String) info.get(i)[1], (String) info.get(i)[2]));
            }
            column.addView(infoCard, matchWrap(8));
        }
        column.addView(sectionLabel("الحساب"), matchWrap(22));
        LinearLayout accountCard = new LinearLayout(getContext());
        accountCard.setOrientation(1);
        accountCard.setBackground(block(-1, 20.0f));
        accountCard.setPadding(dp(16), dp(16), dp(16), dp(16));
        accountCard.addView(txt(12.0f, MUTED,
                                "حذف الحساب لا يمحو سجلات الشركة.", false),
                            matchWrap());
        LinearLayout.LayoutParams deleteLp = matchWrap(12);
        deleteLp.height = dp(50);
        accountCard.addView(deleteButton("حذف الحساب", DANGER,
                                         Integer.valueOf(-0x41212)),
                            deleteLp);
        column.addView(accountCard, matchWrap(8));
        addScroll(column, 56, 16);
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
    public Function0 getOnDelete() { return onDelete; }
    public Function0 getOnOpenSettings() { return onOpenSettings; }
    public Function0 getOnSave() { return onSave; }
    public boolean getOrdersOnRight() { return ordersOnRight; }
    public boolean isPageOpen() { return open; }

    public void open() {
        open = true;
        setVisibility(0);
        requestApplyInsets();
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(140L).start();
    }

    private static boolean isBlank(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isWhitespace(s.charAt(i))) return false;
        }
        return true;
    }

    public void pushProfile() {
        try {
            Context context = getContext();
            String courierId = RiderProfile.INSTANCE.courierId(context);
            if (courierId != null && isBlank(courierId)) {
                String jwt = SessionGate.INSTANCE.ensureFresh(context);
                if (jwt != null && isBlank(jwt)) {
                    String name = RiderProfile.INSTANCE.name(context);
                    String phone = RiderProfile.INSTANCE.phone(context);
                    boolean working = RiderProfile.INSTANCE.working(context);
                    Double rate = RiderProfile.INSTANCE.rate(context);
                    if (rate == null) {
                        boolean ok = new GatewayClient(jwt).setProfile(
                            courierId, name, phone, rate.doubleValue(),
                            working).getOk();
                        Log.i("RiderOfflineMap", "profile-push ok=" + ok);
                    }
                }
            }
        } catch (Exception e) {
            Log.i("RiderOfflineMap", "profile-push failed");
        }
    }

    public void render(ProfileData data, boolean saveEnabled) {
        if (data == null) throw new NullPointerException("data");
        removeAllViews();
        switch (style) {
            case MINIMAL:
                buildMinimal(data, saveEnabled);
                break;
            case HERO:
                buildHero(data, saveEnabled);
                break;
            case STRUCTURED:
                buildStructured(data, saveEnabled);
                break;
            default:
                break;
        }
    }

    public void renderLegacy(String name, Integer rating, String phone) {
        if (name == null) throw new NullPointerException("name");
        removeAllViews();
        LinearLayout column = new LinearLayout(getContext());
        column.setOrientation(1);
        column.setPadding(dp(16), 0, dp(16), dp(16));
        FrameLayout header = new FrameLayout(getContext());
        header.setLayoutParams(new LinearLayout.LayoutParams(
            -1, dp(64) + insetTop));
        header.setPadding(0, insetTop, 0, 0);
        header.setBackgroundColor(ORANGE);
        TextView title = txt(20.0f, -1, "الملف الشخصي", true);
        title.setGravity(17);
        header.addView(title, new FrameLayout.LayoutParams(-1, -1));
        TextView refresh = new TextView(header.getContext());
        refresh.setText("\u27f3");
        refresh.setTextSize(22.0f);
        refresh.setTextColor(INK);
        refresh.setGravity(17);
        GradientDrawable refreshBg = new GradientDrawable();
        refreshBg.setShape(1);
        refreshBg.setColor(-1);
        refresh.setBackground(refreshBg);
        refresh.setClickable(true);
        refresh.setOnClickListener(new ProfileRefreshClick());
        FrameLayout.LayoutParams refreshLp =
            new FrameLayout.LayoutParams(dp(40), dp(40));
        refreshLp.gravity = 19;
        header.addView(refresh, refreshLp);
        TextView back = new TextView(header.getContext());
        back.setText("\u203a");
        back.setTextSize(22.0f);
        back.setTextColor(INK);
        back.setGravity(17);
        back.setClickable(true);
        back.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (onBack != null) onBack.invoke();
            }
        });
        FrameLayout.LayoutParams backLp =
            new FrameLayout.LayoutParams(dp(48), dp(48));
        backLp.gravity = 21;
        header.addView(back, backLp);
        column.addView(header);
        LinearLayout card = new LinearLayout(getContext());
        card.setOrientation(1);
        card.setBackground(block(-1, 18.0f));
        card.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout identityRow = new LinearLayout(getContext());
        identityRow.setOrientation(0);
        identityRow.setGravity(17);
        identityRow.addView(avatar(name, 64, 22.0f, AVATAR_BG, -1),
            new LinearLayout.LayoutParams(dp(64), dp(64)));
        TextView nameView = txt(19.0f, INK, name, true);
        nameView.setGravity(19);
        identityRow.addView(nameView, matchWrap(0));
        card.addView(identityRow,
                     new LinearLayout.LayoutParams(-1, -2));
        TextView ratingView;
        if (rating == null) {
            ratingView = txt(12.0f, MUTED, "التقييم غير متاح", true);
        } else {
            ratingView = num(13.0f, RatingTint.INSTANCE.of(rating),
                             rating + "%");
            ratingView.setTypeface(Typefaces.INSTANCE.bold());
        }
        ratingView.setGravity(17);
        ratingView.setPadding(dp(9), dp(2), dp(9), dp(2));
        ratingView.setBackground(
            block(rating == null ? SHUT_BG : IC_BG, 20.0f));
        LinearLayout.LayoutParams ratingLp =
            new LinearLayout.LayoutParams(-2, -2);
        ratingLp.gravity = 1;
        ratingLp.topMargin = dp(9);
        card.addView(ratingView, ratingLp);
        TextView edit = txt(15.0f, -1, "تعديل الملف من الإعدادات", true);
        edit.setGravity(17);
        edit.setBackground(block(ORANGE, 12.0f));
        edit.setPadding(0, dp(14), 0, dp(14));
        edit.setClickable(true);
        edit.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (onOpenSettings != null) onOpenSettings.invoke();
            }
        });
        LinearLayout.LayoutParams editLp =
            new LinearLayout.LayoutParams(-1, -2);
        editLp.topMargin = dp(18);
        card.addView(edit, editLp);
        LinearLayout.LayoutParams cardLp =
            new LinearLayout.LayoutParams(-1, -2);
        cardLp.topMargin = dp(8);
        column.addView(card, cardLp);
        addView(column, new FrameLayout.LayoutParams(-1, -1));
    }

    public void setInsets(int top, int bottom) {
        if (top == insetTop && bottom == insetBottom) return;
        insetTop = top;
        insetBottom = bottom;
        setPadding(0, top, 0, bottom);
    }

    public void setOnBack(Function0 onBack) { this.onBack = onBack; }
    public void setOnDelete(Function0 onDelete) { this.onDelete = onDelete; }
    public void setOnOpenSettings(Function0 onOpenSettings) {
        this.onOpenSettings = onOpenSettings;
    }
    public void setOnSave(Function0 onSave) { this.onSave = onSave; }
    public void setOrdersOnRight(boolean ordersOnRight) {
        this.ordersOnRight = ordersOnRight;
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.ProfilePage
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public ProfilePage(android.content.Context a0, dev.togo.rider.offlinemap.ProfileStyle a1, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, (mask & 2) != 0 ? dev.togo.rider.offlinemap.ProfileStyle.MINIMAL : a1);
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.ProfilePage بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.ProfilePage.Companion Companion = new dev.togo.rider.offlinemap.ProfilePage.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void render$default(dev.togo.rider.offlinemap.ProfilePage a0, dev.togo.rider.offlinemap.ProfileData a1, boolean a2, int a3, java.lang.Object a4) {
        dev.togo.rider.source18419.RemainingDefaults18482Source.ProfilePageDefault.render$default(a0, a1, a2, a3, a4);
        return;
    }
    public static final int access$getAVATAR_BG$cp() {
        int v0 = AVATAR_BG;
        return v0;
    }
    public static final int access$getBG$cp() {
        int v0 = BG;
        return v0;
    }
    public static final int access$getDANGER$cp() {
        int v0 = DANGER;
        return v0;
    }
    public static final int access$getFIELD_BG$cp() {
        int v0 = FIELD_BG;
        return v0;
    }
    public static final int access$getIC_BG$cp() {
        int v0 = IC_BG;
        return v0;
    }
    public static final int access$getIC_INK$cp() {
        int v0 = IC_INK;
        return v0;
    }
    public static final int access$getINK$cp() {
        int v0 = INK;
        return v0;
    }
    public static final int access$getLINE$cp() {
        int v0 = LINE;
        return v0;
    }
    public static final int access$getMUTED$cp() {
        int v0 = MUTED;
        return v0;
    }
    public static final int access$getORANGE$cp() {
        int v0 = ORANGE;
        return v0;
    }
    public static final int access$getSECTION$cp() {
        int v0 = SECTION;
        return v0;
    }
    public static final int access$getSHIFT_BG$cp() {
        int v0 = SHIFT_BG;
        return v0;
    }
    public static final int access$getSHUT_BG$cp() {
        int v0 = SHUT_BG;
        return v0;
    }
    public static final int access$getSHUT_INK$cp() {
        int v0 = SHUT_INK;
        return v0;
    }
    public static final int access$getSUCCESS_INK$cp() {
        int v0 = SUCCESS_INK;
        return v0;
    }
    public static final class Companion {

        private Companion() {
        }

        public final int getAVATAR_BG() {
            return ProfilePage.access$getAVATAR_BG$cp();
        }

        public final int getBG() {
            return ProfilePage.access$getBG$cp();
        }

        public final int getDANGER() {
            return ProfilePage.access$getDANGER$cp();
        }

        public final int getFIELD_BG() {
            return ProfilePage.access$getFIELD_BG$cp();
        }

        public final int getIC_BG() {
            return ProfilePage.access$getIC_BG$cp();
        }

        public final int getIC_INK() {
            return ProfilePage.access$getIC_INK$cp();
        }

        public final int getINK() {
            return ProfilePage.access$getINK$cp();
        }

        public final int getLINE() {
            return ProfilePage.access$getLINE$cp();
        }

        public final int getMUTED() {
            return ProfilePage.access$getMUTED$cp();
        }

        public final int getORANGE() {
            return ProfilePage.access$getORANGE$cp();
        }

        public final int getSECTION() {
            return ProfilePage.access$getSECTION$cp();
        }

        public final int getSHIFT_BG() {
            return ProfilePage.access$getSHIFT_BG$cp();
        }

        public final int getSHUT_BG() {
            return ProfilePage.access$getSHUT_BG$cp();
        }

        public final int getSHUT_INK() {
            return ProfilePage.access$getSHUT_INK$cp();
        }

        public final int getSUCCESS_INK() {
            return ProfilePage.access$getSUCCESS_INK$cp();
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
}
