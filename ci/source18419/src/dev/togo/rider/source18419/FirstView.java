package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import dev.togo.rider.offlinemap.First102;
import dev.togo.rider.offlinemap.OrdersPage;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashSet;
import java.util.List;

/**
 * 18426: نقل وحدة First102 كاملة (طلب البداية المختار) من smali إلى
 * سورس Java مترجم، تكافؤ سطر بسطر. الحقول الستاتيك في smali.
 */
public final class FirstView implements View.OnClickListener {
    public View btnView;
    public LinearLayout container;
    public Context ctx;
    public View lineView;
    public OrdersPage$Order order;
    public Typeface bold;

    public FirstView() {}

    public static int applyFirst(List ids) {
        String firstId = First102.firstId;
        int result = 0;
        if (firstId != null && ids != null && ids.contains(firstId)) {
            HashSet unconfirmed = First102.unconfirmed;
            if (unconfirmed != null && unconfirmed.contains(firstId)) {
                return 1;
            }
            ids.remove(firstId);
            ids.add(0, firstId);
        }
        return result;
    }

    public static void maybeButton(Context context, LinearLayout parent,
                                   OrdersPage$Order order, Typeface bold) {
        if (!First102.known || First102.canOp || order.getDone()) return;
        HashSet planIds = First102.planIds;
        if (planIds == null) return;
        String id = order.getId();
        if (!planIds.contains(id)) return;
        String firstId = First102.firstId;
        boolean selected = firstId != null && firstId.equals(id);
        String text;
        int bg;
        int textColor;
        if (selected) {
            text = "إلغاء البدء من هنا";
            bg = -0x110e11;
            textColor = -0xeee7d9;
        } else {
            text = "البدء من هذا العميل";
            bg = -0xd95e5;
            textColor = -1;
        }
        TextView button = UiButtonView.button(context, text, bg, textColor,
            48, 8, 16f, bold);
        FirstView listener = new FirstView();
        listener.ctx = context;
        listener.container = parent;
        listener.order = order;
        listener.btnView = button;
        listener.bold = bold;
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams lp = Ui102View.lp(-1, -2);
        lp.topMargin = Ui102View.dp(context, 10);
        parent.addView(button, lp);
        if (!selected) return;
        TextView line = Ui102View.tv(context,
            "طلب البداية المختار — يُرسل ترتيب المناوبة به عند البدء.",
            13f, -0x9b8b75, false, bold);
        line.setGravity(0x11);
        listener.lineView = line;
        LinearLayout.LayoutParams lineLp = Ui102View.lp(-1, -2);
        lineLp.topMargin = Ui102View.dp(context, 6);
        parent.addView(line, lineLp);
    }

    public static void onState(Context context, JSONObject first,
                               JSONObject second, boolean canOp) {
        First102.canOp = canOp;
        if (canOp) First102.firstId = null;
        HashSet planIds = new HashSet();
        HashSet unconfirmed = new HashSet();
        JSONArray planned = null;
        if (first != null) planned = first.optJSONArray("planned_orders");
        if (planned == null && second != null) {
            planned = second.optJSONArray("planned_orders");
        }
        if (planned != null) {
            for (int i = 0; i < planned.length(); i++) {
                JSONObject row = planned.optJSONObject(i);
                if (row == null) continue;
                String id = row.optString("id");
                if (id == null || id.length() == 0) continue;
                planIds.add(id);
                if (row.has("contact_confirmed")
                        && !row.optBoolean("contact_confirmed", true)) {
                    unconfirmed.add(id);
                }
            }
        }
        boolean wasKnown = First102.known;
        First102.planIds = planIds;
        First102.unconfirmed = unconfirmed;
        First102.known = true;
        if (wasKnown && !canOp && First102.firstId != null
                && !planIds.contains(First102.firstId)) {
            First102.firstId = null;
            Ui102View.toast(context,
                "طلب البداية المختار لم يعد ضمن خطة المناوبة — يُقترح الترتيب تلقائيًا.");
        }
    }

    @Override
    public void onClick(View view) {
        String id = order.getId();
        String firstId = First102.firstId;
        boolean selected = firstId != null && firstId.equals(id);
        if (selected) {
            First102.firstId = null;
        } else {
            First102.firstId = id;
            String name = order.getCustomerName();
            if (name == null) name = "عميل";
            Ui102View.toast(ctx,
                "طلب البداية: " + name + " — راجع الترتيب قبل بدء المناوبة.");
            String notBefore = order.getNotBefore();
            if (notBefore != null && notBefore.length() >= 16) {
                try {
                    String time = notBefore.substring(11, 16);
                    Ui102View.toast(ctx,
                        "طلب البداية المختار يستلم بعد " + time
                        + " ولا يمكن الوصول إليه قبل موعده. سيُقترح ترتيب يحترم موعد العميل.");
                } catch (Throwable ignored) {
                }
            }
        }
        if (btnView != null) container.removeView(btnView);
        if (lineView != null) container.removeView(lineView);
        maybeButton(ctx, container, order, bold);
    }
}
