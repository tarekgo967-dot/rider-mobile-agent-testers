package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.Assignments;
import dev.togo.rider.offlinemap.OrdersPage;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18454: نقل بقايا Assignments (object) فقط من smali إلى سورس Java
 * مترجم: الجسم منقول أصلًا في AssignmentsView (18429) فلا يُعاد
 * نقله؛ هنا الحقول الستاتيك الخمسة بنفس الأسماء والتفويضات
 * الستاتيك/الافتراضية بنفس التوقيعات حرفيًا كما في smali
 * tree153، وINSTANCE وclinit في الغلاف.
 */
public class AssignmentsSource {
    private static final String TAG = "RiderOrders";
    public static String pendingAddress498;
    public static String pendingDeliveryDate;
    public static String pendingInvoiceNo;
    public static String pendingAdminNote498;
    public static String currentAdminNote91;

    protected AssignmentsSource() {
    }

    public static void applyDeliveryDate(OrdersPage$Order order) {
        AssignmentsView.applyDeliveryDate(order);
    }

    public static void applyInvoiceNo(OrdersPage$Order order) {
        AssignmentsView.applyInvoiceNo(order);
    }

    public static void applyAdminNote91(OrdersPage$Order order) {
        AssignmentsView.applyAdminNote91(order);
    }

    private final String courierFeeOf(JSONObject row) {
        return AssignmentsView.courierFeeOf(row);
    }

    public static String deliveryDateOf(JSONObject row) {
        return AssignmentsView.deliveryDateOf(row);
    }

    public static String invoiceNoOf(JSONObject row) {
        return AssignmentsView.invoiceNoOf(row);
    }

    private final String minorUnits(JSONObject row, String key) {
        return AssignmentsView.minorUnits(row, key);
    }

    private final Long minorValue(JSONObject row, String key) {
        return AssignmentsView.minorValue(row, key);
    }

    public static String part498(JSONObject row, String label) {
        return AssignmentsView.part498(row, label);
    }

    public static void pushInvoice(OrdersPage$Order order) {
        AssignmentsView.pushInvoice(order);
    }

    public static String shortRef(String ref, String fallback) {
        return AssignmentsView.shortRef(ref, fallback);
    }

    public final List parse(JSONArray orders) {
        return AssignmentsView.parse(orders);
    }

    public final List parse(JSONObject state) {
        return AssignmentsView.parse(state);
    }

    public final List parseAdmin(JSONObject state) {
        return AssignmentsView.parseAdmin(state);
    }

    public final Assignments$Result parseDetailed(JSONArray orders) {
        return AssignmentsView.parseDetailed(orders);
    }

    public final Assignments$Result parseDetailed(JSONObject state) {
        return AssignmentsView.parseDetailed(state);
    }

    public final JSONObject stateOf(JSONObject response) {
        return AssignmentsView.stateOf(response);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.Assignments بنفس الترتيب
    public static dev.togo.rider.offlinemap.Assignments clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.Assignments();
    }
}
