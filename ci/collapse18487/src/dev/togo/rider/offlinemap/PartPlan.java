package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class PartPlan {

    public PartPlan() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.PartPlan INSTANCE = new dev.togo.rider.offlinemap.PartPlan();
        public static enum Action {
            KEEP, FETCH;
            private static final kotlin.enums.EnumEntries $ENTRIES =
                kotlin.enums.EnumEntriesKt.enumEntries(values());
            public static kotlin.enums.EnumEntries getEntries() {
                return $ENTRIES;
            }
        }
    public static final class Part {

        protected final String name;
        protected final long size;
        protected final String sha256;

        public Part(String name, long size, String sha256) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            this.name = name;
            this.size = size;
            this.sha256 = sha256;
        }

        public final String getName() { return name; }
        public final String component1() { return name; }
        public final long getSize() { return size; }
        public final long component2() { return size; }
        public final String getSha256() { return sha256; }
        public final String component3() { return sha256; }
        public final PartPlan.Part copy(String name, long size, String sha256) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            return new PartPlan.Part(name, size, sha256);
        }

        public static PartPlan.Part copy$default(PartPlan.Part self, String name, long size, String sha256,
                int mask, Object marker) {
            if ((mask & 1) != 0) name = self.name;
            if ((mask & 2) != 0) size = self.size;
            if ((mask & 4) != 0) sha256 = self.sha256;
            return self.copy(name, size, sha256);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof PartPlan.Part)) return false;
            PartPlan.Part o = (PartPlan.Part) other;
            if (!Intrinsics.areEqual(name, o.name)) return false;
            if (size != o.size) return false;
            if (!Intrinsics.areEqual(sha256, o.sha256)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = name.hashCode();
            result = result * 31 + Long.hashCode(size);
            result = result * 31 + sha256.hashCode();
            return result;
        }

        @Override public String toString() {
            return "Part(name=" + name
                + ", size=" + size
                + ", sha256=" + sha256
                + ")";
        }
    }
}
