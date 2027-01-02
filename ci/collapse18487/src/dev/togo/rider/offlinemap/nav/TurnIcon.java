package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.TurnSide;
import dev.togo.rider.source18419.*;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class TurnIcon {

    public static final float VIEWBOX = 64.0f;

    public TurnIcon() {
    }

    public final float angleDegrees(ManeuverType type, TurnSide side) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(side, "side");
        switch (type) {
            case TURN:
            case END_OF_ROAD:
                return side == TurnSide.LEFT ? -90.0f : 90.0f;
            case SLIGHT:
            case FORK:
                return side == TurnSide.LEFT ? -40.0f : 40.0f;
            case SHARP:
                return side == TurnSide.LEFT ? -135.0f : 135.0f;
            case UTURN:
                return 180.0f;
            default:
                return 0.0f;
        }
    }

    public final TurnIcon.Shape shape(ManeuverType type, TurnSide side) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(side, "side");
        Float centre = Float.valueOf(32.0f);
        Float valueOf = Float.valueOf(22.0f);
        if (type == ManeuverType.ARRIVE) {
            return new TurnIcon.Shape(TurnIcon.Kind.PIN,
                    CollectionsKt.emptyList(), null, null, null,
                    CollectionsKt.listOf(new Pair[]{
                            TuplesKt.to(centre, Float.valueOf(8.0f)),
                            TuplesKt.to(Float.valueOf(18.0f), valueOf),
                            TuplesKt.to(centre, Float.valueOf(54.0f)),
                            TuplesKt.to(Float.valueOf(46.0f), valueOf)}),
                    28, null);
        }
        if (type == ManeuverType.UTURN) {
            return new TurnIcon.Shape(TurnIcon.Kind.UTURN,
                    CollectionsKt.listOf(new Pair[]{
                            TuplesKt.to(Float.valueOf(42.0f),
                                    Float.valueOf(58.0f)),
                            TuplesKt.to(Float.valueOf(42.0f),
                                    Float.valueOf(25.0f)),
                            TuplesKt.to(valueOf, Float.valueOf(25.0f)),
                            TuplesKt.to(valueOf, Float.valueOf(37.0f))}),
                    null,
                    CollectionsKt.listOf(new Pair[]{
                            TuplesKt.to(Float.valueOf(12.0f),
                                    Float.valueOf(36.0f)),
                            TuplesKt.to(centre, Float.valueOf(36.0f)),
                            TuplesKt.to(valueOf, Float.valueOf(50.0f))}),
                    null, null, 52, null);
        }
        boolean roundabout = type == ManeuverType.ROUNDABOUT
                || type == ManeuverType.EXIT_ROUNDABOUT;
        double radians = Math.toRadians(angleDegrees(type, side));
        float sin = (float) Math.sin(radians);
        float cos = (float) Math.cos(radians);
        if (roundabout) {
            float f = sin * 10.0f;
            float f2 = cos * 10.0f;
            float f3 = (sin * 22.0f) + 32.0f;
            float f4 = 40.0f - (22.0f * cos);
            float f5 = cos * 11.0f;
            float f6 = sin * 11.0f;
            return new TurnIcon.Shape(TurnIcon.Kind.ROUNDABOUT,
                    CollectionsKt.listOf(new Pair[]{
                            TuplesKt.to(centre, Float.valueOf(60.0f)),
                            TuplesKt.to(centre, Float.valueOf(50.0f))}),
                    CollectionsKt.listOf(new Pair[]{
                            TuplesKt.to(Float.valueOf(f + 32.0f),
                                    Float.valueOf(40.0f - f2)),
                            TuplesKt.to(Float.valueOf(f3),
                                    Float.valueOf(f4))}),
                    CollectionsKt.listOf(new Pair[]{
                            TuplesKt.to(Float.valueOf(f3 + f),
                                    Float.valueOf(f4 - f2)),
                            TuplesKt.to(Float.valueOf(f3 + f5),
                                    Float.valueOf(f4 + f6)),
                            TuplesKt.to(Float.valueOf(f3 - f5),
                                    Float.valueOf(f4 - f6))}),
                    new Triple(centre, Float.valueOf(40.0f),
                            Float.valueOf(10.0f)),
                    null, 32, null);
        }
        float f7 = (sin * 22.0f) + 32.0f;
        float f8 = 36.0f - (22.0f * cos);
        float f9 = cos * 11.0f;
        float f10 = sin * 11.0f;
        return new TurnIcon.Shape(TurnIcon.Kind.ARROW,
                CollectionsKt.listOf(new Pair[]{
                        TuplesKt.to(centre, Float.valueOf(60.0f)),
                        TuplesKt.to(centre, Float.valueOf(36.0f))}),
                CollectionsKt.listOf(new Pair[]{
                        TuplesKt.to(centre, Float.valueOf(36.0f)),
                        TuplesKt.to(Float.valueOf(f7), Float.valueOf(f8))}),
                CollectionsKt.listOf(new Pair[]{
                        TuplesKt.to(Float.valueOf((sin * 10.0f) + f7),
                                Float.valueOf(f8 - (10.0f * cos))),
                        TuplesKt.to(Float.valueOf(f7 + f9),
                                Float.valueOf(f8 + f10)),
                        TuplesKt.to(Float.valueOf(f7 - f9),
                                Float.valueOf(f8 - f10))}),
                null, null, 48, null);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.TurnIcon بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.nav.TurnIcon INSTANCE = new dev.togo.rider.offlinemap.nav.TurnIcon();
        public static enum Kind {
            ARROW, ROUNDABOUT, UTURN, PIN;
            private static final kotlin.enums.EnumEntries $ENTRIES =
                kotlin.enums.EnumEntriesKt.enumEntries(values());
            public static kotlin.enums.EnumEntries getEntries() {
                return $ENTRIES;
            }
        }
    public static final class Shape {

        protected final dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind;
        protected final List leg;
        protected final List arm;
        protected final List head;
        protected final kotlin.Triple circle;
        protected final List pin;

        public Shape(dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind, List leg, List arm, List head, kotlin.Triple circle, List pin) {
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
        public final dev.togo.rider.offlinemap.nav.TurnIcon.Shape copy(dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind, List leg, List arm, List head, kotlin.Triple circle, List pin) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(leg, "leg");
            return new dev.togo.rider.offlinemap.nav.TurnIcon.Shape(kind, leg, arm, head, circle, pin);
        }

        public static dev.togo.rider.offlinemap.nav.TurnIcon.Shape copy$default(dev.togo.rider.offlinemap.nav.TurnIcon.Shape self, dev.togo.rider.offlinemap.nav.TurnIcon.Kind kind, List leg, List arm, List head, kotlin.Triple circle, List pin,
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
            if (!(other instanceof dev.togo.rider.offlinemap.nav.TurnIcon.Shape)) return false;
            dev.togo.rider.offlinemap.nav.TurnIcon.Shape o = (dev.togo.rider.offlinemap.nav.TurnIcon.Shape) other;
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

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.nav.TurnIcon.Shape
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Shape(dev.togo.rider.offlinemap.nav.TurnIcon.Kind a0, java.util.List a1, java.util.List a2, java.util.List a3, kotlin.Triple a4, java.util.List a5, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3, (mask & 16) != 0 ? null : a4, (mask & 32) != 0 ? null : a5);
        }
    }
}
