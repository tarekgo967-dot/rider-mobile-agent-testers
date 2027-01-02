package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.routing.ManeuverType;

/**
 * 18455: نقل ManeuverTypeNames (object في nav) من smali
 * إلى سورس Java مترجم؛ INSTANCE وclinit في الغلاف،
 * والثوابت التسعة الخاصة وgetters بنفس الترتيب والقيم.
 */
public class ManeuverTypeNamesSource {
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

    protected ManeuverTypeNamesSource() {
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
    public static dev.togo.rider.offlinemap.nav.ManeuverTypeNames clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.ManeuverTypeNames();
    }
}
