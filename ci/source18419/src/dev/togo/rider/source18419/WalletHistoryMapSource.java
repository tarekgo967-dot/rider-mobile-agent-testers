package dev.togo.rider.source18419;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18455: نقل WalletHistoryMap من smali إلى سورس Java
 * مترجم بنفس اتجاهات المبالغ ونصوص الحركات وmemo
 * وحقول entries؛ استثناء put المفحوص RuntimeException.
 */
public class WalletHistoryMapSource {
    public WalletHistoryMapSource() {
    }

    public static final JSONObject map(JSONArray array) {
        try {
            JSONObject result = new JSONObject();
            JSONArray entries = new JSONArray();
            if (array != null) {
                int length = array.length();
                for (int i = 0; i < length; i++) {
                    JSONObject item = array.optJSONObject(i);
                    if (item != null) {
                        String code = item.optString("account_code");
                        if (code == null) {
                            code = "";
                        }
                        long debit = item.optLong("debit_minor");
                        long credit = item.optLong("credit_minor");
                        long amount = credit - debit;
                        String label;
                        if (code.startsWith("courier_cash")) {
                            amount = debit - credit;
                            label = amount >= 0 ? "نقدية استلمتها"
                                    : "انخفاض النقدية في عهدتك";
                        } else if (code.startsWith("courier_payable")) {
                            label = amount >= 0 ? "زيادة المستحق"
                                    : "انخفاض المستحق";
                        } else if (code.startsWith("courier_debt")) {
                            label = amount >= 0 ? "زيادة مديونية مسجلة"
                                    : "انخفاض مديونية مسجلة";
                        } else {
                            label = "حركة حساب مع الشركة";
                        }
                        String memo = item.optString("memo");
                        if (memo == null) {
                            memo = "";
                        }
                        if (memo.length() > 0) {
                            label = label + " · " + memo;
                        }
                        entries.put(new JSONObject()
                                .put("date", item.optString("effective_at"))
                                .put("kind", label)
                                .put("historical", false)
                                .put("amount_minor", amount)
                                .put("balance_minor", 0L));
                    }
                }
            }
            return result.put("entries", entries);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
