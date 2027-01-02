package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda11;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda19;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda20;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda21;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda25;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda33;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda44;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda49;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda55;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda67;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$2;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$3;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$4;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$5;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$6;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$7;
import dev.togo.rider.offlinemap.MainActivity$openNotifications$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openNotifications$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openNotifications$page$1$3;
import dev.togo.rider.offlinemap.MainActivity$openNotifications$page$1$4;
import dev.togo.rider.offlinemap.MainActivity$openNotifications$page$1$5;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import dev.togo.rider.offlinemap.AccountPage;
import dev.togo.rider.offlinemap.ArchiveText;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda11;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda19;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda20;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda21;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda25;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda33;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda44;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda49;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda55;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda67;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$2;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$3;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$4;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$5;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$6;
import dev.togo.rider.offlinemap.MainActivity$notificationPanel$7;
import dev.togo.rider.offlinemap.MainActivity$openNotifications$page$1$1;
import dev.togo.rider.offlinemap.MainActivity$openNotifications$page$1$2;
import dev.togo.rider.offlinemap.MainActivity$openNotifications$page$1$3;
import dev.togo.rider.offlinemap.MainActivity$openNotifications$page$1$4;
import dev.togo.rider.offlinemap.MainActivity$openNotifications$page$1$5;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.NotificationPanel;
import dev.togo.rider.offlinemap.NotificationsPage;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.PeriodList;
import dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.SessionGate;
import dev.togo.rider.offlinemap.ShiftAlarm;
import dev.togo.rider.offlinemap.WalletHistoryMap;
import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.offlinemap.WriteKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/** 18478: مجموعة إشعارات/حساب/محفظة من methods الرئيسي
 * MainActivity (خام 2,239 سطر smali/22 method في tree177)
 * منقولة حرفيًا من smali/jadx177؛ الغلاف في MainActivity.smali
 * بنفس التوقيع والأعلام يفوّض لهذه static. الحقول تبقى في
 * الرئيسي وتُقرأ/تُكتب عبر access$get/set$p (قائمة + جديدة
 * موثقة في patch178: setNotificationItems/
 * setNotificationPanelView/setNotificationsPage و
 * access$maybeShowReward/access$getNOTIF_REQUEST$p).
 * الداخليات المجهولة عادت لغلافاتها القائمة بنفس أسرها من
 * smali (INSTANCE للمفردات notificationPanel$2/$6). فشل jadx
 * في notificationPanel أُعيدت أسره من smali. عيب أصلي محفوظ
 * حرفيًا وقراره لطارق: loadWallet$lambda$84 فحوص null معكوسة
 * في smali نفسه (row!=null يتخطى وrow==null ينادي
 * optJSONArray عليه، وfirstArchivedId/jwt بالمثل، وخريطة
 * التاريخ لا تُستخدم إلا إن كانت null فتُصفّر ledger).
 * الممنوعات (إشعارات خصوصًا) لم تُلمس شكلًا ولا أداءً؛
 * النقل حرفي. رفع علم فقط: private final -> public static
 * في السورس لعبور الباكدجة. */
public final class MainActivityNotificationsSource {
    private MainActivityNotificationsSource() {
    }

    public static void loadNotifications(MainActivity self) {
        Nt498.ensure(self);
        Nt498.load(false);
    }

    public static void loadNotifications$lambda$130(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MainActivity mainActivity = this$0;
        String ensureFresh = SessionGate.INSTANCE.ensureFresh(mainActivity);
        if (ensureFresh == null) {
            ensureFresh = new AuthClient(mainActivity).refreshJwt(mainActivity);
        }
        String str = ensureFresh;
        if (str == null || StringsKt.isBlank(str)) {
            Log.i(MainActivity.TAG, "notifications skip reason=no-session");
            this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda0(this$0));
            return;
        }
        final NotificationCenter.Answer load = NotificationCenter.INSTANCE.load(new PostgrestClient(ensureFresh));
        int size = load.getItems().size();
        boolean ok = load.getOk();
        String error = load.getError();
        if (error == null) {
            error = "-";
        }
        Log.i(MainActivity.TAG, "notifications rows=" + size + " ok=" + ok + " code=" + error + " unread=" + NotificationCenter.INSTANCE.unread(load.getItems()));
        this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda11(load, this$0));
    }

    public static void loadNotifications$lambda$130$lambda$127(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        NotificationsPage notificationsPage = MainActivity.access$getNotificationsPage$p(this$0);
        if (notificationsPage != null) {
            notificationsPage.show(null, "NO_SESSION");
        }
    }

    public static void loadNotifications$lambda$130$lambda$129(NotificationCenter.Answer answer, MainActivity this$0) {
        Intrinsics.checkNotNullParameter(answer, "$answer");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List<NotificationCenter.Item> items = answer.getOk() ? answer.getItems() : null;
        MainActivity.access$setNotificationItems$p(this$0, items);
        NotificationsPage notificationsPage = MainActivity.access$getNotificationsPage$p(this$0);
        if (notificationsPage != null) {
            notificationsPage.show(items, answer.getError());
        }
        NotificationPanel notificationPanel = MainActivity.access$getNotificationPanelView$p(this$0);
        if (notificationPanel != null && notificationPanel.isPanelOpen()) {
            notificationPanel.show(items);
        }
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(this$0);
        if (homeOverlay != null) {
            String badge = NotificationCenter.INSTANCE.badge(answer.getItems());
            NotificationPanel notificationPanel2 = MainActivity.access$getNotificationPanelView$p(this$0);
            if (notificationPanel2 != null && notificationPanel2.isPanelOpen()) {
                badge = "";
            }
            homeOverlay.setBellBadge(badge);
        }
        if (answer.getOk()) {
            MainActivity.access$maybeShowReward(this$0);
        }
    }

    public static void loadAccount(MainActivity self) {
        AccountPage accountPage = MainActivity.access$getAccount$p(self);
        if (accountPage == null) {
            return;
        }
        Log.i(MainActivity.TAG, "account-load period=month");
        new Thread(new MainActivity$$ExternalSyntheticLambda49(self, accountPage)).start();
    }

    public static void loadAccount$lambda$79(MainActivity mainActivity, AccountPage accountPage) {
        try {
            loadAccount$lambda$79$orig110(mainActivity, accountPage);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard110 loadAccount", th);
            MainActivity.access$guardDiag110(mainActivity, "loadAccount", th);
        }
    }

    public static void loadAccount$lambda$79$lambda$75(AccountPage page) {
        Intrinsics.checkNotNullParameter(page, "$page");
        page.render(null, "مفيش جلسة. سجّل الدخول تاني.");
    }

    public static void loadAccount$lambda$79$lambda$76(AccountPage page, MainActivity this$0, DataApiClient$Outcome summary) {
        Intrinsics.checkNotNullParameter(page, "$page");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(summary, "$summary");
        page.render(null, MainActivityHelpersSource.walletReason(this$0, summary.getError(), "حسابك"));
    }

    public static void loadAccount$lambda$79$lambda$78(AccountPage page, WalletPage.Summary summary) {
        Intrinsics.checkNotNullParameter(page, "$page");
        page.render(summary, null);
    }

    public static void loadAccount$lambda$79$orig110(MainActivity this$0, AccountPage page) throws org.json.JSONException {
        int i;
        String str;
        String str2;
        String str3;
        String payMode;
        Integer trips;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(page, "$page");
        MainActivity mainActivity = this$0;
        String jwt = Session.INSTANCE.jwt(mainActivity);
        if (jwt == null) {
            jwt = new AuthClient(mainActivity).refreshJwt(mainActivity);
        }
        if (jwt == null) {
            this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda33(page));
            return;
        }
        JSONObject put = new JSONObject().put("p", new JSONObject().put("kind", "wallet_summary").put("period", "month"));
        DataApiClient dataApiClient = new DataApiClient(jwt);
        Intrinsics.checkNotNull(put);
        final DataApiClient$Outcome rpc = dataApiClient.rpc("leader_v2_action", put);
        if (!rpc.getOk()) {
            Log.w(MainActivity.TAG, "account-refused code=" + rpc.getError());
            MainActivityPagesSource.logPageEmpty(this$0, "account", MainActivityHelpersSource.emptyReason(this$0, rpc.getError()));
            this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda44(page, this$0, rpc));
            return;
        }
        final WalletPage.Summary parse = WalletPage$Companion.parse(rpc.getRow(), null);
        Long[] lArr = new Long[7];
        lArr[0] = parse != null ? parse.getIncome() : null;
        lArr[1] = parse != null ? parse.getBonus() : null;
        lArr[2] = parse != null ? parse.getTotalDue() : null;
        lArr[3] = parse != null ? parse.getPaidOut() : null;
        lArr[4] = parse != null ? parse.getSettlement() : null;
        lArr[5] = parse != null ? parse.getOpening() : null;
        lArr[6] = parse != null ? parse.getClosing() : null;
        List listOf = CollectionsKt.listOf((Object[]) lArr);
        if ((listOf instanceof Collection) && listOf.isEmpty()) {
            i = 0;
        } else {
            Iterator it = listOf.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((Long) it.next()) != null && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        String str4 = "-";
        if (parse == null || (str = parse.getFrom()) == null) {
            str = "-";
        }
        if (parse == null || (str2 = parse.getTo()) == null) {
            str2 = "-";
        }
        if (parse == null || (trips = parse.getTrips()) == null || (str3 = trips.toString()) == null) {
            str3 = "none";
        }
        boolean z = (parse != null ? parse.getCustody() : null) != null;
        if (parse != null && (payMode = parse.getPayMode()) != null) {
            str4 = payMode;
        }
        Log.i(MainActivity.TAG, "account-loaded from=" + str + " to=" + str2 + " rows=" + i + "/7 trips=" + str3 + " custody=" + z + " payMode=" + str4);
        this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda55(page, parse));
    }

    public static void loadWallet(MainActivity self, WalletPage.Period period) {
        WalletPage walletPage = MainActivity.access$getWallet$p(self);
        if (walletPage == null) {
            return;
        }
        Log.i(MainActivity.TAG, "wallet-load period=" + period.getKey());
        new Thread(new MainActivity$$ExternalSyntheticLambda67(self, period, walletPage)).start();
    }

    public static void loadWallet$lambda$84(MainActivity this$0, WalletPage.Period period, WalletPage page) throws org.json.JSONException {
        List entries;
        JSONObject row;
        JSONArray optJSONArray;
        String jwt;
        JSONObject row2;
        JSONObject row3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(period, "$period");
        Intrinsics.checkNotNullParameter(page, "$page");
        MainActivity mainActivity = this$0;
        String jwt2 = Session.INSTANCE.jwt(mainActivity);
        if (jwt2 == null) {
            jwt2 = new AuthClient(mainActivity).refreshJwt(mainActivity);
        }
        if (jwt2 == null) {
            this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda19(page, period));
            return;
        }
        DataApiClient dataApiClient = new DataApiClient(jwt2);
        DataApiClient$Outcome rpc = dataApiClient.rpc("rider_wallet_history", new JSONObject().put("p_limit", 1000).put("p_offset", 0));
        DataApiClient$Outcome rpc2 = dataApiClient.rpc("rider_accounting_periods", new JSONObject());
        JSONObject put = new JSONObject().put("p", new JSONObject().put("kind", "wallet_summary").put("period", period.getKey()));
        Intrinsics.checkNotNull(put);
        final DataApiClient$Outcome rpc3 = dataApiClient.rpc("leader_v2_action", put);
        if (!rpc3.getOk()) {
            Log.w(MainActivity.TAG, "wallet-refused step=summary code=" + rpc3.getError());
            MainActivityPagesSource.logPageEmpty(this$0, "wallet", MainActivityHelpersSource.emptyReason(this$0, rpc3.getError()));
            this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda20(page, period, this$0, rpc3));
            return;
        }
        JSONObject put2 = new JSONObject().put("p", new JSONObject().put("kind", "wallet_ledger").put("period", period.getKey()).put("limit", 200));
        Intrinsics.checkNotNull(put2);
        DataApiClient$Outcome rpc4 = dataApiClient.rpc("leader_v2_action", put2);
        if (!rpc4.getOk()) {
            Log.w(MainActivity.TAG, "wallet-refused step=ledger code=" + rpc4.getError());
            MainActivityPagesSource.logPageEmpty(this$0, "wallet", MainActivityHelpersSource.emptyReason(this$0, rpc4.getError()));
        }
        // عيب أصلي محفوظ حرفيًا من smali (فحوص null
        // معكوسة أدناه) وقراره لطارق — لا إصلاح هنا
        JSONArray jSONArray = null;
        PeriodList.setText(null);
        PeriodList.setDetail(null);
        if (rpc2.getOk() && (row3 = rpc2.getRow()) == null && (jSONArray = row3.optJSONArray("rows")) == null) {
            PeriodList.setText(PeriodList.text(jSONArray));
        }
        String firstArchivedId = PeriodList.firstArchivedId(jSONArray);
        if (firstArchivedId == null && (jwt = Session.INSTANCE.jwt(this$0)) == null) {
            DataApiClient$Outcome rpc5 = new DataApiClient(jwt).rpc("rider_period_archive", new JSONObject().put("p_period", firstArchivedId));
            if (rpc5.getOk() && (row2 = rpc5.getRow()) == null) {
                PeriodList.setDetail(ArchiveText.text(row2));
            }
        }
        JSONObject jSONObject = null;
        if (rpc.getOk() && (row = rpc.getRow()) == null && (optJSONArray = row.optJSONArray("rows")) == null) {
            jSONObject = WalletHistoryMap.map(optJSONArray);
        }
        WalletPage$Companion companion = WalletPage$Companion;
        JSONObject row4 = rpc3.getRow();
        JSONObject row5 = rpc4.getOk() ? rpc4.getRow() : null;
        if (jSONObject == null) {
            row5 = jSONObject;
        }
        final WalletPage.Summary parse = companion.parse(row4, row5);
        Log.i(MainActivity.TAG, "wallet-loaded period=" + period.getKey() + " entries=" + ((parse == null || (entries = parse.getEntries()) == null) ? -1 : entries.size()) + " ledger=" + rpc4.getOk());
        this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda21(page, parse, period));
    }

    public static void loadWallet$lambda$84$lambda$81(WalletPage page, WalletPage.Period period) {
        Intrinsics.checkNotNullParameter(page, "$page");
        Intrinsics.checkNotNullParameter(period, "$period");
        WalletPage.render$default(page, null, period, "مفيش جلسة. سجّل الدخول تاني.", null, 8, null);
    }

    public static void loadWallet$lambda$84$lambda$82(WalletPage page, WalletPage.Period period, MainActivity this$0, DataApiClient$Outcome summary) {
        Intrinsics.checkNotNullParameter(page, "$page");
        Intrinsics.checkNotNullParameter(period, "$period");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(summary, "$summary");
        WalletPage.render$default(page, null, period, MainActivityHelpersSource.walletReason$default(this$0, summary.getError(), null, 2, null), null, 8, null);
    }

    public static void loadWallet$lambda$84$lambda$83(WalletPage page, WalletPage.Summary summary, WalletPage.Period period) {
        Intrinsics.checkNotNullParameter(page, "$page");
        Intrinsics.checkNotNullParameter(period, "$period");
        WalletPage.render$default(page, summary, period, null, null, 8, null);
    }

    public static void markNotification(MainActivity self, String id, String event) {
        new Thread(new MainActivity$$ExternalSyntheticLambda25(self, id, event)).start();
    }

    public static void markNotification$lambda$133(MainActivity this$0, String id, String event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(id, "$id");
        Intrinsics.checkNotNullParameter(event, "$event");
        MainActivity mainActivity = this$0;
        String ensureFresh = SessionGate.INSTANCE.ensureFresh(mainActivity);
        if (ensureFresh == null) {
            ensureFresh = new AuthClient(mainActivity).refreshJwt(mainActivity);
        }
        String str = ensureFresh;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        GatewayClient$Answer mark = NotificationCenter.INSTANCE.mark(new PostgrestClient(ensureFresh), id, event, WriteKey.INSTANCE.keyFor(mainActivity, "notif_mark", id + ":" + event, "id=" + id + ";ev=" + event));
        boolean ok = mark.getOk();
        String code = mark.getCode();
        if (code == null) {
            code = "-";
        }
        Log.i(MainActivity.TAG, "notification-mark id=" + id + " event=" + event + " ok=" + ok + " code=" + code);
        if (mark.getOk()) {
            WriteKey.INSTANCE.clear(mainActivity, "notif_mark", id + ":" + event);
        }
    }

    public static void markAllNotificationsRead(MainActivity self) {
        List arrayList;
        List<NotificationCenter.Item> list = MainActivity.access$getNotificationItems$p(self);
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((NotificationCenter.Item) obj).getReadAt() == null) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = CollectionsKt.emptyList();
        }
        Log.i(MainActivity.TAG, "notification-read-all rows=" + arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            markNotification(self, ((NotificationCenter.Item) it.next()).getId(), "read");
        }
    }

    public static NotificationPanel notificationPanel(MainActivity self) {
        NotificationPanel notificationPanel = MainActivity.access$getNotificationPanelView$p(self);
        if (notificationPanel != null) {
            return notificationPanel;
        }
        NotificationPanel notificationPanel2 = new NotificationPanel(self);
        MainActivity.access$setNotificationPanelView$p(self, notificationPanel2);
        FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.addView(notificationPanel2, new FrameLayout.LayoutParams(-1, -1));
        notificationPanel2.setOnClose(MainActivity$notificationPanel$2.INSTANCE);
        notificationPanel2.setBellCentreX(new MainActivity$notificationPanel$3(self));
        notificationPanel2.setOnBellActive(new MainActivity$notificationPanel$4(self));
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
        notificationPanel2.setTopInsetPx(homeOverlay != null ? homeOverlay.topInsetPx() : 0);
        notificationPanel2.setOnReadAll(new MainActivity$notificationPanel$5(self));
        notificationPanel2.setOnOpen(MainActivity$notificationPanel$6.INSTANCE);
        notificationPanel2.setOnAck(new MainActivity$notificationPanel$7(self));
        return notificationPanel2;
    }

    public static void openNotifications(MainActivity self) {
        NotificationsPage notificationsPage = MainActivity.access$getNotificationsPage$p(self);
        if (notificationsPage == null) {
            notificationsPage = new NotificationsPage(self);
            MainActivity.access$setNotificationsPage$p(self, notificationsPage);
            notificationsPage.setOnBack(new MainActivity$openNotifications$page$1$1(notificationsPage));
            notificationsPage.setOnRefresh(new MainActivity$openNotifications$page$1$2(self));
            notificationsPage.setBellCentreX(new MainActivity$openNotifications$page$1$3(self));
            notificationsPage.setOnMarkAll(new MainActivity$openNotifications$page$1$4(self));
            notificationsPage.setOnMark(new MainActivity$openNotifications$page$1$5(self));
            FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            frameLayout.addView(notificationsPage, new FrameLayout.LayoutParams(-1, -1));
        }
        notificationsPage.open();
    }

    public static void requestNotificationPermissionIfNeeded(MainActivity self, boolean force) {
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        SharedPreferences sharedPreferences = self.getSharedPreferences("rider-diag", 0);
        if ((force || !sharedPreferences.getBoolean("notif-asked", false)) && !ShiftAlarm.INSTANCE.canNotify(self)) {
            Log.i(MainActivity.TAG, "notif-permission asked force=" + force);
            MainActivity mainActivity = self;
            ShiftAlarm.INSTANCE.ensureExactPermission(mainActivity);
            ActivityCompat.requestPermissions(mainActivity, new String[]{"android.permission.POST_NOTIFICATIONS"}, MainActivity.access$getNOTIF_REQUEST$p());
        }
    }

    public static void requestNotificationPermissionIfNeeded$default(
            MainActivity mainActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        requestNotificationPermissionIfNeeded(mainActivity, z);
    }

}
