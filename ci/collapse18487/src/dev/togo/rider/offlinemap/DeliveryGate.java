package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class DeliveryGate {

    public static final String APPROXIMATE = "approximate_address";
    public static final double LIMIT_METERS = 250.0d;
    public static final double MAX_FIX_ACCURACY_METERS = 50.0d;
    public static final long MAX_FIX_AGE_MS = 5000L;

    public DeliveryGate() {
    }

    public final boolean isApproximate(String locationSource) {
        return Intrinsics.areEqual(locationSource, APPROXIMATE);
    }

    public final Double metersToCustomer(Double orderLat, Double orderLng,
            String locationSource, Double fixLat, Double fixLng) {
        if (isApproximate(locationSource) || orderLat == null
                || orderLng == null || fixLat == null || fixLng == null) {
            return null;
        }
        fixLat.doubleValue();
        fixLng.doubleValue();
        double roadMeters = SpeedModel.roadMetersByPin(
                orderLat.doubleValue(), orderLng.doubleValue());
        if (Double.isFinite(roadMeters)) {
            return Double.valueOf(roadMeters);
        }
        return null;
    }

    public final String fixRejection(Long ageMs, Double accuracyMeters) {
        if (ageMs == null) {
            return "no-fix";
        }
        if (ageMs.longValue() > 5000L || ageMs.longValue() < 0L) {
            return "stale";
        }
        if (accuracyMeters == null
                || Double.isNaN(accuracyMeters.doubleValue())
                || accuracyMeters.doubleValue() > 50.0d) {
            return "coarse";
        }
        return null;
    }

    public final boolean allows(Double orderLat, Double orderLng,
            String locationSource, Double fixLat, Double fixLng) {
        Double meters = metersToCustomer(orderLat, orderLng, locationSource,
                fixLat, fixLng);
        return meters == null || meters.doubleValue() <= 250.0d;
    }

    public final double meters(double lat1, double lng1, double lat2,
            double lng2) {
        double radians1 = Math.toRadians(lat1);
        double radians2 = Math.toRadians(lat2);
        double radians3 = Math.toRadians(lng2 - lng1);
        double two = 2.0d;
        double halfLat = (radians2 - radians1) / two;
        double halfLng = radians3 / two;
        double a = (Math.sin(halfLat) * Math.sin(halfLat))
                + (Math.cos(radians1) * Math.cos(radians2)
                        * Math.sin(halfLng) * Math.sin(halfLng));
        return two * 6371000.0d
                * Math.atan2(Math.sqrt(a), Math.sqrt(1.0d - a));
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.DeliveryGate بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.DeliveryGate INSTANCE = new dev.togo.rider.offlinemap.DeliveryGate();
}
