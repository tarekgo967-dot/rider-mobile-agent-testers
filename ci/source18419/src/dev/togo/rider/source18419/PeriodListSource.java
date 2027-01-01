package dev.togo.rider.source18419;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18455: نقل PeriodList من smali إلى سورس Java مترجم بنفس
 * التوقيعات وحقلي text/detail الخاصين ونصوص الفترة
 * الحالية والأرشيف وطرح يوم من ends_at.
 */
public class PeriodListSource {
    private static String detail;
    private static String text;

    public PeriodListSource() {
    }

    public static String day(String str, boolean z) {
        if (str == null || str.length() < 10) {
            return "";
        }
        try {
            long time = new SimpleDateFormat("yyyy-MM-dd", Locale.US)
                    .parse(str).getTime();
            if (z) {
                time -= 86400000L;
            }
            return new SimpleDateFormat("dd/MM/yyyy", Locale.US)
                    .format(new Date(time));
        } catch (Exception e) {
            return "";
        }
    }

    public static final String firstArchivedId(JSONArray array) {
        if (array == null) {
            return null;
        }
        int length = array.length();
        for (int i = 0; i < length; i++) {
            JSONObject item = array.optJSONObject(i);
            if (item != null && item.optBoolean("archived")) {
                return item.optString("id");
            }
        }
        return null;
    }

    public static final String getDetail() {
        return detail;
    }

    public static final String getText() {
        return text;
    }

    public static final void setDetail(String str) {
        detail = str;
    }

    public static final void setText(String str) {
        text = str;
    }

    public static final String text(JSONArray array) {
        int length;
        if (array == null || (length = array.length()) <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            JSONObject item = array.optJSONObject(i);
            if (item != null) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(item.optBoolean("current")
                        ? "الفترة الحالية" : "أرشيف");
                sb.append(" · ");
                sb.append(day(item.optString("starts_at"), false));
                sb.append(" - ");
                sb.append(day(item.optString("ends_at"), true));
            }
        }
        return sb.toString();
    }
}
