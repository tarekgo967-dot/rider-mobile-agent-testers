import dev.togo.rider.source18419.InstapayView;

public class InstapayViewTest {
    static int n = 0;
    static void ok(boolean c, String name) { n++; if (!c) throw new AssertionError(name); }

    public static void main(String[] args) throws Exception {
        ok(InstapayView.class.getMethod("attach",
            dev.togo.rider.offlinemap.SupportSheet.class,
            android.widget.LinearLayout.class,
            android.graphics.Typeface.class) != null, "attach signature");
        ok(InstapayView.class.getMethod("onResult",
            dev.togo.rider.offlinemap.MainActivity.class, int.class, int.class,
            android.content.Intent.class).getReturnType() == boolean.class,
            "onResult signature");
        ok(InstapayView.class.getMethod("scaleTo", android.graphics.Bitmap.class,
            int.class).getReturnType() == android.graphics.Bitmap.class,
            "scaleTo signature");
        ok(InstapayView.class.getMethod("isSeen", android.content.Context.class,
            String.class).getReturnType() == boolean.class, "isSeen signature");
        System.out.println("InstapayViewTest OK cases=" + n);
    }
}
