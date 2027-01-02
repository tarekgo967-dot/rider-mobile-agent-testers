package dev.togo.rider.offlinemap.routing;

import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.TurnSide;
import dev.togo.rider.source18419.*;
import java.util.List;
import java.util.Locale;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class VoiceHintMapper {

    private static final Regex EXIT =
        new Regex("(?:exit|مخرج)\\s*(\\d{1,2})");
    private static final Regex NUMBER =
        new Regex("\\b(\\d{1,2})(?:st|nd|rd|th)?\\b");
    private static final Regex TRAILING_EXIT =
        new Regex("(\\d{1,2})$");

    public VoiceHintMapper() {
    }

    public final Maneuver map(String command, int exitNumber,
            Double angleDegrees, String roadName) {
        Maneuver result = mapInner(command, exitNumber, angleDegrees);
        if (roadName != null && !StringsKt.isBlank(roadName)) {
            result = Maneuver.copy$default(result, null, null, null,
                roadName, 7, null);
        }
        return result;
    }

    protected final Maneuver mapInner(String command, int exitNumber,
            Double angleDegrees) {
        String text = StringsKt.trim(command == null ? "" : command)
            .toString();
        String upper = text.toUpperCase(Locale.ROOT);
        Maneuver coded = code(upper, exitNumber);
        if (coded != null) return coded;
        String lower = text.toLowerCase(Locale.ROOT);
        if (StringsKt.isBlank(lower)) return byAngle(angleDegrees);
        Integer exit = null;
        if (exitNumber >= 1 && exitNumber < 21) {
            exit = Integer.valueOf(exitNumber);
        } else {
            exit = regexExit(EXIT, lower);
            if (exit == null) {
                Integer number = regexExit(NUMBER, lower);
                if (number != null && number.intValue() >= 1
                        && number.intValue() < 21) {
                    exit = number;
                }
            }
        }
        TurnSide side = sideOf(lower);
        if (side == null) side = sideFromAngle(angleDegrees);
        if (contains(lower, "roundabout") || contains(lower, "rotary")
                || contains(lower, "دوّار") || contains(lower, "دوار")) {
            if (exit != null) {
                return new Maneuver(ManeuverType.ROUNDABOUT, side, exit,
                    null);
            }
            if (contains(lower, "exit roundabout")
                    || contains(lower, "leave the roundabout")
                    || contains(lower, "اخرج من الدوّار")) {
                return new Maneuver(ManeuverType.EXIT_ROUNDABOUT, side,
                    null, null);
            }
            return new Maneuver(ManeuverType.ROUNDABOUT, side, null,
                null);
        }
        if (contains(lower, "u-turn") || contains(lower, "uturn")
                || contains(lower, "turn around")
                || contains(lower, "استدر")) {
            return new Maneuver(ManeuverType.UTURN, TurnSide.NONE, null,
                null);
        }
        if (contains(lower, "end of road")
                || contains(lower, "end of the road")
                || contains(lower, "نهاية الطريق")) {
            return new Maneuver(ManeuverType.END_OF_ROAD, side, null,
                null);
        }
        if (contains(lower, "fork") || contains(lower, "keep")
                || contains(lower, "تفرّع") || contains(lower, "تفرع")) {
            return new Maneuver(ManeuverType.FORK, side, null, null);
        }
        if (contains(lower, "merge") || contains(lower, "اندمج")) {
            return new Maneuver(ManeuverType.MERGE, side, null, null);
        }
        if (contains(lower, "ramp") || contains(lower, "مدخل")
                || contains(lower, "مخرج")) {
            boolean off = contains(lower, "off")
                || contains(lower, "exit") || contains(lower, "مخرج");
            return new Maneuver(
                off ? ManeuverType.OFF_RAMP : ManeuverType.ON_RAMP,
                side, null, null);
        }
        if (contains(lower, "take the exit")
                || contains(lower, "leave the road")) {
            return new Maneuver(ManeuverType.OFF_RAMP, side, null, null);
        }
        if (contains(lower, "sharp") || contains(lower, "بحدّة")
                || contains(lower, "بحدة")) {
            return new Maneuver(ManeuverType.SHARP, side, null, null);
        }
        if (contains(lower, "slight") || contains(lower, "قليلًا")
                || contains(lower, "قليلا")) {
            return new Maneuver(ManeuverType.SLIGHT, side, null, null);
        }
        if (contains(lower, "straight") || contains(lower, "continue")
                || contains(lower, "مستقيم")) {
            return new Maneuver(ManeuverType.STRAIGHT, TurnSide.NONE,
                null, null);
        }
        if (contains(lower, "turn") || contains(lower, "left")
                || contains(lower, "right")
                || contains(lower, "انعطف")) {
            return new Maneuver(ManeuverType.TURN, side, null, null);
        }
        return byAngle(angleDegrees);
    }

    private static boolean contains(String text, String part) {
        return StringsKt.contains$default(text, part, false, 2, null);
    }

    private static Integer regexExit(Regex regex, String text) {
        MatchResult match = Regex.find$default(regex, text, 0, 2, null);
        if (match == null) return null;
        List groups = match.getGroupValues();
        if (groups == null) return null;
        String value = (String) groups.get(1);
        if (value == null) return null;
        return StringsKt.toIntOrNull(value);
    }

    private Maneuver code(String upper, int exitNumber) {
        if (upper.length() == 0) return null;
        for (int i = 0; i < upper.length(); i++) {
            if (Character.isLowerCase(upper.charAt(i))) return null;
        }
        String letters = upper;
        for (int i = 0; i < upper.length(); i++) {
            if (!Character.isLetter(upper.charAt(i))) {
                letters = upper.substring(0, i);
                break;
            }
        }
        Integer exit = regexExit(TRAILING_EXIT, upper);
        if (exitNumber >= 1 && exitNumber < 21) {
            exit = Integer.valueOf(exitNumber);
        }
        if ("B4".equals(upper) || "C3".equals(upper)
                || "C4".equals(upper) || "C5".equals(upper)) {
            return new Maneuver(ManeuverType.STRAIGHT, TurnSide.NONE,
                null, null);
        }
        if ("TL".equals(letters)) {
            return new Maneuver(ManeuverType.TURN, TurnSide.LEFT, null,
                null);
        }
        if ("TR".equals(letters)) {
            return new Maneuver(ManeuverType.TURN, TurnSide.RIGHT, null,
                null);
        }
        if ("TLU".equals(letters)) {
            return new Maneuver(ManeuverType.TURN, TurnSide.LEFT, null,
                null);
        }
        if ("TRU".equals(letters)) {
            return new Maneuver(ManeuverType.TURN, TurnSide.RIGHT, null,
                null);
        }
        if ("TSHL".equals(letters)) {
            return new Maneuver(ManeuverType.SHARP, TurnSide.LEFT, null,
                null);
        }
        if ("TSHR".equals(letters)) {
            return new Maneuver(ManeuverType.SHARP, TurnSide.RIGHT, null,
                null);
        }
        if ("TSLL".equals(letters)) {
            return new Maneuver(ManeuverType.SLIGHT, TurnSide.LEFT, null,
                null);
        }
        if ("TSLR".equals(letters)) {
            return new Maneuver(ManeuverType.SLIGHT, TurnSide.RIGHT,
                null, null);
        }
        if ("KL".equals(letters)) {
            return new Maneuver(ManeuverType.FORK, TurnSide.LEFT, null,
                null);
        }
        if ("KR".equals(letters)) {
            return new Maneuver(ManeuverType.FORK, TurnSide.RIGHT, null,
                null);
        }
        if ("TU".equals(letters)) {
            return new Maneuver(ManeuverType.UTURN, TurnSide.NONE, null,
                null);
        }
        if ("OFFR".equals(letters)) {
            return new Maneuver(ManeuverType.OFF_RAMP, TurnSide.NONE,
                null, null);
        }
        if ("RNDB".equals(letters)) {
            return new Maneuver(ManeuverType.ROUNDABOUT, TurnSide.NONE,
                exit, null);
        }
        if ("RNLB".equals(letters)) {
            return new Maneuver(ManeuverType.ROUNDABOUT, TurnSide.LEFT,
                exit, null);
        }
        if ("EL".equals(letters)) {
            return new Maneuver(ManeuverType.OFF_RAMP, TurnSide.LEFT,
                null, null);
        }
        if ("ER".equals(letters)) {
            return new Maneuver(ManeuverType.OFF_RAMP, TurnSide.RIGHT,
                null, null);
        }
        if ("END".equals(letters)) {
            return new Maneuver(ManeuverType.END_OF_ROAD, TurnSide.NONE,
                null, null);
        }
        if ("BL".equals(letters)) {
            return new Maneuver(ManeuverType.STRAIGHT, TurnSide.NONE,
                null, null);
        }
        return null;
    }

    public final Maneuver arrive() {
        return new Maneuver(ManeuverType.ARRIVE, TurnSide.NONE, null,
            null);
    }

    public final Maneuver depart() {
        return new Maneuver(ManeuverType.DEPART, TurnSide.NONE, null,
            null);
    }

    private TurnSide sideOf(String text) {
        if (contains(text, "left") || contains(text, "يسار")) {
            return TurnSide.LEFT;
        }
        if (contains(text, "right") || contains(text, "يمين")) {
            return TurnSide.RIGHT;
        }
        return null;
    }

    private TurnSide sideFromAngle(Double angleDegrees) {
        if (angleDegrees == null) return TurnSide.NONE;
        if (angleDegrees.doubleValue() > 0.0) return TurnSide.RIGHT;
        if (angleDegrees.doubleValue() < 0.0) return TurnSide.LEFT;
        return TurnSide.NONE;
    }

    private Maneuver byAngle(Double angleDegrees) {
        if (angleDegrees == null
                || Double.isInfinite(angleDegrees.doubleValue())
                || Double.isNaN(angleDegrees.doubleValue())) {
            return new Maneuver(ManeuverType.STRAIGHT, TurnSide.NONE,
                null, null);
        }
        TurnSide side = sideFromAngle(angleDegrees);
        double abs = Math.abs(angleDegrees.doubleValue());
        if (abs >= 150.0) {
            return new Maneuver(ManeuverType.UTURN, TurnSide.NONE, null,
                null);
        }
        if (abs < 12.0) {
            return new Maneuver(ManeuverType.STRAIGHT, TurnSide.NONE,
                null, null);
        }
        if (abs < 35.0) {
            return new Maneuver(ManeuverType.SLIGHT, side, null, null);
        }
        if (abs < 100.0) {
            return new Maneuver(ManeuverType.TURN, side, null, null);
        }
        return new Maneuver(ManeuverType.SHARP, side, null, null);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.routing.VoiceHintMapper بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.routing.VoiceHintMapper INSTANCE = new dev.togo.rider.offlinemap.routing.VoiceHintMapper();
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static dev.togo.rider.offlinemap.routing.Maneuver map$default(dev.togo.rider.offlinemap.routing.VoiceHintMapper a0, java.lang.String a1, int a2, java.lang.Double a3, java.lang.String a4, int a5, java.lang.Object a6) {
        dev.togo.rider.offlinemap.routing.Maneuver v0 = dev.togo.rider.source18419.RemainingDefaults18482Source.VoiceHintMapperDefault.map$default(a0, a1, a2, a3, a4, a5, a6);
        return v0;
    }
    static dev.togo.rider.offlinemap.routing.Maneuver mapInner$default(dev.togo.rider.offlinemap.routing.VoiceHintMapper a0, java.lang.String a1, int a2, java.lang.Double a3, int a4, java.lang.Object a5) {
        int p4 = a4 & 0x4;
        if (p4 != 0) a3 = null;
        dev.togo.rider.offlinemap.routing.Maneuver p0 = a0.mapInner(a1, a2, a3);
        return p0;
    }
}
