import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.WalletPage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Calendar;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public class Units18433Test {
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
        // واجهة WalletView = واجهة WalletPage الأصلية في smali
        ok(dev.togo.rider.offlinemap.WalletPage.class.getSuperclass().getName()
            .equals("android.widget.FrameLayout"), "Wallet superclass");
        for (String s : new String[] {"close", "dismissSheet",
                "getCurrentPeriod", "getOnBack", "getOnPeriod",
                "getOnPickDay", "getOnRetry", "isPageOpen",
                "isSheetOpen", "open", "render", "setOnBack",
                "setOnPeriod", "setOnPickDay", "setOnRetry"}) {
            pub(dev.togo.rider.offlinemap.WalletPage.class, s);
        }
        Method render = dev.togo.rider.offlinemap.WalletPage.class.getDeclaredMethod("render",
            WalletPage.Summary.class, WalletPage.Period.class,
            String.class, Calendar.class);
        ok(render.getReturnType() == void.class, "Wallet render void");
        ok(dev.togo.rider.offlinemap.WalletPage.class.getDeclaredMethod("dismissSheet",
            String.class).getReturnType() == boolean.class,
            "Wallet dismissSheet bool");
        ok(dev.togo.rider.offlinemap.WalletPage.class.getDeclaredMethod("getCurrentPeriod")
            .getReturnType() == WalletPage.Period.class,
            "Wallet currentPeriod Period");
        ok(dev.togo.rider.offlinemap.WalletPage.class.getDeclaredMethod("getOnBack")
            .getReturnType() == Function0.class, "Wallet onBack F0");
        ok(dev.togo.rider.offlinemap.WalletPage.class.getDeclaredMethod("getOnPeriod")
            .getReturnType() == Function1.class, "Wallet onPeriod F1");
        ok(dev.togo.rider.offlinemap.WalletPage.class.getDeclaredMethod("getOnPickDay")
            .getReturnType() == Function0.class, "Wallet onPickDay F0");
        ok(dev.togo.rider.offlinemap.WalletPage.class.getDeclaredMethod("getOnRetry")
            .getReturnType() == Function0.class, "Wallet onRetry F0");
        ok(dev.togo.rider.offlinemap.WalletPage.class.getDeclaredMethod("isPageOpen")
            .getReturnType() == boolean.class, "Wallet isPageOpen bool");
        ok(dev.togo.rider.offlinemap.WalletPage.class.getDeclaredMethod("isSheetOpen")
            .getReturnType() == boolean.class, "Wallet isSheetOpen bool");
        System.out.println("Units18433Test OK " + n);
    }
}
