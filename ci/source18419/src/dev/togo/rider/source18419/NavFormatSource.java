package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.EtaFmt;
import dev.togo.rider.offlinemap.nav.RouteStepView;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.TurnSide;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/**
 * 18442: نقل وحدة NavFormat (object) كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر: نفس نصوص instr498/instruction العربية ونفس فروع
 * النوع والمعدّل والطريق، ونفس distance/eta/speed/exitNumber.
 * NavFormat في smali غلاف يرث NavFormatSource وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص.
 */
public class NavFormatSource {
    protected NavFormatSource() {
    }

    public final String instr498(String type, String modifier, String road,
            Integer exit) {
        if (modifier == null || modifier.length() == 0) modifier = "straight";
        String direction = "";
        if (modifier.equals("uturn")) direction = "للخلف";
        else if (modifier.equals("sharp right")) direction = "بحدّة إلى اليمين";
        else if (modifier.equals("right")) direction = "يمينًا";
        else if (modifier.equals("slight right")) direction = "قليلًا إلى اليمين";
        else if (modifier.equals("straight")) direction = "مستقيمًا";
        else if (modifier.equals("slight left")) direction = "قليلًا إلى اليسار";
        else if (modifier.equals("left")) direction = "يسارًا";
        else if (modifier.equals("sharp left")) direction = "بحدّة إلى اليسار";
        String toRoad = "";
        String onRoad = "";
        if (road != null) {
            String trimmed = road.trim();
            if (trimmed.length() != 0) {
                toRoad = " إلى " + trimmed;
                onRoad = " على " + trimmed;
            }
        }
        boolean straight = modifier.equals("straight");
        String turnText = straight ? "تابع مستقيمًا"
            : (modifier.startsWith("slight") ? "انحرف " : "انعطف ") + direction;
        if (type != null) {
            if (type.equals("arrive")) {
                return modifier.equals("left") ? "وجهتك على يسارك"
                    : modifier.equals("right") ? "وجهتك على يمينك"
                    : "وجهتك أمامك";
            }
            if (type.equals("roundabout") || type.equals("rotary")) {
                if (exit != null) {
                    return "عند الدوّار، اسلك المخرج "
                        + exitNumber(exit.intValue()) + toRoad;
                }
                return "ادخل الدوّار" + toRoad;
            }
            if (type.equals("exit roundabout") || type.equals("exit rotary")) {
                return "اخرج من الدوّار" + toRoad;
            }
            if (modifier.equals("uturn")) {
                return "استدر للخلف" + onRoad;
            }
            if (type.equals("merge")) {
                return (straight ? "اندمج مع الطريق"
                    : "اندمج مع الطريق " + direction) + onRoad;
            }
            if (type.equals("on ramp")) {
                return "اسلك المدخل " + direction + onRoad;
            }
            if (type.equals("off ramp")) {
                return "اسلك المخرج " + direction + onRoad;
            }
            if (type.equals("fork")) {
                return (straight ? "عند التفرّع، تابع مستقيمًا"
                    : "عند التفرّع، اتجه " + direction) + onRoad;
            }
            if (type.equals("end of road")) {
                return "في نهاية الطريق، " + turnText + toRoad;
            }
            if (type.equals("turn") || type.equals("roundabout turn")) {
                return turnText + toRoad;
            }
        }
        return (straight ? "تابع مستقيمًا" : "اتجه " + direction) + onRoad;
    }

    public final String instruction(ManeuverType type, TurnSide side,
            Integer exit) {
        boolean left = side == TurnSide.LEFT;
        boolean right = side == TurnSide.RIGHT;
        if (type == ManeuverType.ARRIVE) {
            return left ? "وجهتك على يسارك"
                : right ? "وجهتك على يمينك" : "وجهتك أمامك";
        }
        if (type == ManeuverType.ROUNDABOUT) {
            return exit != null
                ? "عند الدوّار، اسلك المخرج " + exitNumber(exit.intValue())
                : "ادخل الدوّار";
        }
        if (type == ManeuverType.EXIT_ROUNDABOUT) return "اخرج من الدوّار";
        if (type == ManeuverType.UTURN) return "استدر للخلف";
        if (type == ManeuverType.MERGE) {
            return left ? "اندمج مع الطريق يسارًا"
                : right ? "اندمج مع الطريق يمينًا" : "اندمج مع الطريق";
        }
        if (type == ManeuverType.ON_RAMP) {
            return left ? "اسلك المدخل يسارًا"
                : right ? "اسلك المدخل يمينًا" : "اسلك المدخل";
        }
        if (type == ManeuverType.OFF_RAMP) {
            return left ? "اسلك المخرج يسارًا"
                : right ? "اسلك المخرج يمينًا" : "اسلك المخرج";
        }
        if (type == ManeuverType.FORK) {
            return left ? "عند التفرّع، اتجه يسارًا"
                : right ? "عند التفرّع، اتجه يمينًا"
                : "عند التفرّع، تابع مستقيمًا";
        }
        if (type == ManeuverType.END_OF_ROAD) {
            return left ? "في نهاية الطريق، انعطف يسارًا"
                : right ? "في نهاية الطريق، انعطف يمينًا"
                : "في نهاية الطريق، تابع مستقيمًا";
        }
        if (type == ManeuverType.SLIGHT) {
            return left ? "انحرف قليلًا إلى اليسار" : "انحرف قليلًا إلى اليمين";
        }
        if (type == ManeuverType.SHARP) {
            return left ? "انعطف بحدّة إلى اليسار" : "انعطف بحدّة إلى اليمين";
        }
        if (type == ManeuverType.TURN) {
            return left ? "انعطف يسارًا"
                : right ? "انعطف يمينًا" : "تابع مستقيمًا";
        }
        return left ? "اتجه يسارًا" : right ? "اتجه يمينًا" : "تابع مستقيمًا";
    }

    public final String instructionWithRoad(RouteStepView step) {
        String type498 = step.type498;
        if (type498 != null && type498.length() != 0) {
            return instr498(type498, step.modifier498, step.getRoadName(),
                step.getExit());
        }
        String instruction = instruction(step.getType(), step.getSide(),
            step.getExit());
        String roadName = step.getRoadName();
        if (roadName == null) return instruction;
        String trimmed = roadName.trim();
        if (trimmed.length() == 0) return instruction;
        ManeuverType type = step.getType();
        return instruction + ((type == ManeuverType.MERGE
            || type == ManeuverType.ON_RAMP || type == ManeuverType.OFF_RAMP
            || type == ManeuverType.FORK || type == ManeuverType.UTURN
            || type == ManeuverType.STRAIGHT || type == ManeuverType.DEPART)
            ? " على " : " إلى ") + trimmed;
    }

    public final String distance(double meters) {
        if (Double.isInfinite(meters) || Double.isNaN(meters) || meters < 0.0d) {
            return "—";
        }
        if (meters < 25.0d) return "الآن";
        if (meters < 1000.0d) {
            return Math.max(10, MathKt.roundToInt(meters / 10.0d) * 10) + " م";
        }
        double km = meters / 1000.0d;
        String value;
        if (km < 9.95d) {
            value = String.format(Locale.US, "%.1f", Double.valueOf(km));
            Intrinsics.checkNotNullExpressionValue(value, "format(...)");
        } else {
            value = String.valueOf(MathKt.roundToInt(km));
        }
        return value + " كم";
    }

    public final String shortDistance(double meters) {
        return distance(meters);
    }

    public final String eta(double seconds, double meters, String clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        if (Double.isInfinite(seconds) || Double.isNaN(seconds) || seconds < 0.0d) {
            return "—";
        }
        return EtaFmt.humanMin(Math.max(MathKt.roundToInt(seconds / 60.0d), 1))
            + " · " + distance(meters) + " · " + clock;
    }

    public final String speed(double metersPerSecond) {
        if (Double.isInfinite(metersPerSecond) || Double.isNaN(metersPerSecond)
                || metersPerSecond <= 0.0d) {
            return "0";
        }
        return String.valueOf(MathKt.roundToInt(metersPerSecond * 3.6d));
    }

    public final String exitNumber(int exit) {
        switch (exit) {
            case 1: return "الأول";
            case 2: return "الثاني";
            case 3: return "الثالث";
            case 4: return "الرابع";
            case 5: return "الخامس";
            case 6: return "السادس";
            case 7: return "السابع";
            case 8: return "الثامن";
            case 9: return "التاسع";
            case 10: return "العاشر";
            default: return String.valueOf(exit);
        }
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.NavFormat بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.NavFormat clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.NavFormat();
    }
}
