import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.AccountPage;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.AssignmentsPage;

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
        ok(dev.togo.rider.offlinemap.AccountPage.class.getSuperclass().getName()
            .equals("android.widget.FrameLayout"), "Account superclass");
        for (String s : new String[] {"close", "getOnBack", "getOnRetry",
                "getRiderName", "isPageOpen", "open", "render",
                "setOnBack", "setOnRetry", "setRiderName"}) {
            pub(dev.togo.rider.offlinemap.AccountPage.class, s);
        }
        Method render = dev.togo.rider.offlinemap.AccountPage.class.getDeclaredMethod("render",
            WalletPage.Summary.class, String.class);
        ok(render.getReturnType() == void.class, "Account render void");
        ok(dev.togo.rider.offlinemap.AccountPage.class.getDeclaredMethod("getOnBack")
            .getReturnType() == Function0.class, "Account onBack F0");
        ok(dev.togo.rider.offlinemap.AccountPage.class.getDeclaredMethod("getOnRetry")
            .getReturnType() == Function0.class, "Account onRetry F0");
        ok(dev.togo.rider.offlinemap.AccountPage.class.getDeclaredMethod("getRiderName")
            .getReturnType() == String.class, "Account riderName String");
        ok(dev.togo.rider.offlinemap.AccountPage.class.getDeclaredMethod("isPageOpen")
            .getReturnType() == boolean.class, "Account isPageOpen bool");
        // واجهة AssignmentsPageView = واجهة AssignmentsPage الأصلية
        ok(dev.togo.rider.offlinemap.AssignmentsPage.class.getSuperclass().getName()
            .equals("android.widget.FrameLayout"), "Assign superclass");
        for (String s : new String[] {"close", "getOnBack", "getOnCall",
                "getOnMap", "getOnRefresh", "getOnReport", "getOnWhatsApp",
                "isPageOpen", "open", "render", "setOnBack", "setOnCall",
                "setOnMap", "setOnRefresh", "setOnReport", "setOnWhatsApp"}) {
            pub(dev.togo.rider.offlinemap.AssignmentsPage.class, s);
        }
        Method render2 = dev.togo.rider.offlinemap.AssignmentsPage.class.getDeclaredMethod(
            "render", List.class, String.class, boolean.class);
        ok(render2.getReturnType() == void.class, "Assign render void");
        ok(dev.togo.rider.offlinemap.AssignmentsPage.class.getDeclaredMethod("getOnCall")
            .getReturnType() == Function1.class, "Assign onCall F1");
        ok(dev.togo.rider.offlinemap.AssignmentsPage.class.getDeclaredMethod("getOnMap")
            .getReturnType() == Function2.class, "Assign onMap F2");
        ok(dev.togo.rider.offlinemap.AssignmentsPage.class.getDeclaredMethod("getOnReport")
            .getReturnType() == Function1.class, "Assign onReport F1");
        ok(dev.togo.rider.offlinemap.AssignmentsPage.class.getDeclaredMethod("getOnWhatsApp")
            .getReturnType() == Function1.class, "Assign onWhatsApp F1");
        ok(dev.togo.rider.offlinemap.AssignmentsPage.class.getDeclaredMethod("isPageOpen")
            .getReturnType() == boolean.class, "Assign isPageOpen bool");
        System.out.println("Units18432Test OK " + n);
    }
}
