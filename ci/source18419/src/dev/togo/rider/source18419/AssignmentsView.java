package dev.togo.rider.source18419;

import android.util.Log;

import dev.togo.rider.offlinemap.Assignments;
import dev.togo.rider.offlinemap.MapSheet;
import dev.togo.rider.offlinemap.OrderStops;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.RiderName;

import kotlin.Pair;
import kotlin.Triple;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * 18429: نقل وحدة Assignments كاملة (تحليل أوردرات السيرفر) من smali
 * إلى سورس Java مترجم، تكافؤ سطر بسطر. الحقول الستاتيك pending*
 * وINSTANCE وResult في smali؛ أجسام smali غلافات فقط.
 */
public final class AssignmentsView {
    private AssignmentsView() {
    }

    private static boolean isBlank(String s) {
        if (s == null) return true;
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isWhitespace(s.charAt(i))) return false;
        }
        return true;
    }

    private static String optBlankNull(JSONObject row, String key) {
        String v = row.optString(key, "");
        return isBlank(v) ? null : v;
    }

    public static void applyDeliveryDate(OrdersPage.Order order) {
        order.deliveryDate = Assignments.pendingDeliveryDate;
    }

    public static void applyInvoiceNo(OrdersPage.Order order) {
        order.invoiceNo = Assignments.pendingInvoiceNo;
    }

    public static void applyAdminNote91(OrdersPage.Order order) {
        order.adminNote91 = Assignments.pendingAdminNote498;
    }

    public static String courierFeeOf(JSONObject row) {
        String v = minorUnits(row, "wage_minor");
        if (v != null) return v;
        v = minorUnits(row, "planned_wage_minor");
        if (v != null) return v;
        return minorUnits(row, "agreed_wage_minor");
    }

    public static String deliveryDateOf(JSONObject row) {
        String v = row.optString("delivery_on");
        if ("null".equals(v)) v = "";
        return v;
    }

    public static String invoiceNoOf(JSONObject row) {
        return row.optString("invoice_no");
    }

    public static String minorUnits(JSONObject row, String key) {
        if (!row.has(key) || row.isNull(key)) return null;
        double d = row.optDouble(key, Double.NaN);
        if (Double.isNaN(d) || Double.isInfinite(d)) return null;
        long minor = Math.round(d);
        long abs = Math.abs(minor);
        long whole = abs / 100;
        long rem = abs % 100;
        boolean neg = minor < 0;
        String s = String.format(Locale.US, "%,d", whole);
        if (neg) s = "-" + s;
        if (rem != 0) {
            s = s + "." + String.format(Locale.US, "%02d", rem);
        }
        return s + "  \u062c.\u0645";
    }

    public static Long minorValue(JSONObject row, String key) {
        if (row.has(key) && !row.isNull(key)) {
            double d = row.optDouble(key, Double.NaN);
            if (Double.isInfinite(d) || Double.isNaN(d)) return null;
            return Math.round(d);
        }
        return null;
    }

    public static String part498(JSONObject row, String label) {
        if (row == null) return null;
        String address = Assignments.pendingAddress498;
        if (address == null) address = row.optString("address");
        if (address == null || address.length() == 0) return null;
        String prefix = label + " ";
        String value = null;
        String[] parts = address.split("\u060c|,");
        for (String part : parts) {
            String t = part.trim();
            if (t.startsWith(prefix)) {
                String v = t.substring(prefix.length()).trim();
                if (v.length() != 0 && v.length() <= 32) {
                    value = v;
                    break;
                }
            }
        }
        if (value == null) {
            String needle = " " + prefix;
            int idx = address.indexOf(needle);
            if (idx < 0) return null;
            String v = address.substring(idx + needle.length());
            int cut = v.indexOf(" \u0634\u0642\u0629 ");
            if (cut >= 0) v = v.substring(0, cut);
            cut = v.indexOf(" \u0639\u0645\u0627\u0631\u0629 ");
            if (cut >= 0) v = v.substring(0, cut);
            v = v.trim();
            if (v.length() == 0 || v.length() > 32) return null;
            value = v;
        }
        String cleaned = address.replace(prefix + value, "");
        cleaned = cleaned.replace("\u060c \u060c", "\u060c");
        cleaned = cleaned.replace("  ", " ");
        cleaned = cleaned.trim();
        while (cleaned.length() != 0) {
            char c = cleaned.charAt(0);
            if (c != '\u060c' && c != ',' && c != ' ') break;
            cleaned = cleaned.substring(1);
        }
        while (cleaned.length() != 0) {
            char c = cleaned.charAt(cleaned.length() - 1);
            if (c != '\u060c' && c != ',' && c != ' ') break;
            cleaned = cleaned.substring(0, cleaned.length() - 1);
        }
        Assignments.pendingAddress498 = cleaned;
        return value;
    }

    public static void pushInvoice(OrdersPage.Order order) {
        MapSheet.invNow = RiderName.INSTANCE.clean(order.getInvoiceNo());
    }

    public static String shortRef(String ref, String fallback) {
        if (ref == null) return null;
        if ("-".equals(ref) || "\u2014".equals(ref) || "null".equals(ref)) {
            if (fallback != null && !"null".equals(fallback)) return fallback;
            return null;
        }
        if (ref.length() <= 20) return ref;
        if (fallback != null && fallback.length() != 0 && fallback.length() <= 20) {
            return fallback;
        }
        return ref.substring(0, 8);
    }

    public static List parse(JSONArray orders) {
        if (orders == null) throw new NullPointerException("orders");
        return parseDetailed(orders).getOrders();
    }

    public static List parse(JSONObject state) {
        return parseDetailed(state).getOrders();
    }

    public static List parseAdmin(JSONObject state) {
        JSONArray arr = state != null ? state.optJSONArray("admin_assignments") : null;
        if (arr == null) return Collections.emptyList();
        ArrayList out = new ArrayList(arr.length());
        for (int i = 0; i < arr.length(); i++) {
            JSONObject row = arr.optJSONObject(i);
            if (row == null) continue;
            String name = optBlankNull(row, "customer_name");
            String reference = optBlankNull(row, "reference");
            String notice = optBlankNull(row, "notice");
            boolean current = row.optBoolean("current_assignment", false);
            out.add(new OrdersPage.AdminAssignment(name, reference, notice, current));
        }
        return out;
    }

    public static Assignments.Result parseDetailed(JSONArray orders) {
        if (orders == null) throw new NullPointerException("orders");
        ArrayList parsed = new ArrayList(orders.length());
        ArrayList heldReturns = new ArrayList();
        ArrayList warehouse = new ArrayList();
        int dropped = 0;
        int held = 0;
        int pending = 0;
        for (int i = 0; i < orders.length(); i++) {
            JSONObject row = orders.optJSONObject(i);
            if (row == null) continue;
            String id = row.optString("id", "");
            if (id == null) throw new NullPointerException();
            if (isBlank(id)) continue;
            boolean heldReturn = row.optBoolean("held_company_return", false);
            if (heldReturn) {
                held++;
                String reference = optBlankNull(row, "reference");
                if (reference == null) {
                    reference = optBlankNull(row, "ref");
                    if (reference == null) {
                        reference = optBlankNull(row, "invoice_no");
                    }
                }
                String name = optBlankNull(row, "customer_name");
                heldReturns.add(new Pair(reference, name));
                continue;
            }
            if (row.has("pending_report") && !row.isNull("pending_report")) {
                pending++;
                continue;
            }
            String status = row.optString("actual_status", "");
            if (isBlank(status)) status = row.optString("status", "");
            if (!"dispatched".equals(status)) {
                dropped++;
                continue;
            }
            String pinField;
            if (row.has("lat") && !row.isNull("lat")) {
                pinField = "lat";
            } else if (row.has("latitude") && !row.isNull("latitude")) {
                pinField = "latitude";
            } else {
                pinField = "none";
            }
            Log.i("RiderOrders", "order pin field=" + pinField
                + " id=" + row.optString("id", "-"));
            Triple stops = OrderStops.INSTANCE.read(row);
            String name = optBlankNull(row, "customer_name");
            String reference = optBlankNull(row, "ref");
            if (reference == null) reference = optBlankNull(row, "invoice_no");
            if (reference == null || "-".equals(reference) || "--".equals(reference)
                    || "\u2014".equals(reference) || "null".equals(reference)) {
                reference = optBlankNull(row, "reference");
            }
            reference = shortRef(reference, invoiceNoOf(row));
            String zoneName = optBlankNull(row, "zone_name");
            String address = optBlankNull(row, "address");
            String customerDue = minorUnits(row, "customer_due_minor");
            String courierFee = courierFeeOf(row);
            String jobKind = optBlankNull(row, "job_kind");
            Double lat = (Double) stops.getFirst();
            Double lng = (Double) stops.getSecond();
            String zoneColor = (String) stops.getThird();
            String notBefore = optBlankNull(row, "not_before");
            Assignments.pendingDeliveryDate = deliveryDateOf(row);
            Assignments.pendingInvoiceNo = invoiceNoOf(row);
            String locationSource = optBlankNull(row, "location_source");
            String building = optBlankNull(row, "building");
            String apartment = optBlankNull(row, "apartment");
            Assignments.pendingAddress498 = null;
            if (building == null) building = part498(row, "\u0639\u0645\u0627\u0631\u0629");
            if (apartment == null) apartment = part498(row, "\u0634\u0642\u0629");
            if (Assignments.pendingAddress498 != null) {
                address = Assignments.pendingAddress498;
            }
            String orderDetails = optBlankNull(row, "order_details");
            String adminNote = row.optString("admin_note", "");
            if ("null".equals(adminNote) || isBlank(adminNote)) adminNote = null;
            Assignments.pendingAdminNote498 = adminNote;
            String phone = optBlankNull(row, "phone");
            if (phone == null) phone = optBlankNull(row, "customer_phone");
            if (phone == null) phone = optBlankNull(row, "mobile");
            if (phone == null) phone = optBlankNull(row, "phone_number");
            Long dueMinor = minorValue(row, "customer_due_minor");
            String paymentMode = optBlankNull(row, "payment_mode");
            boolean warehousePending = row.optBoolean("warehouse_pickup_pending", false);
            Long version = null;
            if (row.has("version") && !row.isNull("version")) {
                version = row.optLong("version");
            }
            OrdersPage.Order order = new OrdersPage.Order(
                id, name, reference, zoneName, address, customerDue, courierFee,
                false, jobKind, lat, lng, zoneColor, locationSource, notBefore,
                building, apartment, orderDetails, phone, dueMinor, paymentMode,
                null, warehousePending, version, null,
                0x900080, null);
            applyDeliveryDate(order);
            applyInvoiceNo(order);
            applyAdminNote91(order);
            parsed.add(order);
        }
        ArrayList normal = new ArrayList();
        for (Object o : parsed) {
            OrdersPage.Order order = (OrdersPage.Order) o;
            if (!order.getWarehousePending()) normal.add(order);
        }
        ArrayList wh = new ArrayList();
        for (Object o : parsed) {
            OrdersPage.Order order = (OrdersPage.Order) o;
            if (order.getWarehousePending()) wh.add(order);
        }
        warehouse.addAll(wh);
        return new Assignments.Result(normal, dropped, held, pending,
            heldReturns, warehouse);
    }

    public static Assignments.Result parseDetailed(JSONObject state) {
        JSONArray arr = state != null ? state.optJSONArray("orders") : null;
        if (arr == null) {
            return new Assignments.Result(Collections.emptyList(), 0, 0, 0,
                null, null, 0x30, null);
        }
        return parseDetailed(arr);
    }

    public static JSONObject stateOf(JSONObject response) {
        if (response != null) {
            JSONObject result = response.optJSONObject("result");
            if (result != null) return result;
        }
        return response;
    }
}
