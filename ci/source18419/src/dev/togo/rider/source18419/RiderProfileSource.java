package dev.togo.rider.source18419;

import android.content.Context;
import android.util.Log;
import dev.togo.rider.offlinemap.RiderName;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة RiderProfile كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر: نفس مفاتيح SharedPreferences "rider-profile" ونفس
 * اللوجات profile-read/write/clear-failed ونفس فحوص Intrinsics،
 * وsaveImage/savePhone بنفس الكتابة المدمجة في الأصل.
 * RiderProfile في smali غلاف يرث RiderProfileSource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص.
 */
public class RiderProfileSource {
    public static final String DEFAULT_NAME = "ToGo";
    private static final String KEY_COURIER_ID = "courier_id";
    private static final String KEY_IMAGE = "image";
    private static final String KEY_NAME = "name";
    private static final String KEY_PHONE = "phone";
    private static final String KEY_RATE = "rate";
    private static final String KEY_STATE_NAME = "state_name";
    private static final String KEY_WORKING = "working";
    private static final String PREFS = "rider-profile";

    protected RiderProfileSource() {
    }

    private final String read(Context context, String key) {
        String value = null;
        try {
            value = context.getSharedPreferences(PREFS, 0)
                .getString(key, null);
        } catch (Exception e) {
            Log.w("RiderProfile", "profile-read-failed " + e.getMessage());
        }
        return value;
    }

    private final void write(Context context, String key, String value) {
        try {
            context.getSharedPreferences(PREFS, 0).edit()
                .putString(key, value).apply();
        } catch (Exception e) {
            Log.w("RiderProfile", "profile-write-failed " + e.getMessage());
        }
    }

    public final void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            context.getSharedPreferences(PREFS, 0).edit().clear().apply();
        } catch (Exception e) {
            Log.w("RiderProfile", "profile-clear-failed " + e.getMessage());
        }
    }

    public final String courierId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return read(context, KEY_COURIER_ID);
    }

    public final String image(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RiderName.INSTANCE.clean(read(context, KEY_IMAGE));
    }

    public final String initial(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RiderName.INSTANCE.initial(name(context));
    }

    public final String name(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RiderName.INSTANCE.resolve(read(context, KEY_NAME),
            read(context, KEY_STATE_NAME), phone(context), DEFAULT_NAME);
    }

    public final String phone(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RiderName.INSTANCE.clean(read(context, KEY_PHONE));
    }

    public final Double rate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Double value = null;
        try {
            android.content.SharedPreferences prefs =
                context.getSharedPreferences(PREFS, 0);
            if (prefs.contains(KEY_RATE)) {
                value = Double.valueOf(prefs.getFloat(KEY_RATE, 0f));
            }
        } catch (Exception e) {
            value = null;
        }
        return value;
    }

    public final void saveCourierId(Context context, String courierId) {
        Intrinsics.checkNotNullParameter(context, "context");
        write(context, KEY_COURIER_ID, courierId);
    }

    public final void saveImage(Context context, String image) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(image, "image");
        String cleaned = RiderName.INSTANCE.clean(image);
        if (cleaned == null) return;
        try {
            context.getSharedPreferences(PREFS, 0).edit()
                .putString(KEY_IMAGE, cleaned).apply();
        } catch (Exception e) {
            Log.w("RiderProfile", "profile-write-failed " + e.getMessage());
        }
    }

    public final void saveName(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        String cleaned = RiderName.INSTANCE.clean(name);
        if (cleaned == null) return;
        write(context, KEY_NAME, cleaned);
    }

    public final void savePhone(Context context, String phone) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phone, "phone");
        String cleaned = RiderName.INSTANCE.clean(phone);
        if (cleaned == null) return;
        try {
            context.getSharedPreferences(PREFS, 0).edit()
                .putString(KEY_PHONE, cleaned).apply();
        } catch (Exception e) {
            Log.w("RiderProfile", "profile-write-failed " + e.getMessage());
        }
    }

    public final void saveRate(Context context, double rate) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            context.getSharedPreferences(PREFS, 0).edit()
                .putFloat(KEY_RATE, (float) rate).apply();
        } catch (Exception e) {
            Log.w("RiderProfile", "profile-write-failed " + e.getMessage());
        }
    }

    public final void saveStateName(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        String cleaned = RiderName.INSTANCE.clean(name);
        if (cleaned == null) return;
        write(context, KEY_STATE_NAME, cleaned);
    }

    public final void saveWorking(Context context, boolean working) {
        Intrinsics.checkNotNullParameter(context, "context");
        write(context, KEY_WORKING, working ? "1" : "0");
    }

    public final boolean working(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Intrinsics.areEqual(read(context, KEY_WORKING), "1");
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.RiderProfile بنفس الترتيب
    public static dev.togo.rider.offlinemap.RiderProfile clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.RiderProfile();
    }
}
