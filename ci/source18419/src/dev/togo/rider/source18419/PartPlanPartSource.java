package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.PartPlan;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة PartPlan$Part (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على ['name', 'sha256']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * PartPlan$Part في smali غلاف يرث PartPlanPartSource.
 */
public class PartPlanPartSource {
    protected final String name;
    protected final long size;
    protected final String sha256;

    protected PartPlanPartSource(String name, long size, String sha256) {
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
