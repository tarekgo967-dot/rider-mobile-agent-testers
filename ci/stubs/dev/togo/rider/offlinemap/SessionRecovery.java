package dev.togo.rider.offlinemap;
/** Stub تجميع + Decision enum سورس بنفس الاسم الكامل (يُdex
 * صراحة، 18454)؛ الغلاف الحقيقي يرث SessionRecoverySource. */
public final class SessionRecovery
        extends dev.togo.rider.source18419.SessionRecoverySource {
    public static final SessionRecovery INSTANCE = new SessionRecovery();
    private SessionRecovery() { super(); }
    public enum Decision {
        RETRY, SIGN_IN;
        private static final kotlin.enums.EnumEntries $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
        public static kotlin.enums.EnumEntries getEntries() {
            return $ENTRIES;
        }
    }
    public static class Outcome extends dev.togo.rider.source18419.SessionRecoveryOutcomeSource {
        public Outcome(Decision decision, String jwt) { super(decision, jwt); }
    }
}
