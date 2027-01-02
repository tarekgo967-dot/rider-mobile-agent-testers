package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.Safe114;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.source18419.*;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class AssignmentsPage extends FrameLayout {

    private final LinearLayout column;
    private final float density;
    private Function0 onBack;
    private Function1 onCall;
    private Function2 onMap;
    private Function0 onRefresh;
    private Function1 onReport;
    private Function1 onWhatsApp;
    private boolean open;

    public AssignmentsPage(Context context) {
        super(context);
        if (context == null) throw new NullPointerException("context");
        density = getResources().getDisplayMetrics().density;
        column = new LinearLayout(context);
        setVisibility(8);
        setBackgroundColor(-0xb0908);
        column.setOrientation(1);
        column.setLayoutDirection(1);
        ScrollView scroll = new ScrollView(context);
        scroll.addView(column);
        addView(scroll, new FrameLayout.LayoutParams(-1, -1));
        Safe114.attach(this);
    }

    private View card(final OrdersPage.Order order) {
        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        box.setLayoutDirection(1);
        box.setBackgroundColor(-1);
        box.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams boxLp =
            new LinearLayout.LayoutParams(-1, -2);
        boxLp.setMargins(dp(16), 0, dp(16), dp(12));
        box.setLayoutParams(boxLp);
        LinearLayout top = new LinearLayout(box.getContext());
        top.setOrientation(0);
        top.setLayoutDirection(1);
        top.setGravity(0x10);
        LinearLayout texts = new LinearLayout(top.getContext());
        texts.setOrientation(1);
        TextView name = new TextView(texts.getContext());
        String cleanName = RiderName.INSTANCE.clean(order.getCustomerName());
        name.setText(cleanName != null ? cleanName : "بدون اسم");
        name.setTextSize(16.0f);
        name.setTypeface(Typefaces.INSTANCE.bold());
        name.setTextColor(ProfilePage.Companion.getINK());
        texts.addView(name);
        String reference = order.getReference();
        if (reference == null) {
            String id = order.getId();
            reference = id.substring(0, Math.min(12, id.length()));
        }
        String kindSuffix = "return_pickup".equals(order.getJobKind())
            ? " · استلام مرتجع" : "";
        TextView ref = new TextView(texts.getContext());
        ref.setText("طلب " + reference + kindSuffix);
        ref.setTextSize(13.0f);
        ref.setTextColor(ProfilePage.Companion.getMUTED());
        ref.setTextDirection(3);
        texts.addView(ref);
        top.addView(texts, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final String phone = RiderName.INSTANCE.clean(order.getPhone());
        if (phone != null) {
            top.addView(iconButton(R.drawable.ic_call, new Function0() {
                public Object invoke() {
                    Log.i("RiderAssignments",
                          "assignments-call phone=" + phone);
                    if (onCall != null) onCall.invoke(phone);
                    return null;
                }
            }));
            top.addView(iconButton(R.drawable.ic_whatsapp, new Function0() {
                public Object invoke() {
                    Log.i("RiderAssignments",
                          "assignments-whatsapp phone=" + phone);
                    if (onWhatsApp != null) onWhatsApp.invoke(phone);
                    return null;
                }
            }));
        }
        box.addView(top);
        TextView address = new TextView(box.getContext());
        address.setText(order.getAddress() != null
            ? order.getAddress() : "العنوان غير متاح");
        address.setTextSize(14.0f);
        address.setTextColor(ProfilePage.Companion.getINK());
        address.setPadding(0, dp(8), 0, 0);
        box.addView(address);
        if (order.getLat() != null && order.getLng() != null) {
            final Double lat = order.getLat();
            final Double lng = order.getLng();
            TextView map = new TextView(box.getContext());
            map.setText("فتح الموقع في الخريطة");
            map.setTextSize(14.0f);
            map.setTypeface(Typefaces.INSTANCE.bold());
            map.setTextColor(-0xd95e5);
            map.setPadding(0, dp(6), 0, 0);
            map.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    Log.i("RiderAssignments",
                          "assignments-map id=" + order.getId());
                    if (onMap != null) onMap.invoke(lat, lng);
                }
            });
            box.addView(map);
        } else {
            box.addView(muted(
                "الموقع ناقص: تواصل مع الإدارة. لا يتم تخمين موقع من العنوان."));
        }
        LinearLayout facts = new LinearLayout(box.getContext());
        facts.setOrientation(0);
        facts.setLayoutDirection(1);
        facts.setPadding(0, dp(10), 0, 0);
        facts.addView(fact("المطلوب من العميل",
            order.getCustomerDue() != null
                ? order.getCustomerDue() : "غير محدد"));
        facts.addView(fact("أجرك (مستحق، وليس مدفوعًا)",
            order.getCourierFee() != null
                ? order.getCourierFee() : "غير محدد"));
        box.addView(facts);
        box.addView(muted(modeLine(order)));
        TextView report = new TextView(box.getContext());
        report.setText("إبلاغ عن التنفيذ");
        report.setTextSize(15.0f);
        report.setTypeface(Typefaces.INSTANCE.bold());
        report.setTextColor(-1);
        report.setGravity(0x11);
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius((float) dp(12));
        bg.setColor(-0xd95e5);
        report.setBackground(bg);
        report.setPadding(dp(12), dp(11), dp(12), dp(11));
        LinearLayout.LayoutParams reportLp =
            new LinearLayout.LayoutParams(-1, -2);
        reportLp.topMargin = dp(10);
        report.setLayoutParams(reportLp);
        report.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Log.i("RiderAssignments",
                      "assignments-report id=" + order.getId());
                if (onReport != null) onReport.invoke(order.getId());
            }
        });
        box.addView(report);
        return box;
    }

    private int dp(int value) {
        return (int) (value * density);
    }

    private View fact(String label, String value) {
        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        box.setPadding(0, 0, dp(10), 0);
        TextView labelView = new TextView(box.getContext());
        labelView.setText(label);
        labelView.setTextSize(12.0f);
        labelView.setTextColor(ProfilePage.Companion.getMUTED());
        box.addView(labelView);
        TextView valueView = new TextView(box.getContext());
        valueView.setText(value);
        valueView.setTextSize(16.0f);
        valueView.setTypeface(Typefaces.INSTANCE.bold());
        valueView.setTextColor(ProfilePage.Companion.getINK());
        box.addView(valueView);
        return box;
    }

    private View header() {
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(0);
        row.setLayoutDirection(1);
        row.setGravity(0x10);
        row.setPadding(dp(16), dp(18), dp(16), dp(10));
        TextView title = new TextView(row.getContext());
        title.setText("المشاوير");
        title.setTextSize(20.0f);
        title.setTypeface(Typefaces.INSTANCE.bold());
        title.setTextColor(ProfilePage.Companion.getINK());
        row.addView(title, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView back = new TextView(row.getContext());
        back.setText("رجوع");
        back.setTextSize(14.0f);
        back.setTextColor(ProfilePage.Companion.getMUTED());
        back.setPadding(dp(10), dp(6), dp(10), dp(6));
        back.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Log.i("RiderAssignments", "assignments-back");
                if (onBack != null) onBack.invoke();
            }
        });
        row.addView(back);
        return row;
    }

    private View iconButton(int icon, final Function0 tap) {
        FrameLayout frame = new FrameLayout(getContext());
        LinearLayout.LayoutParams frameLp =
            new LinearLayout.LayoutParams(dp(34), dp(34));
        frameLp.setMarginStart(dp(6));
        frame.setLayoutParams(frameLp);
        GradientDrawable oval = new GradientDrawable();
        oval.setShape(1);
        oval.setColor(Color.argb(38, 249, 115, 22));
        frame.setBackground(oval);
        ImageView image = new ImageView(frame.getContext());
        image.setImageResource(icon);
        image.setColorFilter(-0xd95e5);
        FrameLayout.LayoutParams imageLp =
            new FrameLayout.LayoutParams(dp(18), dp(18));
        imageLp.gravity = 0x11;
        image.setLayoutParams(imageLp);
        frame.addView(image);
        frame.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                tap.invoke();
            }
        });
        return frame;
    }

    private String modeLine(OrdersPage.Order order) {
        if (order.getCustomerDue() == null) {
            return "طريقة الدفع غير محسومة. راجع الإدارة قبل أي تحصيل.";
        }
        if ("0".equals(order.getCustomerDue())) {
            return "لا يوجد تحصيل من العميل.";
        }
        return "المبلغ حسب تأكيد الشركة.";
    }

    private TextView muted(String text) {
        TextView view = new TextView(getContext());
        view.setText(text);
        view.setTextSize(14.0f);
        view.setTextColor(ProfilePage.Companion.getMUTED());
        view.setPadding(dp(16), 0, dp(16), dp(10));
        return view;
    }

    private View refreshButton() {
        TextView view = new TextView(getContext());
        view.setText("تحديث مشاويري");
        view.setTextSize(15.0f);
        view.setTypeface(Typefaces.INSTANCE.bold());
        view.setTextColor(-1);
        view.setGravity(0x11);
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius((float) dp(14));
        bg.setColor(-0xd95e5);
        view.setBackground(bg);
        view.setPadding(dp(14), dp(12), dp(14), dp(12));
        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(dp(16), dp(6), dp(16), dp(12));
        view.setLayoutParams(lp);
        view.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Log.i("RiderAssignments", "assignments-refresh");
                if (onRefresh != null) onRefresh.invoke();
            }
        });
        return view;
    }

    private TextView title(String text) {
        TextView view = new TextView(getContext());
        view.setText(text);
        view.setTextSize(17.0f);
        view.setTypeface(Typefaces.INSTANCE.bold());
        view.setTextColor(ProfilePage.Companion.getINK());
        view.setPadding(dp(16), dp(14), dp(16), dp(4));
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
        Log.i("RiderAssignments", "assignments-close");
    }

    public Function0 getOnBack() { return onBack; }
    public Function1 getOnCall() { return onCall; }
    public Function2 getOnMap() { return onMap; }
    public Function0 getOnRefresh() { return onRefresh; }
    public Function1 getOnReport() { return onReport; }
    public Function1 getOnWhatsApp() { return onWhatsApp; }

    public boolean isPageOpen() {
        return open;
    }

    public void open() {
        open = true;
        setVisibility(0);
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(140L).start();
        Log.i("RiderAssignments", "assignments-open");
    }

    public void render(List rows, String error, boolean loading) {
        if (rows == null) throw new NullPointerException("rows");
        column.removeAllViews();
        column.addView(header());
        column.addView(refreshButton());
        if (loading && error == null) {
            column.addView(title("جارٍ تحميل مهامك…"));
        } else if (error != null) {
            column.addView(title("تعذر تحميل مشاويرك"));
            column.addView(muted(error));
        } else if (rows.isEmpty()) {
            column.addView(title("لا توجد مشاوير حاليًا"));
            column.addView(muted("الخادم أكد عدم وجود مشوار نشط."));
        } else {
            for (Object row : rows) {
                column.addView(card((OrdersPage.Order) row));
            }
        }
        View spacer = new View(getContext());
        column.addView(spacer, new LinearLayout.LayoutParams(-1, dp(24)));
        Log.i("RiderAssignments", "assignments-render rows=" + rows.size()
            + " error=" + (error != null ? error : "-"));
    }

    public void setOnBack(Function0 value) { onBack = value; }
    public void setOnCall(Function1 value) { onCall = value; }
    public void setOnMap(Function2 value) { onMap = value; }
    public void setOnRefresh(Function0 value) { onRefresh = value; }
    public void setOnReport(Function1 value) { onReport = value; }
    public void setOnWhatsApp(Function1 value) { onWhatsApp = value; }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void render$default(dev.togo.rider.offlinemap.AssignmentsPage a0, java.util.List a1, java.lang.String a2, boolean a3, int a4, java.lang.Object a5) {
        dev.togo.rider.source18419.RemainingDefaults18482Source.AssignmentsPageDefault.render$default(a0, a1, a2, a3, a4, a5);
        return;
    }
}
