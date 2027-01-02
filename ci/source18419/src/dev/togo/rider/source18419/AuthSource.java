package dev.togo.rider.source18419;

import android.content.Context;
import android.util.Base64;
import android.util.Log;

import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.AuthClientKt;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.Session;

import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * 18435: نقل وحدة AuthClient كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر. AuthClient في smali غلاف رفيع يرث AuthSource
 * وبيحتفظ بـCompanion وclinit بنفس التوقيع؛ Companion وResult
 * وIdentity باقية smali زي ما هي.
 */
public class AuthSource {
    public static final String AUTH_URL =
        "https://ep-noisy-feather-b72o2ma5.neonauth.c-13.us-east-1.aws.neon.tech/neondb/auth";
    private static final String REFUSED = "__refused__";
    private static final String TAG = "rider-auth";
    private static final String COOKIE_PREFIX =
        "__Secure-neon-auth.session_token=";

    private final Context context;
    private final OkHttpClient http;
    private JSONObject lastUser;

    public AuthSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.http = new OkHttpClient.Builder()
            .connectTimeout(15L, TimeUnit.SECONDS)
            .readTimeout(20L, TimeUnit.SECONDS)
            .build();
    }

    private AuthClient.Result attempt(String email, String password,
            String label) throws JSONException {
        JSONObject body = new JSONObject()
            .put("email", email)
            .put("password", password);
        String text = body.toString();
        Intrinsics.checkNotNullExpressionValue(text, "toString(...)");
        Request request = new Request.Builder()
            .url(AUTH_URL + "/sign-in/email")
            .post(RequestBody.Companion.create(text,
                AuthClientKt.access$getJSON_MEDIA$p()))
            .header("Content-Type", "application/json")
            .build();
        try (Response response = http.newCall(request).execute()) {
            ResponseBody rb = response.body();
            String answerText = rb != null ? rb.string() : null;
            if (answerText == null) answerText = "";
            if (!response.isSuccessful()) {
                JSONObject parsed;
                try {
                    parsed = new JSONObject(answerText);
                } catch (Exception e) {
                    parsed = null;
                }
                if (parsed != null) parsed.optString("message");
                String code = parsed != null
                    ? parsed.optString("code") : null;
                if (code == null) code = "";
                if (code.length() == 0) {
                    code = "HTTP_" + response.code();
                }
                Log.w(TAG, "signin-refused attempt=" + label + " http="
                    + response.code() + " code=" + code + " email="
                    + email);
                return new AuthClient.Result(false,
                    AuthClient.Companion.arabic(code, response.code()),
                    code, null);
            }
            JSONObject parsed;
            try {
                parsed = new JSONObject(answerText);
            } catch (Exception e) {
                parsed = null;
            }
            if (parsed == null) {
                return new AuthClient.Result(false,
                    "حصلت مشكلة في الدخول. جرب تاني.", "BAD_BODY",
                    null);
            }
            String token = parsed.optString("token");
            if (token.length() == 0) {
                JSONObject session = parsed.optJSONObject("session");
                String sessionToken = session != null
                    ? session.optString("token") : null;
                token = sessionToken != null ? sessionToken : "";
            }
            Intrinsics.checkNotNull(token);
            if (token.length() == 0) {
                return new AuthClient.Result(false,
                    "الدخول مكملش. جرب تاني.", "NO_TOKEN", null);
            }
            JSONObject user = parsed.optJSONObject("user");
            String subject = user != null ? user.optString("id") : null;
            if (subject == null) subject = "";
            if (user != null) {
                String name = user.optString("name");
                if (name != null) {
                    Intrinsics.checkNotNull(name);
                    String trimmed = StringsKt.trim(name).toString();
                    if (trimmed.length() <= 0) trimmed = null;
                    if (trimmed != null) {
                        RiderProfile.INSTANCE.saveName(context, trimmed);
                    }
                }
            }
            if (user != null) {
                String image = user.optString("image");
                if (image != null) {
                    Intrinsics.checkNotNull(image);
                    String trimmed = StringsKt.trim(image).toString();
                    if (trimmed.length() <= 0) trimmed = null;
                    if (trimmed != null) {
                        RiderProfile.INSTANCE.saveImage(context,
                            trimmed);
                    }
                }
            }
            Session.INSTANCE.save(context, token, subject, email);
            String cookie = null;
            Iterator it = response.headers("set-cookie").iterator();
            while (it.hasNext()) {
                String header = (String) it.next();
                if (header.startsWith(COOKIE_PREFIX)) {
                    cookie = header;
                    break;
                }
            }
            String cookieValue = null;
            if (cookie != null) {
                String after = StringsKt.substringAfter$default(cookie,
                    COOKIE_PREFIX, null, 2, null);
                if (after != null) {
                    cookieValue = StringsKt.substringBefore$default(
                        after, ";", null, 2, null);
                }
            }
            if (cookieValue != null && cookieValue.length() != 0) {
                Session.INSTANCE.saveCookie(context, cookieValue);
                String jwt = firstTrimmed(
                    response.headers("set-auth-jwt"));
                if (jwt != null && jwt.length() > 0) {
                    Session.INSTANCE.saveJwt(context, jwt);
                    Log.i(TAG, "signin-jwt source=set-auth-jwt header"
                        + " len=" + jwt.length());
                } else {
                    String sessionJwt = jwtFromSession(cookieValue);
                    if (sessionJwt != null) {
                        Session.INSTANCE.saveJwt(context, sessionJwt);
                        Log.i(TAG, "signin-jwt source=get-session"
                            + " header len=" + sessionJwt.length());
                    } else {
                        Log.i(TAG, "signin-jwt source=token-endpoint"
                            + " reason=no-get-session-jwt");
                        String cookieJwt = jwtFromCookie(cookieValue);
                        if (cookieJwt != null) {
                            Session.INSTANCE.saveJwt(context,
                                cookieJwt);
                        }
                    }
                }
            }
            Log.i(TAG, "signin-ok attempt=" + label + " subject="
                + subject + " cookie="
                + (cookieValue != null ? cookieValue.length() : 0));
            return new AuthClient.Result(true, null, null, token);
        } catch (Exception e) {
            Log.w(TAG, "signin-failed " + e.getMessage());
            return new AuthClient.Result(false,
                "مفيش نت. اتأكد من الاتصال وجرب تاني.", "NETWORK",
                null);
        }
    }

    private static String firstTrimmed(List headers) {
        String first = (String) CollectionsKt.firstOrNull(headers);
        return first != null ? StringsKt.trim(first).toString() : null;
    }

    private Pair identityFromSession(String cookie) {
        Triple answer = sessionAnswer(cookie);
        if (answer != null
                && Intrinsics.areEqual(answer.getFirst(), REFUSED)) {
            answer = null;
        }
        if (answer == null) return null;
        return TuplesKt.to(answer.getFirst(), answer.getSecond());
    }

    private String jwtFromCookie(String cookie) {
        try (Response response = http.newCall(new Request.Builder()
                .url(AUTH_URL + "/token")
                .get()
                .header("Cookie", COOKIE_PREFIX + cookie)
                .header("Origin", "https://localhost")
                .build()).execute()) {
            ResponseBody rb = response.body();
            String text = rb != null ? rb.string() : null;
            if (text == null) text = "";
            if (!response.isSuccessful()) {
                Log.w(TAG, "jwt-refused http=" + response.code());
                return null;
            }
            String token;
            try {
                token = new JSONObject(text).optString("token");
            } catch (Exception e) {
                token = null;
            }
            if (token == null || token.length() <= 0) return null;
            return token;
        } catch (Exception e) {
            Log.w(TAG, "jwt-failed " + e.getMessage());
            return null;
        }
    }

    private String jwtFromSession(String cookie) {
        try (Response response = http.newCall(new Request.Builder()
                .url(AUTH_URL + "/get-session")
                .get()
                .header("Cookie", COOKIE_PREFIX + cookie)
                .header("Origin", "https://localhost")
                .build()).execute()) {
            String jwt = firstTrimmed(response.headers("set-auth-jwt"));
            Log.i(TAG, "auth-get-session http=" + response.code()
                + " jwt=" + (jwt != null ? jwt.length() : 0));
            if (jwt == null || jwt.length() <= 0) return null;
            return jwt;
        } catch (Exception e) {
            Log.w(TAG, "auth-get-session-failed " + e.getMessage());
            return null;
        }
    }

    private Triple sessionAnswer(String cookie) {
        try (Response response = http.newCall(new Request.Builder()
                .url(AUTH_URL + "/get-session")
                .get()
                .header("Cookie", COOKIE_PREFIX + cookie)
                .header("Origin", "https://localhost")
                .build()).execute()) {
            ResponseBody rb = response.body();
            String text = rb != null ? rb.string() : null;
            if (text == null) text = "";
            String jwt = firstTrimmed(response.headers("set-auth-jwt"));
            JSONObject parsed;
            try {
                parsed = new JSONObject(text);
            } catch (Exception e) {
                parsed = null;
            }
            JSONObject user = parsed != null
                ? parsed.optJSONObject("user") : null;
            if (user == null && parsed != null) {
                JSONObject session = parsed.optJSONObject("session");
                user = session != null
                    ? session.optJSONObject("user") : null;
            }
            lastUser = user;
            String subject = user != null ? user.optString("id") : null;
            if (subject == null) subject = "";
            Log.i(TAG, "auth-get-session http=" + response.code()
                + " jwt=" + (jwt != null ? jwt.length() : 0)
                + " user=" + subject.length());
            if (response.code() == 401 || response.code() == 403) {
                return new Triple(REFUSED, "",
                    Integer.valueOf(response.code()));
            }
            if (jwt == null || jwt.length() == 0) return null;
            return new Triple(jwt, subject,
                Integer.valueOf(response.code()));
        } catch (Exception e) {
            Log.w(TAG, "auth-get-session-failed " + e.getMessage());
            return null;
        }
    }

    public AuthClient.Identity readIdentity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String cookie = Session.INSTANCE.cookie(context);
        String storedJwt = Session.INSTANCE.jwt(context);
        String storedSubject = Session.INSTANCE.subject(context);
        if (cookie == null) {
            Log.i(TAG, "session-identity status=missing stored="
                + (storedJwt != null));
            return new AuthClient.Identity(storedJwt, storedSubject,
                storedJwt != null ? "stored" : "missing");
        }
        Triple answer = sessionAnswer(cookie);
        if (answer == null) {
            Log.i(TAG,
                "session-identity status=stored reason=no-answer");
            return new AuthClient.Identity(storedJwt, storedSubject,
                "stored");
        }
        if (Intrinsics.areEqual(answer.getFirst(), REFUSED)) {
            Log.w(TAG, "session-identity status=refused http="
                + answer.getThird());
            return new AuthClient.Identity(null, null, "refused");
        }
        String jwt = (String) answer.getFirst();
        String subject = (String) answer.getSecond();
        if (storedSubject != null && storedSubject.length() != 0
                && subject.length() > 0
                && !Intrinsics.areEqual(storedSubject, subject)) {
            Log.i(TAG, "session-identity changed from_len="
                + storedSubject.length() + " to_len="
                + subject.length());
            RiderProfile.INSTANCE.clear(context);
        }
        Session.INSTANCE.saveJwt(context, jwt);
        if (subject.length() > 0) {
            Session.INSTANCE.saveSubject(context, subject);
        }
        JSONObject user = lastUser;
        if (user != null) {
            String name = trimmedOrNull(user.optString("name"));
            if (name != null) {
                RiderProfile.INSTANCE.saveName(context, name);
            }
            String phone = trimmedOrNull(user.optString("phone"));
            if (phone != null) {
                RiderProfile.INSTANCE.savePhone(context, phone);
            }
            String image = trimmedOrNull(user.optString("image"));
            if (image != null) {
                RiderProfile.INSTANCE.saveImage(context, image);
            }
            Log.i(TAG, "session-profile name="
                + user.optString("name").length() + " phone="
                + user.optString("phone").length() + " image="
                + user.optString("image").length());
        }
        Log.i(TAG, "session-identity status=session jwt="
            + jwt.length() + " subject_len=" + subject.length());
        return new AuthClient.Identity(jwt,
            subject.length() != 0 ? subject : storedSubject, "session");
    }

    private static String trimmedOrNull(String value) {
        Intrinsics.checkNotNullExpressionValue(value, "optString(...)");
        String trimmed = StringsKt.trim(value).toString();
        return trimmed.length() > 0 ? trimmed : null;
    }

    public boolean rebuildCookie(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Log.i(TAG, "cookie-rebuild removed reason=no-signed-cookie");
        return false;
    }

    public String refreshIdentity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return readIdentity(context).getJwt();
    }

    public String refreshJwt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return refreshIdentity(context);
    }

    public AuthClient.Result signIn(String identifier, String password) throws JSONException {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(password, "password");
        String id = StringsKt.trim(identifier).toString();
        if (id.length() == 0 || password.length() == 0) {
            return new AuthClient.Result(false,
                "أدخل رقم الهاتف وكلمة المرور", "EMPTY", null);
        }
        String email = id;
        if (!StringsKt.contains$default(id, '@', false, 2, null)) {
            email = AuthClient.Companion.phoneEmail(
                AuthClient.Companion.normPhone(id));
        }
        String host = StringsKt.substringBefore$default(
            StringsKt.substringAfter$default(AUTH_URL, "://", null, 2,
                null), "/", null, 2, null);
        if (StringsKt.contains$default(id, '@', false, 2, null)) {
            Log.i(TAG, "signin-shape by-phone=false auth-host=" + host
                + " password-transformed=false");
            return attempt(email, password, "email");
        }
        String domain = StringsKt.substringAfter(email, '@', "-");
        Log.i(TAG, "signin-shape by-phone=true auth-host=" + host
            + " email-domain=" + domain
            + " password-transformed=true");
        AuthClient.Result first = attempt(email,
            AuthClient.Companion.legacySuffix(password), "phone");
        if (first.getOk()) return first;
        String code = first.getCode();
        if (code == null) code = "";
        if (!StringsKt.contains(code, "INVALID_EMAIL_OR_PASSWORD",
                true)) {
            return first;
        }
        Log.i(TAG, "signin-shape retry auth-host=" + host
            + " password-transformed=false");
        AuthClient.Result retry = attempt(email, password,
            "phone-plain");
        return retry.getOk() ? retry : first;
    }

    public boolean updateUser(Context context, String name,
            String imagePath) {
        boolean ok = false;
        try {
            String cookie = Session.INSTANCE.cookie(context);
            // حرفيًا زي الأصل: بيكمل بس لو الكوكي موجودة وفاضية
            if (cookie != null && StringsKt.isBlank(cookie)) {
                File file = new File(imagePath);
                byte[] bytes = new byte[(int) file.length()];
                FileInputStream in = new FileInputStream(file);
                in.read(bytes);
                in.close();
                String image = "data:image/jpeg;base64,"
                    + Base64.encodeToString(bytes, 2);
                JSONObject body = new JSONObject()
                    .put("name", name)
                    .put("image", image);
                Request request = new Request.Builder()
                    .url(AUTH_URL + "/update-user")
                    .post(RequestBody.Companion.create(body.toString(),
                        okhttp3.MediaType.parse("application/json")))
                    .header("Cookie", cookie)
                    .header("Content-Type", "application/json")
                    .header("Origin", "https://localhost")
                    .build();
                Response response = http.newCall(request).execute();
                int code = response.code();
                if (code >= 200 && code < 300) ok = true;
                response.close();
            }
        } catch (Exception e) {
            Log.i("RiderOfflineMap", "update-user failed");
        }
        return ok;
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.AuthClient بنفس الترتيب
    public static dev.togo.rider.offlinemap.AuthClient.Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.AuthClient.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
