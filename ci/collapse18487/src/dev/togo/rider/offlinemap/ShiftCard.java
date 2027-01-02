package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.source18419.*;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class ShiftCard extends LinearLayout {

    private final int INK;
    private final int MUT;
    private final LinearLayout body;
    private final float density;

            public ShiftCard(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = getResources().getDisplayMetrics().density;
        this.INK = -15656921;
        this.MUT = -10193781;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        this.body = linearLayout;
        setOrientation(1);
        setLayoutDirection(1);
        setPadding(dp(16), dp(8), dp(16), dp(8));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
    }

    private final int dp(int v) {
        return (int) (v * this.density);
    }

    private final TextView t(float size, int color, boolean bold) {
        TextView textView = new TextView(getContext());
        textView.setTextSize(size);
        Typefaces typefaces = Typefaces.INSTANCE;
        textView.setTypeface(bold ? typefaces.bold() : typefaces.regular());
        textView.setTextColor(color);
        textView.setGravity(5);
        textView.setTextDirection(4);
        textView.setIncludeFontPadding(false);
        return textView;
    }

    public static /* synthetic */ TextView t$default(ShiftCard shiftCard, float f, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return shiftCard.t(f, i, z);
    }

    private final LinearLayout box(int bg, int border) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(12));
        gradientDrawable.setColor(bg);
        gradientDrawable.setStroke(dp(1), border);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(12), dp(12), dp(12), dp(12));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(10);
        layoutParams.bottomMargin = dp(10);
        linearLayout.setLayoutParams(layoutParams);
        return linearLayout;
    }

    public final void render(ShiftCard.Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.body.removeAllViews();
        LinearLayout box = box(-1, -1906972);
        TextView t = t(15.0f, model.getTitleColor(), true);
        t.setText(model.getTitle());
        t.setGravity(model.getCentred() ? 17 : 5);
        box.addView(t);
        String subtitle = model.getSubtitle();
        if (subtitle != null) {
            TextView t$default = t$default(this, 13.0f, this.MUT, false, 4, null);
            t$default.setText(subtitle);
            t$default.setGravity(model.getCentred() ? 17 : 5);
            t$default.setPadding(0, dp(4), 0, 0);
            box.addView(t$default);
        }
        ShiftCard.Badge badge = model.getBadge();
        if (badge != null) {
            LinearLayout box2 = box(badge.getBg(), badge.getBorder());
            if (badge.getPill()) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.topMargin = dp(10);
                layoutParams.bottomMargin = dp(10);
                layoutParams.gravity = 5;
                box2.setLayoutParams(layoutParams);
                box2.setPadding(dp(10), dp(6), dp(10), dp(6));
            }
            TextView t2 = t(14.0f, badge.getFg(), true);
            t2.setText(badge.getText());
            t2.setGravity(badge.getPill() ? 17 : 5);
            box2.addView(t2);
            this.body.addView(box);
            this.body.addView(box2);
            String footer = model.getFooter();
            if (footer != null) {
                this.body.addView(footer(footer));
                return;
            }
            return;
        }
        ShiftCard.Orders orders = model.getOrders();
        if (orders != null) {
            this.body.addView(box);
            this.body.addView(ordersBox(orders));
            String footer2 = model.getFooter();
            if (footer2 != null) {
                this.body.addView(footer(footer2));
                return;
            }
            return;
        }
        this.body.addView(box);
        String footer3 = model.getFooter();
        if (footer3 != null) {
            this.body.addView(footer(footer3));
        }
    }

    private final TextView footer(String text) {
        TextView t$default = t$default(this, 12.0f, this.MUT, false, 4, null);
        t$default.setText(text);
        t$default.setPadding(0, dp(4), 0, dp(8));
        return t$default;
    }

    private final LinearLayout ordersBox(ShiftCard.Orders orders) {
        LinearLayout box = box(-1, -1906972);
        TextView t = t(15.0f, this.INK, true);
        t.setText("طلبات المناوبة (" + orders.getCount() + ")");
        box.addView(t);
        int i = 0;
        for (Object obj : orders.getRows()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            linearLayout.setLayoutDirection(1);
            linearLayout.setPadding(0, dp(4), 0, dp(4));
            if (i > 0) {
                View view = new View(getContext());
                view.setBackgroundColor(-1117969);
                linearLayout.addView(view, new LinearLayout.LayoutParams(dp(1), -1));
            }
            TextView t$default = t$default(this, 13.0f, this.INK, false, 4, null);
            t$default.setText(str);
            t$default.setTextDirection(3);
            linearLayout.addView(t$default);
            TextView t$default2 = t$default(this, 13.0f, this.MUT, false, 4, null);
            t$default2.setText(str2);
            t$default2.setPadding(dp(8), 0, 0, 0);
            linearLayout.addView(t$default2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            box.addView(linearLayout);
            i = i2;
        }
        return box;
    }

    public final void noPlan() {
        render(new ShiftCard.Model("لا توجد مناوبة مجدولة حاليًا", -11575957, null, null, null, null, true, 60, null));
    }

    public final void beforeStart(int minutesToStart, String startTime, String endTime, int count) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        render(new ShiftCard.Model(startText(minutesToStart, startTime), 0, startTime + " إلى " + endTime + " · " + count + " طلبًا", null, null, null, false, 122, null));
    }

    public final void lateUnstarted(int minutesPast) {
        render(new ShiftCard.Model("تأخر البدء " + minutesPast + " دقيقة", -5366756, "لم تبدأ المناوبة بعد", null, null, null, false, 120, null));
    }

    public final void inWindow(String readinessEnd) {
        render(new ShiftCard.Model("المناوبة قائمة", 0, readinessEnd != null ? "الجاهزية حتى " + readinessEnd : null, null, null, null, false, 122, null));
    }

    public final void inWindowWithOrders(String readinessEnd, List rows, int count) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        render(new ShiftCard.Model("المناوبة قائمة", 0, readinessEnd != null ? "الجاهزية حتى " + readinessEnd : null, null, new ShiftCard.Orders(count, rows), null, false, 106, null));
    }

    public final void lateAssignment(String readinessEnd) {
        render(new ShiftCard.Model("المناوبة قائمة", 0, readinessEnd != null ? "الجاهزية حتى " + readinessEnd : null, new ShiftCard.Badge("أُسندت الطلبات متأخرة من الإدارة", -1116933, -14398864, -3547921, false, 16, null), null, null, false, 114, null));
    }

    public final void prepUnknown(String readinessEnd) {
        render(new ShiftCard.Model("المناوبة قائمة", 0, readinessEnd != null ? "الجاهزية حتى " + readinessEnd : null, new ShiftCard.Badge("غير محسوم بعد", -723466, -11575957, -2695967, true), null, null, false, 114, null));
    }

    public final void extensionPending(String readinessEnd) {
        render(new ShiftCard.Model("المناوبة قائمة", 0, readinessEnd != null ? "الجاهزية حتى " + readinessEnd : null, new ShiftCard.Badge("طلب التمديد قيد المراجعة", -2327, -7778281, -998263, false, 16, null), null, null, false, 114, null));
    }

    public final void extensionApproved(String readinessEnd) {
        render(new ShiftCard.Model("المناوبة قائمة", 0, readinessEnd != null ? "الجاهزية حتى " + readinessEnd : null, new ShiftCard.Badge("تمت الموافقة على التمديد", -1181457, -14718157, -4201528, false, 16, null), null, null, false, 114, null));
    }

    public final void extensionRejected(String readinessEnd) {
        render(new ShiftCard.Model("المناوبة قائمة", 0, readinessEnd != null ? "الجاهزية حتى " + readinessEnd : null, new ShiftCard.Badge("رُفض طلب التمديد", -723466, -11575957, -2695967, false, 16, null), null, null, false, 114, null));
    }

    public final String startText(int minutes, String startTime) {
        String str;
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        if (minutes <= 0) {
            return "تبدأ المناوبة الآن";
        }
        if (minutes >= 120) {
            return "تبدأ المناوبة الساعة " + startTime;
        }
        if (minutes < 60) {
            return "تبدأ المناوبة بعد " + minutesWord(minutes);
        }
        int i = minutes / 60;
        int i2 = minutes % 60;
        if (i2 > 0) {
            str = " و" + minutesWord(i2);
        } else {
            str = "";
        }
        return "تبدأ المناوبة بعد ساعة" + str;
    }

    private final String minutesWord(int n) {
        if (n == 1) {
            return "دقيقة";
        }
        if (n == 2) {
            return "دقيقتين";
        }
        if (n <= 10) {
            return n + " دقائق";
        }
        return n + " دقيقة";
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    static android.widget.TextView t$default(dev.togo.rider.offlinemap.ShiftCard a0, float a1, int a2, boolean a3, int a4, java.lang.Object a5) {
        android.widget.TextView p0 = t$default((dev.togo.rider.offlinemap.ShiftCard) a0, a1, a2, a3, a4, a5);
        return p0;
    }
    public final class Badge {

        protected final String text;
        protected final int bg;
        protected final int fg;
        protected final int border;
        protected final boolean pill;

        public Badge(String text, int bg, int fg, int border, boolean pill) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.bg = bg;
            this.fg = fg;
            this.border = border;
            this.pill = pill;
        }

        public final String getText() { return text; }
        public final String component1() { return text; }
        public final int getBg() { return bg; }
        public final int component2() { return bg; }
        public final int getFg() { return fg; }
        public final int component3() { return fg; }
        public final int getBorder() { return border; }
        public final int component4() { return border; }
        public final boolean getPill() { return pill; }
        public final boolean component5() { return pill; }
        public final ShiftCard.Badge copy(String text, int bg, int fg, int border, boolean pill) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new ShiftCard.Badge(text, bg, fg, border, pill);
        }

        public static ShiftCard.Badge copy$default(ShiftCard.Badge self, String text, int bg, int fg, int border, boolean pill,
                int mask, Object marker) {
            if ((mask & 1) != 0) text = self.text;
            if ((mask & 2) != 0) bg = self.bg;
            if ((mask & 4) != 0) fg = self.fg;
            if ((mask & 8) != 0) border = self.border;
            if ((mask & 16) != 0) pill = self.pill;
            return self.copy(text, bg, fg, border, pill);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof ShiftCard.Badge)) return false;
            ShiftCard.Badge o = (ShiftCard.Badge) other;
            if (!Intrinsics.areEqual(text, o.text)) return false;
            if (bg != o.bg) return false;
            if (fg != o.fg) return false;
            if (border != o.border) return false;
            if (pill != o.pill) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = text.hashCode();
            result = result * 31 + bg;
            result = result * 31 + fg;
            result = result * 31 + border;
            result = result * 31 + Boolean.hashCode(pill);
            return result;
        }

        @Override public String toString() {
            return "Badge(text=" + text
                + ", bg=" + bg
                + ", fg=" + fg
                + ", border=" + border
                + ", pill=" + pill
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.ShiftCard.Badge
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Badge(java.lang.String a0, int a1, int a2, int a3, boolean a4, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, a1, a2, a3, (mask & 16) != 0 ? false : a4);
        }
    }
    public final class Orders {

        protected final int count;
        protected final List rows;

        public Orders(int count, List rows) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            this.count = count;
            this.rows = rows;
        }

        public final int getCount() { return count; }
        public final int component1() { return count; }
        public final List getRows() { return rows; }
        public final List component2() { return rows; }
        public final ShiftCard.Orders copy(int count, List rows) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            return new ShiftCard.Orders(count, rows);
        }

        public static ShiftCard.Orders copy$default(ShiftCard.Orders self, int count, List rows,
                int mask, Object marker) {
            if ((mask & 1) != 0) count = self.count;
            if ((mask & 2) != 0) rows = self.rows;
            return self.copy(count, rows);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof ShiftCard.Orders)) return false;
            ShiftCard.Orders o = (ShiftCard.Orders) other;
            if (count != o.count) return false;
            if (!Intrinsics.areEqual(rows, o.rows)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = count;
            result = result * 31 + rows.hashCode();
            return result;
        }

        @Override public String toString() {
            return "Orders(count=" + count
                + ", rows=" + rows
                + ")";
        }
    }
    public final class Model {

        protected final String title;
        protected final int titleColor;
        protected final String subtitle;
        protected final ShiftCard.Badge badge;
        protected final ShiftCard.Orders orders;
        protected final String footer;
        protected final boolean centred;

        public Model(String title, int titleColor, String subtitle, ShiftCard.Badge badge, ShiftCard.Orders orders, String footer, boolean centred) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            this.titleColor = titleColor;
            this.subtitle = subtitle;
            this.badge = badge;
            this.orders = orders;
            this.footer = footer;
            this.centred = centred;
        }

        public final String getTitle() { return title; }
        public final String component1() { return title; }
        public final int getTitleColor() { return titleColor; }
        public final int component2() { return titleColor; }
        public final String getSubtitle() { return subtitle; }
        public final String component3() { return subtitle; }
        public final ShiftCard.Badge getBadge() { return badge; }
        public final ShiftCard.Badge component4() { return badge; }
        public final ShiftCard.Orders getOrders() { return orders; }
        public final ShiftCard.Orders component5() { return orders; }
        public final String getFooter() { return footer; }
        public final String component6() { return footer; }
        public final boolean getCentred() { return centred; }
        public final boolean component7() { return centred; }
        public final ShiftCard.Model copy(String title, int titleColor, String subtitle, ShiftCard.Badge badge, ShiftCard.Orders orders, String footer, boolean centred) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new ShiftCard.Model(title, titleColor, subtitle, badge, orders, footer, centred);
        }

        public static ShiftCard.Model copy$default(ShiftCard.Model self, String title, int titleColor, String subtitle, ShiftCard.Badge badge, ShiftCard.Orders orders, String footer, boolean centred,
                int mask, Object marker) {
            if ((mask & 1) != 0) title = self.title;
            if ((mask & 2) != 0) titleColor = self.titleColor;
            if ((mask & 4) != 0) subtitle = self.subtitle;
            if ((mask & 8) != 0) badge = self.badge;
            if ((mask & 16) != 0) orders = self.orders;
            if ((mask & 32) != 0) footer = self.footer;
            if ((mask & 64) != 0) centred = self.centred;
            return self.copy(title, titleColor, subtitle, badge, orders, footer, centred);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof ShiftCard.Model)) return false;
            ShiftCard.Model o = (ShiftCard.Model) other;
            if (!Intrinsics.areEqual(title, o.title)) return false;
            if (titleColor != o.titleColor) return false;
            if (!Intrinsics.areEqual(subtitle, o.subtitle)) return false;
            if (!Intrinsics.areEqual(badge, o.badge)) return false;
            if (!Intrinsics.areEqual(orders, o.orders)) return false;
            if (!Intrinsics.areEqual(footer, o.footer)) return false;
            if (centred != o.centred) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = title.hashCode();
            result = result * 31 + titleColor;
            result = result * 31 + (subtitle != null ? subtitle.hashCode() : 0);
            result = result * 31 + (badge != null ? badge.hashCode() : 0);
            result = result * 31 + (orders != null ? orders.hashCode() : 0);
            result = result * 31 + (footer != null ? footer.hashCode() : 0);
            result = result * 31 + Boolean.hashCode(centred);
            return result;
        }

        @Override public String toString() {
            return "Model(title=" + title
                + ", titleColor=" + titleColor
                + ", subtitle=" + subtitle
                + ", badge=" + badge
                + ", orders=" + orders
                + ", footer=" + footer
                + ", centred=" + centred
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.ShiftCard.Model
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Model(java.lang.String a0, int a1, java.lang.String a2, dev.togo.rider.offlinemap.ShiftCard.Badge a3, dev.togo.rider.offlinemap.ShiftCard.Orders a4, java.lang.String a5, boolean a6, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, (mask & 2) != 0 ? -15656921 : a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3, (mask & 16) != 0 ? null : a4, (mask & 32) != 0 ? "\u064a\u0639\u0645\u0644 \u0627\u0644\u0645\u0646\u0628\u0651\u0647 \u0648\u0627\u0644\u062a\u0637\u0628\u064a\u0642 \u0645\u0641\u062a\u0648\u062d \u0641\u0642\u0637." : a5, (mask & 64) != 0 ? false : a6);
        }
    }
}
