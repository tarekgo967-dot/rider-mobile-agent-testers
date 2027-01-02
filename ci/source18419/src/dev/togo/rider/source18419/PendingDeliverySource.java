package dev.togo.rider.source18419;

import android.content.Context;
import android.content.SharedPreferences;
import dev.togo.rider.offlinemap.PendingDelivery;
import dev.togo.rider.offlinemap.Session;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18454: نقل PendingDelivery (object) من smali إلى سورس Java
 * مترجم (jadx متقاطعًا مع smali tree153) بنقل حرفي: نفس ملف
 * pending_delivery ومفاتيحه وقيم load الافتراضية؛ INSTANCE
 * وclinit في الغلاف.
 */
public class PendingDeliverySource {
    private static final String FILE = "pending_delivery";

    protected PendingDeliverySource() {
    }

    public final void save(Context context, String orderId, long version,
            long dueMinor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        context.getSharedPreferences(FILE, 0).edit()
                .putString("order_id", orderId).putLong("version", version)
                .putLong("due_minor", dueMinor)
                .putLong("at", System.currentTimeMillis())
                .putString("subject102", Session.INSTANCE.subject(context))
                .apply();
    }

    public final PendingDelivery.Record load(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(FILE, 0);
        String orderId = prefs.getString("order_id", null);
        if (orderId == null) {
            return null;
        }
        return new PendingDelivery.Record(orderId,
                prefs.getLong("version", -1L), prefs.getLong("due_minor", 0L),
                prefs.getLong("at", 0L));
    }

    public final void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(FILE, 0).edit().clear().apply();
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.PendingDelivery بنفس الترتيب
    public static dev.togo.rider.offlinemap.PendingDelivery clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.PendingDelivery();
    }
}
