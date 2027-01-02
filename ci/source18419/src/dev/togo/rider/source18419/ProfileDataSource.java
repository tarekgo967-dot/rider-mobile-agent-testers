package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.ProfileData;
import dev.togo.rider.offlinemap.ShiftCounts;
import dev.togo.rider.offlinemap.ShiftWindow;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة ProfileData (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 9 حقلًا بترتيبها، فحوص
 * Intrinsics على ['name']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * ProfileData في smali غلاف يرث ProfileDataSource.
 */
public class ProfileDataSource {
    protected final String name;
    protected final String phone;
    protected final ShiftCounts counts;
    protected final Long buildNumber;
    protected final Long mapBytes;
    protected final Integer totalSuccess;
    protected final Integer monthSuccess;
    protected final Integer rating;
    protected final ShiftWindow shift;

    protected ProfileDataSource(String name, String phone, ShiftCounts counts, Long buildNumber, Long mapBytes, Integer totalSuccess, Integer monthSuccess, Integer rating, ShiftWindow shift) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.phone = phone;
        this.counts = counts;
        this.buildNumber = buildNumber;
        this.mapBytes = mapBytes;
        this.totalSuccess = totalSuccess;
        this.monthSuccess = monthSuccess;
        this.rating = rating;
        this.shift = shift;
    }

    public final String getName() { return name; }
    public final String component1() { return name; }
    public final String getPhone() { return phone; }
    public final String component2() { return phone; }
    public final ShiftCounts getCounts() { return counts; }
    public final ShiftCounts component3() { return counts; }
    public final Long getBuildNumber() { return buildNumber; }
    public final Long component4() { return buildNumber; }
    public final Long getMapBytes() { return mapBytes; }
    public final Long component5() { return mapBytes; }
    public final Integer getTotalSuccess() { return totalSuccess; }
    public final Integer component6() { return totalSuccess; }
    public final Integer getMonthSuccess() { return monthSuccess; }
    public final Integer component7() { return monthSuccess; }
    public final Integer getRating() { return rating; }
    public final Integer component8() { return rating; }
    public final ShiftWindow getShift() { return shift; }
    public final ShiftWindow component9() { return shift; }
    public final ProfileData copy(String name, String phone, ShiftCounts counts, Long buildNumber, Long mapBytes, Integer totalSuccess, Integer monthSuccess, Integer rating, ShiftWindow shift) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ProfileData(name, phone, counts, buildNumber, mapBytes, totalSuccess, monthSuccess, rating, shift);
    }

    public static ProfileData copy$default(ProfileData self, String name, String phone, ShiftCounts counts, Long buildNumber, Long mapBytes, Integer totalSuccess, Integer monthSuccess, Integer rating, ShiftWindow shift,
            int mask, Object marker) {
        if ((mask & 1) != 0) name = self.name;
        if ((mask & 2) != 0) phone = self.phone;
        if ((mask & 4) != 0) counts = self.counts;
        if ((mask & 8) != 0) buildNumber = self.buildNumber;
        if ((mask & 16) != 0) mapBytes = self.mapBytes;
        if ((mask & 32) != 0) totalSuccess = self.totalSuccess;
        if ((mask & 64) != 0) monthSuccess = self.monthSuccess;
        if ((mask & 128) != 0) rating = self.rating;
        if ((mask & 256) != 0) shift = self.shift;
        return self.copy(name, phone, counts, buildNumber, mapBytes, totalSuccess, monthSuccess, rating, shift);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ProfileData)) return false;
        ProfileData o = (ProfileData) other;
        if (!Intrinsics.areEqual(name, o.name)) return false;
        if (!Intrinsics.areEqual(phone, o.phone)) return false;
        if (!Intrinsics.areEqual(counts, o.counts)) return false;
        if (!Intrinsics.areEqual(buildNumber, o.buildNumber)) return false;
        if (!Intrinsics.areEqual(mapBytes, o.mapBytes)) return false;
        if (!Intrinsics.areEqual(totalSuccess, o.totalSuccess)) return false;
        if (!Intrinsics.areEqual(monthSuccess, o.monthSuccess)) return false;
        if (!Intrinsics.areEqual(rating, o.rating)) return false;
        if (!Intrinsics.areEqual(shift, o.shift)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = name.hashCode();
        result = result * 31 + (phone != null ? phone.hashCode() : 0);
        result = result * 31 + (counts != null ? counts.hashCode() : 0);
        result = result * 31 + (buildNumber != null ? buildNumber.hashCode() : 0);
        result = result * 31 + (mapBytes != null ? mapBytes.hashCode() : 0);
        result = result * 31 + (totalSuccess != null ? totalSuccess.hashCode() : 0);
        result = result * 31 + (monthSuccess != null ? monthSuccess.hashCode() : 0);
        result = result * 31 + (rating != null ? rating.hashCode() : 0);
        result = result * 31 + (shift != null ? shift.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "ProfileData(name=" + name
            + ", phone=" + phone
            + ", counts=" + counts
            + ", buildNumber=" + buildNumber
            + ", mapBytes=" + mapBytes
            + ", totalSuccess=" + totalSuccess
            + ", monthSuccess=" + monthSuccess
            + ", rating=" + rating
            + ", shift=" + shift
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.ProfileData
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ ProfileDataSource(java.lang.String a0, java.lang.String a1, dev.togo.rider.offlinemap.ShiftCounts a2, java.lang.Long a3, java.lang.Long a4, java.lang.Integer a5, java.lang.Integer a6, java.lang.Integer a7, dev.togo.rider.offlinemap.ShiftWindow a8, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, (mask & 2) != 0 ? null : a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3, (mask & 16) != 0 ? null : a4, (mask & 32) != 0 ? null : a5, (mask & 64) != 0 ? null : a6, (mask & 128) != 0 ? null : a7, (mask & 256) != 0 ? null : a8);
    }
}
