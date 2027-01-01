package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.PendingDelivery;
import dev.togo.rider.offlinemap.Session;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Iterator;
import java.util.Map;

/**
 * 18426: نقل وحدة Boot102 كاملة (شاشة حجز الإقلاع عند تعذر التحقق)
 * من smali إلى سورس Java مترجم، تكافؤ سطر بسطر.
 */
public final class BootView implements View.OnClickListener {
    public MainActivity act;
    public int action;
    public View menu;
    public String reason;
    public Typeface bold;

    public BootView(int action) {
        this.action = action;
    }

    public static String checkReason(Context context) {
        try {
            String subject = Session.INSTANCE.subject(context);
            PendingDelivery.Record record = PendingDelivery.INSTANCE.load(context);
            if (record != null) {
                String saved = context
                    .getSharedPreferences("pending_delivery", 0)
                    .getString("subject102", null);
                if (saved != null && saved.length() != 0) {
                    if (subject == null || !saved.equals(subject)) {
                        return "R30-ACCOUNT";
                    }
                }
            }
            Map all = context.getSharedPreferences("rider-diag", 0).getAll();
            Iterator it = all.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String key = (String) entry.getKey();
                if (!key.startsWith("wk:") || !key.endsWith(":payload")) continue;
                Object value = entry.getValue();
                if (value == null) return "R30-PENDING";
                String text = (String) value;
                if (text.length() == 0) return "R30-PENDING";
                new JSONObject(text);
            }
            return null;
        } catch (JSONException e) {
            return "R30-PENDING";
        } catch (Throwable t) {
            return null;
        }
    }

    public static boolean holdIfNeeded(MainActivity activity, Typeface bold) {
        String reason = checkReason(activity);
        if (reason == null) return false;
        LinearLayout root = new LinearLayout(activity);
        root.setOrientation(1);
        root.setLayoutDirection(1);
        root.setBackgroundColor(-0xc0906);
        LinearLayout header = new LinearLayout(activity);
        header.setOrientation(0);
        header.setLayoutDirection(1);
        header.setGravity(0x10);
        header.setBackgroundColor(-0x86f5);
        int pad = Ui102View.dp(activity, 18);
        header.setPadding(pad, pad, pad, pad);
        TextView title = Ui102View.tv(activity, "ToGo Rider", 20f, -1, true, bold);
        LinearLayout.LayoutParams titleLp = Ui102View.lp(0, -2);
        titleLp.weight = 1f;
        header.addView(title, titleLp);
        TextView menuButton = UiButtonView.button(activity, "☰", -1, -0xe8ddcb,
            44, 22, 28f, bold);
        menuButton.setContentDescription("قائمة الاستعادة");
        header.addView(menuButton);
        root.addView(header, Ui102View.lp(-1, -2));
        LinearLayout body = new LinearLayout(activity);
        body.setOrientation(1);
        body.setLayoutDirection(1);
        int bodyPad = Ui102View.dp(activity, 24);
        body.setPadding(bodyPad, bodyPad, bodyPad, bodyPad);
        body.addView(Ui102View.tv(activity, "بياناتك محفوظة", 20f, -0xe8ddcb,
            true, bold));
        TextView explain = Ui102View.tv(activity,
            "تعذر التحقق من سجل الجهاز. لم نحذف أي بيانات أو نسجل تسليمًا أو تحصيلًا. التنفيذ متوقف حتى يكتمل التحقق.",
            16f, -0xe8ddcb, false, bold);
        explain.setLineSpacing(0f, 1.8f);
        body.addView(explain);
        body.addView(Ui102View.tv(activity, "مرجع الفحص: " + reason, 13f,
            -0x978876, false, bold));
        LinearLayout menu = new LinearLayout(activity);
        menu.setOrientation(1);
        menu.setLayoutDirection(1);
        menu.setVisibility(8);
        body.addView(menu);
        root.addView(body, Ui102View.lp(-1, -2));
        BootView toggle = new BootView(0);
        toggle.act = activity;
        toggle.menu = menu;
        toggle.reason = reason;
        toggle.bold = bold;
        menuButton.setOnClickListener(toggle);
        menuBtn(activity, menu, "إعادة التحقق", -0x86f5, -1, 1, reason, bold);
        menuBtn(activity, menu, "فحص تحديث التطبيق", -1, -0xe8ddcb, 2, reason, bold);
        menuBtn(activity, menu, "إغلاق القائمة", -1, -0xe8ddcb, 3, reason, bold);
        activity.setContentView(root);
        Log.i("Boot102", reason);
        return true;
    }

    public static void menuBtn(MainActivity activity, LinearLayout parent, String text,
                        int bg, int textColor, int action, String reason,
                        Typeface bold) {
        TextView button = UiButtonView.button(activity, text, bg, textColor,
            52, 14, 16f, bold);
        BootView listener = new BootView(action);
        listener.act = activity;
        listener.menu = parent;
        listener.reason = reason;
        listener.bold = bold;
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams lp = Ui102View.lp(-1, -2);
        lp.topMargin = Ui102View.dp(activity, 10);
        parent.addView(button, lp);
    }

    @Override
    public void onClick(View view) {
        if (action == 0) {
            if (menu.getVisibility() != 0) {
                menu.setVisibility(0);
            } else {
                menu.setVisibility(8);
            }
            return;
        }
        if (action == 3) {
            menu.setVisibility(8);
            return;
        }
        if (action == 2) {
            act.home102CheckUpdate();
            return;
        }
        String reason = checkReason(act);
        if (reason == null) {
            act.recreate();
            return;
        }
        Ui102View.toast(act, "بياناتك محفوظة. مرجع الفحص: " + reason);
    }
}
