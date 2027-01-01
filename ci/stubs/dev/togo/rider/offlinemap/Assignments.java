package dev.togo.rider.offlinemap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الحقول والغلافات الحقيقية في smali. */
public class Assignments {
    public static final Assignments INSTANCE = new Assignments();
    public static String pendingAddress498;
    public static String pendingDeliveryDate;
    public static String pendingInvoiceNo;
    public static String pendingAdminNote498;
    public static String currentAdminNote91;
    public static String shortRef(String ref, String invoiceNo) { return ref; }
    public static final class Result
            extends dev.togo.rider.source18419.AssignmentsResultSource {
        public Result(List orders, int dropped, int held, int pending,
                      List heldReturns, List warehouse) {
            super(orders, dropped, held, pending, heldReturns, warehouse);
        }
        public Result(List orders, int dropped, int held, int pending,
                      List heldReturns, List warehouse, int mask,
                      DefaultConstructorMarker marker) {
            super(orders, dropped, held, pending, heldReturns, warehouse);
        }
    }
}
