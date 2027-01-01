package dev.togo.rider.source18419;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة PromptPolicy$Prompt (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 5 حقلًا بترتيبها، فحوص
 * Intrinsics على ['route', 'step']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * PromptPolicy$Prompt في smali غلاف يرث PromptPolicyPromptSource.
 */
public class PromptPolicyPromptSource {
    protected final String route;
    protected final String step;
    protected final int level;
    protected final double atMeters;
    protected final long offeredAt;

    protected PromptPolicyPromptSource(String route, String step, int level, double atMeters, long offeredAt) {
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
