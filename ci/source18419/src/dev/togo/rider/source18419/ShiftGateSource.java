package dev.togo.rider.source18419;

import android.content.Context;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/**
 * 18448: نقل وحدة ShiftGate كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس الثوابت (DEFAULT_START=10:00 وPREFS=rider-shift
 * وKEY_START=togo_shift_start) وstartText/storeStart (regex
 * ^\d{2}:\d{2}$) وcairoMinutes (Africa/Cairo) وblocked بنفس
 * الفروع وابتلاع Exception. jadx فشل في shiftMinutes وmessage
 * (Code restructure failed) فأُعيد بناؤهما من smali: النص الفارغ/
 * null يبقى 10:00، والتقسيم على ":" بـsplit$default وgetOrNull
 * وtoIntOrNull وافتراضي ساعة 10 ودقيقة 0، ورسالة المنع بنفس النص.
 * ShiftGate في smali غلاف يرث ShiftGateSource وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص وحقل DEFAULT_START المكشوف.
 */
/* loaded from: classes.dex */
public class ShiftGateSource {
    public static final String DEFAULT_START = "10:00";
    private static final String KEY_START = "togo_shift_start";
    private static final String PREFS = "rider-shift";

    protected ShiftGateSource() {
    }

    public final String startText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getSharedPreferences(PREFS, 0).getString(KEY_START, null);
        if (string == null) {
            return null;
        }
        if (new Regex("^\\d{2}:\\d{2}$").matches(string)) {
            return string;
        }
        return null;
    }

    public final void storeStart(Context context, String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        String obj = text != null ? StringsKt.trim((CharSequence) text).toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (new Regex("^\\d{2}:\\d{2}$").matches(obj)) {
            context.getSharedPreferences(PREFS, 0).edit().putString(KEY_START, obj).apply();
        }
    }

    public final int shiftMinutes(String text) {
        String str = (text == null || StringsKt.isBlank(text)) ? DEFAULT_START : text;
        List parts = StringsKt.split$default(str, new String[]{":"}, false, 0, 6, null);
        String hourText = (String) CollectionsKt.getOrNull(parts, 0);
        Integer hour = hourText != null ? StringsKt.toIntOrNull(hourText) : null;
        String minuteText = (String) CollectionsKt.getOrNull(parts, 1);
        Integer minute = minuteText != null ? StringsKt.toIntOrNull(minuteText) : null;
        return (hour != null ? hour.intValue() : 10) * 60
                + (minute != null ? minute.intValue() : 0);
    }

    public final int cairoMinutes(long nowMillis) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Africa/Cairo"), Locale.US);
        calendar.setTimeInMillis(nowMillis);
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    public final boolean blocked(long nowMillis, String startText, boolean adminWork, boolean alreadyWorking) {
        String str;
        if (adminWork || alreadyWorking || (str = startText) == null || StringsKt.isBlank(str) || !new Regex("^\\d{2}:\\d{2}$").matches(str)) {
            return false;
        }
        try {
            return cairoMinutes(nowMillis) < shiftMinutes(startText);
        } catch (Exception unused) {
            return false;
        }
    }

    public final String message(String text) {
        String str = (text == null || StringsKt.isBlank(text)) ? DEFAULT_START : text;
        return "لا يمكن بدء العمل قبل بداية المناوبة الساعة " + str;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.ShiftGate بنفس الترتيب
    public static dev.togo.rider.offlinemap.ShiftGate clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.ShiftGate();
    }
}
