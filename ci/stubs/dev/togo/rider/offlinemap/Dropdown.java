package dev.togo.rider.offlinemap;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import kotlin.jvm.functions.Function0;
/** Stub تجميع فقط: التوقيعات الحقيقية من smali. */
public class Dropdown extends FrameLayout {
    public enum Pointer { DIAMOND, NONE, TRAPEZOID }
    public Dropdown(Context context) { super(context); }
    public static boolean viewContains(android.view.View view, float x, float y) { return false; }
    public boolean cardContains(float x, float y) { return false; }
    public LinearLayout getCard() { return null; }
    public LinearLayout getHeader() { return null; }
    public LinearLayout getList() { return null; }
    public void hide() { }
    public void setBottomSafety(boolean b) { }
    public void setCardPadding(int i) { }
    public void setDurationMs(int i) { }
    public void setInsetDp(int i) { }
    public void setOnDismiss(Function0 f) { }
    public void setPointerKind(Pointer p) { }
    public void setRadiusDp(int i) { }
    public void setScrimOn(boolean b) { }
    public void setScrimTopPx(int i) { }
    public void setShowBorder(boolean b) { }
    public void setStartScale(float f) { }
    public void settleForShots$app_release() { }
    public void show(int topPx, int pointerPx) { }
}
