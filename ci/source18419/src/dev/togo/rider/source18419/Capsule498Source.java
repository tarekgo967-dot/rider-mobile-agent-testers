package dev.togo.rider.source18419;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.WaLink;
import dev.togo.rider.offlinemap.nav.StopPins;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/**
 * 18462: نقل Capsule498 (كبسولة الأوردرات، من الممنوعات شكلًا وأداءً،
 * أعلى حساسية سلوكية في العنقود) من smali إلى سورس Java مترجم، نقل
 * حرفي بلا أي تغيير: نفس ترتيب الأوردرات (applyPick يقدّم المختار
 * ويبقي الباقي بترتيبه، وبلا اختيار أو بلا وجوده القائمة كما هي)
 * وsetPicked/putZone/zoneColor وafterTime/appointment بنفس النصوص
 * وiconButton (اتصال/واتساب) وconfirm/bottomSheet بنفس الألوان
 * والمقاسات والنصوص. الكلاس مش object: دوال static ومستمع نقر
 * بكونستركتور خاص (mode) وحقول dialog/listener/phone؛ الغلاف
 * Capsule498 في smali يرث هذا السورس ويحتفظ بالكونستركتور الخاص
 * بنفس التوقيع، والدوال الـstatic موروثة بنفس الأسماء. jadx فكّ
 * الكلاس (294 سطرًا) واتحقق ضد smali tree161؛ ProfileView.MUTED
 * رقم حرفي -10193781 من smali، وtry في onClick حوالين
 * startActivity بس كما في smali لا Uri.parse.
 */
public class Capsule498Source implements View.OnClickListener {
    private static final HashMap ZONES = new HashMap();
    private static String pickedId;
    private Dialog dialog;
    private DialogInterface.OnClickListener listener;
    private int mode;
    private String phone;

    protected Capsule498Source(int i) {
        this.mode = i;
    }

    public static String afterTime(String str) {
        if (str == null || str.equals("null") || str.length() == 0) {
            return null;
        }
        try {
            return "بعد " + Instant.parse(str).atZone(ZoneId.of("Africa/Cairo")).toLocalTime().toString().substring(0, 5);
        } catch (Exception unused) {
            return str;
        }
    }

    public static List applyPick(List list) {
        String str = pickedId;
        if (str == null || list == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            OrdersPage.Order order = (OrdersPage.Order) it.next();
            if (str.equals(order.getId())) {
                arrayList.add(order);
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return list;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            OrdersPage.Order order2 = (OrdersPage.Order) it2.next();
            if (!str.equals(order2.getId())) {
                arrayList.add(order2);
            }
        }
        return arrayList;
    }

    public static String appointment(String str) {
        if (str == null || str.equals("null")) {
            return null;
        }
        if (str.length() >= 10) {
            try {
                int parseInt = Integer.parseInt(str.substring(0, 4));
                int parseInt2 = Integer.parseInt(str.substring(5, 7));
                int parseInt3 = Integer.parseInt(str.substring(8, 10));
                Calendar calendar = Calendar.getInstance();
                calendar.set(1, parseInt);
                calendar.set(2, parseInt2 - 1);
                calendar.set(5, parseInt3);
                int i = calendar.get(7);
                String str2 = "الأحد";
                if (i != 1) {
                    str2 = "الاثنين";
                    if (i != 2) {
                        str2 = "الثلاثاء";
                        if (i != 3) {
                            str2 = "الأربعاء";
                            if (i != 4) {
                                str2 = "الخميس";
                                if (i != 5) {
                                    str2 = "الجمعة";
                                    if (i != 6) {
                                        str2 = "السبت";
                                    }
                                }
                            }
                        }
                    }
                }
                return str2 + " " + str.substring(8, 10) + "-" + str.substring(5, 7) + "-" + str.substring(0, 4);
            } catch (Exception unused) {
            }
        }
        return str;
    }

    private static GradientDrawable bg(Context context, int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        float dp = dp(context, i);
        float[] fArr = new float[i2];
        if (i2 != 8) {
            gradientDrawable.setCornerRadius(dp);
            return gradientDrawable;
        }
        fArr[0] = dp;
        fArr[1] = dp;
        fArr[2] = dp;
        fArr[3] = dp;
        gradientDrawable.setCornerRadii(fArr);
        return gradientDrawable;
    }

    public static void bottomSheet(Dialog dialog) {
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.67f);
        }
    }

    public static void confirm(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener) {
        Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        linearLayout.setPadding(dp(context, 16), dp(context, 20), dp(context, 16), dp(context, 16));
        linearLayout.setBackground(bg(context, 24, 8));
        linearLayout.addView(tv(context, str, 22.0f, -15656921, 3));
        View tv = tv(context, str2, 14.0f, -10193781, 1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(context, 6);
        linearLayout.addView(tv, layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(context, 16);
        linearLayout.addView(linearLayout2, layoutParams2);
        TextView tv2 = tv(context, "إلغاء", 16.0f, -15656921, 2);
        tv2.setGravity(17);
        GradientDrawable bg = bg(context, 14, 0);
        bg.setColor(-920328);
        tv2.setBackground(bg);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, dp(context, 48));
        layoutParams3.weight = 1.0f;
        linearLayout2.addView(tv2, layoutParams3);
        Capsule498Source capsule498 = new Capsule498Source(1);
        capsule498.dialog = dialog;
        tv2.setOnClickListener(capsule498);
        TextView tv3 = tv(context, "نعم", 16.0f, -1, 2);
        tv3.setGravity(17);
        GradientDrawable bg2 = bg(context, 14, 0);
        bg2.setColor(-890341);
        tv3.setBackground(bg2);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, dp(context, 48));
        layoutParams4.weight = 1.0f;
        layoutParams4.setMarginStart(dp(context, 8));
        linearLayout2.addView(tv3, layoutParams4);
        Capsule498Source capsule4982 = new Capsule498Source(0);
        capsule4982.dialog = dialog;
        capsule4982.listener = onClickListener;
        tv3.setOnClickListener(capsule4982);
        dialog.setContentView(linearLayout);
        bottomSheet(dialog);
        dialog.show();
    }

    private static int dp(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static FrameLayout iconButton(Context context, int i, String str) {
        int i2;
        int i3;
        int i4;
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp(context, 19));
        gradientDrawable.setColor(i == 2 ? -15368131 : -1509651);
        frameLayout.setBackground(gradientDrawable);
        ImageView imageView = new ImageView(context);
        if (i == 2) {
            i2 = R.drawable.ic_call;
            i3 = -1;
            i4 = 19;
        } else {
            i2 = R.drawable.ic_whatsapp;
            i3 = -15368131;
            i4 = 20;
        }
        imageView.setImageResource(i2);
        imageView.setColorFilter(i3);
        int dp = dp(context, i4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dp, dp);
        layoutParams.gravity = 17;
        frameLayout.addView(imageView, layoutParams);
        Capsule498Source capsule498 = new Capsule498Source(i);
        capsule498.phone = str;
        frameLayout.setOnClickListener(capsule498);
        return frameLayout;
    }

    public static void putZone(String str, String str2) {
        if (str != null) {
            ZONES.put(str, str2);
        }
    }

    public static void setPicked(String str) {
        pickedId = str;
    }

    private static TextView tv(Context context, String str, float f, int i, int i2) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(f);
        textView.setTextColor(i);
        textView.setIncludeFontPadding(false);
        Typefaces typefaces = Typefaces.INSTANCE;
        textView.setTypeface(i2 != 0 ? i2 != 1 ? i2 != 2 ? typefaces.bold() : typefaces.semiBold() : typefaces.medium() : typefaces.regular());
        return textView;
    }

    public static Integer zoneColor(String str) {
        String str2;
        if (str == null || (str2 = (String) ZONES.get(str)) == null) {
            return null;
        }
        return StopPins.INSTANCE.softZone(str2);
    }

    @Override
    public void onClick(View view) {
        int i = this.mode;
        if (i == 0) {
            Dialog dialog = this.dialog;
            if (dialog != null) {
                dialog.dismiss();
            }
            DialogInterface.OnClickListener onClickListener = this.listener;
            if (onClickListener != null) {
                onClickListener.onClick(this.dialog, -1);
                return;
            }
            return;
        }
        if (i == 1) {
            Dialog dialog2 = this.dialog;
            if (dialog2 != null) {
                dialog2.dismiss();
                return;
            }
            return;
        }
        Context context = view.getContext();
        String str = this.phone;
        if (str != null) {
            Intent intent = new Intent("android.intent.action.VIEW",
                    Uri.parse(i == 2 ? "tel:" + str
                            : WaLink.INSTANCE.waUrl(str, "")));
            try {
                context.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }
}
