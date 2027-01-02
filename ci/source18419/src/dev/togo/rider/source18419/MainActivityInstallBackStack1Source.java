package dev.togo.rider.source18419;

import android.util.Log;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import dev.togo.rider.offlinemap.AboutPage;
import dev.togo.rider.offlinemap.AccountPage;
import dev.togo.rider.offlinemap.AssignmentsPage;
import dev.togo.rider.offlinemap.DestinationSheet;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MenuDrawer;
import dev.togo.rider.offlinemap.NotificationPanel;
import dev.togo.rider.offlinemap.NotificationsPage;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.SettingsPage;
import dev.togo.rider.offlinemap.SupportPage;
import dev.togo.rider.offlinemap.SupportSheet;
import dev.togo.rider.offlinemap.WalletPage;

/** 18474: نقل MainActivity$installBackStack$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityInstallBackStack1Source extends OnBackPressedCallback {
    public final MainActivity this$0;

    protected MainActivityInstallBackStack1Source(MainActivity this_0) {
        super(true);
        this.this$0 = this_0;
    }

    @Override
    public void handleOnBackPressed() {
        Log.i("RiderNav053", "back-callback entered");
        SupportSheet supportSheet =
                MainActivity.access$getSupportSheet$p(this.this$0);
        if (supportSheet != null && supportSheet.handleBack103()) {
            MainActivity.access$setBackPresses$p(this.this$0, 0);
            return;
        }
        if (this.this$0.nav053StopBack()) {
            return;
        }
        {
            NotificationsPage page = MainActivity.access$getNotificationsPage$p(this.this$0);
            if (page != null && page.isPageOpen()) {
                page.close();
                Log.i("RiderOfflineMap", "notifications-close source=back");
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            AboutPage page = MainActivity.access$getAbout$p(this.this$0);
            if (page != null && page.isPageOpen()) {
                page.close();
                Log.i("RiderOfflineMap", "about-close source=back");
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            HomeOverlay page = MainActivity.access$getHome$p(this.this$0);
            if (page != null && page.foldSheet()) {
                Log.i("RiderOfflineMap", "sheet-fold source=back");
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            DestinationSheet page = MainActivity.access$getDest$p(this.this$0);
            if (page != null && page.isSheetOpen()) {
                page.dismiss();
                Log.i("RiderOfflineMap", "dest-sheet close source=back");
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            AssignmentsPage page = MainActivity.access$getAssignmentsPage$p(this.this$0);
            if (page != null && page.isPageOpen()) {
                page.close();
                Log.i("RiderOfflineMap", "assignments-close source=back");
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            NotificationPanel page = MainActivity.access$getNotificationPanelView$p(this.this$0);
            if (page != null && page.isPanelOpen()) {
                page.close();
                Log.i("RiderOfflineMap", "notification-panel close source=back");
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            HomeOverlay page = MainActivity.access$getHome$p(this.this$0);
            if (page != null && page.isOrdersPeekOpen()) {
                page.closeOrdersPeek("back");
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            SupportPage page = MainActivity.access$getSupport$p(this.this$0);
            if (page != null && page.isPageOpen()) {
                page.close();
                Log.i("RiderOfflineMap", "support-close source=back");
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            MenuDrawer page = MainActivity.access$getMenu$p(this.this$0);
            if (page != null && page.isDrawerOpen()) {
                page.close();
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            AboutPage page = MainActivity.access$getAbout$p(this.this$0);
            if (page != null && page.isPageOpen()) {
                page.close();
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            ProfilePage page = MainActivity.access$getProfile$p(this.this$0);
            if (page != null && page.isPageOpen()) {
                page.close();
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            SettingsPage page = MainActivity.access$getSettings$p(this.this$0);
            if (page != null && page.isPageOpen()) {
                page.close();
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            OrdersPage page = MainActivity.access$getOrdersPage$p(this.this$0);
            if (page != null && page.isPageOpen()) {
                page.close();
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            WalletPage page = MainActivity.access$getWallet$p(this.this$0);
            if (page != null && page.isSheetOpen()) {
                page.dismissSheet("back");
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            WalletPage page = MainActivity.access$getWallet$p(this.this$0);
            if (page != null && page.isPageOpen()) {
                page.close();
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        {
            AccountPage page = MainActivity.access$getAccount$p(this.this$0);
            if (page != null && page.isPageOpen()) {
                page.close();
                MainActivity.access$setBackPresses$p(this.this$0, 0);
                return;
            }
        }
        MainActivity.access$setBackPresses$p(this.this$0,
                MainActivity.access$getBackPresses$p(this.this$0) + 1);
        if (MainActivity.access$getBackPresses$p(this.this$0) >= 2) {
            Log.i("RiderOfflineMap", "back-exit");
            this.this$0.finish();
            return;
        }
        Toast.makeText(this.this$0, "\u062f\u0648\u0633 \u0631\u062c\u0648\u0639 \u062a\u0627\u0646\u064a \u0644\u0644\u062e\u0631\u0648\u062c", 0).show();
        Log.i("RiderOfflineMap", "back-confirm-shown");
    }
}
