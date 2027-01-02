import dev.togo.rider.offlinemap.ProfileData;
import dev.togo.rider.offlinemap.ProfileStyle;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.ProfilePage;

import android.content.Context;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import kotlin.jvm.functions.Function0;

public class Units18434Test {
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
        // واجهة ProfileView = واجهة ProfilePage الأصلية في smali
        ok(dev.togo.rider.offlinemap.ProfilePage.class.getSuperclass().getName()
            .equals("android.widget.FrameLayout"), "Profile superclass");
        dev.togo.rider.offlinemap.ProfilePage.class.getDeclaredConstructor(
            Context.class, ProfileStyle.class);
        ok(true, "Profile constructor (Context,ProfileStyle)");
        for (String s : new String[] {"close", "getOnBack", "getOnDelete",
                "getOnOpenSettings", "getOnSave", "getOrdersOnRight",
                "isPageOpen", "open", "pushProfile", "render",
                "renderLegacy", "setInsets", "setOnBack", "setOnDelete",
                "setOnOpenSettings", "setOnSave", "setOrdersOnRight"}) {
            pub(dev.togo.rider.offlinemap.ProfilePage.class, s);
        }
        ok(dev.togo.rider.offlinemap.ProfilePage.class.getDeclaredMethod("render",
            ProfileData.class, boolean.class).getReturnType() == void.class,
            "Profile render void");
        ok(dev.togo.rider.offlinemap.ProfilePage.class.getDeclaredMethod("renderLegacy",
            String.class, Integer.class, String.class)
            .getReturnType() == void.class, "Profile renderLegacy void");
        ok(dev.togo.rider.offlinemap.ProfilePage.class.getDeclaredMethod("isPageOpen")
            .getReturnType() == boolean.class, "Profile isPageOpen bool");
        ok(dev.togo.rider.offlinemap.ProfilePage.class.getDeclaredMethod("getOrdersOnRight")
            .getReturnType() == boolean.class, "Profile ordersOnRight bool");
        ok(dev.togo.rider.offlinemap.ProfilePage.class.getDeclaredMethod("getOnBack")
            .getReturnType() == Function0.class, "Profile onBack F0");
        ok(dev.togo.rider.offlinemap.ProfilePage.class.getDeclaredMethod("getOnSave")
            .getReturnType() == Function0.class, "Profile onSave F0");
        // ألوان clinit الأصلية
        ok(dev.togo.rider.offlinemap.ProfilePage.BG == 0xfff2f5f8, "BG");
        ok(dev.togo.rider.offlinemap.ProfilePage.INK == 0xff111827, "INK");
        ok(dev.togo.rider.offlinemap.ProfilePage.ORANGE == 0xfff26a1b, "ORANGE");
        ok(dev.togo.rider.offlinemap.ProfilePage.AVATAR_BG == 0xffff6b12, "AVATAR_BG");
        ok(dev.togo.rider.offlinemap.ProfilePage.DANGER == 0xffbd3b43, "DANGER");
        ok(dev.togo.rider.offlinemap.ProfilePage.SUCCESS_INK == 0xff5c4400, "SUCCESS_INK");
        // Bar/NumSpan الداخلية المنقولة
        ok(dev.togo.rider.offlinemap.ProfilePage.Bar.class.getSuperclass().getName()
            .equals("android.view.View"), "Bar superclass");
        for (String s : new String[] {"getFill", "getFraction", "getGap",
                "getTrack", "setFill", "setFraction", "setGap", "setTrack"}) {
            pub(dev.togo.rider.offlinemap.ProfilePage.Bar.class, s);
        }
        ok(dev.togo.rider.offlinemap.ProfilePage.NumSpan.class.getSuperclass().getName()
            .equals("android.text.style.MetricAffectingSpan"),
            "NumSpan superclass");
        System.out.println("Units18434Test OK " + n);
    }
}
