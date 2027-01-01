package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.ShiftCard;
import dev.togo.rider.offlinemap.Typefaces;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18448: نقل وحدة ShiftCard كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس INK/MUT/body/density والنصوص والألوان والمقاسات وفروع render (badge قبل orders، pill، footer) وordersBox وbox/t/dp وnoPlan/beforeStart/lateUnstarted/inWindow/inWindowWithOrders/lateAssignment/prepUnknown/extensionPending/extensionApproved/extensionRejected/startText/minutesWord بنفس التوقيعات والماسكات في كونستركتورات Model/Badge الـsynthetic. jadx سمّى ثابت MUT باسم ProfileView.MUTED وثابت خلفية الشارة باسم ProfileView.SHIFT_BG فأُعيدا حرفيًا (-10193781 و-723466) من smali. تحقق: ShiftCard بلا أي مرجع وارد في smali (بحث Ldev/togo/rider/offlinemap/ShiftCard; لا يظهر إلا في ملفه) وبيانات Model/Badge/Orders منقولة أصلًا (18440)؛ فهو View ميت حاليًا لكنه اتنقل كاملًا بلا حذف ولا تغيير سلوك، وt$default فضلت في الغلاف بتوقيعها الأصلي وتفوّض هنا (وصولها هنا public لأن الحقول الخاصة لا تُنال عبر نوع الغلاف).
 * ShiftCard في smali غلاف يرث ShiftCardSource وبيحتفظ بالكونستركتور
 * بنفس التوقيع الأصلي.
 */
/* loaded from: classes.dex */
public class ShiftCardSource extends LinearLayout {
    private final int INK;
    private final int MUT;
    private final LinearLayout body;
    private final float density;

            public ShiftCardSource(Context context) {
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

    public static /* synthetic */ TextView t$default(ShiftCardSource shiftCard, float f, int i, boolean z, int i2, Object obj) {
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

    public final void inWindowWithOrders(String readinessEnd, List<Pair<String, String>> rows, int count) {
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
}
