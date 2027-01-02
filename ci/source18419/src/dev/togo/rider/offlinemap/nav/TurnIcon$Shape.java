package dev.togo.rider.offlinemap.nav;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة TurnIcon$Shape (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 6 حقلًا بترتيبها، فحوص
 * Intrinsics على ['kind', 'leg']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * TurnIcon$Shape في smali غلاف يرث TurnIcon$Shape.
 */
public final class TurnIcon$Shape {
    protected final dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind;
    protected final List leg;
    protected final List arm;
    protected final List head;
    protected final kotlin.Triple circle;
    protected final List pin;

    public TurnIcon$Shape(dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind, List leg, List arm, List head, kotlin.Triple circle, List pin) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(leg, "leg");
        this.kind = kind;
        this.leg = leg;
        this.arm = arm;
        this.head = head;
        this.circle = circle;
        this.pin = pin;
    }

    public final dev.togo.rider.offlinemap.nav.TurnIcon.Kind getKind() { return kind; }
    public final dev.togo.rider.offlinemap.nav.TurnIcon.Kind component1() { return kind; }
    public final List getLeg() { return leg; }
    public final List component2() { return leg; }
    public final List getArm() { return arm; }
    public final List component3() { return arm; }
    public final List getHead() { return head; }
    public final List component4() { return head; }
    public final kotlin.Triple getCircle() { return circle; }
    public final kotlin.Triple component5() { return circle; }
    public final List getPin() { return pin; }
    public final List component6() { return pin; }
    public final dev.togo.rider.offlinemap.nav.TurnIcon$Shape copy(dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind, List leg, List arm, List head, kotlin.Triple circle, List pin) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(leg, "leg");
        return new dev.togo.rider.offlinemap.nav.TurnIcon$Shape(kind, leg, arm, head, circle, pin);
    }

    public static dev.togo.rider.offlinemap.nav.TurnIcon$Shape copy$default(dev.togo.rider.offlinemap.nav.TurnIcon$Shape self, dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind, List leg, List arm, List head, kotlin.Triple circle, List pin,
            int mask, Object marker) {
        if ((mask & 1) != 0) kind = self.kind;
        if ((mask & 2) != 0) leg = self.leg;
        if ((mask & 4) != 0) arm = self.arm;
        if ((mask & 8) != 0) head = self.head;
        if ((mask & 16) != 0) circle = self.circle;
        if ((mask & 32) != 0) pin = self.pin;
        return self.copy(kind, leg, arm, head, circle, pin);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.nav.TurnIcon$Shape)) return false;
        dev.togo.rider.offlinemap.nav.TurnIcon$Shape o = (dev.togo.rider.offlinemap.nav.TurnIcon$Shape) other;
        if (!Intrinsics.areEqual(kind, o.kind)) return false;
        if (!Intrinsics.areEqual(leg, o.leg)) return false;
        if (!Intrinsics.areEqual(arm, o.arm)) return false;
        if (!Intrinsics.areEqual(head, o.head)) return false;
        if (!Intrinsics.areEqual(circle, o.circle)) return false;
        if (!Intrinsics.areEqual(pin, o.pin)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = kind.hashCode();
        result = result * 31 + leg.hashCode();
        result = result * 31 + (arm != null ? arm.hashCode() : 0);
        result = result * 31 + (head != null ? head.hashCode() : 0);
        result = result * 31 + (circle != null ? circle.hashCode() : 0);
        result = result * 31 + (pin != null ? pin.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "Shape(kind=" + kind
            + ", leg=" + leg
            + ", arm=" + arm
            + ", head=" + head
            + ", circle=" + circle
            + ", pin=" + pin
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.nav.TurnIcon$Shape
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ TurnIcon$Shape(dev.togo.rider.offlinemap.nav.TurnIcon.Kind a0, java.util.List a1, java.util.List a2, java.util.List a3, kotlin.Triple a4, java.util.List a5, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3, (mask & 16) != 0 ? null : a4, (mask & 32) != 0 ? null : a5);
    }
}
