package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda12;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda7;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda72;
import dev.togo.rider.offlinemap.MainActivity$aboutPage$3;
import dev.togo.rider.offlinemap.MainActivity$aboutPage$4;
import dev.togo.rider.offlinemap.MainActivity$aboutPage$5;
import dev.togo.rider.offlinemap.MainActivity$destSheet$2;
import dev.togo.rider.offlinemap.MainActivity$drawer$2;
import dev.togo.rider.offlinemap.MainActivity$drawer$3;
import dev.togo.rider.offlinemap.MainActivity$drawer$4;
import dev.togo.rider.offlinemap.MainActivity$menuBadge$1;
import dev.togo.rider.offlinemap.MainActivity$openAccount$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openAccount$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$3;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$4;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$5;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$6;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$10;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$3;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$4;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$5;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$6;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$7;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$8;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$9;
import dev.togo.rider.offlinemap.MainActivity$openProfile$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openProfile$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openProfile$page$1$3;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$10;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$11;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$4;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$5;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$6;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$7;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$8;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$9;
import dev.togo.rider.offlinemap.MainActivity$openWallet$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openWallet$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openWallet$page$1$3;
import dev.togo.rider.offlinemap.MainActivity$openWallet$page$1$4;
import dev.togo.rider.offlinemap.MainActivity$pickImage$1;
import dev.togo.rider.offlinemap.MainActivity$ratingPage$1;
import dev.togo.rider.offlinemap.MainActivity$showMapPending$1;
import dev.togo.rider.offlinemap.MainActivity$showMapPending$start$1$ok$1;
import dev.togo.rider.offlinemap.MainActivity$showMapPending$watch$1;
import dev.togo.rider.offlinemap.MainActivity$tour$2;
import dev.togo.rider.offlinemap.MainActivity$tour$3;
import dev.togo.rider.offlinemap.MainActivity$tour$4;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.widget.FrameLayout;
import dev.togo.rider.offlinemap.AboutPage;
import dev.togo.rider.offlinemap.AccountPage;
import dev.togo.rider.offlinemap.AssignmentsPage;
import dev.togo.rider.offlinemap.DestinationSheet;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda12;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda7;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda72;
import dev.togo.rider.offlinemap.MainActivity$aboutPage$3;
import dev.togo.rider.offlinemap.MainActivity$aboutPage$4;
import dev.togo.rider.offlinemap.MainActivity$aboutPage$5;
import dev.togo.rider.offlinemap.MainActivity$destSheet$2;
import dev.togo.rider.offlinemap.MainActivity$drawer$2;
import dev.togo.rider.offlinemap.MainActivity$drawer$3;
import dev.togo.rider.offlinemap.MainActivity$drawer$4;
import dev.togo.rider.offlinemap.MainActivity$menuBadge$1;
import dev.togo.rider.offlinemap.MainActivity$openAccount$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openAccount$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$3;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$4;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$5;
import dev.togo.rider.offlinemap.MainActivity$openAssignments$page$1$6;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$10;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$3;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$4;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$5;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$6;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$7;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$8;
import dev.togo.rider.offlinemap.MainActivity$openOrders$page$1$9;
import dev.togo.rider.offlinemap.MainActivity$openProfile$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openProfile$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openProfile$page$1$3;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$10;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$11;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$4;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$5;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$6;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$7;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$8;
import dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$9;
import dev.togo.rider.offlinemap.MainActivity$openWallet$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openWallet$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openWallet$page$1$3;
import dev.togo.rider.offlinemap.MainActivity$openWallet$page$1$4;
import dev.togo.rider.offlinemap.MainActivity$pickImage$1;
import dev.togo.rider.offlinemap.MainActivity$ratingPage$1;
import dev.togo.rider.offlinemap.MainActivity$showMapPending$1;
import dev.togo.rider.offlinemap.MainActivity$showMapPending$start$1$ok$1;
import dev.togo.rider.offlinemap.MainActivity$showMapPending$watch$1;
import dev.togo.rider.offlinemap.MainActivity$tour$2;
import dev.togo.rider.offlinemap.MainActivity$tour$3;
import dev.togo.rider.offlinemap.MainActivity$tour$4;
import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.offlinemap.MapPendingView;
import dev.togo.rider.offlinemap.MenuDrawer;
import dev.togo.rider.offlinemap.MenuHeader;
import dev.togo.rider.offlinemap.MenuStats;
import dev.togo.rider.offlinemap.Movements;
import dev.togo.rider.offlinemap.NotificationPanel;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.PlaceStore;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.ProfileStyle;
import dev.togo.rider.offlinemap.RatingPage;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.SettingsPage;
import dev.togo.rider.offlinemap.ShiftCounts;
import dev.togo.rider.offlinemap.SupportPage;
import dev.togo.rider.offlinemap.Tour;
import dev.togo.rider.offlinemap.WalletPage;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/** 18477: ثاني مجموعة methods الرئيسي MainActivity (صفحات/
 * فتحات، خام 3,088 سطر smali/29 method في tree176) منقولة
 * حرفيًا من smali/jadx177؛ الغلاف في MainActivity.smali بنفس
 * التوقيع والأعلام يفوّض لهذه static. الحقول تبقى في الرئيسي
 * وتُقرأ/تُكتب عبر access$get/set$p (قائمة + جديدة موثقة في
 * patch177). الداخليات المجهولة في jadx عادت لغلافاتها
 * القائمة بنفس أسرها من smali (INSTANCE للمفردات tour$4/
 * openWallet$page$1$4/openSettings$page$1$11). Result/
 * runCatching بُسّطت try/catch مكافئة في aboutPage/
 * openSystemScreen. عيب ratingPage الأصلي محفوظ حرفيًا:
 * ينشئ RatingPage جديدة فقط إن وُجدت أصلًا ويرجع null إن لم
 * توجد، وقراره لطارق. الممنوعات (قائمة تنقل/كبسولة/
 * إشعارات/رفريش/خريطة/بطاقة دعم) لم تُلمس شكلًا ولا أداءً؛
 * النقل حرفي وshowMapPending/showAttribution بلا تغيير
 * محرك/بلاطات/ستايل/سلوك. */
public final class MainActivityPagesSource {
    private MainActivityPagesSource() {
    }

    public static AboutPage aboutPage(MainActivity self) {
        AboutPage aboutPage = MainActivity.access$getAbout$p(self);
        if (aboutPage != null) {
            return aboutPage;
        }
        AboutPage aboutPage2 = new AboutPage(self);
        MainActivity.access$setAbout$p(self, aboutPage2);
        String str;
        try {
            PackageInfo packageInfo = self.getPackageManager()
                    .getPackageInfo(self.getPackageName(), 0);
            str = Build.VERSION.SDK_INT >= 28
                    ? String.valueOf(packageInfo.getLongVersionCode())
                    : String.valueOf(packageInfo.versionCode);
        } catch (Throwable th) {
            str = null;
        }
        FrameLayout frameLayout = null;
        if (str == null) {
            str = "";
        }
        aboutPage2.setVersion(str);
        aboutPage2.setOnClose(new MainActivity$aboutPage$3(aboutPage2));
        aboutPage2.setOnCheckUpdate(new MainActivity$aboutPage$4(self));
        aboutPage2.setOnStartTour(new MainActivity$aboutPage$5(self));
        FrameLayout frameLayout2 = MainActivity.access$getRoot$p(self);
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.addView(aboutPage2, new FrameLayout.LayoutParams(-1, -1));
        return aboutPage2;
    }

    public static void closeOtherPopovers(MainActivity self, String keep) {
        HomeOverlay homeOverlay;
        NotificationPanel notificationPanel;
        MenuDrawer menuDrawer;
        if (!Intrinsics.areEqual(keep, "menu") && (menuDrawer = MainActivity.access$getMenu$p(self)) != null && menuDrawer.isDrawerOpen()) {
            MenuDrawer menuDrawer2 = MainActivity.access$getMenu$p(self);
            if (menuDrawer2 != null) {
                menuDrawer2.close();
            }
            Log.i(MainActivity.TAG, "popover-close which=menu by=" + keep);
        }
        if (!Intrinsics.areEqual(keep, "notifications") && (notificationPanel = MainActivity.access$getNotificationPanelView$p(self)) != null && notificationPanel.isPanelOpen()) {
            NotificationPanel notificationPanel2 = MainActivity.access$getNotificationPanelView$p(self);
            if (notificationPanel2 != null) {
                notificationPanel2.close();
            }
            Log.i(MainActivity.TAG, "popover-close which=notifications by=" + keep);
        }
        if (Intrinsics.areEqual(keep, "orders") || (homeOverlay = MainActivity.access$getHome$p(self)) == null || !homeOverlay.isOrdersPeekOpen()) {
            return;
        }
        HomeOverlay homeOverlay2 = MainActivity.access$getHome$p(self);
        if (homeOverlay2 != null) {
            homeOverlay2.closeOrdersPeek("other-popover");
        }
        Log.i(MainActivity.TAG, "popover-close which=orders by=" + keep);
    }

    public static DestinationSheet destSheet(MainActivity self) {
        DestinationSheet destinationSheet = MainActivity.access$getDest$p(self);
        if (destinationSheet != null) {
            return destinationSheet;
        }
        DestinationSheet destinationSheet2 = new DestinationSheet(self);
        MainActivity.access$setDest$p(self, destinationSheet2);
        FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.addView(destinationSheet2, new FrameLayout.LayoutParams(-1, -1));
        destinationSheet2.setOnGo(new MainActivity$destSheet$2(self));
        return destinationSheet2;
    }

    public static MenuDrawer drawer(MainActivity self) {
        MenuDrawer menuDrawer = MainActivity.access$getMenu$p(self);
        if (menuDrawer != null) {
            return menuDrawer;
        }
        MainActivity mainActivity = self;
        MenuDrawer menuDrawer2 = new MenuDrawer(mainActivity);
        MainActivity.access$setMenu$p(self, menuDrawer2);
        FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.addView(menuDrawer2, new FrameLayout.LayoutParams(-1, -1));
        menuDrawer2.setOnPage(new MainActivity$drawer$2(self));
        menuDrawer2.setOnLogout(new MainActivity$drawer$3(self));
        menuDrawer2.setOnHeaderClick(new MainActivity$drawer$4(menuDrawer2, self));
        menuDrawer2.setOnBadgeClick(new MainActivity$menuBadge$1(self));
        String name = RiderProfile.INSTANCE.name(mainActivity);
        ShiftCounts shiftCounts = MainActivityHelpersSource.shiftCounts(self);
        menuDrawer2.render(new MenuHeader(name, null, null, shiftCounts != null ? Integer.valueOf(shiftCounts.getDoneToday()) : null, null, 22, null), new MenuStats(MainActivity.access$getStopOrders$p(self).isEmpty() ? null : Integer.valueOf(MainActivity.access$getStopOrders$p(self).size()), MainActivity.access$getSuccessTotal$p(self), MainActivity.access$getSuccessMonth$p(self)), null);
        return menuDrawer2;
    }

    public static void goHomeForTour(MainActivity self) {
        drawer(self).close();
        AboutPage aboutPage = MainActivity.access$getAbout$p(self);
        if (aboutPage != null && aboutPage.isPageOpen()) {
            aboutPage.close();
        }
        SupportPage supportPage = MainActivity.access$getSupport$p(self);
        if (supportPage != null && supportPage.isPageOpen()) {
            supportPage.close();
        }
        DestinationSheet destinationSheet = MainActivity.access$getDest$p(self);
        if (destinationSheet != null && destinationSheet.getVisibility() == 0) {
            destinationSheet.setVisibility(8);
        }
        Log.i(MainActivity.TAG, "tour-home");
    }

    public static void logPageEmpty(MainActivity self, String name, String reason) {
        Log.i(MainActivity.TAG, "page-empty name=" + name + " reason=" + reason);
    }

    public static void logPageOpen(MainActivity self, String name, String source, String code, Integer rows) {
        if (code == null) {
            code = "-";
        }
        Log.i(MainActivity.TAG, "page-open name=" + name + " source=" + source + " code=" + code + (rows != null ? " rows=" + rows : ""));
    }

    public static void logPageOpen$default(
            MainActivity mainActivity, String str, String str2,
            String str3, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        logPageOpen(mainActivity, str, str2, str3, num);
    }

    public static void maybeTour(MainActivity self) {
        if (MainActivity.access$getTourAsked$p(self)) {
            return;
        }
        MainActivity.access$setTourAsked$p(self, true);
        SharedPreferences sharedPreferences = self.getSharedPreferences("rider-tour", 0);
        if (sharedPreferences.getBoolean("togo_tour", false)) {
            Log.i(MainActivity.TAG, "tour-check flag=true firstRun=false show=false");
            return;
        }
        String existingInstallReason = MainActivityHelpersSource.existingInstallReason(self);
        if (existingInstallReason != null) {
            sharedPreferences.edit().putBoolean("togo_tour", true).apply();
            Log.i(MainActivity.TAG, "tour-check flag=false firstRun=false show=false reason=" + existingInstallReason);
            return;
        }
        Log.i(MainActivity.TAG, "tour-check flag=false firstRun=true show=true");
        FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.postDelayed(new MainActivity$$ExternalSyntheticLambda12(self), 1500L);
    }

    public static void maybeTour$lambda$51(MainActivity mainActivity) {
        try {
            maybeTour$lambda$51$orig111(mainActivity);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard111 tourAuto", th);
            MainActivity.access$guardDiag110(mainActivity, "tourAuto", th);
        }
    }

    public static void maybeTour$lambda$51$orig111(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isFinishing()) {
            return;
        }
        DestinationSheet destinationSheet = MainActivity.access$getDest$p(this$0);
        if (destinationSheet != null && destinationSheet.getVisibility() == 0) {
            Log.i(MainActivity.TAG, "tour-check show=false reason=destnav-open");
        } else {
            Log.i(MainActivity.TAG, "tour-check show=true reason=first-run");
            startTourAuto(this$0);
        }
    }

    public static void openAccount(MainActivity self) {
        AccountPage accountPage = MainActivity.access$getAccount$p(self);
        if (accountPage == null) {
            accountPage = new AccountPage(self);
            MainActivity.access$setAccount$p(self, accountPage);
            accountPage.setOnBack(new MainActivity$openAccount$page$1$1(accountPage));
            accountPage.setOnRetry(new MainActivity$openAccount$page$1$2(self));
            FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            frameLayout.addView(accountPage, new FrameLayout.LayoutParams(-1, -1));
        }
        String name = RiderProfile.INSTANCE.name(self);
        if (name == null) {
            name = "";
        }
        String str = MainActivity.access$getOpenShiftId$p(self);
        if (str != null && str.length() != 0) {
            StringBuilder append = new StringBuilder(name).append(" · شيفت ");
            if (str.length() > 8) {
                str = str.substring(0, 8);
            }
            name = append.append(str).toString();
        }
        accountPage.setRiderName(name);
        accountPage.open();
        logPageOpen$default(self, "account", "server", null, null, 12, null);
        MainActivity.access$loadAccount(self);
    }

    public static void openAssignments(MainActivity self) {
        AssignmentsPage assignmentsPage = MainActivity.access$getAssignmentsPage$p(self);
        if (assignmentsPage == null) {
            assignmentsPage = new AssignmentsPage(self);
            MainActivity.access$setAssignmentsPage$p(self, assignmentsPage);
            FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            frameLayout.addView(assignmentsPage, new FrameLayout.LayoutParams(-1, -1));
            assignmentsPage.setOnBack(new MainActivity$openAssignments$page$1$1(assignmentsPage));
            assignmentsPage.setOnRefresh(new MainActivity$openAssignments$page$1$2(self));
            assignmentsPage.setOnCall(new MainActivity$openAssignments$page$1$3(self));
            assignmentsPage.setOnWhatsApp(new MainActivity$openAssignments$page$1$4(self));
            assignmentsPage.setOnMap(new MainActivity$openAssignments$page$1$5(self, assignmentsPage));
            assignmentsPage.setOnReport(new MainActivity$openAssignments$page$1$6(self, assignmentsPage));
        }
        List<OrdersPage$Order> list = MainActivity.access$getStopOrders$p(self);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (true ^ ((OrdersPage$Order) obj).getDone()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        String str = MainActivity.access$getOrdersError$p(self);
        int i = 0;
        assignmentsPage.render(arrayList2, str, MainActivity.access$getOrdersLoadedFrom$p(self) == null && str == null);
        assignmentsPage.open();
        List<OrdersPage$Order> list2 = MainActivity.access$getStopOrders$p(self);
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if ((!((OrdersPage$Order) it.next()).getDone()) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        Log.i(MainActivity.TAG, "assignments-open rows=" + i);
    }

    public static void openOrders(MainActivity self) {
        OrdersPage ordersPage = MainActivity.access$getOrdersPage$p(self);
        if (ordersPage == null) {
            ordersPage = new OrdersPage(self);
            MainActivity.access$setOrdersPage$p(self, ordersPage);
            ordersPage.setOnBack(new MainActivity$openOrders$page$1$1(ordersPage));
            ordersPage.setOnRefresh(new MainActivity$openOrders$page$1$2(self, ordersPage));
            ordersPage.setOnFilter(new MainActivity$openOrders$page$1$3(self, ordersPage));
            ordersPage.setOnDateChange(new MainActivity$openOrders$page$1$4(self));
            ordersPage.setOnOpenOrder(new MainActivity$openOrders$page$1$5(self));
            ordersPage.setOnMapOrder(new MainActivity$openOrders$page$1$6(self, ordersPage));
            ordersPage.setOnWhatsAppOrder(new MainActivity$openOrders$page$1$7(self));
            ordersPage.setOnCallOrder(new MainActivity$openOrders$page$1$8(self));
            ordersPage.setOnPage(new MainActivity$openOrders$page$1$9(self, ordersPage));
            ordersPage.setOnWarehouseReceive(new MainActivity$openOrders$page$1$10(self));
            FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            frameLayout.addView(ordersPage, new FrameLayout.LayoutParams(-1, -1));
        }
        OrdersPage.render$default(ordersPage, pageOrders(self, MainActivity.access$getOrdersFilter$p(self)), MainActivity.access$getOrdersFilter$p(self), "", MainActivity.access$getOrdersDate$p(self), MainActivityHelpersSource.deliveryCounts(self), MainActivity.access$getOrdersError$p(self), MainActivity.access$getOrdersAdmin$p(self), MainActivity.access$getOrdersPageIndex$p(self), null, null, null, MainActivity.access$getDeliveryLog$p(self), 1792, null);
        ordersPage.open();
        int size = MainActivity.access$getStopOrders$p(self).size();
        String str = MainActivity.access$getOrdersLoadedFrom$p(self);
        if (str == null) {
            str = "none";
        }
        Log.i(MainActivity.TAG, "orders-open rows=" + size + " source=" + str);
        String str2 = MainActivity.access$getOrdersLoadedFrom$p(self);
        logPageOpen(self, "orders", str2 != null ? "server" : "none", str2, Integer.valueOf(MainActivity.access$getStopOrders$p(self).size()));
        MainActivity.access$loadOrders(self);
    }

    public static void openProfile(MainActivity self) {
        String str;
        String str2;
        ProfilePage profilePage = MainActivity.access$getProfile$p(self);
        if (profilePage != null) {
            profilePage.bringToFront();
        }
        logPageOpen$default(self, "profile", "server", null, null, 12, null);
        ProfilePage profilePage2 = MainActivity.access$getProfile$p(self);
        if (profilePage2 == null) {
            profilePage2 = new ProfilePage(self, ProfileStyle.MINIMAL);
            profilePage2.setOnBack(new MainActivity$openProfile$page$1$1(profilePage2));
            profilePage2.setOnOpenSettings(new MainActivity$openProfile$page$1$2(profilePage2, self));
            profilePage2.setOnDelete(new MainActivity$openProfile$page$1$3(self));
            FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            frameLayout.addView(profilePage2, new FrameLayout.LayoutParams(-1, -1));
            MainActivity.access$setProfile$p(self, profilePage2);
        }
        MainActivity mainActivity = self;
        profilePage2.renderLegacy(RiderProfile.INSTANCE.name(mainActivity), MainActivityHelpersSource.ratingPercent(self), RiderProfile.INSTANCE.image(mainActivity));
        profilePage2.open();
        String name = RiderProfile.INSTANCE.name(mainActivity);
        Integer performanceRating = MainActivityHelpersSource.ratingPercent(self);
        if (performanceRating == null || (str = performanceRating.toString()) == null) {
            str = "-";
        }
        Log.i(MainActivity.TAG, "profile-open name=" + name + " rating=" + str);
        Integer num = MainActivity.access$getPerformanceRating$p(self);
        String str3 = num != null ? "loaded" : MainActivity.access$getOrdersError$p(self) != null ? "refused" : "absent";
        if (num == null || (str2 = num.toString()) == null) {
            str2 = "unavailable";
        }
        Log.i(MainActivity.TAG, "profile-rating source=leader_v2_state.performance_rating state=" + str3 + " value=" + str2);
    }

    public static void openSettings(MainActivity self) {
        SettingsPage settingsPage = MainActivity.access$getSettings$p(self);
        if (settingsPage == null) {
            settingsPage = new SettingsPage(self);
            MainActivity.access$setSettings$p(self, settingsPage);
            settingsPage.setOnBack(new MainActivity$openSettings$page$1$1(settingsPage));
            settingsPage.setOnSaveName(new MainActivity$openSettings$page$1$2(settingsPage, self));
            settingsPage.setOnPickImage(new MainActivity$pickImage$1(settingsPage, self));
            settingsPage.setOnSavePlace(new MainActivity$openSettings$page$1$4(settingsPage, self));
            settingsPage.setOnActivatePlace(new MainActivity$openSettings$page$1$5(self, settingsPage));
            settingsPage.setOnStopPlace(new MainActivity$openSettings$page$1$6(self, settingsPage));
            settingsPage.setOnOpenNotificationSettings(new MainActivity$openSettings$page$1$7(self));
            settingsPage.setOnOpenExactAlarmSettings(new MainActivity$openSettings$page$1$8(self));
            settingsPage.setOnOpen(new MainActivity$openSettings$page$1$9(self, settingsPage));
            settingsPage.setOnAlarmTest(new MainActivity$openSettings$page$1$10(self));
            settingsPage.setOnDelete(MainActivity$openSettings$page$1$11.INSTANCE);
            FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            frameLayout.addView(settingsPage, new FrameLayout.LayoutParams(-1, -1));
        }
        settingsPage.bringToFront();
        renderPlaces(self, settingsPage);
        settingsPage.open();
        MainActivity.access$refreshAlarmPermissions(self, settingsPage);
        Log.i(MainActivity.TAG, "settings-open name=" + RiderProfile.INSTANCE.name(self));
        logPageOpen$default(self, "settings", "none", null, null, 12, null);
    }

    public static void openSystemScreen(MainActivity self, String action, String tag) {
        Intent intent = new Intent(action);
        if (Intrinsics.areEqual(action, "android.settings.APP_NOTIFICATION_SETTINGS")) {
            intent.putExtra("android.provider.extra.APP_PACKAGE", self.getPackageName());
        } else {
            intent.setData(Uri.parse("package:" + self.getPackageName()));
        }
        try {
            self.startActivity(intent);
            Log.i(MainActivity.TAG, "settings-open-system screen=" + tag);
        } catch (Throwable th) {
            Log.w(MainActivity.TAG, "settings-open-system-failed screen="
                    + tag + " reason=" + th.getMessage());
        }
    }

    public static void openWallet(MainActivity self) {
        WalletPage walletPage = MainActivity.access$getWallet$p(self);
        if (walletPage == null) {
            walletPage = new WalletPage(self);
            MainActivity.access$setWallet$p(self, walletPage);
            walletPage.setOnBack(new MainActivity$openWallet$page$1$1(walletPage));
            walletPage.setOnRetry(new MainActivity$openWallet$page$1$2(self, walletPage));
            walletPage.setOnPeriod(new MainActivity$openWallet$page$1$3(self));
            walletPage.setOnPickDay(MainActivity$openWallet$page$1$4.INSTANCE);
            FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            frameLayout.addView(walletPage, new FrameLayout.LayoutParams(-1, -1));
        }
        walletPage.open();
        logPageOpen(self, "wallet", "server", null, null);
        MainActivity.access$loadWallet(self, WalletPage.Period.MONTH);
    }

    public static List<OrdersPage$Order> pageOrders(MainActivity self, OrdersPage.Filter filter) {
        if (filter != OrdersPage.Filter.DONE) {
            return MainActivity.access$getStopOrders$p(self);
        }
        String ordersDayKey = MainActivityHelpersSource.ordersDayKey(self);
        List<Movements$Entry> list = MainActivity.access$getDeliveryLog$p(self);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((Movements$Entry) obj).getDateKey(), ordersDayKey)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Movements$Entry) it.next()).getOrder());
        }
        return arrayList3;
    }

    public static RatingPage ratingPage(MainActivity self) {
        RatingPage ratingPage = MainActivity.access$getRating$p(self);
        if (ratingPage != null) {
            ratingPage = new RatingPage(self);
            MainActivity.access$setRating$p(self, ratingPage);
            ratingPage.setOnBack(new MainActivity$ratingPage$1(ratingPage));
            FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
            }
            frameLayout.addView(ratingPage, new FrameLayout.LayoutParams(-1, -1));
        }
        return ratingPage;
    }

    public static void renderPlaces(MainActivity self, SettingsPage page) {
        MainActivity mainActivity = self;
        String name = RiderProfile.INSTANCE.name(mainActivity);
        String phone = RiderProfile.INSTANCE.phone(mainActivity);
        PlaceStore$Place load = PlaceStore.INSTANCE.load(mainActivity, "home");
        SettingsPage$Place place = load != null ? new SettingsPage$Place(load.getLat(), load.getLng()) : null;
        PlaceStore$Place load2 = PlaceStore.INSTANCE.load(mainActivity, "work");
        page.render(name, phone, place, load2 != null ? new SettingsPage$Place(load2.getLat(), load2.getLng()) : null, PlaceStore.INSTANCE.active(mainActivity));
        boolean z = PlaceStore.INSTANCE.load(mainActivity, "home") != null;
        boolean z2 = PlaceStore.INSTANCE.load(mainActivity, "work") != null;
        String active = PlaceStore.INSTANCE.active(mainActivity);
        if (active == null) {
            active = "-";
        }
        Log.i(MainActivity.TAG, "places-drawn home=" + z + " work=" + z2 + " active=" + active);
    }

    public static void showAttribution(MainActivity self) {
        new AlertDialog.Builder(self).setTitle("مصادر الخريطة").setMessage("© مساهمو OpenStreetMap\nبلاطات OpenFreeMap · بيانات OpenMapTiles").setPositiveButton("تمام", (DialogInterface.OnClickListener) null).show();
    }

    public static void showMapPending(MainActivity self, final MapInstaller installer) {
        MainActivity.access$stage(self, 0, "map-missing");
        MapPendingView mapPendingView = new MapPendingView(self);
        FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.removeAllViews();
        FrameLayout frameLayout3 = MainActivity.access$getRoot$p(self);
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout3 = null;
        }
        frameLayout3.addView(mapPendingView, new FrameLayout.LayoutParams(-1, -1));
        mapPendingView.progress(0, 0L);
        Log.i(MainActivity.TAG, "map-pending shown");
        Runnable runnable = new MainActivity$showMapPending$watch$1(self, installer);
        FrameLayout frameLayout4 = MainActivity.access$getRoot$p(self);
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            frameLayout2 = frameLayout4;
        }
        frameLayout2.postDelayed(runnable, 1000L);
        mapPendingView.setOnRetry(new MainActivity$showMapPending$1(mapPendingView, installer, self));
        showMapPending$start(installer, self, mapPendingView);
    }

    public static void showMapPending$start(final MapInstaller mapInstaller, final MainActivity mainActivity, final MapPendingView mapPendingView) {
        Thread thread = new Thread(new MainActivity$$ExternalSyntheticLambda72(mapInstaller, mainActivity, mapPendingView), "rider-map-download");
        thread.setDaemon(true);
        thread.start();
    }

    public static void showMapPending$start$lambda$17(final MapInstaller installer, final MainActivity this$0, final MapPendingView pending) {
        Intrinsics.checkNotNullParameter(installer, "$installer");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(pending, "$pending");
        boolean ensure = installer.ensure(new MainActivity$showMapPending$start$1$ok$1(this$0, pending));
        this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda7(this$0, installer, ensure, pending));
    }

    public static void showMapPending$start$lambda$17$lambda$16(MainActivity this$0, MapInstaller installer, boolean z, MapPendingView pending) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(installer, "$installer");
        Intrinsics.checkNotNullParameter(pending, "$pending");
        if (this$0.isDestroyed() || this$0.isFinishing()) {
            return;
        }
        boolean ready = installer.ready();
        Log.i(MainActivity.TAG, "map-pending finished ok=" + z + " disk-ready=" + ready);
        if (z || ready) {
            Log.i(MainActivity.TAG, "map-pending complete; reopening with the verified archive");
            this$0.recreate();
        } else {
            Log.w(MainActivity.TAG, "map-pending failed; parts kept for the next attempt");
            pending.fail();
        }
    }

    public static void startTour(MainActivity self) {
        Log.i(MainActivity.TAG, "tour-start source=about");
        goHomeForTour(self);
        tour(self).start();
    }

    public static void startTourAuto(MainActivity self) {
        goHomeForTour(self);
        Log.i(MainActivity.TAG, "tour-start source=auto");
        tour(self).start();
    }

    public static Tour tour(MainActivity self) {
        Tour tour = MainActivity.access$getTourView$p(self);
        if (tour != null) {
            return tour;
        }
        Tour tour2 = new Tour(self);
        MainActivity.access$setTourView$p(self, tour2);
        FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.addView(tour2, new FrameLayout.LayoutParams(-1, -1));
        tour2.setTargetBounds(new MainActivity$tour$2(self));
        tour2.setOnMenu(new MainActivity$tour$3(self));
        tour2.setOnFinish(MainActivity$tour$4.INSTANCE);
        return tour2;
    }

}
