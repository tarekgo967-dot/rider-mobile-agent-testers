package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.ShiftCountsCompanionSource;
import dev.togo.rider.source18419.ShiftCountsSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث سورس 18440،
 * وCompanion غلاف smali يرث ShiftCountsCompanionSource (18448). */
public class ShiftCounts extends ShiftCountsSource {
    public static final Companion Companion = new Companion(null);
    public static class Companion extends ShiftCountsCompanionSource {
        private Companion() { super(); }
        public Companion(DefaultConstructorMarker marker) { super(); }
    }
    public ShiftCounts(int doneToday, int activeInShift) { super(doneToday, activeInShift); }
}
