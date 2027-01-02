package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.Movements;
import dev.togo.rider.offlinemap.OrdersPage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18442: نقل وحدة Movements (object) كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر: نفس مفاتيح JSON ونفس تجميع التسليمات والتسويات
 * ونفس ترتيب dateKey التنازلي ونفس نصوص egp/signedEgp/cairoDateTime.
 * ISO بنفس نمط Regex الأصلي حرفيًا (Pattern مكافئ في السلوك).
 * Movements في smali غلاف يرث MovementsSource وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص.
 */
public class MovementsSource {
    private static final Pattern ISO = Pattern.compile(
        "^([0-9]{4}-[0-9]{2}-[0-9]{2})[T ]([0-9]{2}:[0-9]{2}:[0-9]{2})(?:\\.([0-9]+))?(Z|[+-][0-9]{2}:?[0-9]{2})?$");

    protected MovementsSource() {
    }

    private static boolean isBlank(String s) {
        return s.trim().isEmpty();
    }

    private static String ifBlank(String s, String fallback) {
        return isBlank(s) ? fallback : s;
    }

    private static String blankToNull(String s) {
        return isBlank(s) ? null : s;
    }

    public final List of(JSONObject state) {
        JSONArray movements = state != null ? state.optJSONArray("movements") : null;
        if (movements == null) {
            return Collections.emptyList();
        }
        HashMap references = new HashMap();
        JSONArray orders = state.optJSONArray("orders");
        if (orders != null) {
            for (int i = 0; i < orders.length(); i++) {
                JSONObject order = orders.optJSONObject(i);
                if (order != null) {
                    Intrinsics.checkNotNull(order);
                    String id = order.optString("id", "");
                    Intrinsics.checkNotNull(id);
                    if (id.length() != 0) {
                        String reference = ifBlank(order.optString("reference", ""), id);
                        Intrinsics.checkNotNullExpressionValue(reference, "ifBlank(...)");
                        references.put(id, reference);
                    }
                }
            }
        }
        LinkedHashMap deliveries = new LinkedHashMap();
        ArrayList adjustments = new ArrayList();
        for (int i = 0; i < movements.length(); i++) {
            JSONObject m = movements.optJSONObject(i);
            if (m == null) continue;
            String at = m.optString("at", "");
            String orderId = blankToNull(m.optString("order_id", ""));
            String entryKind = blankToNull(m.optString("entry_kind", ""));
            long custody = minor(m, "custody_change_minor");
            long wage = minor(m, "wage_change_minor");
            if (orderId == null || !references.containsKey(orderId)) {
                Intrinsics.checkNotNull(at);
                String dateKey = dateKey(at);
                String id = ifBlank(m.optString("id", ""), "adj-" + i);
                Intrinsics.checkNotNullExpressionValue(id, "ifBlank(...)");
                String customerName = blankToNull(m.optString("customer_name", ""));
                String orderRef = blankToNull(m.optString("order_ref", ""));
                boolean settlement = Intrinsics.areEqual(entryKind, "settlement");
                String originalRef = m.optString("order_ref", "");
                if (isBlank(originalRef)) {
                    originalRef = blankToNull(m.optString("original_ref", ""));
                }
                String originalCustomer = m.optString("customer_name", "");
                if (isBlank(originalCustomer)) {
                    originalCustomer = blankToNull(m.optString("original_customer", ""));
                }
                adjustments.add(new Movements.Entry(dateKey,
                    new OrdersPage.Order(id, customerName, orderRef, null, null,
                        null, null, true, null, null, null, null, null, null,
                        null, null, null, null, null, null,
                        new OrdersPage.Adjustment(settlement, originalRef,
                            originalCustomer, cairoDateTime(at), signedEgp(wage),
                            custody != 0 ? signedEgp(custody) : null),
                        false, null, null, 15728480, null),
                    0L, 4, null));
            } else {
                MutableDelivery delivery = (MutableDelivery) deliveries.get(orderId);
                if (delivery == null) {
                    String reference = (String) references.get(orderId);
                    if (reference == null) reference = orderId;
                    Intrinsics.checkNotNull(reference);
                    delivery = new MutableDelivery(orderId, reference);
                    deliveries.put(orderId, delivery);
                }
                if (at.compareTo(delivery.getAt()) > 0) {
                    Intrinsics.checkNotNull(at);
                    delivery.setAt(at);
                }
                delivery.setCollected(delivery.getCollected() + custody);
                delivery.setWage(delivery.getWage() + wage);
            }
        }
        ArrayList result = new ArrayList();
        java.util.Collection deliveryValues = deliveries.values();
        Intrinsics.checkNotNullExpressionValue(deliveryValues, "<get-values>(...)");
        for (Object value : deliveryValues) {
            MutableDelivery delivery = (MutableDelivery) value;
            result.add(new Movements.Entry(dateKey(delivery.getAt()),
                new OrdersPage.Order(delivery.getOrderId(), null,
                    delivery.getReference(), null, null, egp(delivery.getCollected()),
                    egp(delivery.getWage()), true, null, null, null, null, null,
                    null, null, null, null, null, null, null, null, false, null,
                    cairoDateTime(delivery.getAt()), 8388352, null),
                0L, 4, null));
        }
        result.addAll(adjustments);
        Collections.sort(result, new Comparator() {
            @Override public int compare(Object a, Object b) {
                return ((Movements.Entry) b).getDateKey()
                    .compareTo(((Movements.Entry) a).getDateKey());
            }
        });
        return result;
    }

    public final Map counts(List entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        HashMap result = new HashMap();
        for (Object item : entries) {
            Movements.Entry entry = (Movements.Entry) item;
            if (entry.getOrder().getAdjustment() == null) {
                Integer count = (Integer) result.get(entry.getDateKey());
                if (count == null) count = Integer.valueOf(0);
                result.put(entry.getDateKey(),
                    Integer.valueOf(count.intValue() + 1));
            }
        }
        return result;
    }

    public final String dateKey(String iso) {
        Intrinsics.checkNotNullParameter(iso, "iso");
        Long millis = isoMillis(iso);
        if (millis == null) return "";
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(millis.longValue());
        String format = String.format(Locale.US, "%04d-%02d-%02d",
            Integer.valueOf(calendar.get(1)),
            Integer.valueOf(calendar.get(2) + 1),
            Integer.valueOf(calendar.get(5)));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final Long isoMillis(String iso) {
        Intrinsics.checkNotNullParameter(iso, "iso");
        Matcher matcher = ISO.matcher(iso.trim());
        if (!matcher.matches()) return null;
        String date = matcher.group(1);
        String time = matcher.group(2);
        String fraction = matcher.group(3);
        String zone = matcher.group(4);
        String padded = fraction == null ? "" : fraction;
        while (padded.length() < 3) padded = padded + "0";
        if (padded.length() > 3) padded = padded.substring(0, 3);
        if (isBlank(padded)) padded = "000";
        String zoneId = "GMT";
        if (zone != null && zone.length() != 0 && !Intrinsics.areEqual(zone, "Z")) {
            if (zone.length() == 5) {
                String zoneHead = zone.substring(0, 3);
                Intrinsics.checkNotNullExpressionValue(zoneHead, "substring(...)");
                String zoneTail = zone.substring(3);
                Intrinsics.checkNotNullExpressionValue(zoneTail, "substring(...)");
                zone = zoneHead + ":" + zoneTail;
            }
            zoneId = "GMT" + zone;
        }
        try {
            SimpleDateFormat format = new SimpleDateFormat(
                "yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
            format.setTimeZone(TimeZone.getTimeZone(zoneId));
            format.setLenient(false);
            Date parsed = format.parse(date + "T" + time + "." + padded);
            return parsed != null ? Long.valueOf(parsed.getTime()) : null;
        } catch (Exception e) {
            return null;
        }
    }

    public final String cairoDateTime(String iso) {
        Intrinsics.checkNotNullParameter(iso, "iso");
        Long millis = isoMillis(iso);
        if (millis == null) return "";
        SimpleDateFormat format = new SimpleDateFormat(
            "dd/MM/yyyy، HH:mm", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("Africa/Cairo"));
        return "\u202a" + format.format(new Date(millis.longValue())) + "\u202c";
    }

    public final String signedEgp(long minor) {
        return "\u202a" + (minor < 0 ? "-" : "+")
            + egp(Math.abs(minor)).trim() + "\u202c";
    }

    private final long minor(JSONObject m, String key) {
        if (!m.has(key) || m.isNull(key)) return 0L;
        Object value = m.opt(key);
        if (value instanceof Number) return ((Number) value).longValue();
        if (!(value instanceof String)) return 0L;
        Intrinsics.checkNotNull(value);
        try {
            return Long.parseLong(((String) value).trim());
        } catch (Exception e) {
            return 0L;
        }
    }

    public final String egp(long minor) {
        String sign = minor < 0 ? "−" : "";
        long abs = Math.abs(minor);
        String format = String.format(Locale.US, "%,d.%02d",
            Long.valueOf(abs / 100), Long.valueOf(abs % 100));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return sign + format + " ج.م";
    }

    private static final class MutableDelivery {
        private final String orderId;
        private final String reference;
        private String at = "";
        private long collected;
        private long wage;

        MutableDelivery(String orderId, String reference) {
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            Intrinsics.checkNotNullParameter(reference, "reference");
            this.orderId = orderId;
            this.reference = reference;
        }

        public final String getOrderId() { return orderId; }
        public final String getReference() { return reference; }
        public final String getAt() { return at; }
        public final void setAt(String at) {
            Intrinsics.checkNotNullParameter(at, "<set-?>");
            this.at = at;
        }
        public final long getCollected() { return collected; }
        public final void setCollected(long collected) { this.collected = collected; }
        public final long getWage() { return wage; }
        public final void setWage(long wage) { this.wage = wage; }
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.Movements بنفس الترتيب
    public static dev.togo.rider.offlinemap.Movements clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.Movements();
    }
}
