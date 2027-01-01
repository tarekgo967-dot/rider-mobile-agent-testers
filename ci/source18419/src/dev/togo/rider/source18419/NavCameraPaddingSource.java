package dev.togo.rider.source18419;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة NavCamera$Padding (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * NavCamera$Padding في smali غلاف يرث NavCameraPaddingSource.
 */
public class NavCameraPaddingSource {
    protected final int top;
    protected final int bottom;
    protected final int left;
    protected final int right;

    protected NavCameraPaddingSource(int top, int bottom, int left, int right) {
        this.top = top;
        this.bottom = bottom;
        this.left = left;
        this.right = right;
    }

    public final int getTop() { return top; }
    public final int component1() { return top; }
    public final int getBottom() { return bottom; }
    public final int component2() { return bottom; }
    public final int getLeft() { return left; }
    public final int component3() { return left; }
    public final int getRight() { return right; }
    public final int component4() { return right; }
    public final dev.togo.rider.offlinemap.nav.NavCamera.Padding copy(int top, int bottom, int left, int right) {
        return new dev.togo.rider.offlinemap.nav.NavCamera.Padding(top, bottom, left, right);
    }

    public static dev.togo.rider.offlinemap.nav.NavCamera.Padding copy$default(dev.togo.rider.offlinemap.nav.NavCamera.Padding self, int top, int bottom, int left, int right,
            int mask, Object marker) {
        if ((mask & 1) != 0) top = self.top;
        if ((mask & 2) != 0) bottom = self.bottom;
        if ((mask & 4) != 0) left = self.left;
        if ((mask & 8) != 0) right = self.right;
        return self.copy(top, bottom, left, right);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.nav.NavCamera.Padding)) return false;
        dev.togo.rider.offlinemap.nav.NavCamera.Padding o = (dev.togo.rider.offlinemap.nav.NavCamera.Padding) other;
        if (top != o.top) return false;
        if (bottom != o.bottom) return false;
        if (left != o.left) return false;
        if (right != o.right) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = top;
        result = result * 31 + bottom;
        result = result * 31 + left;
        result = result * 31 + right;
        return result;
    }

    @Override public String toString() {
        return "Padding(top=" + top
            + ", bottom=" + bottom
            + ", left=" + left
            + ", right=" + right
            + ")";
    }
}
