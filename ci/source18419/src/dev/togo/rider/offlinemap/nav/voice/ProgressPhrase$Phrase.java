package dev.togo.rider.offlinemap.nav.voice;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة ProgressPhrase$Phrase (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 2 حقلًا بترتيبها، فحوص
 * Intrinsics على ['keys']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * ProgressPhrase$Phrase في smali غلاف يرث ProgressPhrase$Phrase.
 */
public final class ProgressPhrase$Phrase {
    protected final List keys;
    protected final double roundedMeters;

    public ProgressPhrase$Phrase(List keys, double roundedMeters) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.keys = keys;
        this.roundedMeters = roundedMeters;
    }

    public final List getKeys() { return keys; }
    public final List component1() { return keys; }
    public final double getRoundedMeters() { return roundedMeters; }
    public final double component2() { return roundedMeters; }
    public final dev.togo.rider.offlinemap.nav.voice.ProgressPhrase$Phrase copy(List keys, double roundedMeters) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        return new dev.togo.rider.offlinemap.nav.voice.ProgressPhrase$Phrase(keys, roundedMeters);
    }

    public static dev.togo.rider.offlinemap.nav.voice.ProgressPhrase$Phrase copy$default(dev.togo.rider.offlinemap.nav.voice.ProgressPhrase$Phrase self, List keys, double roundedMeters,
            int mask, Object marker) {
        if ((mask & 1) != 0) keys = self.keys;
        if ((mask & 2) != 0) roundedMeters = self.roundedMeters;
        return self.copy(keys, roundedMeters);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.nav.voice.ProgressPhrase$Phrase)) return false;
        dev.togo.rider.offlinemap.nav.voice.ProgressPhrase$Phrase o = (dev.togo.rider.offlinemap.nav.voice.ProgressPhrase$Phrase) other;
        if (!Intrinsics.areEqual(keys, o.keys)) return false;
        if (Double.compare(roundedMeters, o.roundedMeters) != 0) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = keys.hashCode();
        result = result * 31 + Double.hashCode(roundedMeters);
        return result;
    }

    @Override public String toString() {
        return "Phrase(keys=" + keys
            + ", roundedMeters=" + roundedMeters
            + ")";
    }
}
