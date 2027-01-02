package dev.togo.rider.source18419;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.Partial102;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18425: نقل وحدة Partial102 كلها (تسليم جزئي/مرتجع) من smali إلى
 * سورس Java مترجم، تكافؤ سطر بسطر. الحقول الستاتيك فضلت في كلاس
 * smali Partial102 (مستدعون خارجيون بيقروها) والسورس بيكتبها ويقراها
 * بنفس الأسماء؛ أجسام الدوال كلها هنا وغلافات smali بتمرر بس.
 */
public final class PartialView implements TextWatcher {
    public PartialView() {}

    @Override public void afterTextChanged(Editable s) { calc(); }
    @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
    @Override public void onTextChanged(CharSequence s, int a, int b, int c) {}

    public static void calc() {
        long cashMinor = parseMinor(textOf(Partial102.cash));
        long shipMinor = parseMinor(textOf(Partial102.ship));
        if (cashMinor < 0 || shipMinor < 0) return;
        long keptGoods = cashMinor - shipMinor;
        if (Partial102.hasGoods) {
            long returnedGoods = Partial102.goodsMinor - keptGoods;
            if (Partial102.ret != null) {
                money(returnedGoods);
                Partial102.ret.setText(plain(returnedGoods));
            }
            if (Partial102.derived != null) {
                Partial102.derived.setText(
                    "بضاعة استلمها العميل: " + money(keptGoods)
                    + "؛ بضاعة راجعة: " + money(returnedGoods)
                    + "؛ الشحن منفصل وليس من ثمن الفاتورة.");
            }
        } else if (Partial102.derived != null) {
            Partial102.derived.setText(
                "بضاعة استلمها العميل: " + money(keptGoods)
                + "؛ بضاعة راجعة: غير متحقق؛ الشحن منفصل وليس من ثمن الفاتورة.");
        }
    }

    public static void enrich(JSONObject out, String decision) {
        try {
            boolean partial = "partial_return".equals(decision);
            boolean full = "full_return".equals(decision);
            if (partial || full) {
                out.put("collection_minor",
                    String.valueOf(parseMinor(textOf(Partial102.cash))));
                out.put("met_customer", true);
                if (partial) {
                    out.put("returned_count_unknown", true);
                    out.put("shipping_received_minor",
                        String.valueOf(parseMinor(textOf(Partial102.ship))));
                    out.put("returned_goods_minor",
                        String.valueOf(parseMinor(textOf(Partial102.ret))));
                    out.put("kept_contents", textOf(Partial102.kept));
                    out.put("returned_contents", textOf(Partial102.returned));
                }
            }
        } catch (Throwable ignored) {
        }
    }

    public static void fields(Context context, LinearLayout parent,
                              String decision, OrdersPage.Order order) {
        Partial102.decision = decision;
        Partial102.cash = null;
        Partial102.prepaid = false;
        Partial102.hasGoods = false;
        Partial102.hasShipping = false;
        boolean partial = "partial_return".equals(decision);
        boolean full = "full_return".equals(decision);
        if (!(partial || full)) return;
        try {
            if (Partial102.termsJson != null) {
                JSONArray terms = new JSONArray(Partial102.termsJson);
                String orderId = order.getId();
                for (int i = 0; i < terms.length(); i++) {
                    JSONObject term = terms.optJSONObject(i);
                    if (term == null) continue;
                    if (!orderId.equals(term.optString("id"))) continue;
                    if (term.has("goods_minor")) {
                        Partial102.goodsMinor = term.optLong("goods_minor", 0);
                        Partial102.hasGoods = true;
                        if (term.has("shipping_minor")) {
                            Partial102.shippingMinor =
                                term.optLong("shipping_minor", 0);
                            Partial102.hasShipping = true;
                        }
                    }
                    if (!"cod".equals(term.optString("payment_mode"))) {
                        Partial102.prepaid = true;
                    }
                    if (term.optLong("company_goods_paid_minor", 0) > 0) {
                        Partial102.prepaid = true;
                    }
                    if (term.optLong("company_shipping_paid_minor", 0) > 0) {
                        Partial102.prepaid = true;
                        break;
                    }
                    break;
                }
            }
        } catch (Throwable ignored) {
        }
        if (partial && Partial102.prepaid) {
            label(context, parent,
                "الطلب مدفوع مسبقًا أو مختلط. سجّل المقبوض الفعلي ووصف المحتويات للدعم المرتبط بالطلب لمراجعة توزيع القيمة، دون افتراض رد مبلغ.");
        }
        label(context, parent,
            "إجمالي النقدية المقبوضة فعلًا، شامل الشحن إن قبضته بالجنيه");
        EditText cash = input(context, parent, true);
        cash.setText("0");
        Partial102.cash = cash;
        CheckBox met = new CheckBox(context);
        met.setText("قابلت العميل فعلًا");
        parent.addView(met);
        Partial102.met = met;
        if (!partial) return;
        label(context, parent,
            "الشحن المقبوض فعلًا، منفصل عن قيمة البضاعة");
        Partial102.ship = input(context, parent, true);
        String invoiceLine;
        if (Partial102.hasGoods) {
            invoiceLine = "قيمة الفاتورة الأصلية للبضاعة: "
                + money(Partial102.goodsMinor)
                + "؛ الشحن المطلوب: " + shipText();
        } else {
            invoiceLine = "قيمة الفاتورة الأصلية للبضاعة: غير متحققة؛ الشحن المطلوب: "
                + shipText();
        }
        label(context, parent, invoiceLine);
        label(context, parent,
            "أدخل المقبوض والشحن لحساب البضاعة المستلمة والمرتجعة.");
        Partial102.derived = (TextView) parent.getChildAt(parent.getChildCount() - 1);
        label(context, parent, "قيمة البضاعة المرتجعة، محسوبة");
        EditText ret = input(context, parent, true);
        ret.setEnabled(false);
        Partial102.ret = ret;
        label(context, parent, "المحتويات التي استلمها العميل");
        Partial102.kept = input(context, parent, false);
        label(context, parent, "المحتويات الباقية معك");
        Partial102.returned = input(context, parent, false);
        label(context, parent,
            "عدد المحتويات غير مسجل، وليس طردًا كاملًا مرتجعًا.");
        PartialView watcher = new PartialView();
        Partial102.cash.addTextChangedListener(watcher);
        Partial102.ship.addTextChangedListener(watcher);
        calc();
    }

    public static EditText input(Context context, LinearLayout parent, boolean numeric) {
        EditText edit = new EditText(context);
        if (numeric) edit.setInputType(0x2002);
        LinearLayout.LayoutParams lp = Ui102View.lp(-1, -2);
        lp.topMargin = Ui102View.dp(context, 8);
        parent.addView(edit, lp);
        return edit;
    }

    public static void label(Context context, LinearLayout parent, String text) {
        TextView view = Ui102View.tv(context, text, 14f, -0xeee7d9, false, null);
        LinearLayout.LayoutParams lp = Ui102View.lp(-1, -2);
        lp.topMargin = Ui102View.dp(context, 12);
        parent.addView(view, lp);
    }

    public static String money(long minor) {
        return plain(minor) + " ج.م";
    }

    public static long parseMinor(String text) {
        long result = -1;
        if (text != null) {
            String trimmed = text.trim();
            if (trimmed.matches("^\\d+(\\.\\d{1,2})?$")) {
                try {
                    result = Math.round(Double.parseDouble(trimmed) * 100.0);
                } catch (Throwable ignored) {
                }
            }
        }
        return result;
    }

    public static String plain(long minor) {
        StringBuilder b = new StringBuilder();
        b.append(minor / 100);
        b.append(".");
        long rem = Math.abs(minor % 100);
        if (rem < 10) b.append("0");
        b.append(rem);
        return b.toString();
    }

    public static void setTerms(JSONObject json) {
        if (json != null) {
            JSONArray terms = json.optJSONArray("order_terms");
            if (terms != null) Partial102.termsJson = terms.toString();
        }
    }

    public static String shipText() {
        if (Partial102.hasShipping) return money(Partial102.shippingMinor);
        return "غير متحقق";
    }

    public static String textOf(EditText edit) {
        String text = "";
        if (edit != null && edit.getText() != null) {
            text = edit.getText().toString().trim();
        }
        return text;
    }

    public static boolean validate(Context context, String decision) {
        boolean partial = "partial_return".equals(decision);
        boolean full = "full_return".equals(decision);
        if (partial || full) {
            if (partial && Partial102.prepaid) {
                Ui102View.toast(context,
                    "الطلب مدفوع مسبقًا أو مختلط. سجّل المقبوض الفعلي ووصف المحتويات للدعم المرتبط بالطلب لمراجعة توزيع القيمة، دون افتراض رد مبلغ.");
                return false;
            }
            if (Partial102.met != null && !Partial102.met.isChecked()) {
                Ui102View.toast(context, "أكد مقابلة العميل");
                return false;
            }
            if (parseMinor(textOf(Partial102.cash)) < 0) {
                Ui102View.toast(context, "أدخل مبلغًا صحيحًا");
                return false;
            }
            if (partial) {
                if (parseMinor(textOf(Partial102.ship)) < 0
                        || parseMinor(textOf(Partial102.ret)) < 0) {
                    Ui102View.toast(context, "أدخل مبلغًا صحيحًا");
                    return false;
                }
            }
        }
        return true;
    }
}
