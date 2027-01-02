package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.ShiftAlarmPlan;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة ShiftAlarmPlan$Job (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على ['title']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * ShiftAlarmPlan$Job في smali غلاف يرث ShiftAlarmPlan$Job.
 */
public final class ShiftAlarmPlan$Job {
    protected final int id;
    protected final long atMillis;
    protected final long expiresMillis;
    protected final String title;

    public ShiftAlarmPlan$Job(int id, long atMillis, long expiresMillis, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = id;
        this.atMillis = atMillis;
        this.expiresMillis = expiresMillis;
        this.title = title;
    }

    public final int getId() { return id; }
    public final int component1() { return id; }
    public final long getAtMillis() { return atMillis; }
    public final long component2() { return atMillis; }
    public final long getExpiresMillis() { return expiresMillis; }
    public final long component3() { return expiresMillis; }
    public final String getTitle() { return title; }
    public final String component4() { return title; }
    public final ShiftAlarmPlan$Job copy(int id, long atMillis, long expiresMillis, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new ShiftAlarmPlan$Job(id, atMillis, expiresMillis, title);
    }

    public static ShiftAlarmPlan$Job copy$default(ShiftAlarmPlan$Job self, int id, long atMillis, long expiresMillis, String title,
            int mask, Object marker) {
        if ((mask & 1) != 0) id = self.id;
        if ((mask & 2) != 0) atMillis = self.atMillis;
        if ((mask & 4) != 0) expiresMillis = self.expiresMillis;
        if ((mask & 8) != 0) title = self.title;
        return self.copy(id, atMillis, expiresMillis, title);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ShiftAlarmPlan$Job)) return false;
        ShiftAlarmPlan$Job o = (ShiftAlarmPlan$Job) other;
        if (id != o.id) return false;
        if (atMillis != o.atMillis) return false;
        if (expiresMillis != o.expiresMillis) return false;
        if (!Intrinsics.areEqual(title, o.title)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = id;
        result = result * 31 + Long.hashCode(atMillis);
        result = result * 31 + Long.hashCode(expiresMillis);
        result = result * 31 + title.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Job(id=" + id
            + ", atMillis=" + atMillis
            + ", expiresMillis=" + expiresMillis
            + ", title=" + title
            + ")";
    }
}
