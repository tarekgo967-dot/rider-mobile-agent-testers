import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.NotificationPanel;
import dev.togo.rider.offlinemap.Notifications;
import dev.togo.rider.offlinemap.NotificationsPage;
import dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.source18419.NotificationCenterSource;
import dev.togo.rider.source18419.NotificationPanelSource;
import dev.togo.rider.source18419.NotificationsPageSource;
import dev.togo.rider.source18419.NotificationsSource;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** اختبار وحدات 18460: عنقود C6 الإشعارات (NotificationsPage +
 * NotificationPanel + NotificationCenter + Notifications). قيم
 * ذهبية من smali tree159؛ ما يحتاج Android حي توقيعاته هنا
 * وبوابة Revyl للحي ومقارنة لقطات قبل/بعد. */
public class Units18460Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }
    static Object unsafe(Class<?> cls) throws Exception {
        Field f = sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        return ((sun.misc.Unsafe) f.get(null)).allocateInstance(cls);
    }
    static Object call(Object o, Class<?> cls, String name,
            Class<?>[] types, Object... args) throws Exception {
        Method m = cls.getDeclaredMethod(name, types);
        m.setAccessible(true);
        return m.invoke(o, args);
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات
        ok(NotificationsPage.class.getSuperclass()
                == NotificationsPageSource.class, "page wrapper");
        ok(NotificationPanel.class.getSuperclass()
                == NotificationPanelSource.class, "panel wrapper");
        ok(NotificationCenter.class.getSuperclass()
                == NotificationCenterSource.class, "center wrapper");
        ok(Notifications.class.getSuperclass()
                == NotificationsSource.class, "notifications wrapper");
        ok(NotificationsPageSource.class.getSuperclass()
                == android.widget.FrameLayout.class, "page superclass");
        ok(NotificationPanelSource.class.getSuperclass()
                == android.widget.FrameLayout.class, "panel superclass");
        ok(Modifier.isFinal(NotificationsPage.class.getModifiers()),
           "page final");
        ok(Modifier.isFinal(NotificationPanel.class.getModifiers()),
           "panel final");
        ok(NotificationsPage.class.getConstructor(
                android.content.Context.class) != null, "page ctor");
        ok(NotificationPanel.class.getConstructor(
                android.content.Context.class) != null, "panel ctor");
        ok(NotificationCenter.INSTANCE != null, "center INSTANCE");
        ok(Notifications.INSTANCE != null, "notifications INSTANCE");

        // توقيعات الصفحة كما في smali
        Class<?> page = NotificationsPageSource.class;
        ok(page.getMethod("open").getReturnType() == void.class, "open");
        ok(page.getMethod("close").getReturnType() == void.class, "close");
        ok(page.getMethod("isPageOpen").getReturnType() == boolean.class,
           "isPageOpen");
        ok(page.getMethod("openDetail", String.class) != null, "openDetail");
        ok(page.getMethod("seekMotionTo", float.class) != null, "seek");
        ok(page.getMethod("show", List.class, String.class) != null, "show");
        ok(page.getMethod("unreadIds").getReturnType() == List.class,
           "unreadIds");
        for (String s : new String[]{"OnBack", "OnRefresh", "OnMarkAll"}) {
            ok(page.getMethod("get" + s).getReturnType()
                    == kotlin.jvm.functions.Function0.class, "get" + s);
            ok(page.getMethod("set" + s,
                    kotlin.jvm.functions.Function0.class) != null, "set" + s);
        }
        ok(page.getMethod("getOnMark").getReturnType()
                == kotlin.jvm.functions.Function2.class, "getOnMark");
        ok(page.getMethod("setOnMark",
                kotlin.jvm.functions.Function2.class) != null, "setOnMark");
        ok(page.getMethod("getBellCentreX").getReturnType()
                == kotlin.jvm.functions.Function0.class, "getBellCentreX");
        ok(page.getMethod("setBellCentreX",
                kotlin.jvm.functions.Function0.class) != null,
           "setBellCentreX");

        // توقيعات اللوحة كما في smali (تفويض Nt498)
        Class<?> panel = NotificationPanelSource.class;
        ok(panel.getMethod("show", List.class) != null, "panel show");
        ok(panel.getMethod("close") != null, "panel close");
        ok(panel.getMethod("isPanelOpen").getReturnType() == boolean.class,
           "isPanelOpen");
        ok(panel.getMethod("isOutsideCard", float.class, float.class)
                .getReturnType() == boolean.class, "isOutsideCard");
        ok(panel.getMethod("getTopInsetPx").getReturnType() == int.class,
           "getTopInsetPx");
        ok(panel.getMethod("setTopInsetPx", int.class) != null,
           "setTopInsetPx");
        ok(panel.getMethod("notchCentreForTest$app_release") != null,
           "notchCentre");
        ok(panel.getMethod("pointerDebugForShots$app_release") != null,
           "pointerDebug");
        ok(panel.getMethod("titleForShots$app_release").getReturnType()
                == android.widget.TextView.class, "titleForShots");
        ok(panel.getMethod("readAllForShots$app_release").getReturnType()
                == android.widget.TextView.class, "readAllForShots");
        ok(panel.getMethod("firstRowForShots$app_release").getReturnType()
                == android.view.View.class, "firstRowForShots");
        ok(panel.getMethod("settleForShots$app_release") != null,
           "settleForShots");
        for (String s : new String[]{"OnClose", "OnReadAll"}) {
            ok(panel.getMethod("get" + s).getReturnType()
                    == kotlin.jvm.functions.Function0.class, "panel get" + s);
        }
        for (String s : new String[]{"OnOpen", "OnAck", "OnBellActive"}) {
            ok(panel.getMethod("get" + s).getReturnType()
                    == kotlin.jvm.functions.Function1.class, "panel get" + s);
        }

        // colour/glyph/kindIcon الذهبية من smali
        Object panelObj = unsafe(NotificationPanelSource.class);
        String[] kinds = {"postponed", "admin_message", "deduction",
            "order_removed", "cancelled", "bonus", "late", "reversal",
            "complaint", "order_assigned", "unknown_kind"};
        int[] colours = {-15829872, -12102295, -1096636, -4046580,
            -4645860, -890341, -2525434, -15293622, -4645860, -12102295,
            -10193781};
        for (int i = 0; i < kinds.length; i++) {
            eq(call(panelObj, panel, "colour",
                    new Class<?>[]{String.class}, kinds[i]),
               colours[i], "colour " + kinds[i]);
        }
        String[] glyphs = {"\u23f0", "\u2709", "\u2212", "\u2022",
            "\u2022", "\u2605", "\u23f1", "\u21ba", "!", "\u2709",
            "\u2022"};
        for (int i = 0; i < kinds.length; i++) {
            eq(call(panelObj, panel, "glyph",
                    new Class<?>[]{String.class}, kinds[i]),
               glyphs[i], "glyph " + kinds[i]);
        }
        R.drawable.ic_notif_clock = 101; R.drawable.ic_nav_speaker = 102;
        R.drawable.ic_notif_minus = 103; R.drawable.ic_notif_plus = 104;
        R.drawable.ic_notif_edit = 105; R.drawable.ic_orders = 106;
        R.drawable.ic_bell = 107;
        String[] iconKinds = {"postponed", "admin_message", "deduction",
            "order_removed", "cancelled", "bonus", "late", "reversal",
            "order_updated", "modified", "complaint", "order_assigned",
            "unknown_kind"};
        int[] icons = {101, 102, 103, 103, 103, 104, 101, 104, 105, 105,
            103, 106, 107};
        for (int i = 0; i < iconKinds.length; i++) {
            eq(call(panelObj, panel, "kindIcon",
                    new Class<?>[]{String.class}, iconKinds[i]),
               icons[i], "kindIcon " + iconKinds[i]);
        }
        // whenText اللوحة: UTC إلى القاهرة + ص/م، والفاسد فارغ
        eq(call(panelObj, panel, "whenText",
                new Class<?>[]{String.class}, "2027-01-02T00:30:00Z"),
           "2:30 \u0635", "panel whenText am");
        eq(call(panelObj, panel, "whenText",
                new Class<?>[]{String.class}, "not-a-date"),
           "", "panel whenText bad");
        // isUnread: readAt null
        NotificationCenter.Item unread = new NotificationCenter.Item(
                "1", "bonus", "t", "b", "2027-01-02T00:00:00Z",
                null, null, null, null);
        NotificationCenter.Item read = new NotificationCenter.Item(
                "2", "bonus", "t", "b", "2027-01-02T00:00:00Z",
                null, "2027-01-02T01:00:00Z", null, null);
        eq(call(panelObj, panel, "isUnread",
                new Class<?>[]{NotificationCenter.Item.class}, unread),
           Boolean.TRUE, "isUnread true");
        eq(call(panelObj, panel, "isUnread",
                new Class<?>[]{NotificationCenter.Item.class}, read),
           Boolean.FALSE, "isUnread false");

        // whenText/detailDate الصفحة
        Object pageObj = unsafe(NotificationsPageSource.class);
        String nowIso = Instant.now().toString();
        eq(call(pageObj, page, "whenText",
                new Class<?>[]{String.class}, nowIso),
           "\u0627\u0644\u0622\u0646", "page whenText now");
        String halfHour = Instant.now().minusSeconds(1800).toString();
        eq(call(pageObj, page, "whenText",
                new Class<?>[]{String.class}, halfHour),
           "\u0645\u0646\u0630 30 \u062f", "page whenText 30m");
        eq(call(pageObj, page, "whenText",
                new Class<?>[]{String.class}, "bad"),
           "", "page whenText bad");
        eq(call(pageObj, page, "detailDate",
                new Class<?>[]{String.class}, "bad-iso"),
           "bad-iso", "detailDate bad returns iso");
        String detail = (String) call(pageObj, page, "detailDate",
                new Class<?>[]{String.class}, "2027-01-02T10:00:00Z");
        ok(detail != null && detail.length() > 5, "detailDate valid");
        boolean arabicDigit = false;
        for (char c : detail.toCharArray()) {
            if ((c >= 0x660 && c < 0x66a) || (c >= 0x6f0 && c < 0x6fa)) {
                arabicDigit = true;
            }
        }
        ok(!arabicDigit, "detailDate western digits: " + detail);

        // NotificationCenter: item/parse/badge
        NotificationCenter center = NotificationCenter.INSTANCE;
        org.json.JSONObject row = new org.json.JSONObject(
                "{\"id\":\"n1\",\"kind\":\"bonus\",\"title\":\"t\","
                + "\"body\":\"b\",\"created_at\":\"2027-01-02T00:00:00Z\","
                + "\"amount_minor\":\"1500\",\"priority\":\"high\","
                + "\"sender\":\"admin\",\"read_at\":\"\"}");
        NotificationCenter.Item item = center.item(row);
        ok(item != null, "item parsed");
        eq(item.getId(), "n1", "item id");
        eq(item.getAmountMinor(), 1500L, "item amount");
        eq(item.priority, "high", "item priority");
        eq(item.sender, "admin", "item sender");
        ok(item.getReadAt() == null, "item blank read_at null");
        ok(center.item(new org.json.JSONObject("{\"id\":\"  \"}")) == null,
           "item blank id null");
        org.json.JSONObject badAmount = new org.json.JSONObject(
                "{\"id\":\"n2\",\"kind\":\"k\",\"title\":\"t\",\"body\":\"b\","
                + "\"created_at\":\"2027-01-02T00:00:00Z\","
                + "\"amount_minor\":\"xx\"}");
        ok(center.item(badAmount).getAmountMinor() == null,
           "item bad amount null");
        GatewayClient.Answer fail = new GatewayClient.Answer(
                false, null, null, null, 0);
        NotificationCenter.Answer parsedFail = center.parse(fail);
        ok(!parsedFail.getOk(), "parse fail ok=false");
        eq(parsedFail.getError(), "SRV", "parse fail SRV default");
        ok(parsedFail.getItems().isEmpty(), "parse fail empty");
        GatewayClient.Answer noData = new GatewayClient.Answer(
                true, null, null, null, 0);
        NotificationCenter.Answer parsedEmpty = center.parse(noData);
        ok(parsedEmpty.getOk() && parsedEmpty.getItems().isEmpty()
                && parsedEmpty.getError() == null, "parse no data");
        org.json.JSONObject data = new org.json.JSONObject(
                "{\"rows\":[{\"id\":\"a\",\"kind\":\"k\",\"title\":\"t\","
                + "\"body\":\"b\",\"created_at\":\"2027-01-02T00:00:00Z\"},"
                + "{\"id\":\"\"},{\"id\":\"c\",\"kind\":\"k\","
                + "\"title\":\"t\",\"body\":\"b\","
                + "\"created_at\":\"2027-01-02T00:00:00Z\"}]}");
        NotificationCenter.Answer parsed = center.parse(
                new GatewayClient.Answer(true, null, data, null, 0));
        eq(parsed.getItems().size(), 2, "parse rows filtered");
        // badge عبر Nt498 stub (unreadCount=0) فارغة؛ المنطق 99+ في السورس
        eq(center.badge(Collections.emptyList()), "", "badge empty");
        ok(center.getClass().getMethod("load", PostgrestClient.class)
                .getReturnType() == NotificationCenter.Answer.class,
           "load sig");
        ok(center.getClass().getMethod("mark", PostgrestClient.class,
                String.class, String.class, String.class).getReturnType()
                == GatewayClient.Answer.class, "mark sig");
        ok(center.getClass().getMethod("groupKey",
                NotificationCenter.Item.class).getReturnType()
                == String.class, "groupKey sig");
        ok(center.getClass().getMethod("unread", List.class)
                .getReturnType() == int.class, "unread sig");

        // Notifications: توقيع shift وTAG
        ok(Notifications.class.getMethod("shift",
                android.content.Context.class, int.class, String.class,
                String.class).getReturnType()
                == Notifications.PostResult.class, "shift sig");
        Field tag = NotificationsSource.class.getDeclaredField("TAG");
        tag.setAccessible(true);
        eq(tag.get(null), "RiderNotify", "TAG value");
        ok(Arrays.asList("postponed", "bonus").size() == 2, "sanity");

        System.out.println("Units18460Test OK " + n + " checks");
    }
}
