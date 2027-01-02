package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class ManeuverTypeNames {

    private static final ManeuverType STRAIGHT = ManeuverType.STRAIGHT;
    private static final ManeuverType TURN = ManeuverType.TURN;
    private static final ManeuverType SLIGHT = ManeuverType.SLIGHT;
    private static final ManeuverType SHARP = ManeuverType.SHARP;
    private static final ManeuverType UTURN = ManeuverType.UTURN;
    private static final ManeuverType FORK = ManeuverType.FORK;
    private static final ManeuverType END_OF_ROAD = ManeuverType.END_OF_ROAD;
    private static final ManeuverType ROUNDABOUT = ManeuverType.ROUNDABOUT;
    private static final ManeuverType EXIT_ROUNDABOUT =
            ManeuverType.EXIT_ROUNDABOUT;

    public ManeuverTypeNames() {
    }

    public final ManeuverType getSTRAIGHT() {
        return STRAIGHT;
    }

    public final ManeuverType getTURN() {
        return TURN;
    }

    public final ManeuverType getSLIGHT() {
        return SLIGHT;
    }

    public final ManeuverType getSHARP() {
        return SHARP;
    }

    public final ManeuverType getUTURN() {
        return UTURN;
    }

    public final ManeuverType getFORK() {
        return FORK;
    }

    public final ManeuverType getEND_OF_ROAD() {
        return END_OF_ROAD;
    }

    public final ManeuverType getROUNDABOUT() {
        return ROUNDABOUT;
    }

    public final ManeuverType getEXIT_ROUNDABOUT() {
        return EXIT_ROUNDABOUT;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.ManeuverTypeNames بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.nav.ManeuverTypeNames INSTANCE = new dev.togo.rider.offlinemap.nav.ManeuverTypeNames();
}
