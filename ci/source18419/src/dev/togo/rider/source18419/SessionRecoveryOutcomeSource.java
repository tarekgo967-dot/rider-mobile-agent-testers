package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.SessionRecovery;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة SessionRecovery$Outcome (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 2 حقلًا بترتيبها، فحوص
 * Intrinsics على ['decision']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * SessionRecovery$Outcome في smali غلاف يرث SessionRecoveryOutcomeSource.
 */
public class SessionRecoveryOutcomeSource {
    protected final SessionRecovery.Decision decision;
    protected final String jwt;

    protected SessionRecoveryOutcomeSource(SessionRecovery.Decision decision, String jwt) {
        Intrinsics.checkNotNullParameter(decision, "decision");
        this.decision = decision;
        this.jwt = jwt;
    }

    public final SessionRecovery.Decision getDecision() { return decision; }
    public final SessionRecovery.Decision component1() { return decision; }
    public final String getJwt() { return jwt; }
    public final String component2() { return jwt; }
    public final SessionRecovery.Outcome copy(SessionRecovery.Decision decision, String jwt) {
        Intrinsics.checkNotNullParameter(decision, "decision");
        return new SessionRecovery.Outcome(decision, jwt);
    }

    public static SessionRecovery.Outcome copy$default(SessionRecovery.Outcome self, SessionRecovery.Decision decision, String jwt,
            int mask, Object marker) {
        if ((mask & 1) != 0) decision = self.decision;
        if ((mask & 2) != 0) jwt = self.jwt;
        return self.copy(decision, jwt);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof SessionRecovery.Outcome)) return false;
        SessionRecovery.Outcome o = (SessionRecovery.Outcome) other;
        if (!Intrinsics.areEqual(decision, o.decision)) return false;
        if (!Intrinsics.areEqual(jwt, o.jwt)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = decision.hashCode();
        result = result * 31 + (jwt != null ? jwt.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "Outcome(decision=" + decision
            + ", jwt=" + jwt
            + ")";
    }
}
