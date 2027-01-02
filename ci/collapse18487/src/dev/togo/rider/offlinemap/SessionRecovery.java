package dev.togo.rider.offlinemap;

import android.content.Context;
import android.util.Log;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.source18419.*;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class SessionRecovery {

    private static final String TAG = "rider-auth";

    public SessionRecovery() {
    }

    public final SessionRecovery.Outcome decide(String source,
            Function0 refresh) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        String jwt = (String) refresh.invoke();
        if (jwt != null) {
            Log.i(TAG, "session-retry ok source=" + source);
            return new SessionRecovery.Outcome(
                    SessionRecovery.Decision.RETRY, jwt);
        }
        Log.w(TAG, "session-refused source=" + source
                + " action=sign-in keep=1");
        return new SessionRecovery.Outcome(SessionRecovery.Decision.SIGN_IN,
                null);
    }

    public final void signOut(Context context, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Log.i(TAG, "sign-out source=" + source);
        Session.INSTANCE.clear(context);
        RiderProfile.INSTANCE.clear(context);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.SessionRecovery بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.SessionRecovery INSTANCE = new dev.togo.rider.offlinemap.SessionRecovery();
        public static enum Decision {
            RETRY, SIGN_IN;
            private static final kotlin.enums.EnumEntries $ENTRIES =
                kotlin.enums.EnumEntriesKt.enumEntries(values());
            public static kotlin.enums.EnumEntries getEntries() {
                return $ENTRIES;
            }
        }
    public static final class Outcome {

        protected final SessionRecovery.Decision decision;
        protected final String jwt;

        public Outcome(SessionRecovery.Decision decision, String jwt) {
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
}
