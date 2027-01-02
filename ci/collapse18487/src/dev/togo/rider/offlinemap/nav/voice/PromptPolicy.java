package dev.togo.rider.offlinemap.nav.voice;

import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class PromptPolicy {

    public static final int BAND_1 = 1;
    public static final int BAND_2 = 2;
    public static final int BAND_3 = 3;
    public static final int NONE = 0;
    private static double leadMeters = 45.0d;

        public PromptPolicy() {
    }

    public final double getLeadMeters() {
        return leadMeters;
    }

    public final void setLeadMeters(double d) {
        leadMeters = d;
    }

    public final int level(double remainingMeters) {
        if (Double.isInfinite(remainingMeters) || Double.isNaN(remainingMeters) || remainingMeters < 0.0d) {
            return 0;
        }
        if (remainingMeters <= leadMeters) {
            return 3;
        }
        if (remainingMeters <= 220.0d) {
            return 2;
        }
        return remainingMeters <= 520.0d ? 1 : 0;
    }

    public final boolean fixValid(long ageMs, double accuracyMeters, boolean hasFix) {
        return 0 <= ageMs && ageMs < 5001 && !Double.isInfinite(accuracyMeters) && !Double.isNaN(accuracyMeters) && accuracyMeters >= 0.0d && accuracyMeters <= 50.0d && hasFix;
    }

    public final PromptPolicy.Prompt offer(String route, String step, double stepStartMeters, double positionMeters, long nowMs, long fixAgeMs, double accuracyMeters, boolean hasFix) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(step, "step");
        int level = level(stepStartMeters - positionMeters);
        if (!fixValid(fixAgeMs, accuracyMeters, hasFix) || level == 0) {
            return null;
        }
        return new PromptPolicy.Prompt(route, step, level, stepStartMeters, nowMs);
    }

    public final boolean canPlay(PromptPolicy.Prompt prompt, String route, String step, double positionMeters, long nowMs, long fixAgeMs, double accuracyMeters, boolean hasFix) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(step, "step");
        if (prompt == null) {
            return false;
        }
        if (!Intrinsics.areEqual(prompt.getRoute(), route) || !Intrinsics.areEqual(prompt.getStep(), step)) {
            return false;
        }
        if (nowMs < prompt.getOfferedAt() || nowMs - prompt.getOfferedAt() > 5000) {
            return false;
        }
        if (!fixValid(fixAgeMs, accuracyMeters, hasFix)) {
            return false;
        }
        double atMeters = prompt.getAtMeters() - positionMeters;
        return atMeters >= 0.0d && level(atMeters) == prompt.getLevel();
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.voice.PromptPolicy بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.nav.voice.PromptPolicy INSTANCE = new dev.togo.rider.offlinemap.nav.voice.PromptPolicy();
    public static final class Prompt {

        protected final String route;
        protected final String step;
        protected final int level;
        protected final double atMeters;
        protected final long offeredAt;

        public Prompt(String route, String step, int level, double atMeters, long offeredAt) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(step, "step");
            this.route = route;
            this.step = step;
            this.level = level;
            this.atMeters = atMeters;
            this.offeredAt = offeredAt;
        }

        public final String getRoute() { return route; }
        public final String component1() { return route; }
        public final String getStep() { return step; }
        public final String component2() { return step; }
        public final int getLevel() { return level; }
        public final int component3() { return level; }
        public final double getAtMeters() { return atMeters; }
        public final double component4() { return atMeters; }
        public final long getOfferedAt() { return offeredAt; }
        public final long component5() { return offeredAt; }
        public final dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt copy(String route, String step, int level, double atMeters, long offeredAt) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(step, "step");
            return new dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt(route, step, level, atMeters, offeredAt);
        }

        public static dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt copy$default(dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt self, String route, String step, int level, double atMeters, long offeredAt,
                int mask, Object marker) {
            if ((mask & 1) != 0) route = self.route;
            if ((mask & 2) != 0) step = self.step;
            if ((mask & 4) != 0) level = self.level;
            if ((mask & 8) != 0) atMeters = self.atMeters;
            if ((mask & 16) != 0) offeredAt = self.offeredAt;
            return self.copy(route, step, level, atMeters, offeredAt);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt)) return false;
            dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt o = (dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt) other;
            if (!Intrinsics.areEqual(route, o.route)) return false;
            if (!Intrinsics.areEqual(step, o.step)) return false;
            if (level != o.level) return false;
            if (Double.compare(atMeters, o.atMeters) != 0) return false;
            if (offeredAt != o.offeredAt) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = route.hashCode();
            result = result * 31 + step.hashCode();
            result = result * 31 + level;
            result = result * 31 + Double.hashCode(atMeters);
            result = result * 31 + Long.hashCode(offeredAt);
            return result;
        }

        @Override public String toString() {
            return "Prompt(route=" + route
                + ", step=" + step
                + ", level=" + level
                + ", atMeters=" + atMeters
                + ", offeredAt=" + offeredAt
                + ")";
        }
    }
}
