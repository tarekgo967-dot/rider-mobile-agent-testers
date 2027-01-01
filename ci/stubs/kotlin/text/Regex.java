package kotlin.text;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/** Stub تجميع فقط: توقيع Kotlin الحقيقي، وسلوك قريب للاختبار المحلي. */
public class Regex {
    private final Pattern pattern;
    public Regex(String pattern) { this.pattern = Pattern.compile(pattern); }
    public boolean matches(CharSequence input) {
        return pattern.matcher(input).matches(); }
    public static MatchResult find$default(Regex regex, CharSequence input,
            int startIndex, int mask, Object marker) {
        Matcher m = regex.pattern.matcher(input);
        if (!m.find(startIndex)) return null;
        List<String> groups = new ArrayList<String>();
        for (int i = 0; i <= m.groupCount(); i++) groups.add(m.group(i));
        final List<String> result = groups;
        return new MatchResult() {
            public List getGroupValues() { return result; }
        };
    }
}
