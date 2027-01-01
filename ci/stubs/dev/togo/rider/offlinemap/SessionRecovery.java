package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاسات الحقيقية غلافات smali ترث سورس 18440. */
public class SessionRecovery {
    public enum Decision { RETRY, SIGN_IN }
    public static class Outcome extends dev.togo.rider.source18419.SessionRecoveryOutcomeSource {
        public Outcome(dev.togo.rider.offlinemap.SessionRecovery.Decision decision, String jwt) { super(decision, jwt); }
    }
}
