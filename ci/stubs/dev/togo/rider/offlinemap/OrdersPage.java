package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي في classes.dex وقت التشغيل. */
public class OrdersPage {
    public static class Adjustment {}
    public static class AdminAssignment {
        public AdminAssignment(String name, String reference, String notice,
                               boolean current) {}
    }
    public static class Order {
        public String invoiceNo;
        public String deliveryDate;
        public String adminNote91;
        public Order(String id, String name, String ref, String zone, String addr,
                     String due, String fee, boolean done, String kind,
                     Double lat, Double lng, String zc, String ls, String nb,
                     String bld, String apt, String det, String phone, Long dm,
                     String pay, Adjustment adj, boolean wh, Long ver, String last) {}
        public Order(String id, String name, String ref, String zone, String addr,
                     String due, String fee, boolean done, String kind,
                     Double lat, Double lng, String zc, String ls, String nb,
                     String bld, String apt, String det, String phone, Long dm,
                     String pay, Adjustment adj, boolean wh, Long ver, String last,
                     int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {}
        public String getId() { return null; }
        public String getCustomerName() { return null; }
        public String getReference() { return null; }
        public String getZoneName() { return null; }
        public String getAddress() { return null; }
        public String getCustomerDue() { return null; }
        public String getCourierFee() { return null; }
        public boolean getDone() { return false; }
        public String getJobKind() { return null; }
        public Double getLat() { return null; }
        public Double getLng() { return null; }
        public String getZoneColor() { return null; }
        public String getLocationSource() { return null; }
        public String getNotBefore() { return null; }
        public String getBuilding() { return null; }
        public String getApartment() { return null; }
        public String getOrderDetails() { return null; }
        public String getPhone() { return null; }
        public Long getDueMinor() { return null; }
        public String getPaymentMode() { return null; }
        public boolean getWarehousePending() { return false; }
        public Long getVersion() { return null; }
        public String getInvoiceNo() { return null; }
    }
}
