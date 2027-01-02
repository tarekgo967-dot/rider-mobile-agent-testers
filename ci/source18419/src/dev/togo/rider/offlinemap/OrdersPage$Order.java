package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.OrdersPage;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18438: نقل وحدة OrdersPage$Order (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: نفس الحقول الـ24 بترتيبها، فحص Intrinsics
 * على id بس، الحقول العامة القابلة للتعديل deliveryDate/adminNote91/
 * invoiceNo بنفس التوقيع، copy/copy$default بنفس بتات الماسك، equals
 * بـareEqual، hashCode بضرب 31، وtoString بنفس النصوص.
 * OrdersPage$Order في smali غلاف يرث OrdersPage$Order وبيحتفظ
 * بالكونستركتورين (الأساسي والsynthetic بالdefaults حرفيًا).
 */
public final class OrdersPage$Order {
    protected final String id;
    protected final String customerName;
    protected final String reference;
    protected final String zoneName;
    protected final String address;
    protected final String customerDue;
    protected final String courierFee;
    protected final boolean done;
    protected final String jobKind;
    protected final Double lat;
    protected final Double lng;
    protected final String zoneColor;
    protected final String locationSource;
    protected final String notBefore;
    protected final String building;
    protected final String apartment;
    protected final String orderDetails;
    protected final String phone;
    protected final Long dueMinor;
    protected final String paymentMode;
    protected final OrdersPage$Adjustment adjustment;
    protected final boolean warehousePending;
    protected final Long version;
    protected final String doneAtText;
    public String deliveryDate;
    public String adminNote91;
    public String invoiceNo;

    public OrdersPage$Order(String id, String customerName, String reference, String zoneName, String address, String customerDue, String courierFee, boolean done, String jobKind, Double lat, Double lng, String zoneColor, String locationSource, String notBefore, String building, String apartment, String orderDetails, String phone, Long dueMinor, String paymentMode, OrdersPage$Adjustment adjustment, boolean warehousePending, Long version, String doneAtText) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.customerName = customerName;
        this.reference = reference;
        this.zoneName = zoneName;
        this.address = address;
        this.customerDue = customerDue;
        this.courierFee = courierFee;
        this.done = done;
        this.jobKind = jobKind;
        this.lat = lat;
        this.lng = lng;
        this.zoneColor = zoneColor;
        this.locationSource = locationSource;
        this.notBefore = notBefore;
        this.building = building;
        this.apartment = apartment;
        this.orderDetails = orderDetails;
        this.phone = phone;
        this.dueMinor = dueMinor;
        this.paymentMode = paymentMode;
        this.adjustment = adjustment;
        this.warehousePending = warehousePending;
        this.version = version;
        this.doneAtText = doneAtText;
    }

    public final String getId() { return id; }
    public final String component1() { return id; }
    public final String getCustomerName() { return customerName; }
    public final String component2() { return customerName; }
    public final String getReference() { return reference; }
    public final String component3() { return reference; }
    public final String getZoneName() { return zoneName; }
    public final String component4() { return zoneName; }
    public final String getAddress() { return address; }
    public final String component5() { return address; }
    public final String getCustomerDue() { return customerDue; }
    public final String component6() { return customerDue; }
    public final String getCourierFee() { return courierFee; }
    public final String component7() { return courierFee; }
    public final boolean getDone() { return done; }
    public final boolean component8() { return done; }
    public final String getJobKind() { return jobKind; }
    public final String component9() { return jobKind; }
    public final Double getLat() { return lat; }
    public final Double component10() { return lat; }
    public final Double getLng() { return lng; }
    public final Double component11() { return lng; }
    public final String getZoneColor() { return zoneColor; }
    public final String component12() { return zoneColor; }
    public final String getLocationSource() { return locationSource; }
    public final String component13() { return locationSource; }
    public final String getNotBefore() { return notBefore; }
    public final String component14() { return notBefore; }
    public final String getBuilding() { return building; }
    public final String component15() { return building; }
    public final String getApartment() { return apartment; }
    public final String component16() { return apartment; }
    public final String getOrderDetails() { return orderDetails; }
    public final String component17() { return orderDetails; }
    public final String getPhone() { return phone; }
    public final String component18() { return phone; }
    public final Long getDueMinor() { return dueMinor; }
    public final Long component19() { return dueMinor; }
    public final String getPaymentMode() { return paymentMode; }
    public final String component20() { return paymentMode; }
    public final OrdersPage$Adjustment getAdjustment() { return adjustment; }
    public final OrdersPage$Adjustment component21() { return adjustment; }
    public final boolean getWarehousePending() { return warehousePending; }
    public final boolean component22() { return warehousePending; }
    public final Long getVersion() { return version; }
    public final Long component23() { return version; }
    public final String getDoneAtText() { return doneAtText; }
    public final String component24() { return doneAtText; }

    public final String getDeliveryDate() { return deliveryDate; }
    public final void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }
    public final String getInvoiceNo() { return invoiceNo; }
    public final void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public final OrdersPage$Order copy(String id, String customerName, String reference, String zoneName, String address, String customerDue, String courierFee, boolean done, String jobKind, Double lat, Double lng, String zoneColor, String locationSource, String notBefore, String building, String apartment, String orderDetails, String phone, Long dueMinor, String paymentMode, OrdersPage$Adjustment adjustment, boolean warehousePending, Long version, String doneAtText) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new OrdersPage$Order(id, customerName, reference, zoneName, address, customerDue, courierFee, done, jobKind, lat, lng, zoneColor, locationSource, notBefore, building, apartment, orderDetails, phone, dueMinor, paymentMode, adjustment, warehousePending, version, doneAtText);
    }

    public static OrdersPage$Order copy$default(OrdersPage$Order self, String id, String customerName, String reference, String zoneName, String address, String customerDue, String courierFee, boolean done, String jobKind, Double lat, Double lng, String zoneColor, String locationSource, String notBefore, String building, String apartment, String orderDetails, String phone, Long dueMinor, String paymentMode, OrdersPage$Adjustment adjustment, boolean warehousePending, Long version, String doneAtText,
            int mask, Object marker) {
        if ((mask & 1) != 0) id = self.id;
        if ((mask & 2) != 0) customerName = self.customerName;
        if ((mask & 4) != 0) reference = self.reference;
        if ((mask & 8) != 0) zoneName = self.zoneName;
        if ((mask & 16) != 0) address = self.address;
        if ((mask & 32) != 0) customerDue = self.customerDue;
        if ((mask & 64) != 0) courierFee = self.courierFee;
        if ((mask & 128) != 0) done = self.done;
        if ((mask & 256) != 0) jobKind = self.jobKind;
        if ((mask & 512) != 0) lat = self.lat;
        if ((mask & 1024) != 0) lng = self.lng;
        if ((mask & 2048) != 0) zoneColor = self.zoneColor;
        if ((mask & 4096) != 0) locationSource = self.locationSource;
        if ((mask & 8192) != 0) notBefore = self.notBefore;
        if ((mask & 16384) != 0) building = self.building;
        if ((mask & 32768) != 0) apartment = self.apartment;
        if ((mask & 65536) != 0) orderDetails = self.orderDetails;
        if ((mask & 131072) != 0) phone = self.phone;
        if ((mask & 262144) != 0) dueMinor = self.dueMinor;
        if ((mask & 524288) != 0) paymentMode = self.paymentMode;
        if ((mask & 1048576) != 0) adjustment = self.adjustment;
        if ((mask & 2097152) != 0) warehousePending = self.warehousePending;
        if ((mask & 4194304) != 0) version = self.version;
        if ((mask & 8388608) != 0) doneAtText = self.doneAtText;
        return self.copy(id, customerName, reference, zoneName, address, customerDue, courierFee, done, jobKind, lat, lng, zoneColor, locationSource, notBefore, building, apartment, orderDetails, phone, dueMinor, paymentMode, adjustment, warehousePending, version, doneAtText);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof OrdersPage$Order)) return false;
        OrdersPage$Order o = (OrdersPage$Order) other;
        if (!Intrinsics.areEqual(id, o.id)) return false;
        if (!Intrinsics.areEqual(customerName, o.customerName)) return false;
        if (!Intrinsics.areEqual(reference, o.reference)) return false;
        if (!Intrinsics.areEqual(zoneName, o.zoneName)) return false;
        if (!Intrinsics.areEqual(address, o.address)) return false;
        if (!Intrinsics.areEqual(customerDue, o.customerDue)) return false;
        if (!Intrinsics.areEqual(courierFee, o.courierFee)) return false;
        if (done != o.done) return false;
        if (!Intrinsics.areEqual(jobKind, o.jobKind)) return false;
        if (!Intrinsics.areEqual(lat, o.lat)) return false;
        if (!Intrinsics.areEqual(lng, o.lng)) return false;
        if (!Intrinsics.areEqual(zoneColor, o.zoneColor)) return false;
        if (!Intrinsics.areEqual(locationSource, o.locationSource)) return false;
        if (!Intrinsics.areEqual(notBefore, o.notBefore)) return false;
        if (!Intrinsics.areEqual(building, o.building)) return false;
        if (!Intrinsics.areEqual(apartment, o.apartment)) return false;
        if (!Intrinsics.areEqual(orderDetails, o.orderDetails)) return false;
        if (!Intrinsics.areEqual(phone, o.phone)) return false;
        if (!Intrinsics.areEqual(dueMinor, o.dueMinor)) return false;
        if (!Intrinsics.areEqual(paymentMode, o.paymentMode)) return false;
        if (!Intrinsics.areEqual(adjustment, o.adjustment)) return false;
        if (warehousePending != o.warehousePending) return false;
        if (!Intrinsics.areEqual(version, o.version)) return false;
        if (!Intrinsics.areEqual(doneAtText, o.doneAtText)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = id.hashCode();
        result = result * 31 + (customerName != null ? customerName.hashCode() : 0);
        result = result * 31 + (reference != null ? reference.hashCode() : 0);
        result = result * 31 + (zoneName != null ? zoneName.hashCode() : 0);
        result = result * 31 + (address != null ? address.hashCode() : 0);
        result = result * 31 + (customerDue != null ? customerDue.hashCode() : 0);
        result = result * 31 + (courierFee != null ? courierFee.hashCode() : 0);
        result = result * 31 + Boolean.hashCode(done);
        result = result * 31 + (jobKind != null ? jobKind.hashCode() : 0);
        result = result * 31 + (lat != null ? lat.hashCode() : 0);
        result = result * 31 + (lng != null ? lng.hashCode() : 0);
        result = result * 31 + (zoneColor != null ? zoneColor.hashCode() : 0);
        result = result * 31 + (locationSource != null ? locationSource.hashCode() : 0);
        result = result * 31 + (notBefore != null ? notBefore.hashCode() : 0);
        result = result * 31 + (building != null ? building.hashCode() : 0);
        result = result * 31 + (apartment != null ? apartment.hashCode() : 0);
        result = result * 31 + (orderDetails != null ? orderDetails.hashCode() : 0);
        result = result * 31 + (phone != null ? phone.hashCode() : 0);
        result = result * 31 + (dueMinor != null ? dueMinor.hashCode() : 0);
        result = result * 31 + (paymentMode != null ? paymentMode.hashCode() : 0);
        result = result * 31 + (adjustment != null ? adjustment.hashCode() : 0);
        result = result * 31 + Boolean.hashCode(warehousePending);
        result = result * 31 + (version != null ? version.hashCode() : 0);
        result = result * 31 + (doneAtText != null ? doneAtText.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "Order(id=" + id
            + ", customerName=" + customerName
            + ", reference=" + reference
            + ", zoneName=" + zoneName
            + ", address=" + address
            + ", customerDue=" + customerDue
            + ", courierFee=" + courierFee
            + ", done=" + done
            + ", jobKind=" + jobKind
            + ", lat=" + lat
            + ", lng=" + lng
            + ", zoneColor=" + zoneColor
            + ", locationSource=" + locationSource
            + ", notBefore=" + notBefore
            + ", building=" + building
            + ", apartment=" + apartment
            + ", orderDetails=" + orderDetails
            + ", phone=" + phone
            + ", dueMinor=" + dueMinor
            + ", paymentMode=" + paymentMode
            + ", adjustment=" + adjustment
            + ", warehousePending=" + warehousePending
            + ", version=" + version
            + ", doneAtText=" + doneAtText + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.OrdersPage$Order
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ OrdersPage$Order(java.lang.String a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, java.lang.String a4, java.lang.String a5, java.lang.String a6, boolean a7, java.lang.String a8, java.lang.Double a9, java.lang.Double a10, java.lang.String a11, java.lang.String a12, java.lang.String a13, java.lang.String a14, java.lang.String a15, java.lang.String a16, java.lang.String a17, java.lang.Long a18, java.lang.String a19, dev.togo.rider.offlinemap.OrdersPage$Adjustment a20, boolean a21, java.lang.Long a22, java.lang.String a23, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, a3, a4, (mask & 32) != 0 ? null : a5, (mask & 64) != 0 ? null : a6, (mask & 128) != 0 ? false : a7, (mask & 256) != 0 ? null : a8, (mask & 512) != 0 ? null : a9, (mask & 1024) != 0 ? null : a10, (mask & 2048) != 0 ? null : a11, (mask & 4096) != 0 ? null : a12, (mask & 8192) != 0 ? null : a13, (mask & 16384) != 0 ? null : a14, (mask & 32768) != 0 ? null : a15, (mask & 65536) != 0 ? null : a16, (mask & 131072) != 0 ? null : a17, (mask & 262144) != 0 ? null : a18, (mask & 524288) != 0 ? null : a19, (mask & 1048576) != 0 ? null : a20, (mask & 2097152) != 0 ? false : a21, (mask & 4194304) != 0 ? null : a22, (mask & 8388608) != 0 ? null : a23);
    }
}
