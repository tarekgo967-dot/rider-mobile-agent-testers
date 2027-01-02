package dev.togo.rider.offlinemap;

import android.content.Context;
import android.content.SharedPreferences;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class PendingDelivery {

    private static final String FILE = "pending_delivery";

    public PendingDelivery() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.PendingDelivery INSTANCE = new dev.togo.rider.offlinemap.PendingDelivery();
    public static final class Record {

        protected final String orderId;
        protected final long version;
        protected final long dueMinor;
        protected final long atMillis;

        public Record(String orderId, long version, long dueMinor, long atMillis) {
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            this.orderId = orderId;
            this.version = version;
            this.dueMinor = dueMinor;
            this.atMillis = atMillis;
        }

        public final String getOrderId() { return orderId; }
        public final String component1() { return orderId; }
        public final long getVersion() { return version; }
        public final long component2() { return version; }
        public final long getDueMinor() { return dueMinor; }
        public final long component3() { return dueMinor; }
        public final long getAtMillis() { return atMillis; }
        public final long component4() { return atMillis; }
        public final PendingDelivery.Record copy(String orderId, long version, long dueMinor, long atMillis) {
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            return new PendingDelivery.Record(orderId, version, dueMinor, atMillis);
        }

        public static PendingDelivery.Record copy$default(PendingDelivery.Record self, String orderId, long version, long dueMinor, long atMillis,
                int mask, Object marker) {
            if ((mask & 1) != 0) orderId = self.orderId;
            if ((mask & 2) != 0) version = self.version;
            if ((mask & 4) != 0) dueMinor = self.dueMinor;
            if ((mask & 8) != 0) atMillis = self.atMillis;
            return self.copy(orderId, version, dueMinor, atMillis);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof PendingDelivery.Record)) return false;
            PendingDelivery.Record o = (PendingDelivery.Record) other;
            if (!Intrinsics.areEqual(orderId, o.orderId)) return false;
            if (version != o.version) return false;
            if (dueMinor != o.dueMinor) return false;
            if (atMillis != o.atMillis) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = orderId.hashCode();
            result = result * 31 + Long.hashCode(version);
            result = result * 31 + Long.hashCode(dueMinor);
            result = result * 31 + Long.hashCode(atMillis);
            return result;
        }

        @Override public String toString() {
            return "Record(orderId=" + orderId
                + ", version=" + version
                + ", dueMinor=" + dueMinor
                + ", atMillis=" + atMillis
                + ")";
        }
    }
}
