package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.PartPlan;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/**
 * 18439: نقل وحدة PartPlan كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر: action/complete/allHashesMatch/pending/
 * belongsToGeneration/progressText/retryText/tempName بنفس الشروط
 * والنصوص العربية والـcoerceIn وفحوص Intrinsics.
 * PartPlan في smali غلاف يرث PartPlanSource وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص. Action باقية smali زي ما هي.
 */
public class PartPlanSource {
    protected PartPlanSource() {
    }

    public final PartPlan.Action action(PartPlan.Part part,
            long presentBytes) {
        Intrinsics.checkNotNullParameter(part, "part");
        if (presentBytes == part.getSize() && part.getSize() > 0) {
            return PartPlan.Action.KEEP;
        }
        return PartPlan.Action.FETCH;
    }

    public final boolean allHashesMatch(List parts, Map hashes) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(hashes, "hashes");
        for (Object item : parts) {
            PartPlan.Part part = (PartPlan.Part) item;
            String hash = (String) hashes.get(part.getName());
            if (hash == null) hash = "";
            if (!StringsKt.equals(hash, part.getSha256(), true)) {
                return false;
            }
        }
        return true;
    }

    public final boolean belongsToGeneration(long fileGeneration,
            long runGeneration) {
        return fileGeneration == runGeneration;
    }

    public final boolean complete(List parts, Map present) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(present, "present");
        if (parts.isEmpty()) return false;
        for (Object item : parts) {
            PartPlan.Part part = (PartPlan.Part) item;
            Long bytes = (Long) present.get(part.getName());
            long presentBytes = bytes != null ? bytes.longValue() : -1L;
            if (PartPlan.INSTANCE.action(part, presentBytes)
                    != PartPlan.Action.KEEP) {
                return false;
            }
        }
        return true;
    }

    public final List pending(List parts, Map present) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(present, "present");
        List out = new ArrayList();
        for (Object item : parts) {
            PartPlan.Part part = (PartPlan.Part) item;
            Long bytes = (Long) present.get(part.getName());
            long presentBytes = bytes != null ? bytes.longValue() : -1L;
            if (PartPlan.INSTANCE.action(part, presentBytes)
                    == PartPlan.Action.FETCH) {
                out.add(item);
            }
        }
        return out;
    }

    public final String progressText(int index, int count, int percent) {
        int shownIndex = RangesKt.coerceIn(index, 1, Math.max(1, count));
        int shownPercent = RangesKt.coerceIn(percent, 0, 100);
        return "‏بنزّل الجزء " + shownIndex + " من " + count
            + " — " + shownPercent + "%";
    }

    public final String retryText(int index, int count) {
        int shownIndex = RangesKt.coerceIn(index, 1, Math.max(1, count));
        return "‏الجزء " + shownIndex + " فشل، بنعيده";
    }

    public final String tempName(PartPlan.Part part) {
        Intrinsics.checkNotNullParameter(part, "part");
        return part.getName() + ".tmp";
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.PartPlan بنفس الترتيب
    public static dev.togo.rider.offlinemap.PartPlan clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.PartPlan();
    }
}
