package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class RiderIdentity {

    private static final List NAME_KEYS = Arrays.asList("full_name",
        "fullName", "display_name", "displayName", "courier_name",
        "courierName", "name");
    private static final List PHONE_KEYS = Arrays.asList("phone",
        "phone_number", "phoneNumber", "mobile");
    private static final List RATE_KEYS = Arrays.asList("rate", "rating",
        "score");
    private static final List ID_KEYS = Arrays.asList("courier_id",
        "courierId", "id", "user_id", "userId");

    public RiderIdentity() {
    }

    public final RiderIdentity.Found find(Object root, String subject) {
        return walk(root, subject, "");
    }

    private final RiderIdentity.Found walk(Object node, String subject,
            String path) {
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            RiderIdentity.Found found = read(object, subject, path);
            if (found != null) return found;
            Iterator keys = object.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            while (keys.hasNext()) {
                String key = (String) keys.next();
                Object value = object.opt(key);
                String childPath = path.length() != 0 ? path + "." + key : key;
                Intrinsics.checkNotNull(childPath);
                RiderIdentity.Found child = walk(value, subject, childPath);
                if (child != null) return child;
            }
            return null;
        }
        if (!(node instanceof JSONArray)) return null;
        JSONArray array = (JSONArray) node;
        for (int i = 0; i < array.length(); i++) {
            RiderIdentity.Found child = walk(array.opt(i), subject,
                path + "[" + i + "]");
            if (child != null) return child;
        }
        return null;
    }

    private final RiderIdentity.Found read(JSONObject object, String subject,
            String path) {
        String name = firstString(object, NAME_KEYS);
        if (name == null) return null;
        String phone = firstString(object, PHONE_KEYS);
        String id = firstString(object, ID_KEYS);
        boolean rejected;
        if (id == null) {
            rejected = phone == null;
        } else {
            rejected = subject == null || subject.length() == 0
                || !Intrinsics.areEqual(id, subject);
        }
        if (rejected) return null;
        return new RiderIdentity.Found(name, phone,
            firstDouble(object, RATE_KEYS), path);
    }

    private final String firstString(JSONObject object, List keys) {
        for (Object item : keys) {
            String key = (String) item;
            if (!object.has(key) || object.isNull(key)) continue;
            Object value = object.opt(key);
            if (value instanceof String) {
                String trimmed = ((String) value).trim();
                if (trimmed.length() > 0) return trimmed;
            } else if (value instanceof Number) {
                return value.toString();
            }
        }
        return null;
    }

    private final Double firstDouble(JSONObject object, List keys) {
        for (Object item : keys) {
            String key = (String) item;
            if (!object.has(key) || object.isNull(key)) continue;
            Object value = object.opt(key);
            Double number = null;
            if (value instanceof Number) {
                number = Double.valueOf(((Number) value).doubleValue());
            } else if (value instanceof String) {
                Intrinsics.checkNotNull(value);
                try {
                    number = Double.valueOf(((String) value).trim());
                } catch (Exception e) {
                    number = null;
                }
            }
            if (number != null && !Double.isInfinite(number.doubleValue())
                    && !Double.isNaN(number.doubleValue())) {
                return number;
            }
        }
        return null;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.RiderIdentity بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.RiderIdentity INSTANCE = new dev.togo.rider.offlinemap.RiderIdentity();
    public static final class Found {

        protected final String name;
        protected final String phone;
        protected final Double rate;
        protected final String where;

        public Found(String name, String phone, Double rate, String where) {
            Intrinsics.checkNotNullParameter(where, "where");
            this.name = name;
            this.phone = phone;
            this.rate = rate;
            this.where = where;
        }

        public final String getName() { return name; }
        public final String component1() { return name; }
        public final String getPhone() { return phone; }
        public final String component2() { return phone; }
        public final Double getRate() { return rate; }
        public final Double component3() { return rate; }
        public final String getWhere() { return where; }
        public final String component4() { return where; }
        public final RiderIdentity.Found copy(String name, String phone, Double rate, String where) {
            Intrinsics.checkNotNullParameter(where, "where");
            return new RiderIdentity.Found(name, phone, rate, where);
        }

        public static RiderIdentity.Found copy$default(RiderIdentity.Found self, String name, String phone, Double rate, String where,
                int mask, Object marker) {
            if ((mask & 1) != 0) name = self.name;
            if ((mask & 2) != 0) phone = self.phone;
            if ((mask & 4) != 0) rate = self.rate;
            if ((mask & 8) != 0) where = self.where;
            return self.copy(name, phone, rate, where);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof RiderIdentity.Found)) return false;
            RiderIdentity.Found o = (RiderIdentity.Found) other;
            if (!Intrinsics.areEqual(name, o.name)) return false;
            if (!Intrinsics.areEqual(phone, o.phone)) return false;
            if (!Intrinsics.areEqual(rate, o.rate)) return false;
            if (!Intrinsics.areEqual(where, o.where)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = (name != null ? name.hashCode() : 0);
            result = result * 31 + (phone != null ? phone.hashCode() : 0);
            result = result * 31 + (rate != null ? rate.hashCode() : 0);
            result = result * 31 + where.hashCode();
            return result;
        }

        @Override public String toString() {
            return "Found(name=" + name
                + ", phone=" + phone
                + ", rate=" + rate
                + ", where=" + where
                + ")";
        }
    }
}
