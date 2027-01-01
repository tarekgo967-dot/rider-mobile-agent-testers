package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.RiderIdentity;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة RiderIdentity$Found (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على ['where']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * RiderIdentity$Found في smali غلاف يرث RiderIdentityFoundSource.
 */
public class RiderIdentityFoundSource {
    protected final String name;
    protected final String phone;
    protected final Double rate;
    protected final String where;

    protected RiderIdentityFoundSource(String name, String phone, Double rate, String where) {
        Intrinsics.checkNotNullParameter(where, "where");
        this.name = name;
        this.phone = phone;
        this.rate = rate;
        this.where = where;
    }

    public final String getName() { return name; }
    public final String component1() { return name; }
    public final String getPhone() { return phone; }
    public final String component2() { return phone; }
    public final Double getRate() { return rate; }
    public final Double component3() { return rate; }
    public final String getWhere() { return where; }
    public final String component4() { return where; }
    public final RiderIdentity.Found copy(String name, String phone, Double rate, String where) {
        Intrinsics.checkNotNullParameter(where, "where");
        return new RiderIdentity.Found(name, phone, rate, where);
    }

    public static RiderIdentity.Found copy$default(RiderIdentity.Found self, String name, String phone, Double rate, String where,
            int mask, Object marker) {
        if ((mask & 1) != 0) name = self.name;
        if ((mask & 2) != 0) phone = self.phone;
        if ((mask & 4) != 0) rate = self.rate;
        if ((mask & 8) != 0) where = self.where;
        return self.copy(name, phone, rate, where);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof RiderIdentity.Found)) return false;
        RiderIdentity.Found o = (RiderIdentity.Found) other;
        if (!Intrinsics.areEqual(name, o.name)) return false;
        if (!Intrinsics.areEqual(phone, o.phone)) return false;
        if (!Intrinsics.areEqual(rate, o.rate)) return false;
        if (!Intrinsics.areEqual(where, o.where)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = (name != null ? name.hashCode() : 0);
        result = result * 31 + (phone != null ? phone.hashCode() : 0);
        result = result * 31 + (rate != null ? rate.hashCode() : 0);
        result = result * 31 + where.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Found(name=" + name
            + ", phone=" + phone
            + ", rate=" + rate
            + ", where=" + where
            + ")";
    }
}
