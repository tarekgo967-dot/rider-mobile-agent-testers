import dev.togo.rider.source18419.MainActivityDeliverySource;
import dev.togo.rider.source18419.MainActivityNotificationsSource;
import dev.togo.rider.source18419.MainActivitySupportSource;
import java.util.Collections;
import java.util.List;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;
import java.util.*;

/** اختبار وحدات 18478: مجموعات methods الرئيسي MainActivity
 * التالية (إشعارات/حساب/محفظة 22 + دعم 5 + توصيل/فاتورة 25
 * = 52 method، خام 7,483 سطر smali في tree177). انعكاس: كل
 * method منقولة موجودة في سورسها بنفس التوقيع (self أول
 * وسيط لغير static). أجسام Log/Views/شبكة لا تستدعى؛ السلوك
 * الحي بوابة محاكي. عيب loadWallet الأصلي (فحوص null
 * معكوسة) محفوظ في السورس وقراره لطارق. */
public class Units18478Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object got, Object want, String name) {
        n++; if (got == null ? want != null : !got.equals(want))
            throw new AssertionError(name + " got=" + got);
    }

    public static void main(String[] args) throws Exception {
        ok(MainActivityDeliverySource.class.getDeclaredMethod("askCashThenSend", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage$Order.class, long.class, long.class) != null, "MainActivityDeliverySource askCashThenSend");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("askCashThenSend$lambda$112", dev.togo.rider.offlinemap.OrdersPage$Order.class, dev.togo.rider.offlinemap.MainActivity.class, long.class, long.class, android.content.DialogInterface.class, int.class) != null, "MainActivityDeliverySource askCashThenSend$lambda$112");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("askCashThenSend$lambda$113", dev.togo.rider.offlinemap.OrdersPage$Order.class, android.content.DialogInterface.class, int.class) != null, "MainActivityDeliverySource askCashThenSend$lambda$113");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("askReturnPoint", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityDeliverySource askReturnPoint");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("confirmDelivery", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityDeliverySource confirmDelivery");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("confirmWarehouseReceive", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage$Order.class) != null, "MainActivityDeliverySource confirmWarehouseReceive");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("confirmWarehouseReceive$lambda$85", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage$Order.class, Long.class, android.content.DialogInterface.class, int.class) != null, "MainActivityDeliverySource confirmWarehouseReceive$lambda$85");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("confirmWarehouseReceive$lambda$86", dev.togo.rider.offlinemap.OrdersPage$Order.class, android.content.DialogInterface.class, int.class) != null, "MainActivityDeliverySource confirmWarehouseReceive$lambda$86");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadAccount", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNotificationsSource loadAccount");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadAccount$lambda$79", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.AccountPage.class) != null, "MainActivityNotificationsSource loadAccount$lambda$79");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadAccount$lambda$79$lambda$75", dev.togo.rider.offlinemap.AccountPage.class) != null, "MainActivityNotificationsSource loadAccount$lambda$79$lambda$75");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadAccount$lambda$79$lambda$76", dev.togo.rider.offlinemap.AccountPage.class, dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.DataApiClient$Outcome.class) != null, "MainActivityNotificationsSource loadAccount$lambda$79$lambda$76");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadAccount$lambda$79$lambda$78", dev.togo.rider.offlinemap.AccountPage.class, dev.togo.rider.offlinemap.WalletPage.Summary.class) != null, "MainActivityNotificationsSource loadAccount$lambda$79$lambda$78");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadAccount$lambda$79$orig110", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.AccountPage.class) != null, "MainActivityNotificationsSource loadAccount$lambda$79$orig110");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadNotifications", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNotificationsSource loadNotifications");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadNotifications$lambda$130", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNotificationsSource loadNotifications$lambda$130");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadNotifications$lambda$130$lambda$127", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNotificationsSource loadNotifications$lambda$130$lambda$127");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadNotifications$lambda$130$lambda$129", dev.togo.rider.offlinemap.NotificationCenter.Answer.class, dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNotificationsSource loadNotifications$lambda$130$lambda$129");
        ok(MainActivitySupportSource.class.getDeclaredMethod("loadSupportState", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySupportSource loadSupportState");
        ok(MainActivitySupportSource.class.getDeclaredMethod("loadSupportState$lambda$44", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.SupportPage.class) != null, "MainActivitySupportSource loadSupportState$lambda$44");
        ok(MainActivitySupportSource.class.getDeclaredMethod("loadSupportState$lambda$44$lambda$43", dev.togo.rider.offlinemap.DataApiClient$Outcome.class, dev.togo.rider.offlinemap.SupportPage.class) != null, "MainActivitySupportSource loadSupportState$lambda$44$lambda$43");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadWallet", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.WalletPage.Period.class) != null, "MainActivityNotificationsSource loadWallet");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadWallet$lambda$84", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.WalletPage.Period.class, dev.togo.rider.offlinemap.WalletPage.class) != null, "MainActivityNotificationsSource loadWallet$lambda$84");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadWallet$lambda$84$lambda$81", dev.togo.rider.offlinemap.WalletPage.class, dev.togo.rider.offlinemap.WalletPage.Period.class) != null, "MainActivityNotificationsSource loadWallet$lambda$84$lambda$81");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadWallet$lambda$84$lambda$82", dev.togo.rider.offlinemap.WalletPage.class, dev.togo.rider.offlinemap.WalletPage.Period.class, dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.DataApiClient$Outcome.class) != null, "MainActivityNotificationsSource loadWallet$lambda$84$lambda$82");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("loadWallet$lambda$84$lambda$83", dev.togo.rider.offlinemap.WalletPage.class, dev.togo.rider.offlinemap.WalletPage.Summary.class, dev.togo.rider.offlinemap.WalletPage.Period.class) != null, "MainActivityNotificationsSource loadWallet$lambda$84$lambda$83");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("markAllNotificationsRead", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNotificationsSource markAllNotificationsRead");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("markNotification", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class) != null, "MainActivityNotificationsSource markNotification");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("markNotification$lambda$133", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class) != null, "MainActivityNotificationsSource markNotification$lambda$133");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("notificationPanel", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNotificationsSource notificationPanel");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("openNotifications", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNotificationsSource openNotifications");
        ok(MainActivitySupportSource.class.getDeclaredMethod("openSupport", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySupportSource openSupport");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("peekRows", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityDeliverySource peekRows");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("requestNotificationPermissionIfNeeded", dev.togo.rider.offlinemap.MainActivity.class, boolean.class) != null, "MainActivityNotificationsSource requestNotificationPermissionIfNeeded");
        ok(MainActivityNotificationsSource.class.getDeclaredMethod("requestNotificationPermissionIfNeeded$default", dev.togo.rider.offlinemap.MainActivity.class, boolean.class, int.class, Object.class) != null, "MainActivityNotificationsSource requestNotificationPermissionIfNeeded$default");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("sendDelivery", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage$Order.class, long.class, long.class) != null, "MainActivityDeliverySource sendDelivery");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("sendDelivery$lambda$116", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage$Order.class, long.class, long.class, String.class, double[].class, String.class) != null, "MainActivityDeliverySource sendDelivery$lambda$116");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("sendDelivery$lambda$116$lambda$114", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityDeliverySource sendDelivery$lambda$116$lambda$114");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("sendDelivery$lambda$116$lambda$115", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.DataApiClient$Outcome.class, dev.togo.rider.offlinemap.OrdersPage$Order.class) != null, "MainActivityDeliverySource sendDelivery$lambda$116$lambda$115");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("sendWarehouseReceive", dev.togo.rider.offlinemap.MainActivity.class, String.class, long.class) != null, "MainActivityDeliverySource sendWarehouseReceive");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("sendWarehouseReceive$lambda$88", dev.togo.rider.offlinemap.MainActivity.class, String.class, long.class, String.class) != null, "MainActivityDeliverySource sendWarehouseReceive$lambda$88");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("sendWarehouseReceive$lambda$88$lambda$87", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.DataApiClient$Outcome.class) != null, "MainActivityDeliverySource sendWarehouseReceive$lambda$88$lambda$87");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("showHeldReturns", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityDeliverySource showHeldReturns");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("showHeldReturns$lambda$182", android.content.DialogInterface.class, int.class) != null, "MainActivityDeliverySource showHeldReturns$lambda$182");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("showInvoice", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage$Order.class, long.class, long.class, boolean.class, boolean.class) != null, "MainActivityDeliverySource showInvoice");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("showInvoice$lambda$107", String.class, dev.togo.rider.offlinemap.OrdersPage$Order.class, boolean.class, boolean.class, dev.togo.rider.offlinemap.MainActivity.class, long.class, long.class, android.content.DialogInterface.class, int.class) != null, "MainActivityDeliverySource showInvoice$lambda$107");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("showInvoice$lambda$108", String.class, android.content.DialogInterface.class, int.class) != null, "MainActivityDeliverySource showInvoice$lambda$108");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("showInvoice$line", dev.togo.rider.offlinemap.MainActivity.class, android.widget.LinearLayout.class, String.class, String.class) != null, "MainActivityDeliverySource showInvoice$line");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("stampArrival", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.LocationSource$Fix.class) != null, "MainActivityDeliverySource stampArrival");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("stampArrival$lambda$278", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class, String.class) != null, "MainActivityDeliverySource stampArrival$lambda$278");
        ok(MainActivitySupportSource.class.getDeclaredMethod("supportPage", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySupportSource supportPage");
        ok(MainActivityDeliverySource.class.getDeclaredMethod("visitOrder", dev.togo.rider.offlinemap.MainActivity.class, java.util.List.class, org.json.JSONObject.class) != null, "MainActivityDeliverySource visitOrder");

        // visitOrder: قائمة فارغة ترجع كما هي بلا لمس self
        List empty = Collections.emptyList();
        ok(MainActivityDeliverySource.visitOrder(null, empty, null)
                == empty, "visitOrder empty identity");
        System.out.println("Units18478Test OK " + n + " checks");
    }
}
