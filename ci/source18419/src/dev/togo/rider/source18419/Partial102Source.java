package dev.togo.rider.source18419;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.OrdersPage;
import org.json.JSONObject;

/**
 * 18458: نقل Partial102 (عنقود C4) من smali حرفيًا: الستاتيك
 * الأربعة عشر والتفويض لـPartialView، وafterTextChanged
 * يستدعي calc وقبل/عند التغيير فارغان كما في الأصل. jadx
 * فشل فيه (خطآن موثقان في jadx/Partial102.log) فأُعيد من
 * smali tree157. الغلاف في smali يرث هذا السورس.
 */
public class Partial102Source implements TextWatcher {
    public static EditText cash;
    public static String decision;
    public static TextView derived;
    public static long goodsMinor;
    public static boolean hasGoods;
    public static boolean hasShipping;
    public static EditText kept;
    public static CheckBox met;
    public static boolean prepaid;
    public static EditText ret;
    public static EditText returned;
    public static EditText ship;
    public static long shippingMinor;
    public static String termsJson;

    public Partial102Source() {
    }

    private static void calc() {
        PartialView.calc();
    }

    public static void enrich(JSONObject out, String decision) {
        PartialView.enrich(out, decision);
    }

    public static void fields(Context context, LinearLayout parent,
            String decision, OrdersPage$Order order) {
        PartialView.fields(context, parent, decision, order);
    }

    private static EditText input(Context context, LinearLayout parent,
            boolean money) {
        return PartialView.input(context, parent, money);
    }

    private static void label(Context context, LinearLayout parent,
            String text) {
        PartialView.label(context, parent, text);
    }

    private static String money(long minor) {
        return PartialView.money(minor);
    }

    private static long parseMinor(String text) {
        return PartialView.parseMinor(text);
    }

    private static String plain(long minor) {
        return PartialView.plain(minor);
    }

    public static void setTerms(JSONObject terms) {
        PartialView.setTerms(terms);
    }

    private static String shipText() {
        return PartialView.shipText();
    }

    private static String textOf(EditText field) {
        return PartialView.textOf(field);
    }

    public static boolean validate(Context context, String decision) {
        return PartialView.validate(context, decision);
    }

    @Override
    public void afterTextChanged(Editable editable) {
        PartialView.calc();
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count,
            int after) {
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before,
            int count) {
    }
}
