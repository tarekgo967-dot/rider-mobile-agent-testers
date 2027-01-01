package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.PeriodList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18455: نقل ArchiveText من smali إلى سورس Java مترجم
 * بنفس egp ونصوص الحسابات المرحلة وعكس إشارة
 * courier_payable؛ PeriodList.day عبر الغلاف كما في الأصل.
 */
public class ArchiveTextSource {
    public ArchiveTextSource() {
    }

    public static final String egp(long j) {
        long abs = Math.abs(j);
        long j2 = abs / 100;
        long j3 = abs % 100;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append("−");
        }
        sb.append(String.format(Locale.US, "%,d.%02d",
                Long.valueOf(j2), Long.valueOf(j3)));
        sb.append(" ج.م");
        return sb.toString();
    }

    public static final String text(JSONObject object) {
        JSONArray accounts;
        if (object == null
                || (accounts = object.optJSONArray("accounts")) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(PeriodList.day(object.optString("starts_at"), false));
        sb.append(" - ");
        sb.append(PeriodList.day(object.optString("ends_at"), true));
        int length = accounts.length();
        for (int i = 0; i < length; i++) {
            JSONObject item = accounts.optJSONObject(i);
            if (item != null) {
                String kind = item.optString("kind");
                if (kind.equals("asset") || kind.equals("liability")) {
                    long carry = item.optLong("carry_minor");
                    if (carry != 0) {
                        String code = item.optString("code");
                        String label;
                        if (code.startsWith("courier_cash:")) {
                            label = "نقدية في عهدتك";
                        } else if (code.startsWith("courier_payable:")) {
                            label = "مستحق لك غير مسدد";
                            carry *= -1;
                        } else {
                            label = "رصيد حساب مرحّل";
                        }
                        sb.append("\n");
                        sb.append(label);
                        sb.append(" · ");
                        sb.append(egp(carry));
                    }
                }
            }
        }
        return sb.toString();
    }
}
