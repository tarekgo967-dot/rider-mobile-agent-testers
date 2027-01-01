import dev.togo.rider.offlinemap.First102;
import dev.togo.rider.offlinemap.Offline102;
import dev.togo.rider.source18419.BootView;
import dev.togo.rider.source18419.DeleteView;
import dev.togo.rider.source18419.FirstView;
import dev.togo.rider.source18419.OfflineView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Units18426Test {
    static int n = 0;
    static void eq(Object a, Object b, String name) {
        n++; if (a == null ? b != null : !a.equals(b))
            throw new AssertionError(name + ": " + a + " != " + b);
    }
    static void ok(boolean c, String name) { n++; if (!c) throw new AssertionError(name); }

    public static void main(String[] args) throws Exception {
        // First102.applyFirst كما في smali
        First102.firstId = null; First102.unconfirmed = null;
        eq(FirstView.applyFirst(new ArrayList(Arrays.asList("a", "b"))), 0, "no first");
        First102.firstId = "b";
        ArrayList ids = new ArrayList(Arrays.asList("a", "b", "c"));
        eq(FirstView.applyFirst(ids), 0, "move first result");
        eq(ids.toString(), "[b, a, c]", "move first order");
        First102.unconfirmed = new HashSet(Arrays.asList("b"));
        ArrayList ids2 = new ArrayList(Arrays.asList("a", "b"));
        eq(FirstView.applyFirst(ids2), 1, "unconfirmed result");
        eq(ids2.toString(), "[a, b]", "unconfirmed no move");
        First102.firstId = "z";
        eq(FirstView.applyFirst(ids2), 0, "first not in list");
        eq(FirstView.applyFirst(null), 0, "null list");

        // Offline102.isStale يقرأ حقل smali الستاتيك
        Offline102.stale = true;
        ok(OfflineView.isStale(), "stale true");
        Offline102.stale = false;
        ok(!OfflineView.isStale(), "stale false");

        // توقيعات الوحدات المنقولة
        ok(BootView.class.getMethod("checkReason", android.content.Context.class)
            .getReturnType() == String.class, "boot checkReason");
        ok(DeleteView.class.getMethod("section", android.content.Context.class,
            android.graphics.Typeface.class).getReturnType() == android.view.View.class,
            "delete section");
        ok(OfflineView.class.getMethod("onFresh", android.content.Context.class,
            java.util.List.class) != null, "offline onFresh");

        System.out.println("Units18426Test OK cases=" + n);
    }
}
