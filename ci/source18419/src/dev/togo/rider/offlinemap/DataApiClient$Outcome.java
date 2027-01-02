package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.DataApiClient;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة DataApiClient$Outcome (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * DataApiClient$Outcome في smali غلاف يرث DataApiClient$Outcome.
 */
public final class DataApiClient$Outcome {
    protected final boolean ok;
    protected final String error;
    protected final org.json.JSONObject row;

    public DataApiClient$Outcome(boolean ok, String error, org.json.JSONObject row) {
        this.ok = ok;
        this.error = error;
        this.row = row;
    }

    public final boolean getOk() { return ok; }
    public final boolean component1() { return ok; }
    public final String getError() { return error; }
    public final String component2() { return error; }
    public final org.json.JSONObject getRow() { return row; }
    public final org.json.JSONObject component3() { return row; }
    public final DataApiClient$Outcome copy(boolean ok, String error, org.json.JSONObject row) {
        return new DataApiClient$Outcome(ok, error, row);
    }

    public static DataApiClient$Outcome copy$default(DataApiClient$Outcome self, boolean ok, String error, org.json.JSONObject row,
            int mask, Object marker) {
        if ((mask & 1) != 0) ok = self.ok;
        if ((mask & 2) != 0) error = self.error;
        if ((mask & 4) != 0) row = self.row;
        return self.copy(ok, error, row);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof DataApiClient$Outcome)) return false;
        DataApiClient$Outcome o = (DataApiClient$Outcome) other;
        if (ok != o.ok) return false;
        if (!Intrinsics.areEqual(error, o.error)) return false;
        if (!Intrinsics.areEqual(row, o.row)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Boolean.hashCode(ok);
        result = result * 31 + (error != null ? error.hashCode() : 0);
        result = result * 31 + (row != null ? row.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "Outcome(ok=" + ok
            + ", error=" + error
            + ", row=" + row
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.DataApiClient$Outcome
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ DataApiClient$Outcome(boolean a0, java.lang.String a1, org.json.JSONObject a2, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, (mask & 2) != 0 ? null : a1, (mask & 4) != 0 ? null : a2);
    }
}
