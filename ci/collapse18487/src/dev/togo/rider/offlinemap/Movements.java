package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.source18419.*;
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

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class Movements {

    private static final Pattern ISO = Pattern.compile(
        "^([0-9]{4}-[0-9]{2}-[0-9]{2})[T ]([0-9]{2}:[0-9]{2}:[0-9]{2})(?:\\.([0-9]+))?(Z|[+-][0-9]{2}:?[0-9]{2})?$");

    public Movements() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.Movements INSTANCE = new dev.togo.rider.offlinemap.Movements();
    public final class Entry {

        protected final String dateKey;
        protected final OrdersPage.Order order;
        protected final long wageMinor;

        public Entry(String dateKey, OrdersPage.Order order, long wageMinor) {
            Intrinsics.checkNotNullParameter(dateKey, "dateKey");
            Intrinsics.checkNotNullParameter(order, "order");
            this.dateKey = dateKey;
            this.order = order;
            this.wageMinor = wageMinor;
        }

        public final String getDateKey() { return dateKey; }
        public final String component1() { return dateKey; }
        public final OrdersPage.Order getOrder() { return order; }
        public final OrdersPage.Order component2() { return order; }
        public final long getWageMinor() { return wageMinor; }
        public final long component3() { return wageMinor; }
        public final Movements.Entry copy(String dateKey, OrdersPage.Order order, long wageMinor) {
            Intrinsics.checkNotNullParameter(dateKey, "dateKey");
            Intrinsics.checkNotNullParameter(order, "order");
            return new Movements.Entry(dateKey, order, wageMinor);
        }

        public static Movements.Entry copy$default(Movements.Entry self, String dateKey, OrdersPage.Order order, long wageMinor,
                int mask, Object marker) {
            if ((mask & 1) != 0) dateKey = self.dateKey;
            if ((mask & 2) != 0) order = self.order;
            if ((mask & 4) != 0) wageMinor = self.wageMinor;
            return self.copy(dateKey, order, wageMinor);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof Movements.Entry)) return false;
            Movements.Entry o = (Movements.Entry) other;
            if (!Intrinsics.areEqual(dateKey, o.dateKey)) return false;
            if (!Intrinsics.areEqual(order, o.order)) return false;
            if (wageMinor != o.wageMinor) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = dateKey.hashCode();
            result = result * 31 + order.hashCode();
            result = result * 31 + Long.hashCode(wageMinor);
            return result;
        }

        @Override public String toString() {
            return "Entry(dateKey=" + dateKey
                + ", order=" + order
                + ", wageMinor=" + wageMinor
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.Movements.Entry
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Entry(java.lang.String a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, long a2, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, a1, (mask & 4) != 0 ? 0L : a2);
        }
    }
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\000\032\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\010\010\n\002\020\t\n\002\010\n\010\002\030\0002\0020\001B\025\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\u00a2\006\002\020\005R\032\020\006\032\0020\003X\u0086\016\u00a2\006\016\n\000\032\004\010\007\020\010\"\004\010\t\020\nR\032\020\013\032\0020\014X\u0086\016\u00a2\006\016\n\000\032\004\010\r\020\016\"\004\010\017\020\020R\021\020\002\032\0020\003\u00a2\006\010\n\000\032\004\010\021\020\010R\021\020\004\032\0020\003\u00a2\006\010\n\000\032\004\010\022\020\010R\032\020\023\032\0020\014X\u0086\016\u00a2\006\016\n\000\032\004\010\024\020\016\"\004\010\025\020\020\u00a8\006\026"}, d2 = {"Ldev/togo/rider/offlinemap/Movements$MutableDelivery;", "", "orderId", "", "reference", "(Ljava/lang/String;Ljava/lang/String;)V", "at", "getAt", "()Ljava/lang/String;", "setAt", "(Ljava/lang/String;)V", "collected", "", "getCollected", "()J", "setCollected", "(J)V", "getOrderId", "getReference", "wage", "getWage", "setWage", "app_release"})
    public final class MutableDelivery {

        public String at;
        public long collected;
        public final String orderId;
        public final String reference;
        public long wage;

        public static void check18483(String orderId, String reference) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(
                    orderId, "orderId");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(
                    reference, "reference");
        }

        public MutableDelivery(String orderId, String reference) {
            this.orderId = orderId;
            this.reference = reference;
            this.at = "";
        }
        // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
        public final java.lang.String getAt() {
            java.lang.String v0 = dev.togo.rider.source18419.RemainingSmall18482Source.MovementsMutableDeliverySmall.getAt(this);
            return v0;
        }
        public final long getCollected() {
            long v0 = dev.togo.rider.source18419.RemainingSmall18482Source.MovementsMutableDeliverySmall.getCollected(this);
            return v0;
        }
        public final java.lang.String getOrderId() {
            java.lang.String v0 = dev.togo.rider.source18419.RemainingSmall18482Source.MovementsMutableDeliverySmall.getOrderId(this);
            return v0;
        }
        public final java.lang.String getReference() {
            java.lang.String v0 = dev.togo.rider.source18419.RemainingSmall18482Source.MovementsMutableDeliverySmall.getReference(this);
            return v0;
        }
        public final long getWage() {
            long v0 = dev.togo.rider.source18419.RemainingSmall18482Source.MovementsMutableDeliverySmall.getWage(this);
            return v0;
        }
        public final void setAt(java.lang.String a0) {
            dev.togo.rider.source18419.RemainingSmall18482Source.MovementsMutableDeliverySmall.setAt(this, a0);
            return;
        }
        public final void setCollected(long a0) {
            dev.togo.rider.source18419.RemainingSmall18482Source.MovementsMutableDeliverySmall.setCollected(this, a0);
            return;
        }
        public final void setWage(long a0) {
            dev.togo.rider.source18419.RemainingSmall18482Source.MovementsMutableDeliverySmall.setWage(this, a0);
            return;
        }
    }
}
