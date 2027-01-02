package dev.togo.rider.offlinemap.routing;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة OsrmEngine$Outcome$Ok (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 2 حقلًا بترتيبها، فحوص
 * Intrinsics على ['primary', 'alternatives']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * OsrmEngine$Outcome$Ok في smali غلاف يرث OsrmEngine$Outcome$Ok.
 */
public final class OsrmEngine$Outcome$Ok extends dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome {
    protected final dev.togo.rider.offlinemap.routing.BrouterRoute primary;
    protected final List alternatives;

    public OsrmEngine$Outcome$Ok(dev.togo.rider.offlinemap.routing.BrouterRoute primary, List alternatives) {
        super((kotlin.jvm.internal.DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(alternatives, "alternatives");
        this.primary = primary;
        this.alternatives = alternatives;
    }

    public final dev.togo.rider.offlinemap.routing.BrouterRoute getPrimary() { return primary; }
    public final dev.togo.rider.offlinemap.routing.BrouterRoute component1() { return primary; }
    public final List getAlternatives() { return alternatives; }
    public final List component2() { return alternatives; }
    public final dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Ok copy(dev.togo.rider.offlinemap.routing.BrouterRoute primary, List alternatives) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(alternatives, "alternatives");
        return new dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Ok(primary, alternatives);
    }

    public static dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Ok copy$default(dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Ok self, dev.togo.rider.offlinemap.routing.BrouterRoute primary, List alternatives,
            int mask, Object marker) {
        if ((mask & 1) != 0) primary = self.primary;
        if ((mask & 2) != 0) alternatives = self.alternatives;
        return self.copy(primary, alternatives);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Ok)) return false;
        dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Ok o = (dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Ok) other;
        if (!Intrinsics.areEqual(primary, o.primary)) return false;
        if (!Intrinsics.areEqual(alternatives, o.alternatives)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = primary.hashCode();
        result = result * 31 + alternatives.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Ok(primary=" + primary
            + ", alternatives=" + alternatives
            + ")";
    }
}
