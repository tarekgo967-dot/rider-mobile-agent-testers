package kotlin.text;
import java.util.List;
/** Stub تجميع فقط. */
public interface MatchResult {
    List getGroupValues();
    Destructured getDestructured();
    class Destructured {
        private final MatchResult match;
        public Destructured(MatchResult match) { this.match = match; }
        public MatchResult getMatch() { return match; }
    }
}
