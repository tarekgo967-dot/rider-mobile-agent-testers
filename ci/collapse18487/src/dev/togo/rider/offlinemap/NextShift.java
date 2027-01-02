package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NextShift {

    protected final String dateLine;
    protected final String lateLine;
    protected final String ordersLine;
    protected final boolean late;

    public NextShift(String dateLine, String lateLine, String ordersLine, boolean late) {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final java.lang.String TITLE = "\u0627\u0644\u0645\u0646\u0627\u0648\u0628\u0629 \u0627\u0644\u0642\u0627\u062f\u0645\u0629";
    public static final dev.togo.rider.offlinemap.NextShift.Companion Companion = new dev.togo.rider.offlinemap.NextShift.Companion(
                (kotlin.jvm.internal.DefaultConstructorMarker) null);
    private static final java.util.TimeZone zone = java.util.TimeZone.getTimeZone("Africa/Cairo");
    private static final java.util.Locale locale = java.util.Locale.forLanguageTag("ar-EG-u-nu-latn");
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static final java.util.Locale access$getLocale$cp() {
        java.util.Locale v0 = locale;
        return v0;
    }
    public static final java.util.TimeZone access$getZone$cp() {
        java.util.TimeZone v0 = zone;
        return v0;
    }
    public static final class Companion {

        private Companion() {
        }

        private final String unit(int n, String one, String two, String few,
                String many) {
            return n == 1 ? one : n == 2 ? two
                    : (3 > n || n >= 11) ? many : few;
        }

        private final SimpleDateFormat fmt(String pattern) {
            SimpleDateFormat format = new SimpleDateFormat(pattern,
                    NextShift.access$getLocale$cp());
            format.setTimeZone(NextShift.access$getZone$cp());
            return format;
        }

        private final String minutesAr(int n) {
            if (n <= 2) {
                return unit(n, "دقيقة", "دقيقتين", "", "");
            }
            return n + " " + unit(n, "", "", "دقائق", "دقيقة");
        }

        private final String hoursAr(int n) {
            if (n <= 2) {
                return unit(n, "ساعة", "ساعتين", "", "");
            }
            return n + " " + unit(n, "", "", "ساعات", "ساعة");
        }

        public final String lateText(long ms) {
            int minutes = Math.max(1, (int) Math.round(ms / 60000.0d));
            if (minutes < 60) {
                return "أنت متأخر " + minutesAr(minutes);
            }
            int hours = minutes / 60;
            int rest = minutes % 60;
            String text = "أنت متأخر " + hoursAr(hours);
            if (rest <= 0) {
                return text;
            }
            return text + " و" + minutesAr(rest);
        }

        public final String ordersText(int n) {
            if (n <= 0) {
                return "لا توجد طلبات مسندة إليك حتى الآن";
            }
            if (n == 1) {
                return "طلب واحد مسند إليك";
            }
            if (n == 2) {
                return "طلبان مسندان إليك";
            }
            if (3 <= n && n < 11) {
                return n + " طلبات مسندة إليك";
            }
            return n + " طلبًا مسندًا إليك";
        }

        private final String cairoDay(long millis) {
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd",
                    Locale.US);
            format.setTimeZone(NextShift.access$getZone$cp());
            String day = format.format(new Date(millis));
            Intrinsics.checkNotNullExpressionValue(day, "format(...)");
            return day;
        }

        public final NextShift of(boolean known, Boolean canOperate,
                String openShiftId, boolean canStart, boolean adminWork,
                long startsAtMillis, long endsAtMillis, long serverNowMillis,
                long checkedAtMillis, int plannedOrders, long nowMillis) {
            if (!known) {
                return null;
            }
            boolean adminOpen = openShiftId != null && canStart && adminWork;
            if ((!Intrinsics.areEqual(canOperate, Boolean.FALSE) && !adminOpen)
                    || startsAtMillis <= 0 || serverNowMillis <= 0
                    || checkedAtMillis <= 0) {
                return null;
            }
            if (openShiftId != null && !adminOpen) {
                return null;
            }
            long now = serverNowMillis + (nowMillis - checkedAtMillis);
            if (endsAtMillis > 0 && now >= endsAtMillis) {
                return null;
            }
            if (!adminOpen && endsAtMillis <= 0
                    && !Intrinsics.areEqual(cairoDay(startsAtMillis),
                            cairoDay(now))) {
                return null;
            }
            boolean late = now >= startsAtMillis;
            String dateLine = fmt("EEEE d MMMM").format(new Date(startsAtMillis));
            String lateLine = late ? lateText(now - startsAtMillis)
                    : fmt("h:mm a").format(new Date(startsAtMillis));
            Intrinsics.checkNotNull(dateLine);
            Intrinsics.checkNotNull(lateLine);
            return new NextShift(dateLine, lateLine, ordersText(plannedOrders),
                    late);
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
}
