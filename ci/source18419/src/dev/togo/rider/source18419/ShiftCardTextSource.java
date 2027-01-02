package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.ShiftSheetView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18442: نقل وحدة ShiftCardText (object) كاملة من smali إلى سورس Java
 * مترجم، تكافؤ سطر بسطر: نفس منطقة Africa/Cairo ولغة ar-EG-u-nu-latn
 * ونفس clock/startText/window/build/at ونصوص المناوبة العربية.
 * ShiftCardText في smali غلاف يرث ShiftCardTextSource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص.
 */
public class ShiftCardTextSource {
    private static final TimeZone zone = buildZone();
    private static final Locale locale = buildLocale();

    private static TimeZone buildZone() {
        TimeZone value = TimeZone.getTimeZone("Africa/Cairo");
        Intrinsics.checkNotNullExpressionValue(value, "getTimeZone(...)");
        return value;
    }

    private static Locale buildLocale() {
        Locale value = Locale.forLanguageTag("ar-EG-u-nu-latn");
        Intrinsics.checkNotNullExpressionValue(value, "forLanguageTag(...)");
        return value;
    }

    protected ShiftCardTextSource() {
    }

    private final SimpleDateFormat fmt(String pattern) {
        SimpleDateFormat format = new SimpleDateFormat(pattern, locale);
        format.setTimeZone(zone);
        return format;
    }

    public final String clock(long millis) {
        String text = fmt("h:mm a").format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(text, "format(...)");
        return text;
    }

    private final String dayKey(long millis) {
        String text = fmt("yyyy/M/d").format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(text, "format(...)");
        return text;
    }

    private final String minutes(int n) {
        if (n == 1) return "دقيقة";
        if (n == 2) return "دقيقتين";
        if (n <= 10) return n + " دقائق";
        return n + " دقيقة";
    }

    public final String startText(long startMillis, long nowMillis,
            int minsToStart) {
        if (minsToStart <= 0) return "تبدأ المناوبة الآن";
        if (minsToStart >= 120) {
            String clock = clock(startMillis);
            if (Intrinsics.areEqual(dayKey(startMillis), dayKey(nowMillis))) {
                return "تبدأ المناوبة الساعة " + clock;
            }
            if (Intrinsics.areEqual(dayKey(startMillis),
                    dayKey(nowMillis + 86400000L))) {
                return "تبدأ المناوبة غدًا الساعة " + clock;
            }
            return "تبدأ المناوبة " + fmt("EEEE").format(new Date(startMillis))
                + " " + fmt("d").format(new Date(startMillis))
                + "/" + fmt("M").format(new Date(startMillis))
                + " الساعة " + clock;
        }
        if (minsToStart < 60) {
            return "تبدأ المناوبة بعد " + minutes(minsToStart);
        }
        int rest = minsToStart % 60;
        String suffix = rest > 0 ? " و" + minutes(rest) : "";
        return "تبدأ المناوبة بعد ساعة" + suffix;
    }

    public final String window(long startsAtMillis, long endsAtMillis) {
        if (startsAtMillis <= 0 || endsAtMillis <= 0) return "";
        String end;
        if (Intrinsics.areEqual(fmt("yyyy/M/d").format(new Date(endsAtMillis)),
                fmt("yyyy/M/d").format(new Date(startsAtMillis)))) {
            end = clock(endsAtMillis);
        } else {
            end = fmt("EEEE").format(new Date(endsAtMillis)) + "، "
                + clock(endsAtMillis);
        }
        return clock(startsAtMillis) + " إلى " + end;
    }

    public final ShiftSheetView.Model build(long nowMillis,
            long startsAtMillis, long endsAtMillis, boolean openShift) {
        String window = window(startsAtMillis, endsAtMillis);
        if (openShift) {
            return new ShiftSheetView.Model(ShiftSheetView.Phase.RUNNING,
                "المناوبة قائمة", window);
        }
        if (startsAtMillis <= 0) {
            return new ShiftSheetView.Model(ShiftSheetView.Phase.BEFORE,
                "لا توجد مناوبة مجدولة حاليًا", window);
        }
        if (endsAtMillis > 0 && nowMillis >= endsAtMillis) {
            return new ShiftSheetView.Model(ShiftSheetView.Phase.BEFORE,
                "انتهت المناوبة", window);
        }
        if (endsAtMillis <= 0 && !Intrinsics.areEqual(dayKey(startsAtMillis),
                dayKey(nowMillis))) {
            return new ShiftSheetView.Model(ShiftSheetView.Phase.BEFORE,
                "لا توجد مناوبة مجدولة حاليًا", window);
        }
        if (nowMillis >= startsAtMillis) {
            return new ShiftSheetView.Model(ShiftSheetView.Phase.LATE,
                "تأخر البدء " + minutes((int) ((nowMillis - startsAtMillis)
                    / 60000L)), window);
        }
        return new ShiftSheetView.Model(ShiftSheetView.Phase.BEFORE,
            startText(startsAtMillis, nowMillis,
                (int) ((startsAtMillis - nowMillis) / 60000L)), window);
    }

    public final long at(int hour, int minute, long baseMillis) {
        Calendar calendar = Calendar.getInstance(zone, locale);
        calendar.setTimeInMillis(baseMillis);
        calendar.set(11, hour);
        calendar.set(12, minute);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.ShiftCardText بنفس الترتيب
    public static dev.togo.rider.offlinemap.ShiftCardText clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.ShiftCardText();
    }
}
