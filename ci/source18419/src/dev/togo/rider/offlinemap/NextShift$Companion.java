package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.NextShift;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18454: نقل NextShift$Companion من smali إلى سورس Java مترجم
 * (jadx متقاطعًا مع smali tree153) بنقل حرفي: نفس النصوص العربية
 * وقواعد الوحدات وشروط of وتوقيت القاهرة؛ locale/zone الخاصان
 * في غلاف NextShift يُقرآن عبر access$getLocale$cp و
 * access$getZone$cp بنفس التوقيعين الأصليين.
 */
public final class NextShift$Companion {
    private NextShift$Companion() {
    }

    private final String unit(int n, String one, String two, String few,
            String many) {
        return n == 1 ? one : n == 2 ? two
                : (3 > n || n >= 11) ? many : few;
    }

    private final SimpleDateFormat fmt(String pattern) {
        SimpleDateFormat format = new SimpleDateFormat(pattern,
                NextShift.locale);
        format.setTimeZone(NextShift.zone);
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
        format.setTimeZone(NextShift.zone);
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

    public NextShift$Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this();
    }
}
