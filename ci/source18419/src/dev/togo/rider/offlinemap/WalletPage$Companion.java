package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.WalletPage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18454: نقل WalletPage$Companion (بقايا المحفظة) من smali إلى سورس
 * Java مترجم (jadx متقاطعًا مع smali tree153) بنقل حرفي: نفس مفاتيح
 * JSON والتحويلات وقيم null الافتراضية؛ runCatching في الأصل
 * تُكتب try/catch بنفس النتيجة. Period enum سورس بنفس الاسم
 * الكامل في classes5.dex وغلاف Companion يرث هذا السورس.
 */
public final class WalletPage$Companion {
    private WalletPage$Companion() {
    }

    private static final Long parse$money(JSONObject json, String key) {
        if (!json.has(key) || json.isNull(key)) {
            return null;
        }
        try {
            return Long.valueOf(json.getLong(key));
        } catch (Throwable th) {
            return null;
        }
    }

    public final WalletPage.Summary parse(JSONObject summary,
            JSONObject ledger) {
        if (summary == null) {
            return null;
        }
        JSONObject block = summary.optJSONObject("block");
        Long blockAmount;
        if (block != null) {
            if (!block.has("custody_minor") || block.isNull("custody_minor")) {
                blockAmount = null;
            } else {
                try {
                    blockAmount = Long.valueOf(block.getLong("custody_minor"));
                } catch (Throwable th) {
                    blockAmount = null;
                }
            }
        } else {
            blockAmount = null;
        }
        ArrayList entries = new ArrayList();
        JSONArray array = ledger != null ? ledger.optJSONArray("entries") : null;
        if (array != null) {
            int length = array.length();
            for (int i = 0; i < length; i++) {
                JSONObject row = array.optJSONObject(i);
                if (row != null) {
                    String date = row.optString("date");
                    if (date == null) {
                        date = "";
                    }
                    String kind = row.optString("kind");
                    if (kind == null) {
                        kind = "";
                    }
                    boolean historical = row.optBoolean("historical");
                    String day = "";
                    if (date.length() >= 10) {
                        String dd = date.substring(8, 10);
                        Intrinsics.checkNotNullExpressionValue(dd,
                                "substring(...)");
                        String mm = date.substring(5, 7);
                        Intrinsics.checkNotNullExpressionValue(mm,
                                "substring(...)");
                        day = dd + "/" + mm;
                    }
                    long amount;
                    try {
                        amount = row.getLong("amount_minor");
                    } catch (Throwable th) {
                        amount = 0L;
                    }
                    long balance;
                    try {
                        balance = row.getLong("balance_minor");
                    } catch (Throwable th) {
                        balance = 0L;
                    }
                    entries.add(new WalletPage$Entry(kind, historical, day,
                            amount, balance));
                }
            }
        }
        String fromRaw = summary.optString("from");
        String from = fromRaw.length() >= 10 ? fromRaw : null;
        String toRaw = summary.optString("to");
        String to = toRaw.length() >= 10 ? toRaw : null;
        Integer trips = (!summary.has("trips") || summary.isNull("trips"))
                ? null : Integer.valueOf(summary.optInt("trips"));
        String payModeRaw = summary.optString("pay_mode");
        Intrinsics.checkNotNull(payModeRaw);
        String payMode = (payModeRaw.length() <= 0
                || Intrinsics.areEqual(payModeRaw, "null")) ? null : payModeRaw;
        return new WalletPage.Summary(from, to,
                parse$money(summary, "income_minor"),
                parse$money(summary, "bonus_minor"),
                parse$money(summary, "paid_out_minor"),
                parse$money(summary, "settlement_minor"),
                parse$money(summary, "collection_minor"),
                parse$money(summary, "custody_minor"),
                parse$money(summary, "net_minor"),
                parse$money(summary, "opening_minor"),
                parse$money(summary, "closing_minor"),
                parse$money(summary, "total_due_minor"),
                parse$money(summary, "payable_minor"),
                trips, blockAmount, payMode,
                parse$money(summary, "deductions_minor"), entries);
    }

    public WalletPage$Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this();
    }
}
