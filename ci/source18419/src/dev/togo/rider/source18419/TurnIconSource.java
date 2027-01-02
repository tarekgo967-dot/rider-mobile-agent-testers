package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.TurnIcon;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.TurnSide;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18457: نقل TurnIcon (عنقود C3) من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا أي تغيير أيقونة انعطاف: VIEWBOX وangleDegrees
 * (jadx فشل فيها فأُعيدت من smali/WhenMappings حرفيًا: TURN
 * وEND_OF_ROAD ‏∓90، SLIGHT وFORK ‏∓40، SHARP ‏∓135، UTURN
 * ‏180، وغيرها 0) وshape بنفس النقاط والماسكات (28/52/32/48).
 * TurnIcon في smali غلاف يرث هذا السورس وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص؛ Kind enum سورس بنفس الاسم
 * الكامل في classes5 بترتيب ARROW/ROUNDABOUT/UTURN/PIN،
 * وShape فضلت غلاف سورس 18441، وWhenMappings اتحذفت لأن
 * مرجعها الوحيد كان angleDegrees القديمة.
 */
public class TurnIconSource {
    public static final float VIEWBOX = 64.0f;

    protected TurnIconSource() {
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

    public final TurnIcon$Shape shape(ManeuverType type, TurnSide side) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(side, "side");
        Float centre = Float.valueOf(32.0f);
        Float valueOf = Float.valueOf(22.0f);
        if (type == ManeuverType.ARRIVE) {
            return new TurnIcon$Shape(TurnIcon.Kind.PIN,
                    CollectionsKt.emptyList(), null, null, null,
                    CollectionsKt.listOf(new Pair[]{
                            TuplesKt.to(centre, Float.valueOf(8.0f)),
                            TuplesKt.to(Float.valueOf(18.0f), valueOf),
                            TuplesKt.to(centre, Float.valueOf(54.0f)),
                            TuplesKt.to(Float.valueOf(46.0f), valueOf)}),
                    28, null);
        }
        if (type == ManeuverType.UTURN) {
            return new TurnIcon$Shape(TurnIcon.Kind.UTURN,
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
            return new TurnIcon$Shape(TurnIcon.Kind.ROUNDABOUT,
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
        return new TurnIcon$Shape(TurnIcon.Kind.ARROW,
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
    public static dev.togo.rider.offlinemap.nav.TurnIcon clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.TurnIcon();
    }
}
