package dev.togo.rider.source18419;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import dev.togo.rider.offlinemap.Capsule498;
import dev.togo.rider.offlinemap.First102;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.Typefaces;
import java.util.HashMap;
import java.util.Locale;

/**
 * 18444: نقل وحدة OrderCard كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس MAP/CURRENT/ACTIVITY ونصوص dueText وفروع
 * fmtEgp وshow/showById/showFirst/put/setActivity.
 * OrderCard في smali غلاف يرث OrderCardSource؛ اللامبدة الداخلية
 * OrderCard$1 اتحذفت لأن مرجعها الوحيد كان الجسم القديم.
 * ملحوظة tv: الباراميتر الأخير وزن خط int في الحقيقة رغم إن
 * وصفه في smali ‏Z: المستدعون بيمرروا 0/1/3 وsmali بيقارنه
 * بـ0=regular و1=medium و2=semiBold وغير كده bold؛ jadx ضغط
 * 1 و3 الاتنين لـtrue فاتعاد بناؤه من smali فرعًا فرعًا وقيم
 * المستدعين حرفيًا (الهاتف/العنوان 1، القيم والاسم 3، الباقي 0).
 * tv خاصة بلا مراجع خارجية فتوقيعها في السورس int.
 */
public class OrderCardSource {
    private static Context ACTIVITY;
    private static String CURRENT;
    private static final HashMap MAP = new HashMap();

    private static void addPhoneRow(Context context, LinearLayout linearLayout, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        linearLayout2.setGravity(16);
        int dp = dp(context, 8);
        linearLayout2.setPadding(0, dp, 0, dp);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1709585);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
        layerDrawable.setLayerInset(1, 0, dp(context, 1), 0, 0);
        linearLayout2.setBackground(layerDrawable);
        linearLayout2.addView(tv(context, "الهاتف", 16.0f, ProfileView.MUTED, 1));
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 1);
        layoutParams.weight = 1.0f;
        linearLayout2.addView(view, layoutParams);
        linearLayout2.addView(tv(context, str, 16.0f, -15656921, 3));
        FrameLayout iconButton = Capsule498.iconButton(context, 2, str);
        int dp2 = dp(context, 38);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dp2, dp2);
        layoutParams2.setMarginStart(dp(context, 8));
        linearLayout2.addView(iconButton, layoutParams2);
        FrameLayout iconButton2 = Capsule498.iconButton(context, 3, str);
        int dp3 = dp(context, 38);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dp3, dp3);
        layoutParams3.setMarginStart(dp(context, 8));
        linearLayout2.addView(iconButton2, layoutParams3);
        linearLayout.addView(linearLayout2);
    }

    private static void addRow(Context context, LinearLayout linearLayout, String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return;
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(dp(context, 8), dp(context, 8), dp(context, 8), dp(context, 8));
        TextView tv = tv(context, str, 16.0f, ProfileView.MUTED, 1);
        TextView tv2 = tv(context, str2, 16.0f, -15656921, 3);
        tv2.setGravity(3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        layoutParams.setMarginStart(dp(context, 12));
        tv2.setLayoutParams(layoutParams);
        linearLayout2.addView(tv);
        linearLayout2.addView(tv2);
        linearLayout2.setPadding(0, dp(context, 8), 0, dp(context, 8));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1709585);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
        layerDrawable.setLayerInset(1, 0, dp(context, 1), 0, 0);
        linearLayout2.setBackground(layerDrawable);
        linearLayout.addView(linearLayout2);
    }

    private static int dp(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private static String dueText(OrdersPage.Order order) {
        Long dueMinor = order.getDueMinor();
        if (dueMinor == null) {
            return "المبلغ غير متحقق، حدّث الطلب";
        }
        long longValue = dueMinor.longValue();
        String paymentMode = order.getPaymentMode();
        if (longValue == 0) {
            return "prepaid_company".equals(paymentMode) ? "مدفوع مسبقًا" : "لا يوجد مبلغ مطلوب من العميل";
        }
        if (longValue < 0) {
            longValue = -longValue;
        }
        String fmtEgp = fmtEgp(longValue);
        if (!"mixed_company".equals(paymentMode)) {
            return fmtEgp;
        }
        return fmtEgp + " متبقي بعد دفع جزء للشركة";
    }

    private static String fmtEgp(long j) {
        long j2 = j;
        boolean z = j2 < 0;
        if (z) {
            j2 = -j2;
        }
        long j3 = j2 % 100;
        String format = String.format(Locale.US, "%,d", Long.valueOf(j2 / 100));
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("-");
        }
        sb.append(format);
        if (j3 != 0) {
            sb.append(".");
            sb.append(String.format(Locale.US, "%02d", Long.valueOf(j3)));
        }
        sb.append(" ج.م");
        return sb.toString();
    }

    public static void put(String str, OrdersPage.Order order) {
        if (str != null) {
            MAP.put(str, order);
            if (CURRENT == null) {
                CURRENT = str;
            }
        }
    }

    public static void setActivity(Context context) {
        ACTIVITY = context;
    }

    public static void show(Context context, OrdersPage.Order order) {
        Context context2 = ACTIVITY;
        if (context2 != null) {
            context = context2;
        }
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(context, 16), dp(context, 20), dp(context, 16), dp(context, 16));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-1);
        float dp = dp(context, 24);
        gradientDrawable.setCornerRadii(new float[]{dp, dp, dp, dp, 0.0f, 0.0f, 0.0f, 0.0f});
        linearLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        linearLayout2.setGravity(16);
        TextView tv = tv(context, "✕", 20.0f, -15656921, 0);
        tv.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(dp(context, 22));
        gradientDrawable2.setColor(-920328);
        tv.setBackground(gradientDrawable2);
        int dp2 = dp(context, 44);
        tv.setLayoutParams(new LinearLayout.LayoutParams(dp2, dp2));
        tv.setOnClickListener(new View.OnClickListener() { 
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        linearLayout2.addView(tv);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout3.setLayoutDirection(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        layoutParams.setMarginStart(dp(context, 14));
        linearLayout2.addView(linearLayout3, layoutParams);
        linearLayout.addView(linearLayout2);
        String customerName = order.getCustomerName();
        if (customerName == null) {
            customerName = "عميل";
        }
        TextView tv2 = tv(context, customerName, 22.0f, -15656921, 3);
        tv2.setGravity(GravityCompat.START);
        linearLayout3.addView(tv2);
        String reference = order.getReference();
        if (reference != null && reference.length() != 0) {
            TextView tv3 = tv(context, "فاتورة " + reference, 13.0f, ProfileView.MUTED, 0);
            tv3.setGravity(GravityCompat.START);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.topMargin = dp(context, 2);
            linearLayout3.addView(tv3, layoutParams2);
        }
        addPhoneRow(context, linearLayout, order.getPhone());
        addRow(context, linearLayout, "العنوان", order.getAddress());
        addRow(context, linearLayout, "عمارة", order.getBuilding());
        addRow(context, linearLayout, "شقة", order.getApartment());
        addRow(context, linearLayout, "الطلب", order.getOrderDetails());
        addRow(context, linearLayout, "الدفع", dueText(order));
        addRow(context, linearLayout, "الموعد", Capsule498.appointment(order.getDeliveryDate()));
        addRow(context, linearLayout, "الحالة", order.getDone() ? "سُلّم" : "بانتظار التسليم");
        addRow(context, linearLayout, "موعد الاستلام", Capsule498.afterTime(order.getNotBefore()));
        if (order.getLat() == null && !order.getDone()) {
            addRow(context, linearLayout, "الموقع", "غير محدد");
        }
        First102.maybeButton(context, linearLayout, order);
        scrollView.addView(linearLayout);
        dialog.setContentView(scrollView);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.67f);
        }
        dialog.show();
    }

    public static void showById(Context context, String str) {
        if (str != null) {
            OrdersPage.Order order = (OrdersPage.Order) MAP.get(str);
            if (order != null) {
                show(context, order);
            } else {
                Log.i("RiderCard", "not found in map");
            }
        }
    }

    public static void showFirst(Context context) {
        String str = CURRENT;
        if (str != null) {
            showById(context, str);
        }
    }

        private static TextView tv(Context context, String str, float f, int i, int z) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(f);
        textView.setTextColor(i);
        Typefaces typefaces = Typefaces.INSTANCE;
        textView.setTypeface(z == 0 ? typefaces.regular() : z == 1 ? typefaces.medium() : z == 2 ? typefaces.semiBold() : typefaces.bold());
        return textView;
    }
}
