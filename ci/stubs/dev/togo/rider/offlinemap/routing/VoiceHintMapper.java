package dev.togo.rider.offlinemap.routing;
import dev.togo.rider.source18419.VoiceHintSource;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث VoiceHintSource. */
public class VoiceHintMapper extends VoiceHintSource {
    public static final VoiceHintMapper INSTANCE = new VoiceHintMapper();
    private VoiceHintMapper() { super(); }
    public static Maneuver map$default(VoiceHintMapper self, String command,
            int exitNumber, Double angleDegrees, String roadName, int mask,
            Object marker) {
        if ((mask & 4) != 0) angleDegrees = null;
        if ((mask & 8) != 0) roadName = null;
        return self.map(command, exitNumber, angleDegrees, roadName);
    }
}
