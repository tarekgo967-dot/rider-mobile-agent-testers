package dev.togo.rider.source18419;

/** 18483: نقل dev.togo.rider.offlinemap.nav.NavFormat$WhenMappings حرفيًا من smali tree182؛ الغلاف بنفس الاسم
 * يرث هذا السورس، والحقل وstatic initializer هنا بنفس ترتيب
 * clinit الأصلي (سابقة MainActivity$WhenMappings في 18474).
 * كونستركتور مفوّض مضاف في الغلاف (الأصل بلا كونستركتور صريح). */
public class NavFormatWhenMappingsSource {

    protected NavFormatWhenMappingsSource() {
    }

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[dev.togo.rider.offlinemap.routing.ManeuverType.values().length];
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.DEPART.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.TURN.ordinal()] = 2;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.SLIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.SHARP.ordinal()] = 4;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.STRAIGHT.ordinal()] = 5;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.UTURN.ordinal()] = 6;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.ROUNDABOUT.ordinal()] = 7;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.EXIT_ROUNDABOUT.ordinal()] = 8;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.MERGE.ordinal()] = 9;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.ON_RAMP.ordinal()] = 10;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.OFF_RAMP.ordinal()] = 11;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.FORK.ordinal()] = 12;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.END_OF_ROAD.ordinal()] = 13;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.routing.ManeuverType.ARRIVE.ordinal()] = 14;
        } catch (NoSuchFieldError unused) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
