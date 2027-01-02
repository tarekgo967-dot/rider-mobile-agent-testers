package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.AuthClient;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة AuthClient$Result (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * AuthClient$Result في smali غلاف يرث AuthClient$Result.
 */
public final class AuthClient$Result {
    protected final boolean ok;
    protected final String error;
    protected final String code;
    protected final String token;

    public AuthClient$Result(boolean ok, String error, String code, String token) {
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
    public final AuthClient$Result copy(boolean ok, String error, String code, String token) {
        return new AuthClient$Result(ok, error, code, token);
    }

    public static AuthClient$Result copy$default(AuthClient$Result self, boolean ok, String error, String code, String token,
            int mask, Object marker) {
        if ((mask & 1) != 0) ok = self.ok;
        if ((mask & 2) != 0) error = self.error;
        if ((mask & 4) != 0) code = self.code;
        if ((mask & 8) != 0) token = self.token;
        return self.copy(ok, error, code, token);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof AuthClient$Result)) return false;
        AuthClient$Result o = (AuthClient$Result) other;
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

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.AuthClient$Result
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ AuthClient$Result(boolean a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, (mask & 2) != 0 ? null : a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3);
    }
}
