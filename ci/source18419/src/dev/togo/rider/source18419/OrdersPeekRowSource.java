package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.OrdersPeek;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة OrdersPeek$Row (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 9 حقلًا بترتيبها، فحوص
 * Intrinsics على ['id', 'name', 'notes']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * OrdersPeek$Row في smali غلاف يرث OrdersPeekRowSource.
 */
public class OrdersPeekRowSource {
    protected final String id;
    protected final Integer number;
    protected final String name;
    protected final String time;
    protected final String distance;
    protected final String phone;
    protected final boolean noLocation;
    protected final List notes;
    protected final boolean returnPoint;

    protected OrdersPeekRowSource(String id, Integer number, String name, String time, String distance, String phone, boolean noLocation, List notes, boolean returnPoint) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(notes, "notes");
        this.id = id;
        this.number = number;
        this.name = name;
        this.time = time;
        this.distance = distance;
        this.phone = phone;
        this.noLocation = noLocation;
        this.notes = notes;
        this.returnPoint = returnPoint;
    }

    public final String getId() { return id; }
    public final String component1() { return id; }
    public final Integer getNumber() { return number; }
    public final Integer component2() { return number; }
    public final String getName() { return name; }
    public final String component3() { return name; }
    public final String getTime() { return time; }
    public final String component4() { return time; }
    public final String getDistance() { return distance; }
    public final String component5() { return distance; }
    public final String getPhone() { return phone; }
    public final String component6() { return phone; }
    public final boolean getNoLocation() { return noLocation; }
    public final boolean component7() { return noLocation; }
    public final List getNotes() { return notes; }
    public final List component8() { return notes; }
    public final boolean getReturnPoint() { return returnPoint; }
    public final boolean component9() { return returnPoint; }
    public final OrdersPeek.Row copy(String id, Integer number, String name, String time, String distance, String phone, boolean noLocation, List notes, boolean returnPoint) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(notes, "notes");
        return new OrdersPeek.Row(id, number, name, time, distance, phone, noLocation, notes, returnPoint);
    }

    public static OrdersPeek.Row copy$default(OrdersPeek.Row self, String id, Integer number, String name, String time, String distance, String phone, boolean noLocation, List notes, boolean returnPoint,
            int mask, Object marker) {
        if ((mask & 1) != 0) id = self.id;
        if ((mask & 2) != 0) number = self.number;
        if ((mask & 4) != 0) name = self.name;
        if ((mask & 8) != 0) time = self.time;
        if ((mask & 16) != 0) distance = self.distance;
        if ((mask & 32) != 0) phone = self.phone;
        if ((mask & 64) != 0) noLocation = self.noLocation;
        if ((mask & 128) != 0) notes = self.notes;
        if ((mask & 256) != 0) returnPoint = self.returnPoint;
        return self.copy(id, number, name, time, distance, phone, noLocation, notes, returnPoint);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof OrdersPeek.Row)) return false;
        OrdersPeek.Row o = (OrdersPeek.Row) other;
        if (!Intrinsics.areEqual(id, o.id)) return false;
        if (!Intrinsics.areEqual(number, o.number)) return false;
        if (!Intrinsics.areEqual(name, o.name)) return false;
        if (!Intrinsics.areEqual(time, o.time)) return false;
        if (!Intrinsics.areEqual(distance, o.distance)) return false;
        if (!Intrinsics.areEqual(phone, o.phone)) return false;
        if (noLocation != o.noLocation) return false;
        if (!Intrinsics.areEqual(notes, o.notes)) return false;
        if (returnPoint != o.returnPoint) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = id.hashCode();
        result = result * 31 + (number != null ? number.hashCode() : 0);
        result = result * 31 + name.hashCode();
        result = result * 31 + (time != null ? time.hashCode() : 0);
        result = result * 31 + (distance != null ? distance.hashCode() : 0);
        result = result * 31 + (phone != null ? phone.hashCode() : 0);
        result = result * 31 + Boolean.hashCode(noLocation);
        result = result * 31 + notes.hashCode();
        result = result * 31 + Boolean.hashCode(returnPoint);
        return result;
    }

    @Override public String toString() {
        return "Row(id=" + id
            + ", number=" + number
            + ", name=" + name
            + ", time=" + time
            + ", distance=" + distance
            + ", phone=" + phone
            + ", noLocation=" + noLocation
            + ", notes=" + notes
            + ", returnPoint=" + returnPoint
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.OrdersPeek$Row
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ OrdersPeekRowSource(java.lang.String a0, java.lang.Integer a1, java.lang.String a2, java.lang.String a3, java.lang.String a4, java.lang.String a5, boolean a6, java.util.List a7, boolean a8, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, a3, a4, a5, (mask & 64) != 0 ? false : a6, (mask & 128) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a7, (mask & 256) != 0 ? false : a8);
    }
}
