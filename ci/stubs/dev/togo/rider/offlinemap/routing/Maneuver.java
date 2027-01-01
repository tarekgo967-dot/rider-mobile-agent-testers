package dev.togo.rider.offlinemap.routing;
/** Stub تجميع فقط: التوقيعات الحقيقية من smali. */
public class Maneuver {
    public String modifier498;
    public String type498;
    private final ManeuverType type;
    private final TurnSide side;
    private final Integer exit;
    private final String roadName;
    public Maneuver(ManeuverType type, TurnSide side, Integer exit, String roadName) {
        this.type = type; this.side = side; this.exit = exit; this.roadName = roadName;
    }
    public ManeuverType getType() { return type; }
    public TurnSide getSide() { return side; }
    public Integer getExit() { return exit; }
    public String getRoadName() { return roadName; }
    public Maneuver copy(ManeuverType t, TurnSide s, Integer e, String r) {
        return new Maneuver(t, s, e, r);
    }
    public static Maneuver copy$default(Maneuver m, ManeuverType t, TurnSide s,
            Integer e, String r, int mask, Object marker) {
        if ((mask & 1) != 0) t = m.type;
        if ((mask & 2) != 0) s = m.side;
        if ((mask & 4) != 0) e = m.exit;
        if ((mask & 8) != 0) r = m.roadName;
        return m.copy(t, s, e, r);
    }
}
