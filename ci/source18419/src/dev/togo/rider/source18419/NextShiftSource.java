package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.NextShift;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة NextShift (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على ['dateLine', 'lateLine', 'ordersLine']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * الحقول الاستاتيكية وclinit باقية حرفيًا في الغلاف.
 * NextShift في smali غلاف يرث NextShiftSource.
 */
public class NextShiftSource {
    protected final String dateLine;
    protected final String lateLine;
    protected final String ordersLine;
    protected final boolean late;

    protected NextShiftSource(String dateLine, String lateLine, String ordersLine, boolean late) {
        Intrinsics.checkNotNullParameter(dateLine, "dateLine");
        Intrinsics.checkNotNullParameter(lateLine, "lateLine");
        Intrinsics.checkNotNullParameter(ordersLine, "ordersLine");
        this.dateLine = dateLine;
        this.lateLine = lateLine;
        this.ordersLine = ordersLine;
        this.late = late;
    }

    public final String getDateLine() { return dateLine; }
    public final String component1() { return dateLine; }
    public final String getLateLine() { return lateLine; }
    public final String component2() { return lateLine; }
    public final String getOrdersLine() { return ordersLine; }
    public final String component3() { return ordersLine; }
    public final boolean getLate() { return late; }
    public final boolean component4() { return late; }
    public final NextShift copy(String dateLine, String lateLine, String ordersLine, boolean late) {
        Intrinsics.checkNotNullParameter(dateLine, "dateLine");
        Intrinsics.checkNotNullParameter(lateLine, "lateLine");
        Intrinsics.checkNotNullParameter(ordersLine, "ordersLine");
        return new NextShift(dateLine, lateLine, ordersLine, late);
    }

    public static NextShift copy$default(NextShift self, String dateLine, String lateLine, String ordersLine, boolean late,
            int mask, Object marker) {
        if ((mask & 1) != 0) dateLine = self.dateLine;
        if ((mask & 2) != 0) lateLine = self.lateLine;
        if ((mask & 4) != 0) ordersLine = self.ordersLine;
        if ((mask & 8) != 0) late = self.late;
        return self.copy(dateLine, lateLine, ordersLine, late);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof NextShift)) return false;
        NextShift o = (NextShift) other;
        if (!Intrinsics.areEqual(dateLine, o.dateLine)) return false;
        if (!Intrinsics.areEqual(lateLine, o.lateLine)) return false;
        if (!Intrinsics.areEqual(ordersLine, o.ordersLine)) return false;
        if (late != o.late) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = dateLine.hashCode();
        result = result * 31 + lateLine.hashCode();
        result = result * 31 + ordersLine.hashCode();
        result = result * 31 + Boolean.hashCode(late);
        return result;
    }

    @Override public String toString() {
        return "NextShift(dateLine=" + dateLine
            + ", lateLine=" + lateLine
            + ", ordersLine=" + ordersLine
            + ", late=" + late
            + ")";
    }

    // 18483: clinit NextShift بنفس الترتيب (Companion ثم zone ثم locale)
    public static dev.togo.rider.offlinemap.NextShift.Companion
            clinit18483Companion() {
        return new dev.togo.rider.offlinemap.NextShift.Companion(
                (kotlin.jvm.internal.DefaultConstructorMarker) null);
    }

    public static java.util.TimeZone clinit18483Zone() {
        java.util.TimeZone zone =
                java.util.TimeZone.getTimeZone("Africa/Cairo");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(
                zone, "getTimeZone(...)");
        return zone;
    }

    public static java.util.Locale clinit18483Locale() {
        java.util.Locale locale =
                java.util.Locale.forLanguageTag("ar-EG-u-nu-latn");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(
                locale, "forLanguageTag(...)");
        return locale;
    }
}
