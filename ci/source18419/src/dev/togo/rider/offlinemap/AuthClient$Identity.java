package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.AuthClient;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة AuthClient$Identity (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على ['status']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * AuthClient$Identity في smali غلاف يرث AuthClient$Identity.
 */
public final class AuthClient$Identity {
    protected final String jwt;
    protected final String subject;
    protected final String status;

    public AuthClient$Identity(String jwt, String subject, String status) {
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
    public final AuthClient$Identity copy(String jwt, String subject, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new AuthClient$Identity(jwt, subject, status);
    }

    public static AuthClient$Identity copy$default(AuthClient$Identity self, String jwt, String subject, String status,
            int mask, Object marker) {
        if ((mask & 1) != 0) jwt = self.jwt;
        if ((mask & 2) != 0) subject = self.subject;
        if ((mask & 4) != 0) status = self.status;
        return self.copy(jwt, subject, status);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof AuthClient$Identity)) return false;
        AuthClient$Identity o = (AuthClient$Identity) other;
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
