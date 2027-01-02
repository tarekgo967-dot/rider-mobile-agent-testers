package dev.togo.rider.offlinemap;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import dev.togo.rider.source18419.*;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class PlaceStore {

    private static final String PREFS = "rider-dest";
    private static final String TAG = "rider-places";

    public PlaceStore() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.PlaceStore INSTANCE = new dev.togo.rider.offlinemap.PlaceStore();
    public static final class Place {

        protected final double lat;
        protected final double lng;

        public Place(double lat, double lng) {
            this.lat = lat;
            this.lng = lng;
        }

        public final double getLat() { return lat; }
        public final double component1() { return lat; }
        public final double getLng() { return lng; }
        public final double component2() { return lng; }
        public final PlaceStore.Place copy(double lat, double lng) {
            return new PlaceStore.Place(lat, lng);
        }

        public static PlaceStore.Place copy$default(PlaceStore.Place self, double lat, double lng,
                int mask, Object marker) {
            if ((mask & 1) != 0) lat = self.lat;
            if ((mask & 2) != 0) lng = self.lng;
            return self.copy(lat, lng);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof PlaceStore.Place)) return false;
            PlaceStore.Place o = (PlaceStore.Place) other;
            if (Double.compare(lat, o.lat) != 0) return false;
            if (Double.compare(lng, o.lng) != 0) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Double.hashCode(lat);
            result = result * 31 + Double.hashCode(lng);
            return result;
        }

        @Override public String toString() {
            return "Place(lat=" + lat
                + ", lng=" + lng
                + ")";
        }
    }
}
