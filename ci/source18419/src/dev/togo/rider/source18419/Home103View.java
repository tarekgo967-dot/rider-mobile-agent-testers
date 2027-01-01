package dev.togo.rider.source18419;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import dev.togo.rider.offlinemap.Home103;
import dev.togo.rider.offlinemap.Instapay102;
import dev.togo.rider.offlinemap.Partial102;
import dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.SupportSheet;

import kotlin.jvm.functions.Function4;

import org.json.JSONObject;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/**
 * 18427: نقل وحدة Home103 كاملة (بطاقة حساب إنستاباي/تأكيد قرار/
 * تشخيص) من smali إلى سورس Java مترجم، تكافؤ سطر بسطر.
 * الحقول الستاتيك في smali.
 */
public final class Home103View implements DialogInterface.OnClickListener,
        View.OnClickListener, Runnable {
    public String a;
    public Context act;
    public String b;
    public String c;
    public String code;
    public String d;
    public Function4 fn;
    public String msg;
    public Typeface bold;

    public Home103View() {}

    public static View card(Context context, String number, String label,
                            String name, Typeface bold) {
        LinearLayout root = new LinearLayout(context);
        root.setOrientation(1);
        root.setLayoutDirection(1);
        root.setBackground(Ui102View.bg(context, -0xc1106, 16));
        int padH = Ui102View.dp(context, 16);
        int padV = Ui102View.dp(context, 14);
        root.setPadding(padH, padV, padH, padV);
        LinearLayout.LayoutParams rootLp = Ui102View.lp(-1, -2);
        rootLp.topMargin = Ui102View.dp(context, 10);
        rootLp.bottomMargin = Ui102View.dp(context, 8);
        root.setLayoutParams(rootLp);
        root.setOrientation(0);
        LinearLayout texts = new LinearLayout(context);
        texts.setOrientation(1);
        texts.setLayoutDirection(1);
        LinearLayout.LayoutParams textsLp = Ui102View.lp(0, -2);
        textsLp.weight = 1f;
        root.addView(texts, textsLp);
        texts.addView(Ui102View.tv(context, label, 13f, -0xa1da70, false, bold));
        TextView numberView = Ui102View.tv(context, number, 22f, -0xeee7d9,
            true, bold);
        numberView.setTextDirection(3);
        numberView.setGravity(5);
        texts.addView(numberView);
        if (name.length() != 0) {
            texts.addView(Ui102View.tv(context, name, 13f, -0x9b8b75,
                false, bold));
        }
        TextView copy = UiButtonView.button(context, "نسخ", -1, -0xa1da70,
            36, 18, 13f, bold);
        copy.setBackground(Ui102View.bgStroke(context, -1, 18, -0x344718, 1));
        int copyPad = Ui102View.dp(context, 18);
        copy.setPadding(copyPad, 0, copyPad, 0);
        final Context copyContext = context;
        final String copyText = number;
        copy.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                SmallUnitsView.copyAccount(copyContext, copyText);
            }
        });
        LinearLayout.LayoutParams copyLp = Ui102View.lp(-2, -2);
        copyLp.gravity = 16;
        copyLp.setMarginStart(Ui102View.dp(context, 6));
        root.addView(copy, copyLp);
        return root;
    }

    public static TextView closeBtn(Context context, Typeface bold) {
        TextView button = UiButtonView.button(context, "إغلاق", -0xd2c5b3, -1,
            36, 10, 13f, bold);
        Home103View listener = new Home103View();
        listener.bold = bold;
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams lp = Ui102View.lp(-1, -2);
        lp.topMargin = Ui102View.dp(context, 8);
        button.setLayoutParams(lp);
        return button;
    }

    public static void confirm(Context context, Function4 fn, String a, String b,
                               String c, String d, Typeface bold) {
        String cash = "0";
        if (Partial102.cash != null && Partial102.cash.getText() != null) {
            String typed = Partial102.cash.getText().toString().trim();
            if (typed.length() != 0) cash = typed;
        }
        String amount = moneyFmt(cash);
        LinearLayout content = new LinearLayout(context);
        content.setOrientation(1);
        content.setLayoutDirection(1);
        String text = c + "\nالمقبوض الفعلي: " + amount
            + "\nتغيير القرار بعد حفظه من الإدارة فقط.";
        content.addView(Ui102View.tv(context, text, 16f, -0x9b8b75, false, bold));
        Home103View listener = new Home103View();
        listener.fn = fn;
        listener.a = a;
        listener.b = b;
        listener.c = c;
        listener.d = d;
        listener.act = context;
        listener.bold = bold;
        Ui102View.sheet(context, "تأكيد قرارك", content, "تأكيد", listener,
            "إلغاء", null, -0xd95e5, 1, bold);
    }

    public static void diag(Context context, Typeface bold) {
        String code = Home103.channelCode;
        String json = Home103.channelJson;
        if (code == null || code.length() == 0) code = "NO_HANDLE";
        if (json == null) json = "";
        if (json.length() > 400) json = json.substring(0, 400);
        String json160 = json.length() > 160 ? json.substring(0, 160) : json;
        Ui102View.toast(context,
            "تعذّر تحميل حساب إنستاباي. أعد المحاولة بعد لحظات. | تشخيص مؤقت: "
                + code + " " + json160);
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            ViewGroup decor = (ViewGroup) activity.getWindow().getDecorView();
            if (Home103.diagView != null) decor.removeView(Home103.diagView);
            LinearLayout panel = new LinearLayout(context);
            panel.setOrientation(1);
            panel.setLayoutDirection(1);
            panel.setBackground(Ui102View.bg(context, -0xe4dbce, 14));
            int pad = Ui102View.dp(context, 12);
            panel.setPadding(pad, pad, pad, Ui102View.dp(context, 8));
            panel.addView(Ui102View.tv(context, "تشخيص مؤقت — خطأ إنستاباي",
                12f, -1, true, bold));
            panel.addView(diagLine(context, "function: rider_instapay_channel", bold));
            panel.addView(diagLine(context, "code: " + code, bold));
            panel.addView(diagLine(context, "status: —", bold));
            panel.addView(diagLine(context, "message: " + json, bold));
            String json300 = json.length() > 300 ? json.substring(0, 300) : json;
            panel.addView(diagLine(context, "text: " + json300, bold));
            panel.addView(closeBtn(context, bold));
            Home103.diagView = panel;
            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(-1, -2, 80);
            int margin = Ui102View.dp(context, 10);
            lp.leftMargin = margin;
            lp.rightMargin = margin;
            lp.bottomMargin = Ui102View.dp(context, 14);
            decor.addView(panel, lp);
        }
        Home103View job = new Home103View();
        job.act = context;
        job.code = code;
        job.msg = json;
        job.bold = bold;
        new Thread(job).start();
    }

    public static TextView diagLine(Context context, String text, Typeface bold) {
        TextView view = Ui102View.tv(context, text, 12f, -0x604c38, false, bold);
        view.setTextDirection(3);
        view.setTextIsSelectable(true);
        return view;
    }

    public static String moneyFmt(String value) {
        String result = value;
        try {
            double parsed = Double.parseDouble(value);
            NumberFormat format = NumberFormat.getNumberInstance(Locale.US);
            format.setMaximumFractionDigits(3);
            format.setMinimumFractionDigits(0);
            result = format.format(parsed);
        } catch (Throwable ignored) {
        }
        return result + " ج.م";
    }

    public static void moveChild(LinearLayout parent, int from, int to) {
        View child = parent.getChildAt(from);
        if (child != null) {
            parent.removeView(child);
            parent.addView(child, to);
        }
    }

    public static Context noopCtx(Context context) {
        return context;
    }

    public static void show(SupportSheet sheet, LinearLayout parent, String number,
                            Typeface bold) {
        Context context = sheet.getContext();
        if (number != null && number.length() != 0) {
            String label = "حوّل على حساب إنستاباي التالي";
            String name = "";
            String json = Home103.channelJson;
            if (json != null) {
                try {
                    JSONObject parsed = new JSONObject(json);
                    String labelAr = parsed.optString("label_ar");
                    if (labelAr != null && labelAr.length() != 0) label = labelAr;
                    name = parsed.optString("label");
                    if (name == null || name.length() == 0) {
                        name = parsed.optString("name");
                    }
                } catch (Throwable ignored) {
                }
            }
            name = SupportInstapayRules.accountName(name);
            View first = parent.getChildAt(0);
            if (first != null) parent.removeView(first);
            parent.addView(card(context, number, label, name, bold), 0);
            Instapay102.attach(sheet, parent);
            moveChild(parent, 0, 2);
            moveChild(parent, 4, 3);
            moveChild(parent, 0, 0);
            return;
        }
        sheet.close();
        diag(context, bold);
    }

    public static void stash(String json, String code) {
        Home103.channelJson = json;
        Home103.channelCode = code;
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        Log.i("RiderOfflineMap", "returnfix108 gate-confirm click");
        if (act != null) {
            boolean guarded = OfflineView.guard(act);
            Log.i("RiderOfflineMap", "returnfix108 gate guard=" + guarded);
            if (guarded) return;
        }
        Log.i("RiderOfflineMap", "returnfix108 gate fn_null=" + (fn == null));
        if (fn != null) {
            fn.invoke(a, b, c, d);
            Log.i("RiderOfflineMap", "returnfix108 gate fn invoked");
        }
    }

    @Override
    public void onClick(View view) {
        View diagView = Home103.diagView;
        if (diagView != null) {
            if (diagView.getParent() != null) {
                ((ViewGroup) diagView.getParent()).removeView(diagView);
            }
            Home103.diagView = null;
        }
    }

    @Override
    public void run() {
        try {
            String jwt = Session.INSTANCE.jwt(act);
            if (jwt == null) jwt = "";
            JSONObject inner = new JSONObject();
            inner.put("fn", "rider_instapay_channel");
            inner.put("code", code);
            inner.put("status", "");
            inner.put("message", msg == null ? "" : msg);
            SimpleDateFormat format = new SimpleDateFormat(
                "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            format.setTimeZone(TimeZone.getTimeZone("UTC"));
            inner.put("at", format.format(new Date()));
            JSONObject outer = new JSONObject();
            outer.put("p", inner);
            dev.togo.rider.offlinemap.GatewayClient.Answer answer =
                new PostgrestClient(jwt).rpc("rider_client_diag", outer);
            if (answer != null && answer.getOk() && act != null) {
                act.getSharedPreferences("diag", 0).edit()
                    .remove("diag_pending").apply();
            }
        } catch (Throwable ignored) {
        }
    }
}
