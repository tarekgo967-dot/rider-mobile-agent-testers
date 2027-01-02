package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.voice.VoiceCatalog;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.TurnSide;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18442: نقل وحدة VoiceCatalog (object) كاملة من smali إلى سورس Java
 * مترجم، تكافؤ سطر بسطر: نفس ثوابت الكليبات ونفس substitutes
 * وdistanceClips وMANEUVER_CLIPS بنفس الترتيب، ونفس فروع
 * maneuverClip/roundaboutPrompt/arrivalPrompt/sanitize.
 * VoiceCatalog في smali غلاف يرث VoiceCatalogSource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص.
 */
public class VoiceCatalogSource {
    public static final String ARRIVED = "arrived";
    public static final String ARRIVE_AHEAD = "arrive_ahead";
    public static final String ARRIVE_LEFT = "arrive_left";
    public static final String ARRIVE_RIGHT = "arrive_right";
    public static final String ARRIVE_SOON = "arrive_soon";
    public static final String NEXT_ORDER = "next_order";
    public static final String PROGRESS_AND = "progress_and";
    public static final String PROGRESS_KM = "progress_km";
    public static final String PROGRESS_KM1 = "progress_km1";
    public static final String PROGRESS_KM2 = "progress_km2";
    public static final String PROGRESS_KMPLURAL = "progress_kmplural";
    public static final String PROGRESS_M = "progress_m";
    public static final String PROGRESS_M1 = "progress_m1";
    public static final String PROGRESS_M2 = "progress_m2";
    public static final String PROGRESS_MPLURAL = "progress_mplural";
    public static final String PROGRESS_POINT = "progress_point";
    public static final String PROGRESS_PREFIX = "progress_prefix";
    public static final String REROUTE = "reroute";
    public static final String START_NAV = "start_nav";

    private static final Map substitutes = buildSubstitutes();
    private static final Set distanceClips = new LinkedHashSet(Arrays.asList(
        Integer.valueOf(50), Integer.valueOf(60), Integer.valueOf(70),
        Integer.valueOf(80), Integer.valueOf(90), Integer.valueOf(100),
        Integer.valueOf(150), Integer.valueOf(200), Integer.valueOf(250),
        Integer.valueOf(300), Integer.valueOf(350), Integer.valueOf(400),
        Integer.valueOf(450), Integer.valueOf(500)));
    private static final Set MANEUVER_CLIPS = new LinkedHashSet(Arrays.asList(
        "turn_left", "turn_right", "straight", "slight_left", "slight_right",
        "sharp_left", "sharp_right", "uturn", "fork_left", "fork_right",
        "fork_straight", "merge_left", "merge_right", "on_ramp_left",
        "on_ramp_right", "off_ramp_left", "off_ramp_right", "rb_base",
        "rb_exit", ARRIVED, ARRIVE_LEFT, ARRIVE_RIGHT));

    private static Map buildSubstitutes() {
        LinkedHashMap map = new LinkedHashMap();
        map.put("ord_6", Collections.singletonList("progress_n6"));
        map.put("ord_8", Collections.singletonList("progress_n8"));
        map.put(PROGRESS_M, Collections.singletonList(PROGRESS_MPLURAL));
        map.put(PROGRESS_KM, Collections.singletonList(PROGRESS_KMPLURAL));
        map.put(PROGRESS_M1, Arrays.asList("progress_n1", PROGRESS_MPLURAL));
        map.put(PROGRESS_M2, Arrays.asList("progress_n2", PROGRESS_MPLURAL));
        map.put(PROGRESS_AND, Collections.emptyList());
        map.put("progress_n100", Collections.emptyList());
        return map;
    }

    protected VoiceCatalogSource() {
    }

    public static void getPROGRESS_AND$annotations() {
    }

    public static void getPROGRESS_KM$annotations() {
    }

    public static void getPROGRESS_M$annotations() {
    }

    public static void getPROGRESS_M1$annotations() {
    }

    public static void getPROGRESS_M2$annotations() {
    }

    public final List sanitize(List keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        ArrayList result = new ArrayList(keys.size());
        for (Object item : keys) {
            String key = (String) item;
            List replacement = (List) substitutes.get(key);
            if (replacement == null) result.add(key);
            else result.addAll(replacement);
        }
        return result;
    }

    public final Set distanceClips() {
        return distanceClips;
    }

    public final String distanceClip(int meters) {
        if (distanceClips.contains(Integer.valueOf(meters))) {
            return (meters < 100 ? "d0" : "d") + meters;
        }
        return null;
    }

    public final String maneuverClip(Maneuver maneuver) {
        Intrinsics.checkNotNullParameter(maneuver, "maneuver");
        ManeuverType type = maneuver.getType();
        TurnSide side = maneuver.getSide();
        if (type == ManeuverType.TURN) {
            if (side == TurnSide.LEFT) return "turn_left";
            if (side == TurnSide.RIGHT) return "turn_right";
            if (side == TurnSide.NONE) return "straight";
            throw new NoWhenBranchMatchedException();
        }
        if (type == ManeuverType.SLIGHT) {
            if (side == TurnSide.LEFT) return "slight_left";
            if (side == TurnSide.RIGHT) return "slight_right";
            if (side == TurnSide.NONE) return "straight";
            throw new NoWhenBranchMatchedException();
        }
        if (type == ManeuverType.SHARP) {
            if (side == TurnSide.LEFT) return "sharp_left";
            if (side == TurnSide.RIGHT) return "sharp_right";
            if (side == TurnSide.NONE) return "straight";
            throw new NoWhenBranchMatchedException();
        }
        if (type == ManeuverType.UTURN) return "uturn";
        if (type == ManeuverType.STRAIGHT) return "straight";
        if (type == ManeuverType.FORK) {
            if (side == TurnSide.LEFT) return "fork_left";
            if (side == TurnSide.RIGHT) return "fork_right";
            if (side == TurnSide.NONE) return "fork_straight";
            throw new NoWhenBranchMatchedException();
        }
        if (type == ManeuverType.MERGE) {
            if (side == TurnSide.LEFT) return "merge_left";
            if (side == TurnSide.RIGHT) return "merge_right";
            if (side == TurnSide.NONE) return "merge";
            throw new NoWhenBranchMatchedException();
        }
        if (type == ManeuverType.ON_RAMP) {
            if (side == TurnSide.LEFT) return "on_ramp_left";
            if (side == TurnSide.RIGHT) return "on_ramp_right";
            if (side == TurnSide.NONE) return "on_ramp";
            throw new NoWhenBranchMatchedException();
        }
        if (type == ManeuverType.OFF_RAMP) {
            if (side == TurnSide.LEFT) return "off_ramp_left";
            if (side == TurnSide.RIGHT) return "off_ramp_right";
            if (side == TurnSide.NONE) return "off_ramp";
            throw new NoWhenBranchMatchedException();
        }
        if (type == ManeuverType.END_OF_ROAD) {
            if (side == TurnSide.LEFT) return "eor_left";
            if (side == TurnSide.RIGHT) return "eor_right";
            if (side == TurnSide.NONE) return "eor_straight";
            throw new NoWhenBranchMatchedException();
        }
        if (type == ManeuverType.ROUNDABOUT) return "rb_base";
        if (type == ManeuverType.EXIT_ROUNDABOUT) return "rb_exit";
        if (type == ManeuverType.DEPART) return START_NAV;
        if (type == ManeuverType.ARRIVE) return null;
        throw new NoWhenBranchMatchedException();
    }

    public final int clipMeters(int meters) {
        if (meters <= 0) return 0;
        int step = meters < 100 ? 10 : 50;
        return ((meters + (step / 2)) / step) * step;
    }

    public final boolean isManeuverClip(String clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        return MANEUVER_CLIPS.contains(clip);
    }

    public static List maneuverPrompt$default(VoiceCatalog self,
            Maneuver maneuver, int meters, boolean withDistance, int mask,
            Object marker) {
        if ((mask & 4) != 0) withDistance = true;
        return self.maneuverPrompt(maneuver, meters, withDistance);
    }

    public final List maneuverPrompt(Maneuver maneuver, int meters,
            boolean withDistance) {
        Intrinsics.checkNotNullParameter(maneuver, "maneuver");
        ArrayList result = new ArrayList(2);
        if (withDistance) {
            String clip = distanceClip(clipMeters(meters));
            if (clip != null) result.add(clip);
        }
        String clip = maneuverClip(maneuver);
        if (clip != null) result.add(clip);
        return sanitize(result);
    }

    public final List roundaboutPrompt(Maneuver maneuver, int meters) {
        Intrinsics.checkNotNullParameter(maneuver, "maneuver");
        ArrayList result = new ArrayList(4);
        String clip = distanceClip(meters);
        if (clip != null) result.add(clip);
        result.add("rb_base");
        Integer exit = maneuver.getExit();
        if (exit != null && exit.intValue() >= 1 && exit.intValue() <= 10) {
            result.add("ord_" + exit);
        }
        result.add("rb_exit");
        return sanitize(result);
    }

    public final List arrivalPrompt(TurnSide side) {
        Intrinsics.checkNotNullParameter(side, "side");
        List result;
        if (side == TurnSide.LEFT) {
            result = Arrays.asList(ARRIVE_LEFT, ARRIVED);
        } else if (side == TurnSide.RIGHT) {
            result = Arrays.asList(ARRIVE_RIGHT, ARRIVED);
        } else if (side == TurnSide.NONE) {
            result = Arrays.asList(ARRIVE_AHEAD, ARRIVED);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return sanitize(result);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.voice.VoiceCatalog بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.voice.VoiceCatalog clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.voice.VoiceCatalog();
    }
}
