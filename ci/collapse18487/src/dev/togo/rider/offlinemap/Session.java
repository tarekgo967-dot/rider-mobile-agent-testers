package dev.togo.rider.offlinemap;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import dev.togo.rider.source18419.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class Session {

    private static final String COOKIE = "cookie";
    private static final String EMAIL = "email";
    private static final String JWT = "jwt";
    private static final String JWT_AT = "jwt_arrived_at";
    private static final String JWT_EXPIRES = "jwt_expires_at";
    private static final String PREFS = "rider-session";
    private static final String REFRESH = "refresh_token";
    private static final String SESSION_EXPIRES = "session_expires_at";
    private static final String SUBJECT = "subject";
    private static final String TOKEN = "token";

    public Session() {
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, 0);
    }

    private static String nonEmptyOrNull(String value) {
        return value != null && value.length() > 0 ? value : null;
    }

    public final void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().clear().apply();
    }

    public final String cookie(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return nonEmptyOrNull(prefs(context).getString(COOKIE, null));
    }

    public final long expiryOf(String jwt) {
        Intrinsics.checkNotNullParameter(jwt, "jwt");
        List<String> parts = Arrays.asList(jwt.split("\\.", -1));
        String payload = parts.size() > 1 ? parts.get(1) : null;
        long result = 0L;
        if (payload == null) return result;
        try {
            byte[] decoded = Base64.decode(payload, 11);
            Intrinsics.checkNotNullExpressionValue(decoded, "decode(...)");
            String text = new String(decoded, StandardCharsets.UTF_8);
            result = new JSONObject(text).optLong("exp", 0L);
        } catch (Exception e) {
            return result;
        }
        return result * 1000L;
    }

    public final String jwt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return nonEmptyOrNull(prefs(context).getString(JWT, null));
    }

    public final long jwtArrival(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getLong(JWT_AT, 0L);
    }

    public final long jwtMillisLeft(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long left = prefs(context).getLong(JWT_EXPIRES, 0L)
            - System.currentTimeMillis();
        return Math.max(left, 0L);
    }

    public final String life(String jwt, long sessionExpiryMillis,
            long nowMillis) {
        long ttl = -1L;
        if (jwt != null) {
            List<String> parts = Arrays.asList(jwt.split("\\.", -1));
            if (parts.size() >= 2) {
                try {
                    byte[] decoded = Base64.decode(parts.get(1), 11);
                    Intrinsics.checkNotNullExpressionValue(decoded,
                        "decode(...)");
                    String text = new String(decoded,
                        StandardCharsets.UTF_8);
                    JSONObject json = new JSONObject(text);
                    long iat = json.optLong("iat", -1L);
                    long exp = json.optLong("exp", -1L);
                    ttl = iat > 0L && exp > iat ? exp - iat : -1L;
                } catch (Throwable t) {
                    ttl = -1L;
                }
            }
        }
        long sessionExpiresIn = -1L;
        if (sessionExpiryMillis > 0L) {
            sessionExpiresIn = (sessionExpiryMillis - nowMillis) / 1000L;
        }
        return "jwt_ttl=" + ttl + "s session_expires_in="
            + sessionExpiresIn + "s";
    }

    public final String refreshToken(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return nonEmptyOrNull(prefs(context).getString(REFRESH, null));
    }

    public final Session.Renew renew(String jwt, long arrivalMillis,
            long nowMillis) {
        long iat = -1L;
        long exp = -1L;
        if (jwt != null) {
            List<String> parts = Arrays.asList(jwt.split("\\.", -1));
            if (parts.size() >= 2) {
                try {
                    byte[] decoded = Base64.decode(parts.get(1), 11);
                    Intrinsics.checkNotNullExpressionValue(decoded,
                        "decode(...)");
                    String text = new String(decoded,
                        StandardCharsets.UTF_8);
                    JSONObject json = new JSONObject(text);
                    iat = json.optLong("iat", -1L);
                    try {
                        exp = json.optLong("exp", -1L);
                    } catch (Throwable t) {
                        exp = -1L;
                    }
                } catch (Throwable t) {
                    iat = -1L;
                    exp = -1L;
                }
            }
        }
        boolean iatFromJwt = iat > 0L;
        if (!iatFromJwt && arrivalMillis > 0L) {
            iat = arrivalMillis / 1000L;
        }
        if (exp > 0L && iat > 0L && exp > iat) {
            long ttl = exp - iat;
            String basis = iatFromJwt ? "exp_minus_iat"
                : "exp_minus_arrival";
            return new Session.Renew((iat + ttl / 2L) * 1000L, ttl, basis);
        }
        return new Session.Renew(nowMillis + 0x927c0L, -1L,
            "no-exp-10min");
    }

    public final void save(Context context, String token, String subject,
            String email) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(email, "email");
        SharedPreferences.Editor editor = prefs(context).edit();
        editor.putString(TOKEN, token);
        editor.putString(SUBJECT, subject);
        editor.putString(EMAIL, email);
        editor.apply();
    }

    public final void saveCookie(Context context, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        prefs(context).edit().putString(COOKIE, value).apply();
    }

    public final void saveJwt(Context context, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editor = prefs(context).edit();
        editor.putString(JWT, value);
        editor.putLong(JWT_EXPIRES, expiryOf(value));
        editor.putLong(JWT_AT, System.currentTimeMillis());
        editor.apply();
    }

    public final void saveRefresh(Context context, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        prefs(context).edit().putString(REFRESH, value).apply();
    }

    public final void saveSessionExpiry(Context context, long value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putLong(SESSION_EXPIRES, value).apply();
    }

    public final void saveSubject(Context context, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        prefs(context).edit().putString(SUBJECT, value).apply();
    }

    public final long sessionExpiry(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getLong(SESSION_EXPIRES, 0L);
    }

    public final String subject(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return nonEmptyOrNull(prefs(context).getString(SUBJECT, null));
    }

    public final String token(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return nonEmptyOrNull(prefs(context).getString(TOKEN, null));
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.Session بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.Session INSTANCE = new dev.togo.rider.offlinemap.Session();
    public static final class Renew {

        protected final long ttlSeconds;
        protected final long renewAtMillis;
        protected final String basis;

        public Renew(long ttlSeconds, long renewAtMillis, String basis) {
            Intrinsics.checkNotNullParameter(basis, "basis");
            this.ttlSeconds = ttlSeconds;
            this.renewAtMillis = renewAtMillis;
            this.basis = basis;
        }

        public final long getTtlSeconds() { return ttlSeconds; }
        public final long component1() { return ttlSeconds; }
        public final long getRenewAtMillis() { return renewAtMillis; }
        public final long component2() { return renewAtMillis; }
        public final String getBasis() { return basis; }
        public final String component3() { return basis; }

        public final String line(long nowMillis) {
            long inSeconds = renewAtMillis > 0
                ? (renewAtMillis - nowMillis) / 1000L : -1L;
            return "session-renew ttl_s=" + ttlSeconds
                + " in_s=" + inSeconds + " basis=" + basis;
        }

        public final Session.Renew copy(long ttlSeconds, long renewAtMillis, String basis) {
            Intrinsics.checkNotNullParameter(basis, "basis");
            return new Session.Renew(ttlSeconds, renewAtMillis, basis);
        }

        public static Session.Renew copy$default(Session.Renew self, long ttlSeconds, long renewAtMillis, String basis,
                int mask, Object marker) {
            if ((mask & 1) != 0) ttlSeconds = self.ttlSeconds;
            if ((mask & 2) != 0) renewAtMillis = self.renewAtMillis;
            if ((mask & 4) != 0) basis = self.basis;
            return self.copy(ttlSeconds, renewAtMillis, basis);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof Session.Renew)) return false;
            Session.Renew o = (Session.Renew) other;
            if (ttlSeconds != o.ttlSeconds) return false;
            if (renewAtMillis != o.renewAtMillis) return false;
            if (!Intrinsics.areEqual(basis, o.basis)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Long.hashCode(ttlSeconds);
            result = result * 31 + Long.hashCode(renewAtMillis);
            result = result * 31 + basis.hashCode();
            return result;
        }

        @Override public String toString() {
            return "Renew(ttlSeconds=" + ttlSeconds
                + ", renewAtMillis=" + renewAtMillis
                + ", basis=" + basis
                + ")";
        }
    }
}
