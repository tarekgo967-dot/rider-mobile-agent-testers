import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.NotificationPanel;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$Cb;
import dev.togo.rider.offlinemap.Nt498$Group;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Set;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;
import java.util.*;

/** اختبار وحدات 18466: Nt498 الرئيسي (إشعارات، من الممنوعات
 * شكلًا وأداءً). قيم ذهبية من smali tree165: وراثة الغلاف،
 * الحقول، توقيعات وأعلام كل الدوال وaccess$ ال25. لا تُهيَّأ
 * الكلاس هنا لأن clinit ينشئ Handler على Looper الرئيسي
 * (android.jar stub)؛ السلوك الحي بوابة Revyl قبل/بعد. */
public class Units18466Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }

    public static void main(String[] args) throws Exception {
        Class<?> src = Class.forName(
            "dev.togo.rider.source18419.Nt498Source", false,
            Units18466Test.class.getClassLoader());
        // الغلاف يرث السورس، final، كونستركتور private وحيد
        ok(Nt498.class.getSuperclass() == src, "wrapper extends source");
        ok(Modifier.isFinal(Nt498.class.getModifiers()), "wrapper final");
        ok(Modifier.isPublic(Nt498.class.getModifiers()), "wrapper public");
        Constructor<?>[] ctors = Nt498.class.getDeclaredConstructors();
        ok(ctors.length == 1 && ctors[0].getParameterCount() == 0
           && Modifier.isPrivate(ctors[0].getModifiers()),
           "wrapper private ctor");
        Constructor<?> sctor = src.getDeclaredConstructor();
        ok(Modifier.isProtected(sctor.getModifiers()), "source protected ctor");
        // لا INSTANCE/Companion في الأصل
        for (Field f : src.getDeclaredFields()) {
            ok(!f.getName().equals("INSTANCE")
               && !f.getName().equals("Companion"),
               "no INSTANCE/Companion " + f.getName());
        }
        // الحقول حرفيًا من smali: الاسم والنوع وprivate static
        Object[][] fields = {
            {"BG", int.class, true}, {"INK", int.class, true},
            {"MUT", int.class, true}, {"PRI", int.class, true},
            {"TAG", String.class, true}, {"MAIN", android.os.Handler.class, true},
            {"TECH", java.util.regex.Pattern.class, true},
            {"act", MainActivity.class, false}, {"at", long.class, false},
            {"card", android.view.View.class, false},
            {"celId", String.class, false},
            {"celView", android.view.View.class, false},
            {"conf", Map.class, true}, {"detailId", String.class, false},
            {"detailView", android.view.View.class, false},
            {"fly", Set.class, true}, {"flyCbs", Map.class, true},
            {"foreground", boolean.class, false},
            {"headerBox", android.widget.LinearLayout.class, false},
            {"list", List.class, false},
            {"listBox", android.widget.LinearLayout.class, false},
            {"loading", boolean.class, false},
            {"ok", Boolean.class, false}, {"open", boolean.class, false},
            {"panelBox", NotificationPanel.class, false},
            {"pendingDetailId", String.class, false},
            {"pointer", android.view.View.class, false},
            {"timersStarted", boolean.class, false},
        };
        ok(src.getDeclaredFields().length == fields.length,
           "field count " + src.getDeclaredFields().length);
        for (Object[] f : fields) {
            Field fld = src.getDeclaredField((String) f[0]);
            int mod = fld.getModifiers();
            ok(fld.getType() == f[1], "field type " + f[0]);
            ok(Modifier.isPrivate(mod) && Modifier.isStatic(mod),
               "field private static " + f[0]);
            ok(Modifier.isFinal(mod) == (Boolean) f[2],
               "field final " + f[0]);
        }
        // الدوال: الاسم والأعلام (0=package 1=public 2=private)
        // من smali tree165 مع رفع 18465 public الموثق
        Class<?> item = NotificationCenter.Item.class;
        Class<?> cb = Nt498$Cb.class;
        Object[][] methods = {
            {"celCheck", 1, new Class<?>[0]},
            {"celCheck$orig110", 1, new Class<?>[0]},
            {"ensure", 1, new Class<?>[]{android.app.Activity.class}},
            {"ensure$orig111", 1, new Class<?>[]{android.app.Activity.class}},
            {"load", 1, new Class<?>[]{boolean.class}},
            {"load$orig110", 1, new Class<?>[]{boolean.class}},
            {"onResume", 1, new Class<?>[]{android.app.Activity.class}},
            {"onResume$orig111", 1, new Class<?>[]{android.app.Activity.class}},
            {"onPause", 1, new Class<?>[0]},
            {"fromTap", 1, new Class<?>[]{android.app.Activity.class, String.class}},
            {"itemUnread", 1, new Class<?>[]{item}},
            {"itemPending", 1, new Class<?>[]{item}},
            {"groupKey", 1, new Class<?>[]{item}},
            {"unreadCount", 1, new Class<?>[]{List.class}},
            {"badgeText", 1, new Class<?>[]{List.class}},
            {"isOpen", 1, new Class<?>[0]},
            {"outsideCard", 1, new Class<?>[]{float.class, float.class}},
            {"showPanel", 1, new Class<?>[]{NotificationPanel.class, List.class}},
            {"closePanel", 1, new Class<?>[0]},
            {"celClose", 1, new Class<?>[0]},
            {"detail", 1, new Class<?>[]{String.class}},
            {"detailClose", 1, new Class<?>[]{boolean.class}},
            {"detailClose", 1, new Class<?>[]{boolean.class, cb}},
            {"mark", 1, new Class<?>[]{item, String.class, boolean.class, cb}},
            {"pend", 1, new Class<?>[]{item}},
            {"renderBadge", 1, new Class<?>[0]},
            {"renderPanel", 1, new Class<?>[0]},
            {"seq", 1, new Class<?>[]{item, String[].class, boolean.class, cb}},
            {"alert", 0, new Class<?>[]{item}},
            {"effOpened", 0, new Class<?>[]{item}},
            {"effRead", 0, new Class<?>[]{item}},
            {"effAck", 0, new Class<?>[]{item}},
            {"effDelivered", 0, new Class<?>[]{item}},
            {"title", 0, new Class<?>[]{item}},
            {"body", 0, new Class<?>[]{item}},
            {"parseIso", 0, new Class<?>[]{String.class}},
            {"groupsOf", 0, new Class<?>[]{List.class}},
            {"sign", 0, new Class<?>[]{item}},
            {"money", 0, new Class<?>[]{item}},
            {"when", 0, new Class<?>[]{String.class}},
            {"celShow", 0, new Class<?>[]{item}},
            {"prefs", 2, new Class<?>[0]},
            {"onBreak", 2, new Class<?>[0]},
            {"offline", 2, new Class<?>[0]},
            {"observeShift", 2, new Class<?>[0]},
            {"useful", 2, new Class<?>[]{item}},
            {"tech", 2, new Class<?>[]{String.class}},
            {"techKey", 2, new Class<?>[]{item}},
            {"techText", 2, new Class<?>[]{String.class}},
            {"lagHide", 2, new Class<?>[]{item}},
            {"prepared", 2, new Class<?>[]{List.class}},
            {"cairo", 2, new Class<?>[]{long.class}},
            {"hourMin", 2, new Class<?>[]{long.class}},
            {"sameDay", 2, new Class<?>[]{Calendar.class, Calendar.class}},
            {"find", 2, new Class<?>[]{String.class}},
            {"groupOf", 2, new Class<?>[]{item}},
            {"effField", 2, new Class<?>[]{item, String.class}},
            {"setField", 2, new Class<?>[]{item, String.class, String.class}},
            {"isoOf", 2, new Class<?>[]{long.class}},
            {"finishMark", 2, new Class<?>[]{String.class, boolean.class}},
            {"toastFail", 2, new Class<?>[0]},
            {"seqStep", 2, new Class<?>[]{List.class, String[].class,
                int.class, int.class, boolean.class, boolean.class, cb}},
            {"localNotify", 2, new Class<?>[]{item}},
            {"density", 2, new Class<?>[0]},
            {"dp", 2, new Class<?>[]{float.class}},
            {"round", 2, new Class<?>[]{int.class, float.class}},
            {"oval", 2, new Class<?>[]{int.class}},
            {"text", 2, new Class<?>[]{String.class, float.class,
                int.class, boolean.class}},
            {"tight", 2, new Class<?>[]{android.widget.TextView.class,
                float.class}},
            {"iconKind", 2, new Class<?>[]{item}},
            {"iconColor", 2, new Class<?>[]{item}},
            {"iconImage", 2, new Class<?>[]{item, int.class}},
            {"iconCircle", 2, new Class<?>[]{item, int.class, int.class}},
            {"bellCentreX", 2, new Class<?>[0]},
            {"topInset", 2, new Class<?>[0]},
            {"buildPanel", 2, new Class<?>[0]},
            {"animationsOff", 2, new Class<?>[0]},
            {"row", 2, new Class<?>[]{Nt498$Group.class}},
            {"rowTap", 2, new Class<?>[]{item}},
            {"overlayRoot", 2, new Class<?>[0]},
            {"addDetailRow", 2, new Class<?>[]{
                android.widget.LinearLayout.class, String.class, String.class}},
            {"fullDate", 2, new Class<?>[]{String.class}},
            {"hideDetail", 2, new Class<?>[0]},
            {"seenSet", 2, new Class<?>[]{String.class}},
            {"seenAdd", 2, new Class<?>[]{String.class, String.class}},
        };
        for (Object[] m : methods) {
            Method meth = src.getDeclaredMethod((String) m[0],
                                                (Class<?>[]) m[2]);
            int mod = meth.getModifiers();
            ok(Modifier.isStatic(mod), "static " + m[0]);
            int vis = (Integer) m[1];
            ok(vis == 1 ? Modifier.isPublic(mod)
               : vis == 2 ? Modifier.isPrivate(mod)
               : !Modifier.isPublic(mod) && !Modifier.isPrivate(mod)
                 && !Modifier.isProtected(mod),
               "flags " + m[0]);
        }
        // access$ ال25: public static وبنفس التوقيعات
        Object[][] access = {
            {"access$000", boolean.class, new Class<?>[0]},
            {"access$100", android.os.Handler.class, new Class<?>[0]},
            {"access$200", String.class, new Class<?>[0]},
            {"access$202", String.class, new Class<?>[]{String.class}},
            {"access$300", item, new Class<?>[]{String.class}},
            {"access$400", MainActivity.class, new Class<?>[0]},
            {"access$502", boolean.class, new Class<?>[]{boolean.class}},
            {"access$600", Boolean.class, new Class<?>[0]},
            {"access$602", Boolean.class, new Class<?>[]{Boolean.class}},
            {"access$700", List.class, new Class<?>[0]},
            {"access$702", List.class, new Class<?>[]{List.class}},
            {"access$800", boolean.class, new Class<?>[0]},
            {"access$900", List.class, new Class<?>[]{List.class}},
            {"access$1000", Map.class, new Class<?>[0]},
            {"access$1100", String.class, new Class<?>[]{item, String.class}},
            {"access$1200", String.class, new Class<?>[]{long.class}},
            {"access$1300", void.class,
                new Class<?>[]{item, String.class, String.class}},
            {"access$1402", long.class, new Class<?>[]{long.class}},
            {"access$1500", void.class, new Class<?>[]{item}},
            {"access$1600", void.class,
                new Class<?>[]{String.class, boolean.class}},
            {"access$1700", void.class, new Class<?>[0]},
            {"access$1800", void.class, new Class<?>[]{List.class,
                String[].class, int.class, int.class, boolean.class,
                boolean.class, cb}},
            {"access$1900", void.class, new Class<?>[]{item}},
            {"access$2000", void.class, new Class<?>[0]},
            {"access$2100", String.class, new Class<?>[0]},
        };
        ok(access.length == 25, "access count");
        for (Object[] a : access) {
            Method meth = src.getDeclaredMethod((String) a[0],
                                                (Class<?>[]) a[2]);
            ok(Modifier.isPublic(meth.getModifiers())
               && Modifier.isStatic(meth.getModifiers()),
               "access flags " + a[0]);
            ok(meth.getReturnType() == a[1], "access ret " + a[0]);
        }
        int declared = 0;
        for (Method meth : src.getDeclaredMethods()) {
            if (!meth.isSynthetic()) declared++;
        }
        ok(declared == methods.length + 25,
           "method count " + declared + " vs " + (methods.length + 25));
        System.out.println("Units18466Test OK " + n + " checks");
    }
}
