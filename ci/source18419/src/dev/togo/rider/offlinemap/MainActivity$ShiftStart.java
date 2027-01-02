package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة MainActivity$ShiftStart (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * MainActivity$ShiftStart في smali غلاف يرث MainActivity$ShiftStart.
 */
public final class MainActivity$ShiftStart {
    protected final boolean ok;
    protected final boolean reconciled;
    protected final String error;
    protected final String message;

    public MainActivity$ShiftStart(boolean ok, boolean reconciled, String error, String message) {
        this.ok = ok;
        this.reconciled = reconciled;
        this.error = error;
        this.message = message;
    }

    public final boolean getOk() { return ok; }
    public final boolean component1() { return ok; }
    public final boolean getReconciled() { return reconciled; }
    public final boolean component2() { return reconciled; }
    public final String getError() { return error; }
    public final String component3() { return error; }
    public final String getMessage() { return message; }
    public final String component4() { return message; }
    public final MainActivity$ShiftStart copy(boolean ok, boolean reconciled, String error, String message) {
        return new MainActivity$ShiftStart(ok, reconciled, error, message);
    }

    public static MainActivity$ShiftStart copy$default(MainActivity$ShiftStart self, boolean ok, boolean reconciled, String error, String message,
            int mask, Object marker) {
        if ((mask & 1) != 0) ok = self.ok;
        if ((mask & 2) != 0) reconciled = self.reconciled;
        if ((mask & 4) != 0) error = self.error;
        if ((mask & 8) != 0) message = self.message;
        return self.copy(ok, reconciled, error, message);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MainActivity$ShiftStart)) return false;
        MainActivity$ShiftStart o = (MainActivity$ShiftStart) other;
        if (ok != o.ok) return false;
        if (reconciled != o.reconciled) return false;
        if (!Intrinsics.areEqual(error, o.error)) return false;
        if (!Intrinsics.areEqual(message, o.message)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Boolean.hashCode(ok);
        result = result * 31 + Boolean.hashCode(reconciled);
        result = result * 31 + (error != null ? error.hashCode() : 0);
        result = result * 31 + (message != null ? message.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "ShiftStart(ok=" + ok
            + ", reconciled=" + reconciled
            + ", error=" + error
            + ", message=" + message
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.MainActivity$ShiftStart
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ MainActivity$ShiftStart(boolean a0, boolean a1, java.lang.String a2, java.lang.String a3, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, (mask & 2) != 0 ? false : a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3);
    }
}
