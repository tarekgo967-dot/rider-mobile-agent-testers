package dev.togo.rider.source18419;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.widget.TextView;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * 18425: نقل وحدات صغيرة كاملة من smali: Copy113 (نسخ رقم الحساب)،
 * Home104 (clean/wrap)، Stations106 (بطاقة تأكيد محطة). تكافؤ حرفي.
 */
public final class SmallUnitsView {
    private SmallUnitsView() {}

    /** نفس Copy113.onClick في smali. */
    public static void copyAccount(Context context, String text) {
        ClipboardManager clipboard = (ClipboardManager)
            context.getSystemService("clipboard");
        if (clipboard != null) {
            clipboard.setPrimaryClip(ClipData.newPlainText("instapay", text));
            Ui102View.toast(context, "تم نسخ رقم الحساب");
        }
    }

    /** نفس Home104.clean في smali: فاضي أو «null» يبقى null. */
    public static String homeClean(String value) {
        if (value != null && value.length() != 0 && !"null".equals(value)) {
            return value;
        }
        return null;
    }

    /** نفس Home104.wrap في smali. */
    public static JSONObject homeWrap(JSONObject inner) throws JSONException {
        JSONObject out = new JSONObject();
        out.put("p", inner);
        return out;
    }

    /** نفس Stations106.confirm في smali: بطاقة sheet بزر نعم/إلغاء. */
    public static void stationConfirm(Context context, String title, String body,
                                      DialogInterface.OnClickListener okL,
                                      Typeface boldTypeface) {
        TextView bodyView = Ui102View.tv(context, body, 14f, -0x9b8b75,
            false, boldTypeface);
        Ui102View.sheet(context, title, bodyView, "نعم", okL, "إلغاء", null,
            -0xd95e5, 9, boldTypeface);
    }
}
