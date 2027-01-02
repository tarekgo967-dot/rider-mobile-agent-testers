package kotlin.text;
import kotlin.text.MatchResult.Destructured;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/** Stub تجميع فقط: توقيع Kotlin الحقيقي، وسلوك قريب للاختبار المحلي. */
public class Regex {
    private final Pattern pattern;
    public Regex(String pattern) { this.pattern = Pattern.compile(pattern); }
    public Regex(String pattern, RegexOption option) {
        this.pattern = Pattern.compile(pattern,
            option == RegexOption.IGNORE_CASE
                ? Pattern.CASE_INSENSITIVE : 0);
    }
    public boolean containsMatchIn(CharSequence input) {
        return pattern.matcher(input).find();
    }
    public String replace(CharSequence input, String replacement) {
        return pattern.matcher(input).replaceAll(replacement); }
    public boolean matches(CharSequence input) {
        return pattern.matcher(input).matches(); }
    public MatchResult matchEntire(CharSequence input) {
        Matcher m = pattern.matcher(input);
        if (!m.matches()) return null;
        List<String> groups = new ArrayList<String>();
        for (int i = 0; i <= m.groupCount(); i++) groups.add(m.group(i));
        final List<String> result = groups;
        return new MatchResult() {
            public List getGroupValues() { return result; }
            public Destructured getDestructured() { return new Destructured(this); }
        };
    }
    public static MatchResult find$default(Regex regex, CharSequence input,
            int startIndex, int mask, Object marker) {
        Matcher m = regex.pattern.matcher(input);
        if (!m.find(startIndex)) return null;
        List<String> groups = new ArrayList<String>();
        for (int i = 0; i <= m.groupCount(); i++) groups.add(m.group(i));
        final List<String> result = groups;
        return new MatchResult() {
            public List getGroupValues() { return result; }
            public Destructured getDestructured() { return new Destructured(this); }
        };
    }
}
