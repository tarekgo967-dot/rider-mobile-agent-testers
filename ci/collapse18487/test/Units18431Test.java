import dev.togo.rider.offlinemap.SettingsPage;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.SettingsPage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public class Units18431Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }

    public static void main(String[] args) throws Exception {
        // واجهة SettingsView = واجهة SettingsPage الأصلية في smali
        ok(dev.togo.rider.offlinemap.SettingsPage.class.getSuperclass().getName()
            .equals("android.widget.FrameLayout"), "superclass FrameLayout");
        String[][] sig = {
            {"close", ""}, {"debugNameText$app_release", ""},
            {"debugTopInset$app_release", ""}, {"isPageOpen", ""},
            {"open", ""},
            {"refreshPermissions$app_release", "boolean,boolean"},
            {"render", "String,String,Place,Place,String"},
            {"setInsets$app_release", "int,int"},
            {"setPhotoPreview", "String"},
            {"setPlaceStatus", "String,String,boolean"},
            {"setStatus", "String,boolean"},
            {"togglePlace", "String"},
        };
        for (String[] s : sig) {
            boolean found = false;
            for (Method m : dev.togo.rider.offlinemap.SettingsPage.class.getDeclaredMethods()) {
                if (m.getName().equals(s[0])
                        && Modifier.isPublic(m.getModifiers())) found = true;
            }
            ok(found, "public " + s[0]);
        }
        Method render = dev.togo.rider.offlinemap.SettingsPage.class.getDeclaredMethod("render",
            String.class, String.class, SettingsPage.Place.class,
            SettingsPage.Place.class, String.class);
        ok(render.getReturnType() == void.class, "render void");
        String[] callbacks = {"OnActivatePlace", "OnAlarmTest", "OnBack",
            "OnDelete", "OnOpen", "OnOpenExactAlarmSettings",
            "OnOpenNotificationSettings", "OnPickImage", "OnSaveName",
            "OnSavePlace", "OnStopPlace"};
        for (String c : callbacks) {
            ok(dev.togo.rider.offlinemap.SettingsPage.class.getDeclaredMethod("get" + c) != null,
               "get" + c);
            boolean setter = false;
            for (Method m : dev.togo.rider.offlinemap.SettingsPage.class.getDeclaredMethods()) {
                if (m.getName().equals("set" + c)
                        && m.getParameterCount() == 1) setter = true;
            }
            ok(setter, "set" + c);
        }
        ok(dev.togo.rider.offlinemap.SettingsPage.class.getDeclaredMethod("getOnSavePlace")
            .getReturnType() == Function2.class, "onSavePlace Function2");
        ok(dev.togo.rider.offlinemap.SettingsPage.class.getDeclaredMethod("getOnSaveName")
            .getReturnType() == Function1.class, "onSaveName Function1");
        ok(dev.togo.rider.offlinemap.SettingsPage.class.getDeclaredMethod("getOnBack")
            .getReturnType() == Function0.class, "onBack Function0");
        ok(dev.togo.rider.offlinemap.SettingsPage.class.getDeclaredMethod("isPageOpen")
            .getReturnType() == boolean.class, "isPageOpen boolean");
        ok(dev.togo.rider.offlinemap.SettingsPage.class.getDeclaredMethod("debugTopInset$app_release")
            .getReturnType() == int.class, "debugTopInset int");
        // Place stub بنفس توقيع smali
        ok(new SettingsPage.Place(1.5, 2.5) != null, "Place ctor");
        System.out.println("Units18431Test OK " + n);
    }
}
