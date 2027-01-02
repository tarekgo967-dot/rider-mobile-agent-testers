package dev.togo.rider.offlinemap;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import dev.togo.rider.offlinemap.AuthClientKt;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.source18419.*;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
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

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class AuthClient {

    public static final String AUTH_URL =
        "https://ep-noisy-feather-b72o2ma5.neonauth.c-13.us-east-1.aws.neon.tech/neondb/auth";
    private static final String REFUSED = "__refused__";
    private static final String TAG = "rider-auth";
    private static final String COOKIE_PREFIX =
        "__Secure-neon-auth.session_token=";

    private final Context context;
    private final OkHttpClient http;
    private JSONObject lastUser;

    public AuthClient(Context context) {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.AuthClient.Companion Companion = new dev.togo.rider.offlinemap.AuthClient.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    public static final class Companion {

        private Companion() {
        }

        public final String arabic(String code, int http) {
            Intrinsics.checkNotNullParameter(code, "code");
            if (StringsKt.contains(code, "INVALID_EMAIL_OR_PASSWORD", true)
                    || http == 401) {
                return "رقم الهاتف أو كلمة المرور غير صحيح";
            }
            if (http == 429) {
                return "محاولات كثيرة. انتظر قليلًا ثم أعد المحاولة.";
            }
            if (http == 403) {
                return "لا يمكن الدخول بهذا الحساب. تواصل مع الإدارة.";
            }
            if (http >= 500) {
                return "مشكلة في السيرفر، حاول تاني";
            }
            return "تعذّر تسجيل الدخول. تحقق من الاتصال ثم أعد المحاولة.";
        }

        public final String legacySuffix(String typed) {
            Intrinsics.checkNotNullParameter(typed, "typed");
            ArrayList chars = new ArrayList(typed.length());
            for (int i = 0; i < typed.length(); i++) {
                char c = typed.charAt(i);
                if (1632 <= c && c < 1642) {
                    c = (char) (c - 1584);
                }
                chars.add(Character.valueOf(c));
            }
            return CollectionsKt.joinToString$default(chars, "", null, null, 0,
                    null, null, 62, null) + "@togo";
        }

        public final String normPhone(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            ArrayList chars = new ArrayList(value.length());
            for (int i = 0; i < value.length(); i++) {
                char c = value.charAt(i);
                if (1632 <= c && c < 1642) {
                    c = (char) (c - 1584);
                }
                chars.add(Character.valueOf(c));
            }
            ArrayList digits = new ArrayList();
            for (Object obj : chars) {
                if (Character.isDigit(((Character) obj).charValue())) {
                    digits.add(obj);
                }
            }
            String joined = CollectionsKt.joinToString$default(digits, "", null,
                    null, 0, null, null, 62, null);
            if (StringsKt.startsWith$default(joined, "0020", false, 2, null)) {
                String rest = joined.substring(4);
                Intrinsics.checkNotNullExpressionValue(rest, "substring(...)");
                return "0" + rest;
            }
            if (!StringsKt.startsWith$default(joined, "20", false, 2, null)
                    || joined.length() < 12) {
                return (joined.length() == 10
                        && StringsKt.startsWith$default(joined, "1", false, 2,
                                null)) ? "0" + joined : joined;
            }
            String rest = joined.substring(2);
            Intrinsics.checkNotNullExpressionValue(rest, "substring(...)");
            return "0" + rest;
        }

        public final String phoneEmail(String phone) {
            Intrinsics.checkNotNullParameter(phone, "phone");
            return phone + "@togo-app.com";
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
    public static final class Result {

        protected final boolean ok;
        protected final String error;
        protected final String code;
        protected final String token;

        public Result(boolean ok, String error, String code, String token) {
            this.ok = ok;
            this.error = error;
            this.code = code;
            this.token = token;
        }

        public final boolean getOk() { return ok; }
        public final boolean component1() { return ok; }
        public final String getError() { return error; }
        public final String component2() { return error; }
        public final String getCode() { return code; }
        public final String component3() { return code; }
        public final String getToken() { return token; }
        public final String component4() { return token; }
        public final AuthClient.Result copy(boolean ok, String error, String code, String token) {
            return new AuthClient.Result(ok, error, code, token);
        }

        public static AuthClient.Result copy$default(AuthClient.Result self, boolean ok, String error, String code, String token,
                int mask, Object marker) {
            if ((mask & 1) != 0) ok = self.ok;
            if ((mask & 2) != 0) error = self.error;
            if ((mask & 4) != 0) code = self.code;
            if ((mask & 8) != 0) token = self.token;
            return self.copy(ok, error, code, token);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof AuthClient.Result)) return false;
            AuthClient.Result o = (AuthClient.Result) other;
            if (ok != o.ok) return false;
            if (!Intrinsics.areEqual(error, o.error)) return false;
            if (!Intrinsics.areEqual(code, o.code)) return false;
            if (!Intrinsics.areEqual(token, o.token)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Boolean.hashCode(ok);
            result = result * 31 + (error != null ? error.hashCode() : 0);
            result = result * 31 + (code != null ? code.hashCode() : 0);
            result = result * 31 + (token != null ? token.hashCode() : 0);
            return result;
        }

        @Override public String toString() {
            return "Result(ok=" + ok
                + ", error=" + error
                + ", code=" + code
                + ", token=" + token
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.AuthClient.Result
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Result(boolean a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, (mask & 2) != 0 ? null : a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3);
        }
    }
    public static final class Identity {

        protected final String jwt;
        protected final String subject;
        protected final String status;

        public Identity(String jwt, String subject, String status) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.jwt = jwt;
            this.subject = subject;
            this.status = status;
        }

        public final String getJwt() { return jwt; }
        public final String component1() { return jwt; }
        public final String getSubject() { return subject; }
        public final String component2() { return subject; }
        public final String getStatus() { return status; }
        public final String component3() { return status; }
        public final AuthClient.Identity copy(String jwt, String subject, String status) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new AuthClient.Identity(jwt, subject, status);
        }

        public static AuthClient.Identity copy$default(AuthClient.Identity self, String jwt, String subject, String status,
                int mask, Object marker) {
            if ((mask & 1) != 0) jwt = self.jwt;
            if ((mask & 2) != 0) subject = self.subject;
            if ((mask & 4) != 0) status = self.status;
            return self.copy(jwt, subject, status);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof AuthClient.Identity)) return false;
            AuthClient.Identity o = (AuthClient.Identity) other;
            if (!Intrinsics.areEqual(jwt, o.jwt)) return false;
            if (!Intrinsics.areEqual(subject, o.subject)) return false;
            if (!Intrinsics.areEqual(status, o.status)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = (jwt != null ? jwt.hashCode() : 0);
            result = result * 31 + (subject != null ? subject.hashCode() : 0);
            result = result * 31 + status.hashCode();
            return result;
        }

        @Override public String toString() {
            return "Identity(jwt=" + jwt
                + ", subject=" + subject
                + ", status=" + status
                + ")";
        }
    }
}
