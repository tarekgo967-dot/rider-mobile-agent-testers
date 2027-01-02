package dev.togo.rider.source18419;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import dev.togo.rider.offlinemap.PlaceStore;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18442: نقل وحدة PlaceStore (object) كاملة من smali إلى سورس Java
 * مترجم، تكافؤ سطر بسطر: نفس مفاتيح rider-dest وactive و-lat/-lng
 * ونفس لوجات place-saved/place-activated/place-direction-stopped
 * ونفس parseLink بأنماطه الأربعة حرفيًا وحدود الإحداثيات.
 * PlaceStore في smali غلاف يرث PlaceStoreSource وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص.
 */
public class PlaceStoreSource {
    private static final String PREFS = "rider-dest";
    private static final String TAG = "rider-places";

    protected PlaceStoreSource() {
    }

    public final PlaceStore.Place load(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences prefs = context.getSharedPreferences(PREFS, 0);
        Double lat = toDoubleOrNull(prefs.getString(key + "-lat", null));
        if (lat == null) return null;
        Double lng = toDoubleOrNull(prefs.getString(key + "-lng", null));
        if (lng == null) return null;
        return new PlaceStore.Place(lat.doubleValue(), lng.doubleValue());
    }

    public final String active(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS, 0)
            .getString("active", null);
    }

    public final boolean save(Context context, String key,
            PlaceStore.Place place) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(place, "place");
        if (Double.isNaN(place.getLat()) || Double.isNaN(place.getLng())) {
            return false;
        }
        SharedPreferences prefs = context.getSharedPreferences(PREFS, 0);
        String lat = String.format(Locale.US, "%.6f",
            Double.valueOf(place.getLat()));
        Intrinsics.checkNotNullExpressionValue(lat, "format(...)");
        String lng = String.format(Locale.US, "%.6f",
            Double.valueOf(place.getLng()));
        Intrinsics.checkNotNullExpressionValue(lng, "format(...)");
        SharedPreferences.Editor editor = prefs.edit()
            .putString(key + "-lat", lat).putString(key + "-lng", lng);
        if (prefs.getString("active", null) == null) {
            editor.putString("active", key);
        }
        editor.apply();
        String active = active(context);
        if (active == null) active = "-";
        Log.i(TAG, "place-saved key=" + key + " lat=" + place.getLat()
            + " lng=" + place.getLng() + " active=" + active);
        return true;
    }

    public final boolean activate(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        if (load(context, key) == null) return false;
        context.getSharedPreferences(PREFS, 0).edit()
            .putString("active", key).apply();
        Log.i(TAG, "place-activated key=" + key);
        return true;
    }

    public final void stop(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS, 0).edit().remove("active").apply();
        Log.i(TAG, "place-direction-stopped");
    }

    public final PlaceStore.Place parseLink(String raw) {
        String text = raw != null ? raw.trim() : "";
        if (text.length() == 0) return null;
        Pattern[] patterns = new Pattern[] {
            Pattern.compile("!3d(-?\\d+(?:\\.\\d+)?)!4d(-?\\d+(?:\\.\\d+)?)"),
            Pattern.compile("@(-?\\d+(?:\\.\\d+)?),(-?\\d+(?:\\.\\d+)?)"),
            Pattern.compile("[?&](?:q|ll|destination|center)=(-?\\d+(?:\\.\\d+)?),(-?\\d+(?:\\.\\d+)?)"),
            Pattern.compile("^\\s*(-?\\d+(?:\\.\\d+)?)\\s*,\\s*(-?\\d+(?:\\.\\d+)?)\\s*$")
        };
        for (int i = 0; i < patterns.length; i++) {
            Matcher matcher = patterns[i].matcher(text);
            if (!matcher.find()) continue;
            Double lat = toDoubleOrNull(matcher.group(1));
            if (lat == null) continue;
            Double lng = toDoubleOrNull(matcher.group(2));
            if (lng == null) continue;
            double latValue = lat.doubleValue();
            double lngValue = lng.doubleValue();
            if (!Double.isNaN(latValue) && !Double.isNaN(lngValue)
                    && latValue >= -90.0d && latValue <= 90.0d
                    && lngValue >= -180.0d && lngValue <= 180.0d) {
                return new PlaceStore.Place(latValue, lngValue);
            }
        }
        return null;
    }

    private static Double toDoubleOrNull(String value) {
        if (value == null) return null;
        try {
            return Double.valueOf(value);
        } catch (Exception e) {
            return null;
        }
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.PlaceStore بنفس الترتيب
    public static dev.togo.rider.offlinemap.PlaceStore clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.PlaceStore();
    }
}
