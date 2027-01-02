package dev.togo.rider.offlinemap.routing;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة RouteBuilder$RawHint (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 6 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * RouteBuilder$RawHint في smali غلاف يرث RouteBuilder$RawHint.
 */
public final class RouteBuilder$RawHint {
    protected final double seconds;
    protected final String command;
    protected final int exit;
    protected final int nodeIndex;
    protected final Double angleDegrees;
    protected final String roadName;

    public RouteBuilder$RawHint(double seconds, String command, int exit, int nodeIndex, Double angleDegrees, String roadName) {
        this.seconds = seconds;
        this.command = command;
        this.exit = exit;
        this.nodeIndex = nodeIndex;
        this.angleDegrees = angleDegrees;
        this.roadName = roadName;
    }

    public final double getSeconds() { return seconds; }
    public final double component1() { return seconds; }
    public final String getCommand() { return command; }
    public final String component2() { return command; }
    public final int getExit() { return exit; }
    public final int component3() { return exit; }
    public final int getNodeIndex() { return nodeIndex; }
    public final int component4() { return nodeIndex; }
    public final Double getAngleDegrees() { return angleDegrees; }
    public final Double component5() { return angleDegrees; }
    public final String getRoadName() { return roadName; }
    public final String component6() { return roadName; }
    public final dev.togo.rider.offlinemap.routing.RouteBuilder$RawHint copy(double seconds, String command, int exit, int nodeIndex, Double angleDegrees, String roadName) {
        return new dev.togo.rider.offlinemap.routing.RouteBuilder$RawHint(seconds, command, exit, nodeIndex, angleDegrees, roadName);
    }

    public static dev.togo.rider.offlinemap.routing.RouteBuilder$RawHint copy$default(dev.togo.rider.offlinemap.routing.RouteBuilder$RawHint self, double seconds, String command, int exit, int nodeIndex, Double angleDegrees, String roadName,
            int mask, Object marker) {
        if ((mask & 1) != 0) seconds = self.seconds;
        if ((mask & 2) != 0) command = self.command;
        if ((mask & 4) != 0) exit = self.exit;
        if ((mask & 8) != 0) nodeIndex = self.nodeIndex;
        if ((mask & 16) != 0) angleDegrees = self.angleDegrees;
        if ((mask & 32) != 0) roadName = self.roadName;
        return self.copy(seconds, command, exit, nodeIndex, angleDegrees, roadName);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.routing.RouteBuilder$RawHint)) return false;
        dev.togo.rider.offlinemap.routing.RouteBuilder$RawHint o = (dev.togo.rider.offlinemap.routing.RouteBuilder$RawHint) other;
        if (Double.compare(seconds, o.seconds) != 0) return false;
        if (!Intrinsics.areEqual(command, o.command)) return false;
        if (exit != o.exit) return false;
        if (nodeIndex != o.nodeIndex) return false;
        if (!Intrinsics.areEqual(angleDegrees, o.angleDegrees)) return false;
        if (!Intrinsics.areEqual(roadName, o.roadName)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Double.hashCode(seconds);
        result = result * 31 + (command != null ? command.hashCode() : 0);
        result = result * 31 + exit;
        result = result * 31 + nodeIndex;
        result = result * 31 + (angleDegrees != null ? angleDegrees.hashCode() : 0);
        result = result * 31 + (roadName != null ? roadName.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "RawHint(seconds=" + seconds
            + ", command=" + command
            + ", exit=" + exit
            + ", nodeIndex=" + nodeIndex
            + ", angleDegrees=" + angleDegrees
            + ", roadName=" + roadName
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.routing.RouteBuilder$RawHint
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ RouteBuilder$RawHint(double a0, java.lang.String a1, int a2, int a3, java.lang.Double a4, java.lang.String a5, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, (mask & 8) != 0 ? -1 : a3, (mask & 16) != 0 ? null : a4, (mask & 32) != 0 ? null : a5);
    }
}
