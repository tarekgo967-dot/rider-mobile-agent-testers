package dev.togo.rider.source18419;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة Maneuver (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على ['type', 'side']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * حقول جسم إضافية ['modifier498', 'type498'] بنفس الوصول.
 * Maneuver في smali غلاف يرث ManeuverSource.
 */
public class ManeuverSource {
    protected final dev.togo.rider.offlinemap.routing.ManeuverType type;
    protected final dev.togo.rider.offlinemap.routing.TurnSide side;
    protected final Integer exit;
    protected final String roadName;
    public String modifier498;
    public String type498;

    protected ManeuverSource(dev.togo.rider.offlinemap.routing.ManeuverType type, dev.togo.rider.offlinemap.routing.TurnSide side, Integer exit, String roadName) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(side, "side");
        this.type = type;
        this.side = side;
        this.exit = exit;
        this.roadName = roadName;
    }

    public final dev.togo.rider.offlinemap.routing.ManeuverType getType() { return type; }
    public final dev.togo.rider.offlinemap.routing.ManeuverType component1() { return type; }
    public final dev.togo.rider.offlinemap.routing.TurnSide getSide() { return side; }
    public final dev.togo.rider.offlinemap.routing.TurnSide component2() { return side; }
    public final Integer getExit() { return exit; }
    public final Integer component3() { return exit; }
    public final String getRoadName() { return roadName; }
    public final String component4() { return roadName; }
    public final dev.togo.rider.offlinemap.routing.Maneuver copy(dev.togo.rider.offlinemap.routing.ManeuverType type, dev.togo.rider.offlinemap.routing.TurnSide side, Integer exit, String roadName) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(side, "side");
        return new dev.togo.rider.offlinemap.routing.Maneuver(type, side, exit, roadName);
    }

    public static dev.togo.rider.offlinemap.routing.Maneuver copy$default(dev.togo.rider.offlinemap.routing.Maneuver self, dev.togo.rider.offlinemap.routing.ManeuverType type, dev.togo.rider.offlinemap.routing.TurnSide side, Integer exit, String roadName,
            int mask, Object marker) {
        if ((mask & 1) != 0) type = self.type;
        if ((mask & 2) != 0) side = self.side;
        if ((mask & 4) != 0) exit = self.exit;
        if ((mask & 8) != 0) roadName = self.roadName;
        return self.copy(type, side, exit, roadName);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.routing.Maneuver)) return false;
        dev.togo.rider.offlinemap.routing.Maneuver o = (dev.togo.rider.offlinemap.routing.Maneuver) other;
        if (!Intrinsics.areEqual(type, o.type)) return false;
        if (!Intrinsics.areEqual(side, o.side)) return false;
        if (!Intrinsics.areEqual(exit, o.exit)) return false;
        if (!Intrinsics.areEqual(roadName, o.roadName)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = type.hashCode();
        result = result * 31 + side.hashCode();
        result = result * 31 + (exit != null ? exit.hashCode() : 0);
        result = result * 31 + (roadName != null ? roadName.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "Maneuver(type=" + type
            + ", side=" + side
            + ", exit=" + exit
            + ", roadName=" + roadName
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.routing.Maneuver
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ ManeuverSource(dev.togo.rider.offlinemap.routing.ManeuverType a0, dev.togo.rider.offlinemap.routing.TurnSide a1, java.lang.Integer a2, java.lang.String a3, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3);
    }
}
