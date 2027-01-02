package dev.togo.rider.offlinemap.routing;
import dev.togo.rider.source18419.OsrmEngineSource;

import dev.togo.rider.offlinemap.routing.LatLng;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import okhttp3.OkHttpClient;

/**
 * 18445: نقل بقايا OsrmEngine$Companion من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: defaultClient بنفس المهلات (اتصال 4ث/قراءة 6ث/كلية
 * TIMEOUT_MS) وdistanceMeters بنفس صيغة هافرساين. الغلاف في smali
 * يرث OsrmEngine$Companion وبيحتفظ بالكونستركتورين بنفس التوقيع.
 */
public final class OsrmEngine$Companion {
    private OsrmEngine$Companion() {
    }

    public final OkHttpClient defaultClient() {
        return new OkHttpClient.Builder().connectTimeout(4L, TimeUnit.SECONDS).readTimeout(6L, TimeUnit.SECONDS).callTimeout(OsrmEngineSource.TIMEOUT_MS, TimeUnit.MILLISECONDS).build();
    }

    public final double distanceMeters(LatLng a, LatLng b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        double radians = Math.toRadians(a.getLat());
        double radians2 = Math.toRadians(b.getLat());
        double d = 2;
        double d2 = (radians2 - radians) / d;
        double radians3 = Math.toRadians(b.getLng() - a.getLng()) / d;
        return Math.asin(Math.sqrt(RangesKt.coerceIn((Math.sin(d2) * Math.sin(d2)) + (Math.cos(radians) * Math.cos(radians2) * Math.sin(radians3) * Math.sin(radians3)), 0.0d, 1.0d))) * 1.2742E7d;
    }

    public OsrmEngine$Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this();
    }
}
