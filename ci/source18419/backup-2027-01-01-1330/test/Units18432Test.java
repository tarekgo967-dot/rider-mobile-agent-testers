import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.source18419.AccountView;
import dev.togo.rider.source18419.AssignmentsPageView;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public class Units18432Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void pub(Class<?> cls, String name) {
        boolean found = false;
        for (Method m : cls.getDeclaredMethods()) {
            if (m.getName().equals(name)
                    && Modifier.isPublic(m.getModifiers())) found = true;
        }
        ok(found, cls.getSimpleName() + " public " + name);
    }

    public static void main(String[] args) throws Exception {
        // واجهة AccountView = واجهة AccountPage الأصلية في smali
        ok(AccountView.class.getSuperclass().getName()
            .equals("android.widget.FrameLayout"), "Account superclass");
        for (String s : new String[] {"close", "getOnBack", "getOnRetry",
                "getRiderName", "isPageOpen", "open", "render",
                "setOnBack", "setOnRetry", "setRiderName"}) {
            pub(AccountView.class, s);
        }
        Method render = AccountView.class.getDeclaredMethod("render",
            WalletPage.Summary.class, String.class);
        ok(render.getReturnType() == void.class, "Account render void");
        ok(AccountView.class.getDeclaredMethod("getOnBack")
            .getReturnType() == Function0.class, "Account onBack F0");
        ok(AccountView.class.getDeclaredMethod("getOnRetry")
            .getReturnType() == Function0.class, "Account onRetry F0");
        ok(AccountView.class.getDeclaredMethod("getRiderName")
            .getReturnType() == String.class, "Account riderName String");
        ok(AccountView.class.getDeclaredMethod("isPageOpen")
            .getReturnType() == boolean.class, "Account isPageOpen bool");
        // واجهة AssignmentsPageView = واجهة AssignmentsPage الأصلية
        ok(AssignmentsPageView.class.getSuperclass().getName()
            .equals("android.widget.FrameLayout"), "Assign superclass");
        for (String s : new String[] {"close", "getOnBack", "getOnCall",
                "getOnMap", "getOnRefresh", "getOnReport", "getOnWhatsApp",
                "isPageOpen", "open", "render", "setOnBack", "setOnCall",
                "setOnMap", "setOnRefresh", "setOnReport", "setOnWhatsApp"}) {
            pub(AssignmentsPageView.class, s);
        }
        Method render2 = AssignmentsPageView.class.getDeclaredMethod(
            "render", List.class, String.class, boolean.class);
        ok(render2.getReturnType() == void.class, "Assign render void");
        ok(AssignmentsPageView.class.getDeclaredMethod("getOnCall")
            .getReturnType() == Function1.class, "Assign onCall F1");
        ok(AssignmentsPageView.class.getDeclaredMethod("getOnMap")
            .getReturnType() == Function2.class, "Assign onMap F2");
        ok(AssignmentsPageView.class.getDeclaredMethod("getOnReport")
            .getReturnType() == Function1.class, "Assign onReport F1");
        ok(AssignmentsPageView.class.getDeclaredMethod("getOnWhatsApp")
            .getReturnType() == Function1.class, "Assign onWhatsApp F1");
        ok(AssignmentsPageView.class.getDeclaredMethod("isPageOpen")
            .getReturnType() == boolean.class, "Assign isPageOpen bool");
        System.out.println("Units18432Test OK " + n);
    }
}
