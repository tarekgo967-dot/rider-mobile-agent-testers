package dev.togo.rider.source18419;

import android.content.Context;
import android.util.Log;
import dev.togo.rider.offlinemap.ArrivalStamp;
import dev.togo.rider.offlinemap.SpeedModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18442: نقل وحدة ArrivalStamp (object) كاملة من smali إلى سورس Java
 * مترجم، تكافؤ سطر بسطر: نفس الثوابت ومفاتيح rider-diag/stop-arrived:
 * ونفس decide بفروعه ولوجات stop-arrive ونفس meters/isoFromMillis.
 * ArrivalStamp في smali غلاف يرث ArrivalStampSource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص.
 */
public class ArrivalStampSource {
    public static final long DWELL_MS = 20000L;
    public static final double LIMIT_METERS = 150.0d;
    public static final double MAX_ACCURACY_METERS = 50.0d;
    public static final long MAX_FIX_AGE_MS = 5000L;
    private static final String KEY = "stop-arrived:";
    private static final String PREFS = "rider-diag";
    private static final String TAG = "rider-arrive";

    protected ArrivalStampSource() {
    }

    public final double meters(double lat1, double lng1, double lat2,
            double lng2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLng = Math.toRadians(lng2 - lng1);
        double halfLat = dLat / 2;
        double halfLng = dLng / 2;
        double a = Math.sin(halfLat) * Math.sin(halfLat)
            + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
            * Math.sin(halfLng) * Math.sin(halfLng);
        return 2 * 6371000.0d * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }

    public final boolean alreadySent(Context context, String orderId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        return context.getSharedPreferences(PREFS, 0)
            .getString(KEY + orderId, null) != null;
    }

    public final void markSent(Context context, String orderId,
            String arrivedAtIso) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(arrivedAtIso, "arrivedAtIso");
        context.getSharedPreferences(PREFS, 0).edit()
            .putString(KEY + orderId, arrivedAtIso).apply();
        Log.i(TAG, "stop-arrive recorded order=" + orderId
            + " at=" + arrivedAtIso);
    }

    public static String decide$default(ArrivalStamp self, Context context,
            String orderId, double fixLat, double fixLng, double fixAccuracy,
            long fixAtMillis, long nowMillis, Double stopLat, Double stopLng,
            Map candidateSince, boolean approximateLocation, int mask,
            Object marker) {
        if ((mask & 1024) != 0) approximateLocation = false;
        return self.decide(context, orderId, fixLat, fixLng, fixAccuracy,
            fixAtMillis, nowMillis, stopLat, stopLng, candidateSince,
            approximateLocation);
    }

    public final String decide(Context context, String orderId, double fixLat,
            double fixLng, double fixAccuracy, long fixAtMillis,
            long nowMillis, Double stopLat, Double stopLng, Map candidateSince,
            boolean approximateLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(candidateSince, "candidateSince");
        if (stopLat == null || stopLng == null) {
            Log.i(TAG, "stop-arrive skip reason=no-pin order=" + orderId);
            return null;
        }
        if (alreadySent(context, orderId)) return null;
        long age = nowMillis - fixAtMillis;
        if (age > MAX_FIX_AGE_MS || age < 0) {
            Log.i(TAG, "stop-arrive skip reason=gps-age order=" + orderId
                + " age_ms=" + age);
            return null;
        }
        if (Double.isInfinite(fixAccuracy) || Double.isNaN(fixAccuracy)
                || fixAccuracy > MAX_ACCURACY_METERS) {
            Log.i(TAG, "stop-arrive skip reason=gps-accuracy order=" + orderId
                + " acc=" + fixAccuracy);
            return null;
        }
        double roadMeters = SpeedModel.roadMetersByPin(
            stopLat.doubleValue(), stopLng.doubleValue());
        if (!Double.isFinite(roadMeters) && !approximateLocation) {
            candidateSince.remove(orderId);
            return null;
        }
        if (!approximateLocation && roadMeters > LIMIT_METERS) {
            candidateSince.remove(orderId);
            return null;
        }
        if (approximateLocation) {
            Log.i(TAG, "stop-arrive distance=skipped reason=approximate_address order=" + orderId);
        }
        Long since = (Long) candidateSince.get(orderId);
        if (since != null) {
            if (nowMillis - since.longValue() < DWELL_MS) return null;
            candidateSince.remove(orderId);
            return isoFromMillis(since.longValue());
        }
        candidateSince.put(orderId, Long.valueOf(nowMillis));
        String formatted = String.format(Locale.US, "%.0f",
            Double.valueOf(roadMeters));
        Intrinsics.checkNotNullExpressionValue(formatted, "format(...)");
        Log.i(TAG, "stop-arrive candidate order=" + orderId
            + " meters=" + formatted + " basis=road");
        return null;
    }

    public final String isoFromMillis(long millis) {
        SimpleDateFormat format = new SimpleDateFormat(
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String text = format.format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(text, "format(...)");
        return text;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.ArrivalStamp بنفس الترتيب
    public static dev.togo.rider.offlinemap.ArrivalStamp clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.ArrivalStamp();
    }
}
