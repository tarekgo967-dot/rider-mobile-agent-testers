package dev.togo.rider.offlinemap;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.source18419.*;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Partial102 implements TextWatcher {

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

    public Partial102() {
    }

    private static void calc() {
        PartialView.calc();
    }

    public static void enrich(JSONObject out, String decision) {
        PartialView.enrich(out, decision);
    }

    public static void fields(Context context, LinearLayout parent,
            String decision, OrdersPage.Order order) {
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
