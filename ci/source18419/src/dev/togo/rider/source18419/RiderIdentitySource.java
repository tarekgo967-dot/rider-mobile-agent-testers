package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.RiderIdentity;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18442: نقل وحدة RiderIdentity (object) كاملة من smali إلى سورس Java
 * مترجم، تكافؤ سطر بسطر: نفس قوائم مفاتيح الاسم/الهاتف/التقييم/
 * الهوية بنفس الترتيب، ونفس walk/read/firstString/firstDouble.
 * RiderIdentity في smali غلاف يرث RiderIdentitySource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص.
 */
public class RiderIdentitySource {
    private static final List NAME_KEYS = Arrays.asList("full_name",
        "fullName", "display_name", "displayName", "courier_name",
        "courierName", "name");
    private static final List PHONE_KEYS = Arrays.asList("phone",
        "phone_number", "phoneNumber", "mobile");
    private static final List RATE_KEYS = Arrays.asList("rate", "rating",
        "score");
    private static final List ID_KEYS = Arrays.asList("courier_id",
        "courierId", "id", "user_id", "userId");

    protected RiderIdentitySource() {
    }

    public final RiderIdentity$Found find(Object root, String subject) {
        return walk(root, subject, "");
    }

    private final RiderIdentity$Found walk(Object node, String subject,
            String path) {
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            RiderIdentity$Found found = read(object, subject, path);
            if (found != null) return found;
            Iterator keys = object.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            while (keys.hasNext()) {
                String key = (String) keys.next();
                Object value = object.opt(key);
                String childPath = path.length() != 0 ? path + "." + key : key;
                Intrinsics.checkNotNull(childPath);
                RiderIdentity$Found child = walk(value, subject, childPath);
                if (child != null) return child;
            }
            return null;
        }
        if (!(node instanceof JSONArray)) return null;
        JSONArray array = (JSONArray) node;
        for (int i = 0; i < array.length(); i++) {
            RiderIdentity$Found child = walk(array.opt(i), subject,
                path + "[" + i + "]");
            if (child != null) return child;
        }
        return null;
    }

    private final RiderIdentity$Found read(JSONObject object, String subject,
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
        return new RiderIdentity$Found(name, phone,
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
    public static dev.togo.rider.offlinemap.RiderIdentity clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.RiderIdentity();
    }
}
