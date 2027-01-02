package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.voice.ProgressPhrase;
import dev.togo.rider.offlinemap.nav.voice.VoiceCatalog;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/**
 * 18446: نقل وحدة ProgressPhrase كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس number/integerUnit/format بعتباتها (35<meters<=999900، 995، 100→d100) وعبارات progress_*؛ Phrase فضلت غلاف سورس 18441، وsanitize من VoiceCatalog.INSTANCE زي الأصل.
 * ProgressPhrase في smali غلاف يرث ProgressPhraseObjectSource وبيحتفظ بـINSTANCE وclinit
 * والكونستركتور الخاص بنفس التوقيع الأصلي.
 */
/* loaded from: classes.dex */
public class ProgressPhraseObjectSource {

        protected ProgressPhraseObjectSource() {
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
                out.add(VoiceCatalogSource.PROGRESS_AND);
            }
        }
        int i = value % 10;
        if (value < 20 || i == 0) {
            out.add("progress_n" + value);
            return;
        }
        out.add("progress_n" + i);
        out.add(VoiceCatalogSource.PROGRESS_AND);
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
            arrayList.add(VoiceCatalogSource.PROGRESS_PREFIX);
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
                    arrayList.add(VoiceCatalogSource.PROGRESS_POINT);
                    number(arrayList3, 1);
                    arrayList.add(VoiceCatalogSource.PROGRESS_KM);
                } else {
                    ArrayList arrayList4 = arrayList;
                    number(arrayList4, i);
                    arrayList.add(VoiceCatalogSource.PROGRESS_KM);
                    arrayList.add(VoiceCatalogSource.PROGRESS_AND);
                    integerUnit(arrayList4, i2 * 100, "m");
                }
                return new ProgressPhrase.Phrase(VoiceCatalog.INSTANCE.sanitize(arrayList), round2 * 100.0d);
            }
        }
        return null;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.voice.ProgressPhrase بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.voice.ProgressPhrase clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.voice.ProgressPhrase();
    }
}
