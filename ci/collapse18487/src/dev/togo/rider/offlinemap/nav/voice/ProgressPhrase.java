package dev.togo.rider.offlinemap.nav.voice;

import dev.togo.rider.offlinemap.nav.voice.VoiceCatalog;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class ProgressPhrase {


        public ProgressPhrase() {
    }

    private final void number(List out, int value) {
        if (value < 0 || value >= 1000) {
            throw new IllegalArgumentException(("number out of range: " + value).toString());
        }
        if (value >= 100) {
            out.add("progress_n" + ((value / 100) * 100));
            value %= 100;
            if (value == 0) {
                return;
            } else {
                out.add(dev.togo.rider.offlinemap.nav.voice.VoiceCatalog.PROGRESS_AND);
            }
        }
        int i = value % 10;
        if (value < 20 || i == 0) {
            out.add("progress_n" + value);
            return;
        }
        out.add("progress_n" + i);
        out.add(dev.togo.rider.offlinemap.nav.voice.VoiceCatalog.PROGRESS_AND);
        out.add("progress_n" + ((value / 10) * 10));
    }

    private final void integerUnit(List out, int value, String unit) {
        if (value == 1 || value == 2) {
            out.add("progress_" + unit + value);
        } else {
            number(out, value);
            out.add("progress_" + unit + ((3 > value || value >= 11) ? "" : "plural"));
        }
    }

    public final ProgressPhrase.Phrase format(double meters) {
        if (!Double.isInfinite(meters) && !Double.isNaN(meters) && meters > 35.0d && meters <= 999900.0d) {
            ArrayList arrayList = new ArrayList(6);
            arrayList.add(dev.togo.rider.offlinemap.nav.voice.VoiceCatalog.PROGRESS_PREFIX);
            if (meters < 995.0d) {
                int round = (int) (Math.round(meters / 10.0d) * 10);
                if (round == 100) {
                    return new ProgressPhrase.Phrase(CollectionsKt.listOf("d100"), 100.0d);
                }
                ArrayList arrayList2 = arrayList;
                integerUnit(arrayList2, round, "m");
                return new ProgressPhrase.Phrase(VoiceCatalog.INSTANCE.sanitize(arrayList2), round);
            }
            int round2 = (int) Math.round(meters / 100.0d);
            int i = round2 / 10;
            int i2 = round2 % 10;
            if (round2 <= 9999 && i <= 999) {
                if (i2 == 0) {
                    integerUnit(arrayList, i, "km");
                } else if (i2 == 1) {
                    ArrayList arrayList3 = arrayList;
                    number(arrayList3, i);
                    arrayList.add(dev.togo.rider.offlinemap.nav.voice.VoiceCatalog.PROGRESS_POINT);
                    number(arrayList3, 1);
                    arrayList.add(dev.togo.rider.offlinemap.nav.voice.VoiceCatalog.PROGRESS_KM);
                } else {
                    ArrayList arrayList4 = arrayList;
                    number(arrayList4, i);
                    arrayList.add(dev.togo.rider.offlinemap.nav.voice.VoiceCatalog.PROGRESS_KM);
                    arrayList.add(dev.togo.rider.offlinemap.nav.voice.VoiceCatalog.PROGRESS_AND);
                    integerUnit(arrayList4, i2 * 100, "m");
                }
                return new ProgressPhrase.Phrase(VoiceCatalog.INSTANCE.sanitize(arrayList), round2 * 100.0d);
            }
        }
        return null;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.voice.ProgressPhrase بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.nav.voice.ProgressPhrase INSTANCE = new dev.togo.rider.offlinemap.nav.voice.ProgressPhrase();
    public static final class Phrase {

        protected final List keys;
        protected final double roundedMeters;

        public Phrase(List keys, double roundedMeters) {
            Intrinsics.checkNotNullParameter(keys, "keys");
            this.keys = keys;
            this.roundedMeters = roundedMeters;
        }

        public final List getKeys() { return keys; }
        public final List component1() { return keys; }
        public final double getRoundedMeters() { return roundedMeters; }
        public final double component2() { return roundedMeters; }
        public final dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase copy(List keys, double roundedMeters) {
            Intrinsics.checkNotNullParameter(keys, "keys");
            return new dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase(keys, roundedMeters);
        }

        public static dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase copy$default(dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase self, List keys, double roundedMeters,
                int mask, Object marker) {
            if ((mask & 1) != 0) keys = self.keys;
            if ((mask & 2) != 0) roundedMeters = self.roundedMeters;
            return self.copy(keys, roundedMeters);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase)) return false;
            dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase o = (dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase) other;
            if (!Intrinsics.areEqual(keys, o.keys)) return false;
            if (Double.compare(roundedMeters, o.roundedMeters) != 0) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = keys.hashCode();
            result = result * 31 + Double.hashCode(roundedMeters);
            return result;
        }

        @Override public String toString() {
            return "Phrase(keys=" + keys
                + ", roundedMeters=" + roundedMeters
                + ")";
        }
    }
}
