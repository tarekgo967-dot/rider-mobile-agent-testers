import dev.togo.rider.offlinemap.CompletedGlyph;
import dev.togo.rider.offlinemap.MenuDrawer;
import dev.togo.rider.offlinemap.MenuHeader;
import dev.togo.rider.offlinemap.MenuPage;
import dev.togo.rider.offlinemap.MenuStats;
import dev.togo.rider.offlinemap.RatingTint;
import dev.togo.rider.offlinemap.SeparatorStyle;
import dev.togo.rider.source18419.MenuDrawerCompanionSource;
import dev.togo.rider.source18419.MenuDrawerSource;
import dev.togo.rider.source18419.MenuStatsSource;
import dev.togo.rider.source18419.RatingTintSource;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/** اختبار وحدات 18461: عنقود C7 قائمة التنقل (MenuDrawer +
 * Companion + MenuPage + MenuStats + RatingTint + SeparatorStyle
 * + CompletedGlyph). قيم ذهبية من smali tree160؛ ما يحتاج Android
 * حي (Color.rgb في clinit والرسم) توقيعاته هنا وبوابة Revyl للحي
 * ومقارنة لقطات قبل/بعد وفتح كل صف. */
public class Units18461Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات
        ok(MenuDrawer.class.getSuperclass() == MenuDrawerSource.class,
           "drawer wrapper");
        ok(MenuDrawer.Companion.class.getSuperclass()
                == MenuDrawerCompanionSource.class, "companion wrapper");
        ok(MenuStats.class.getSuperclass() == MenuStatsSource.class,
           "stats wrapper");
        ok(RatingTint.class.getSuperclass() == RatingTintSource.class,
           "tint wrapper");
        ok(MenuDrawerSource.class.getSuperclass()
                == android.widget.FrameLayout.class, "drawer superclass");
        ok(MenuDrawer.class.getConstructor(android.content.Context.class)
                != null, "drawer ctor");
        ok(MenuDrawer.class.getDeclaredField("Companion").getType()
                == MenuDrawer.Companion.class, "Companion field");
        ok(RatingTint.class.getDeclaredField("INSTANCE").getType()
                == RatingTint.class, "tint INSTANCE field");

        // ثوابت عامة بنفس القيم (compile-time، بلا clinit)
        ok(MenuDrawerSource.AVATAR == 46, "AVATAR");
        ok(MenuDrawerSource.CARD_H == 40, "CARD_H");
        ok(MenuDrawerSource.PAD_BOTTOM == 20, "PAD_BOTTOM");
        ok(MenuDrawerSource.PAD_H == 16, "PAD_H");
        ok(MenuDrawerSource.PAD_TOP == 24, "PAD_TOP");
        ok(MenuDrawerSource.PANEL_MAX == 320, "PANEL_MAX");
        ok(MenuDrawerSource.PANEL_VW == 0.8f, "PANEL_VW");
        ok(MenuDrawerSource.ROW_H == 46, "ROW_H");
        ok(MenuDrawerSource.ROW_ICON == 38, "ROW_ICON");

        // 22 ثابت لون + 22 access$ + 22 getter في Companion
        String[] consts = {"SCRIM", "AVATAR_BG", "NAME_INK", "MUTED",
            "SECTION", "CARD_BG", "CARD_INK", "CARD_TEXT", "CARD_ICON",
            "CARD_MUTED", "ROW_INK", "IC_BG", "IC_INK", "ON_BG",
            "ON_INK", "ON_IC_BG", "ON_IC_INK", "OUT_INK", "RATIO_BG",
            "SOON", "ORANGE", "BADGE"};
        ok(consts.length == 22, "22 consts");
        for (String c : consts) {
            Field f = MenuDrawerSource.class.getDeclaredField(c);
            ok(f.getType() == int.class
                    && Modifier.isStatic(f.getModifiers())
                    && Modifier.isFinal(f.getModifiers()), "field " + c);
            Method a = MenuDrawerSource.class.getMethod(
                    "access$get" + c + "$cp");
            ok(a.getReturnType() == int.class
                    && Modifier.isStatic(a.getModifiers()), "access " + c);
            Method g = MenuDrawerCompanionSource.class.getMethod("get" + c);
            ok(g.getReturnType() == int.class, "companion get " + c);
        }

        // توقيعات MenuDrawer كما في smali (وارد MainActivity وغيره)
        Class<?> d = MenuDrawerSource.class;
        ok(d.getMethod("open").getReturnType() == void.class, "open");
        ok(d.getMethod("close").getReturnType() == void.class, "close");
        ok(d.getMethod("isDrawerOpen").getReturnType() == boolean.class,
           "isDrawerOpen");
        ok(d.getMethod("badgeClick").getReturnType() == void.class,
           "badgeClick");
        ok(d.getMethod("panelContains", float.class, float.class)
                .getReturnType() == boolean.class, "panelContains");
        ok(d.getMethod("render", MenuHeader.class, MenuStats.class,
                MenuPage.class).getReturnType() == void.class, "render");
        ok(d.getMethod("rowBounds", MenuPage.class).getReturnType()
                == android.graphics.Rect.class, "rowBounds");
        ok(d.getMethod("setSeparator", SeparatorStyle.class) != null,
           "setSeparator");
        ok(d.getMethod("getOnPage").getReturnType()
                == kotlin.jvm.functions.Function1.class, "getOnPage");
        ok(d.getMethod("setOnPage",
                kotlin.jvm.functions.Function1.class) != null, "setOnPage");
        for (String s : new String[]{"OnHeaderClick", "OnLogout"}) {
            ok(d.getMethod("get" + s).getReturnType()
                    == kotlin.jvm.functions.Function0.class, "get" + s);
            ok(d.getMethod("set" + s,
                    kotlin.jvm.functions.Function0.class) != null, "set" + s);
        }
        ok(d.getMethod("setOnBadgeClick",
                kotlin.jvm.functions.Function0.class) != null,
           "setOnBadgeClick");
        ok(d.getDeclaredMethod("build") != null, "build private");
        ok(d.getDeclaredMethod("header").getReturnType()
                == android.view.View.class, "header private");
        ok(d.getDeclaredMethod("counterCard", int.class, String.class,
                String.class, int.class, String.class, Integer.class)
                .getReturnType() == android.view.View.class,
           "counterCard private");
        ok(d.getDeclaredMethod("completedChip", int.class,
                CompletedGlyph.class).getReturnType()
                == android.view.View.class, "completedChip private");
        ok(d.getDeclaredMethod("row", String.class, int.class,
                boolean.class, boolean.class,
                kotlin.jvm.functions.Function0.class) != null, "row");
        ok(d.getDeclaredMethod("divider") != null, "divider");
        ok(d.getDeclaredMethod("section", String.class) != null, "section");
        ok(d.getDeclaredMethod("dp", int.class).getReturnType()
                == int.class, "dp");
        ok(d.getDeclaredMethod("dpf", float.class).getReturnType()
                == float.class, "dpf");

        // MenuPage: ترتيب ونصوص وopen حرفيًا
        MenuPage[] pages = MenuPage.values();
        ok(pages.length == 9, "9 pages");
        String[] names = {"ASSIGNED", "ORDERS", "WALLET", "ACCOUNT",
            "PROFILE", "SUPPORT", "DESTINATION", "SETTINGS", "ABOUT"};
        boolean[] open = {true, true, false, false, false, false,
            false, true, true};
        for (int i = 0; i < names.length; i++) {
            eq(pages[i].name(), names[i], "page order " + i);
            ok(pages[i].ordinal() == i, "page ordinal " + i);
            ok(pages[i].getOpen() == open[i], "page open " + names[i]);
        }
        eq(MenuPage.ASSIGNED.getLabel(), "\u0645\u0634\u0627\u0648\u064a\u0631\u064a", "label ASSIGNED");
        eq(MenuPage.ORDERS.getLabel(), "\u0627\u0644\u0637\u0644\u0628\u0627\u062a", "label ORDERS");
        eq(MenuPage.WALLET.getLabel(), "\u0627\u0644\u0645\u062d\u0641\u0638\u0629", "label WALLET");
        eq(MenuPage.ACCOUNT.getLabel(), "\u062d\u0633\u0627\u0628\u064a", "label ACCOUNT");
        eq(MenuPage.PROFILE.getLabel(), "\u0627\u0644\u0645\u0644\u0641 \u0627\u0644\u0634\u062e\u0635\u064a", "label PROFILE");
        eq(MenuPage.SUPPORT.getLabel(), "\u0627\u0644\u062f\u0639\u0645 \u0641\u064a \u0631\u062d\u0644\u062a\u064a", "label SUPPORT");
        eq(MenuPage.DESTINATION.getLabel(), "\u0627\u0644\u062a\u0648\u062c\u0647 \u0625\u0644\u0649 \u0648\u062c\u0647\u0629", "label DESTINATION");
        eq(MenuPage.SETTINGS.getLabel(), "\u0627\u0644\u0625\u0639\u062f\u0627\u062f\u0627\u062a", "label SETTINGS");
        eq(MenuPage.ABOUT.getLabel(), "\u0639\u0646 \u0627\u0644\u062a\u0637\u0628\u064a\u0642", "label ABOUT");
        ok(MenuPage.valueOf("WALLET") == MenuPage.WALLET, "valueOf");
        ok(MenuPage.getEntries() != null, "MenuPage entries");

        // SeparatorStyle / CompletedGlyph
        ok(SeparatorStyle.values().length == 2, "2 separators");
        ok(SeparatorStyle.SOLID.ordinal() == 0
                && SeparatorStyle.HAIRLINE.ordinal() == 1, "sep order");
        ok(SeparatorStyle.SOLID.getThicknessDp() == 1.0f, "SOLID dp");
        ok(SeparatorStyle.SOLID.getColor() == -1775378, "SOLID color");
        ok(SeparatorStyle.HAIRLINE.getThicknessDp() == 0.5f, "HAIRLINE dp");
        ok(SeparatorStyle.HAIRLINE.getColor() == -1183500, "HAIRLINE color");
        ok(SeparatorStyle.getEntries() != null, "sep entries");
        ok(CompletedGlyph.values().length == 2
                && CompletedGlyph.CUP.ordinal() == 0
                && CompletedGlyph.MEDAL.ordinal() == 1, "glyph order");
        ok(CompletedGlyph.getEntries() != null, "glyph entries");

        // MenuStats: قيم وcopy وequals وtoString
        MenuStats empty = new MenuStats();
        ok(empty.getRemainingOrders() == null
                && empty.getSuccessTotal() == null
                && empty.getSuccessMonth() == null, "stats empty");
        MenuStats s = new MenuStats(3, 120, 40);
        eq(s.getRemainingOrders(), 3, "remaining");
        eq(s.getSuccessTotal(), 120, "successTotal");
        eq(s.getSuccessMonth(), 40, "successMonth");
        eq(s.component1(), 3, "component1");
        eq(s.component2(), 120, "component2");
        eq(s.component3(), 40, "component3");
        eq(s.toString(),
           "MenuStats(remainingOrders=3, successTotal=120, successMonth=40)",
           "stats toString");
        ok(s.equals(new MenuStats(3, 120, 40)), "stats equals");
        ok(!s.equals(new MenuStats(3, 120, 41)), "stats not equals");
        ok(s.hashCode() == new MenuStats(3, 120, 40).hashCode(),
           "stats hash");
        MenuStats copied = MenuStatsSource.copy$default(s, 9, null, null,
                6, null);
        eq(copied.getRemainingOrders(), 9, "copy$default remaining");
        eq(copied.getSuccessTotal(), 120, "copy$default total kept");
        eq(copied.getSuccessMonth(), 40, "copy$default month kept");
        MenuStats masked = new MenuStats(1, 2, 3, 5, null);
        ok(masked.getRemainingOrders() == null
                && masked.getSuccessTotal() == 2
                && masked.getSuccessMonth() == null, "stats mask ctor");

        // RatingTint: توقيعات (of يحتاج Color.rgb الحي في البوابة)
        ok(RatingTintSource.class.getMethod("of", Integer.class)
                .getReturnType() == int.class, "tint of sig");
        for (String c : new String[]{"GREEN", "AMBER", "RED", "UNKNOWN"}) {
            ok(RatingTintSource.class.getMethod("get" + c)
                    .getReturnType() == int.class, "tint get " + c);
            Field f = RatingTintSource.class.getDeclaredField(c);
            ok(Modifier.isStatic(f.getModifiers())
                    && Modifier.isFinal(f.getModifiers()), "tint field " + c);
        }

        System.out.println("Units18461Test OK " + n + " checks");
    }
}
