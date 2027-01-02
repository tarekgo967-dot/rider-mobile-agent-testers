package dev.togo.rider.offlinemap;
import java.util.List;
/** Stub تجميع فقط. */
public class MainActivity
        extends dev.togo.rider.source18419.MainActivitySource {
    // 18484: الحقول 149 موروثة من MainActivitySource (TAG/
    // currentOrder/location/ratingJson/Companion ضمنها)
    public void home102SetOrders(List orders) {}
    public void ntSetItems(List items) {}
    public HomeOverlay ntHome() { return null; }
    public boolean ntHomeVisible() { return false; }
    public boolean ntMenuOpen() { return false; }
    public String ntShiftKey() { return null; }
    public void ntPageShow(List items, String error) {}
    public void home102CheckUpdate() {}
    public void home102SignOut() {}
    public void home102Reload() {}
    public static HomeOverlay access$getHome$p(MainActivity a) { return null; }
    public static java.util.List<OrdersPage.Order> access$getStopOrders$p(MainActivity a) { return null; }
    public static void access$renderMapSheet(MainActivity a) { }
    public static class ShiftStart extends dev.togo.rider.source18419.ShiftStartSource {
        public ShiftStart(boolean ok, boolean reconciled, String error, String message) { super(ok, reconciled, error, message); }
        public ShiftStart(boolean ok, boolean reconciled, String error, String message, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(ok, reconciled, error, message, mask, marker);
        }
    }

    // 18472: access$ مجموعة صفحات MainActivity (stub تجميع)
    public static void access$attemptLogin(MainActivity a, LoginPage p, String id, String pw) {  }
    public static void access$confirmDelivery(MainActivity a) {  }
    public static void access$confirmWarehouseReceive(MainActivity a, OrdersPage.Order o) {  }
    public static void access$decide(MainActivity a, String id, String d, String r, String s) {  }
    public static java.util.Map access$deliveryCounts(MainActivity a) { return null; }
    public static java.util.List access$getDeliveryLog$p(MainActivity a) { return null; }
    public static org.maplibre.android.maps.MapLibreMap access$getMapRef$p(MainActivity a) { return null; }
    public static NewOrderAlert access$getNewOrderAlert$p(MainActivity a) { return null; }
    public static NotificationsPage access$getNotificationsPage$p(MainActivity a) { return null; }
    public static java.util.List access$getOrdersAdmin$p(MainActivity a) { return null; }
    public static java.util.Calendar access$getOrdersDate$p(MainActivity a) { return null; }
    public static String access$getOrdersError$p(MainActivity a) { return null; }
    public static OrdersPage.Filter access$getOrdersFilter$p(MainActivity a) { return null; }
    public static int access$getOrdersPageIndex$p(MainActivity a) { return 0; }
    public static UpdateController access$getUpdates$p(MainActivity a) { return null; }
    public static void access$loadAccount(MainActivity a) {  }
    public static void access$loadNotifications(MainActivity a) {  }
    public static void access$loadOrders(MainActivity a) {  }
    public static void access$loadSupportState(MainActivity a) {  }
    public static void access$loadWallet(MainActivity a, WalletPage.Period p) {  }
    public static void access$markNotification(MainActivity a, String id, String ev) {  }
    public static void access$openOrders(MainActivity a) {  }
    public static void access$openSettings(MainActivity a) {  }
    public static void access$openSystemScreen(MainActivity a, String action, String key) {  }
    public static String access$ordersDayKeyOf(MainActivity a, java.util.Calendar c) { return null; }
    public static java.util.List access$pageOrders(MainActivity a, OrdersPage.Filter f) { return null; }
    public static void access$refreshAlarmPermissions(MainActivity a, SettingsPage p) {  }
    public static void access$renderPlaces(MainActivity a, SettingsPage p) {  }
    public static void access$requestNotificationPermissionIfNeeded(MainActivity a, boolean b) {  }
    public static void access$setCurrentDestination$p(MainActivity a, dev.togo.rider.offlinemap.nav.NavDestination d) {  }
    public static void access$setCurrentOrderId$p(MainActivity a, String id) {  }
    public static void access$setOrdersDate$p(MainActivity a, java.util.Calendar c) {  }
    public static void access$setOrdersFilter$p(MainActivity a, OrdersPage.Filter f) {  }
    public static void access$setOrdersPageIndex$p(MainActivity a, int i) {  }
    public static void access$startTour(MainActivity a) {  }
    public static java.util.List access$stationsFor(MainActivity a, String id, double lat, double lng) { return null; }

    // 18473: access$ مجموعات MainActivity (stub تجميع)
    public org.json.JSONObject ratingJson;
    public void nav053NavNext(String id) { }
    public static AboutPage access$aboutPage(MainActivity a) { return null; }
    public static DestinationSheet access$destSheet(MainActivity a) { return null; }
    public static MenuDrawer access$drawer(MainActivity a) { return null; }
    public static java.util.List access$getNotificationItems$p(MainActivity a) { return null; }
    public static java.util.Set access$getRewardShownIds$p(MainActivity a) { return null; }
    public static android.widget.FrameLayout access$getRoot$p(MainActivity a) { return null; }
    public static void access$markAllNotificationsRead(MainActivity a) {  }
    public static void access$navToRet(MainActivity a) {  }
    public static NotificationPanel access$notificationPanel(MainActivity a) { return null; }
    public static void access$openAccount(MainActivity a) {  }
    public static void access$openAssignments(MainActivity a) {  }
    public static void access$openProfile(MainActivity a) {  }
    public static void access$openSupport(MainActivity a) {  }
    public static void access$openWallet(MainActivity a) {  }
    public static RatingPage access$ratingPage(MainActivity a) { return null; }
    public static void access$showInvoice(MainActivity a, OrdersPage.Order o, long v, long d, boolean x, boolean y) {  }
    public static void access$showMapPending$start(MapInstaller i, MainActivity a, MapPendingView p) {  }
    public static void access$signOut(MainActivity a) {  }

    // 18474: access$ مجموعات MainActivity الصغيرة (stub تجميع)
    public long getFirstFullFrameNs() { return 0L; }
    public boolean nav053StopBack() { return false; }
    public boolean startNavigationTo(
            dev.togo.rider.offlinemap.nav.NavDestination d) {
        return false;
    }
    public static void failStartup$default(MainActivity a,
            String reason, Throwable error, int mask, Object o) { }
    public static AboutPage access$getAbout$p(MainActivity a) { return null; }
    public static AccountPage access$getAccount$p(MainActivity a) { return null; }
    public static AssignmentsPage access$getAssignmentsPage$p(MainActivity a) { return null; }
    public static int access$getBackPresses$p(MainActivity a) { return 0; }
    public static String access$getDATA_TAG$p(MainActivity a) { return null; }
    public static DestinationSheet access$getDest$p(MainActivity a) { return null; }
    public static android.os.Handler access$getJwtTicker$p(MainActivity a) { return null; }
    public static long access$getLastMapProgressMs$p(MainActivity a) { return 0L; }
    public static boolean access$getMapDownloading$p(MainActivity a) { return false; }
    public static boolean access$getMapStarted$p(MainActivity a) { return false; }
    public static MenuDrawer access$getMenu$p(MainActivity a) { return null; }
    public static dev.togo.rider.offlinemap.nav.NavSession access$getNavSession$p(MainActivity a) { return null; }
    public static android.os.Handler access$getNavTicker$p(MainActivity a) { return null; }
    public static NotificationPanel access$getNotificationPanelView$p(MainActivity a) { return null; }
    public static OrdersPage access$getOrdersPage$p(MainActivity a) { return null; }
    public static ProfilePage access$getProfile$p(MainActivity a) { return null; }
    public static android.os.Handler access$getReadPoll$p(MainActivity a) { return null; }
    public static SettingsPage access$getSettings$p(MainActivity a) { return null; }
    public static boolean access$getStartupFailed$p(MainActivity a) { return false; }
    public static java.util.List access$getStartupHistory$p(MainActivity a) { return null; }
    public static SupportPage access$getSupport$p(MainActivity a) { return null; }
    public static SupportSheet access$getSupportSheet$p(MainActivity a) { return null; }
    public static org.maplibre.android.maps.MapView access$getView$p(MainActivity a) { return null; }
    public static WalletPage access$getWallet$p(MainActivity a) { return null; }
    public static void access$onLocationFix(MainActivity a, LocationSource.Fix fix) {  }
    public static void access$openLoginDoor(MainActivity a, String source) {  }
    public static void access$pickStopFromPeek(MainActivity a, String id) {  }
    public static void access$revealMap(MainActivity a, org.maplibre.android.maps.MapView view) {  }
    public static void access$scheduleScopeRetry(MainActivity a) {  }
    public static void access$setBackPresses$p(MainActivity a, int presses) {  }
    public static void access$setRefreshAsked$p(MainActivity a, boolean asked) {  }
    public static void access$showAttribution(MainActivity a) {  }

    // 18475: access$ نصف startMap الأول (stub تجميع)
    public boolean consumeOutsideClose(String keep) { return false; }
    public static void access$closeOtherPopovers(MainActivity a, String keep) {  }
    public static void access$endShift(MainActivity a) {  }
    public static void access$locate(MainActivity a) {  }
    public static String access$getCurrentOrderId$p(MainActivity a) { return null; }
    public static BundledMapSource access$getSource$p(MainActivity a) { return null; }
    public static void access$setRefreshBefore$p(MainActivity a, java.util.Set before) {  }
    public static void access$toggleOrdersPeek(MainActivity a) {  }
    public static boolean access$getStartInFlight$p(MainActivity a) { return false; }
    public static void access$setStartInFlight$p(MainActivity a, boolean v) {  }
    public static MainActivity.ShiftStart access$openShift(MainActivity a, String jwt) { return null; }
    public static void access$sessionGone(MainActivity a, String source) {  }
    public static void access$onAuthExpired(MainActivity a, String code, String source) {  }
    public static LocationSource access$getLocation$p(MainActivity a) { return null; }

    // 18476: access$ نصف startMap الثاني (stub تجميع)
    public void nav053StartButton() { }
    public static java.util.List access$getHeldReturns$p(MainActivity a) { return null; }
    public static void access$showHeldReturns(MainActivity a) {  }
    public static boolean access$getResumed$p(MainActivity a) { return false; }
    public static MapMarkers access$getMarkers$p(MainActivity a) { return null; }
    public static UpdateCardView access$getCard$p(MainActivity a) { return null; }
    public static dev.togo.rider.offlinemap.nav.NavDestination access$getCurrentDestination$p(MainActivity a) { return null; }
    public static java.util.List access$getLastRouteGeometry$p(MainActivity a) { return null; }
    public static void access$setLastRouteGeometry$p(MainActivity a, java.util.List v) {  }
    public static boolean access$getReroutePending$p(MainActivity a) { return false; }
    public static void access$setReroutePending$p(MainActivity a, boolean v) {  }
    public static LocationDot access$getLocationDot$p(MainActivity a) { return null; }

    // 18477: access$ أول مجموعتي الرئيسي (stub تجميع)
    public static Boolean access$getCanOperateNow$p(MainActivity a) { return null; }
    public static org.json.JSONObject access$getLastState$p(MainActivity a) { return null; }
    public static String access$getOpenShiftId$p(MainActivity a) { return null; }
    public static String access$getOrdersLoadedFrom$p(MainActivity a) { return null; }
    public static Integer access$getPerformanceRating$p(MainActivity a) { return null; }
    public static int access$getPlannedOrdersCount$p(MainActivity a) { return 0; }
    public static RatingPage access$getRating$p(MainActivity a) { return null; }
    public static RouteLegs.Plan access$getRoutePlan$p(MainActivity a) { return null; }
    public static boolean access$getRoutePlanHasOrigin$p(MainActivity a) { return false; }
    public static String access$getRoutePlanSig$p(MainActivity a) { return null; }
    public static Integer access$getSuccessMonth$p(MainActivity a) { return null; }
    public static Integer access$getSuccessTotal$p(MainActivity a) { return null; }
    public static boolean access$getTourAsked$p(MainActivity a) { return false; }
    public static Tour access$getTourView$p(MainActivity a) { return null; }
    public static void access$setAbout$p(MainActivity a, AboutPage v) { }
    public static void access$setAccount$p(MainActivity a, AccountPage v) { }
    public static void access$setAssignmentsPage$p(MainActivity a, AssignmentsPage v) { }
    public static void access$setDest$p(MainActivity a, DestinationSheet v) { }
    public static void access$setMenu$p(MainActivity a, MenuDrawer v) { }
    public static void access$setOrdersPage$p(MainActivity a, OrdersPage v) { }
    public static void access$setProfile$p(MainActivity a, ProfilePage v) { }
    public static void access$setRating$p(MainActivity a, RatingPage v) { }
    public static void access$setSettings$p(MainActivity a, SettingsPage v) { }
    public static void access$setTourAsked$p(MainActivity a, boolean v) { }
    public static void access$setTourView$p(MainActivity a, Tour v) { }
    public static void access$setWallet$p(MainActivity a, WalletPage v) { }
    public static void access$stage(MainActivity a, int p, String s) { }
    public static void access$guardDiag110(MainActivity a, String s, Throwable t) { }

    // 18478: access$ مجموعات الرئيسي التالية (stub تجميع)
    public static java.util.HashMap access$getArrivalCandidates$p(MainActivity a) { return null; }
    public static void access$setNotificationItems$p(MainActivity a, java.util.List v) { }
    public static void access$setNotificationPanelView$p(MainActivity a, NotificationPanel v) { }
    public static void access$setNotificationsPage$p(MainActivity a, NotificationsPage v) { }
    public static void access$setReturnPrompt$p(MainActivity a, ReturnPointPrompt v) { }
    public static void access$setSupport$p(MainActivity a, SupportPage v) { }
    public static void access$askConfirm(MainActivity a, String s, String s2, String s3, kotlin.jvm.functions.Function0 f) { }
    public static void access$holdKindSend(MainActivity a, OrdersPage.Order o, boolean z) { }
    public static void access$maybeShowReward(MainActivity a) { }
    public static boolean access$requireFreshFix(MainActivity a, String s) { return false; }
    public static void access$updateNearButton(MainActivity a, LocationSource.Fix f, OrdersPage.Order o) { }
    public static int access$getNOTIF_REQUEST$p() { return 0; }

    // 18479: access$ جلسة/ملاحة الرئيسي (stub تجميع)
    public static boolean access$getAuthExpiredShown$p(MainActivity a) { return false; }
    public static boolean access$getCoverageInside$p(MainActivity a) { return false; }
    public static boolean access$getDefaultCameraApplied$p(MainActivity a) { return false; }
    public static boolean access$getDefaultCameraReapplied$p(MainActivity a) { return false; }
    public static int access$getFollowLogs$p(MainActivity a) { return 0; }
    public static boolean access$getFollowRider$p(MainActivity a) { return false; }
    public static int access$getFollowSkips$p(MainActivity a) { return 0; }
    public static Boolean access$getLastNear$p(MainActivity a) { return null; }
    public static boolean access$getLegsBusy$p(MainActivity a) { return false; }
    public static boolean access$getLegsPending$p(MainActivity a) { return false; }
    public static LoginPage access$getLoginPage$p(MainActivity a) { return null; }
    public static double access$getMAP_REGION_LAT_MAX$p(MainActivity a) { return 0; }
    public static double access$getMAP_REGION_LAT_MIN$p(MainActivity a) { return 0; }
    public static double access$getMAP_REGION_LNG_MAX$p(MainActivity a) { return 0; }
    public static double access$getMAP_REGION_LNG_MIN$p(MainActivity a) { return 0; }
    public static dev.togo.rider.offlinemap.nav.NavOverlay access$getNavOverlay$p(MainActivity a) { return null; }
    public static dev.togo.rider.offlinemap.nav.NavRunner access$getNavRunner$p(MainActivity a) { return null; }
    public static java.util.concurrent.atomic.AtomicBoolean access$getNotificationsLoadedOnce$p(MainActivity a) { return null; }
    public static long access$getRouteOriginRetryAt$p(MainActivity a) { return 0; }
    public static StartupSplashView access$getSplash$p(MainActivity a) { return null; }
    public static void access$setAuthExpiredShown$p(MainActivity a, boolean v) { }
    public static void access$setCanOperateNow$p(MainActivity a, Boolean v) { }
    public static void access$setCoverageInside$p(MainActivity a, boolean v) { }
    public static void access$setDefaultCameraApplied$p(MainActivity a, boolean v) { }
    public static void access$setDefaultCameraReapplied$p(MainActivity a, boolean v) { }
    public static void access$setFollowLogs$p(MainActivity a, int v) { }
    public static void access$setFollowRider$p(MainActivity a, boolean v) { }
    public static void access$setFollowSkips$p(MainActivity a, int v) { }
    public static void access$setLastNear$p(MainActivity a, Boolean v) { }
    public static void access$setLegsBusy$p(MainActivity a, boolean v) { }
    public static void access$setLegsPending$p(MainActivity a, boolean v) { }
    public static void access$setLoginPage$p(MainActivity a, LoginPage v) { }
    public static void access$setOpenShiftId$p(MainActivity a, String v) { }
    public static void access$setRouteOriginRetryAt$p(MainActivity a, long v) { }
    public static void access$setRoutePlan$p(MainActivity a, RouteLegs.Plan v) { }
    public static void access$setRoutePlanHasOrigin$p(MainActivity a, boolean v) { }
    public static void access$setRoutePlanSig$p(MainActivity a, String v) { }
    public static void access$setScopeRetryCount$p(MainActivity a, int v) { }
    public static void access$setSplash$p(MainActivity a, StartupSplashView v) { }
    public static int access$bottomInset(MainActivity a) { return 0; }
    public static void access$onScopeDenied(MainActivity a, String s) { }
    public static void access$refreshOpenPeek(MainActivity a) { }
    public static void access$renderOrdersNow(MainActivity a) { }
    public static void access$setHomeVisible(MainActivity a, boolean v) { }
    public static void access$startJwtTicker(MainActivity a) { }
    public static void access$startReadPoll(MainActivity a) { }
    public static void access$stopReadPoll(MainActivity a) { }

    // 18480: access$ كبار الرئيسي (stub تجميع)
    public static java.util.List access$getActiveOrderIds$p(MainActivity a) { return null; }
    public static boolean access$getAdminWorkNow$p(MainActivity a) { return false; }
    public static boolean access$getCanOperate$p(MainActivity a) { return false; }
    public static boolean access$getCanStartNow$p(MainActivity a) { return false; }
    public static boolean access$getOrdersReading$p(MainActivity a) { return false; }
    public static boolean access$getOrdersRetried$p(MainActivity a) { return false; }
    public static boolean access$getRefreshAsked$p(MainActivity a) { return false; }
    public static java.util.Set access$getRefreshBefore$p(MainActivity a) { return null; }
    public static boolean access$getRouteHold$p(MainActivity a) { return false; }
    public static String access$getRouteHoldStatus$p(MainActivity a) { return null; }
    public static String access$getRouteWaitReason$p(MainActivity a) { return null; }
    public static String access$getRouteWaitUntil$p(MainActivity a) { return null; }
    public static long access$getShiftCardCheckedAtMillis$p(MainActivity a) { return 0; }
    public static long access$getShiftCardEndMillis$p(MainActivity a) { return 0; }
    public static long access$getShiftCardServerNowMillis$p(MainActivity a) { return 0; }
    public static long access$getShiftCardStartMillis$p(MainActivity a) { return 0; }
    public static long access$getShiftStartsAtMillis$p(MainActivity a) { return 0; }
    public static void access$setActiveOrderIds$p(MainActivity a, java.util.List v) { }
    public static void access$setAdminWorkNow$p(MainActivity a, boolean v) { }
    public static void access$setCanOperate$p(MainActivity a, boolean v) { }
    public static void access$setCanStartNow$p(MainActivity a, boolean v) { }
    public static void access$setDeliveryLog$p(MainActivity a, java.util.List v) { }
    public static void access$setHeldReturns$p(MainActivity a, java.util.List v) { }
    public static void access$setLastState$p(MainActivity a, org.json.JSONObject v) { }
    public static void access$setOrdersAdmin$p(MainActivity a, java.util.List v) { }
    public static void access$setOrdersError$p(MainActivity a, String v) { }
    public static void access$setOrdersLoadedFrom$p(MainActivity a, String v) { }
    public static void access$setOrdersReading$p(MainActivity a, boolean v) { }
    public static void access$setOrdersRetried$p(MainActivity a, boolean v) { }
    public static void access$setPerformanceRating$p(MainActivity a, Integer v) { }
    public static void access$setPlannedOrdersCount$p(MainActivity a, int v) { }
    public static void access$setRatingRecord$p(MainActivity a, String v) { }
    public static void access$setRatingScore$p(MainActivity a, String v) { }
    public static void access$setRatingShift$p(MainActivity a, String v) { }
    public static void access$setRatingWork$p(MainActivity a, String v) { }
    public static void access$setRouteHold$p(MainActivity a, boolean v) { }
    public static void access$setRouteHoldStatus$p(MainActivity a, String v) { }
    public static void access$setRouteWaitReason$p(MainActivity a, String v) { }
    public static void access$setRouteWaitUntil$p(MainActivity a, String v) { }
    public static void access$setShiftCardCheckedAtMillis$p(MainActivity a, long v) { }
    public static void access$setShiftCardEndMillis$p(MainActivity a, long v) { }
    public static void access$setShiftCardServerNowMillis$p(MainActivity a, long v) { }
    public static void access$setShiftCardStartMillis$p(MainActivity a, long v) { }
    public static void access$setShiftStartsAtMillis$p(MainActivity a, long v) { }
    public static void access$setStopOrders$p(MainActivity a, java.util.List v) { }
    public static void access$setSuccessMonth$p(MainActivity a, Integer v) { }
    public static void access$setSuccessTotal$p(MainActivity a, Integer v) { }
    public static void access$renderShiftOrNextCard(MainActivity a, HomeOverlay h) { }
    public static void access$renderStops(MainActivity a, org.maplibre.android.maps.Style s) { }

    // 18481: access$ بقية الرئيسي (stub تجميع)
    public static long access$getActivityStartMs$p(MainActivity a) { return 0; }
    public static long access$getArchiveMs$p(MainActivity a) { return 0; }
    public static long access$getFirstFullFrameNs$p(MainActivity a) { return 0; }
    public static MainActivity$jwtTick$1 access$getJwtTick$p(MainActivity a) { return null; }
    public static MapInstaller access$getMapInstaller$p(MainActivity a) { return null; }
    public static java.util.concurrent.atomic.AtomicBoolean access$getMapRefreshed$p(MainActivity a) { return null; }
    public static MainActivity$navTick$1 access$getNavTick$p(MainActivity a) { return null; }
    public static long access$getOutsideCloseAt$p(MainActivity a) { return 0; }
    public static String access$getOutsideCloseWhich$p(MainActivity a) { return null; }
    public static long access$getProcessStartMs$p(MainActivity a) { return 0; }
    public static MainActivity$readPollTick$1 access$getReadPollTick$p(MainActivity a) { return null; }
    public static long access$getRendererMs$p(MainActivity a) { return 0; }
    public static boolean access$getRendererReady$p(MainActivity a) { return false; }
    public static boolean access$getScopeDeniedShown$p(MainActivity a) { return false; }
    public static android.os.Handler access$getScopeRetry$p(MainActivity a) { return null; }
    public static int access$getScopeRetryCount$p(MainActivity a) { return 0; }
    public static boolean access$getScopeRetryPending$p(MainActivity a) { return false; }
    public static boolean access$getStarted$p(MainActivity a) { return false; }
    public static java.util.List access$getStartupTimeline$p(MainActivity a) { return null; }
    public static long access$getStyleMs$p(MainActivity a) { return 0; }
    public static boolean access$getStyleReady$p(MainActivity a) { return false; }
    public static java.util.concurrent.ExecutorService access$getWorker$p(MainActivity a) { return null; }
    public static void access$setArchiveMs$p(MainActivity a, long v) { }
    public static void access$setCard$p(MainActivity a, UpdateCardView v) { }
    public static void access$setFirstFullFrameNs$p(MainActivity a, long v) { }
    public static void access$setHome$p(MainActivity a, HomeOverlay v) { }
    public static void access$setLocationDot$p(MainActivity a, LocationDot v) { }
    public static void access$setMapInstaller$p(MainActivity a, MapInstaller v) { }
    public static void access$setMapRef$p(MainActivity a, org.maplibre.android.maps.MapLibreMap v) { }
    public static void access$setMapStarted$p(MainActivity a, boolean v) { }
    public static void access$setMarkers$p(MainActivity a, MapMarkers v) { }
    public static void access$setNavOverlay$p(MainActivity a, dev.togo.rider.offlinemap.nav.NavOverlay v) { }
    public static void access$setNavRunner$p(MainActivity a, dev.togo.rider.offlinemap.nav.NavRunner v) { }
    public static void access$setNavSession$p(MainActivity a, dev.togo.rider.offlinemap.nav.NavSession v) { }
    public static void access$setOutsideCloseAt$p(MainActivity a, long v) { }
    public static void access$setOutsideCloseWhich$p(MainActivity a, String v) { }
    public static void access$setRendererMs$p(MainActivity a, long v) { }
    public static void access$setRendererReady$p(MainActivity a, boolean v) { }
    public static void access$setResumed$p(MainActivity a, boolean v) { }
    public static void access$setRoot$p(MainActivity a, android.widget.FrameLayout v) { }
    public static void access$setScopeDeniedShown$p(MainActivity a, boolean v) { }
    public static void access$setScopeRetryPending$p(MainActivity a, boolean v) { }
    public static void access$setSigningCert$p(MainActivity a, String v) { }
    public static void access$setSigningHistory$p(MainActivity a, String v) { }
    public static void access$setSource$p(MainActivity a, BundledMapSource v) { }
    public static void access$setStarted$p(MainActivity a, boolean v) { }
    public static void access$setStartupFailed$p(MainActivity a, boolean v) { }
    public static void access$setStartupInfo$p(MainActivity a, String v) { }
    public static void access$setStyleMs$p(MainActivity a, long v) { }
    public static void access$setStyleReady$p(MainActivity a, boolean v) { }
    public static void access$setSupportSheet$p(MainActivity a, SupportSheet v) { }
    public static void access$setUpdates$p(MainActivity a, UpdateController v) { }
    public static void access$setView$p(MainActivity a, org.maplibre.android.maps.MapView v) { }
    public static int access$getLOCATION_REQUEST$p() { return 0; }
    public static int access$getNAV_Z$p() { return 0; }
    public static int access$getSCOPE_RETRY_LIMIT$p() { return 0; }
    public static long access$getSTARTUP_TIMEOUT_MS$p() { return 0; }
    public static boolean access$superDispatchTouchEvent(MainActivity a, android.view.MotionEvent e) { return false; }
    public static void access$superOnActivityResult(MainActivity a, int i, int i2, android.content.Intent intent) { }
    public static void access$superOnCreate(MainActivity a, android.os.Bundle state) { }
    public static void access$superOnDestroy(MainActivity a) { }
    public static void access$superOnLowMemory(MainActivity a) { }
    public static void access$superOnNewIntent(MainActivity a, android.content.Intent intent) { }
    public static void access$superOnPause(MainActivity a) { }
    public static void access$superOnRequestPermissionsResult(MainActivity a, int i, String[] p, int[] g) { }
    public static void access$superOnResume(MainActivity a) { }
    public static void access$superOnSaveInstanceState(MainActivity a, android.os.Bundle out) { }
    public static void access$superOnStart(MainActivity a) { }
    public static void access$superOnStop(MainActivity a) { }
    // 18482 stub تجميع: $r8/access$ بتوقيعات smali
    public static void $r8$lambda$o9GRfnYo0Z4RK6MeZXncvnl_f2A(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$83ZoKJmkxomVXdWrSUX4GTyh3YY(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$qth1B2BbwG9N_Cbt5y4Zj_0meHI(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, dev.togo.rider.offlinemap.RouteLegs.Plan a2) {  }
    public static void $r8$lambda$DHoLLjnuDDPXzgiaVBMSyyWUNFE(dev.togo.rider.offlinemap.NotificationCenter.Answer a0, dev.togo.rider.offlinemap.MainActivity a1) {  }
    public static void $r8$lambda$cED27nHl3ifajFivCTCO4VEZJsY(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$r69EbZpDg7zS1cjhFSkHCp9CB4s(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, long a2, java.lang.String a3) {  }
    public static void $r8$lambda$TgUPBTh8IWocaOb6tnbmh3PF33c(dev.togo.rider.offlinemap.OrdersPage.Order a0, android.content.DialogInterface a1, int a2) {  }
    public static void $r8$lambda$nZpo4p_pMbke_9ap5c_8eup_hKg(dev.togo.rider.offlinemap.WalletPage a0, dev.togo.rider.offlinemap.WalletPage.Period a1) {  }
    public static java.lang.Thread $r8$lambda$AVbP_zQ9FERvjCiEIeJuuhUJdds(java.lang.Runnable a0) { return null; }
    public static void $r8$lambda$peVVk5rmJmF13jmA8CPtIyDjMxE(dev.togo.rider.offlinemap.DataApiClient.Outcome a0, dev.togo.rider.offlinemap.SupportPage a1) {  }
    public static void $r8$lambda$IL5dC1v30GtQpWJYHHu10lzmWHo(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$8bGe7pREFx2mzrl2aBJQt7rsga4(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.DataApiClient.Outcome a1, dev.togo.rider.offlinemap.OrdersPage.Order a2) {  }
    public static void $r8$lambda$qEYSbxBYZB6xi88eh1FCDLMZAaA(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2) {  }
    public static void $r8$lambda$grS5a3jOAPdB5Qd9oDKKn3MOggA(dev.togo.rider.offlinemap.MainActivity a0, int a1) {  }
    public static void $r8$lambda$ixfCuZAw3eI2G1_nPBVe7f0rqOg(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$lTRT18hzLVaZq7WOC0m14RrdKtc(java.lang.String a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, boolean a2, boolean a3, dev.togo.rider.offlinemap.MainActivity a4, long a5, long a6, android.content.DialogInterface a7, int a8) {  }
    public static void $r8$lambda$VoncmR7wdRuXtDjViQbE8scGiuo(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {  }
    public static void $r8$lambda$qe5lJZj9QE08xo6nrKavMPYzOs0(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$RypRI4VjRrRTqnmHYqcC535UWTI(dev.togo.rider.offlinemap.AccountPage a0) {  }
    public static void $r8$lambda$VJBlyR00mmxpTMacLF_4bXQ1SGQ(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$pqznjXaXyg8IJdTykAT6aXj8UOk(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$SNqHea8gVvVDGDqCxhqtn2Gt1HA(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1) {  }
    public static void $r8$lambda$t0dvaGJoeBJxEvdAjGmvfeEwM1A(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.BundledMapSource a1, org.maplibre.android.maps.MapView a2, boolean a3, double a4, double a5) {  }
    public static void $r8$lambda$HKQIOiwJaFVG1KTmYqgv0pb1MG0(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.BundledMapSource a1, dev.togo.rider.offlinemap.HomeOverlay a2, dev.togo.rider.offlinemap.LocationDot a3, org.maplibre.android.maps.MapLibreMap a4) {  }
    public static void $r8$lambda$SpUauzFnNPWXfnvXZU2izBL1gdk(java.lang.String a0, android.content.DialogInterface a1, int a2) {  }
    public static void $r8$lambda$JM1GvtSwjkOJftTk0eoH1V3Rcsc(dev.togo.rider.offlinemap.OrdersPage.Order a0, dev.togo.rider.offlinemap.MainActivity a1, long a2, long a3, android.content.DialogInterface a4, int a5) {  }
    public static void $r8$lambda$3g_DiuE3ZWP1dudaSEv6W6dxbcs(dev.togo.rider.offlinemap.OrdersPage.Order a0, android.content.DialogInterface a1, int a2) {  }
    public static void $r8$lambda$0QXyqrkntYO_SOtSlve6EMkcBKo(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.SupportPage a1) {  }
    public static void $r8$lambda$17TgZfALEt7bX_bnzNHNPONedmw(dev.togo.rider.offlinemap.AccountPage a0, dev.togo.rider.offlinemap.MainActivity a1, dev.togo.rider.offlinemap.DataApiClient.Outcome a2) {  }
    public static void $r8$lambda$ElkZ9SGeJ9GSvfdjn6dYiFPIt54(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, java.lang.String a2, java.lang.String a3, android.content.DialogInterface a4, int a5) {  }
    public static void $r8$lambda$PpuD_f8u3LIRbof0Vs2gb17Kxn0(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$HjoWDAW5aAIoPawYimruTLkhTBI(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.AccountPage a1) {  }
    public static void $r8$lambda$jF9ph7KBSrxSPoyvhstp7McfL34(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.geometry.LatLng a1, android.content.DialogInterface a2, int a3) {  }
    public static void $r8$lambda$raZWguZgQqJKUs0EJAMSewoz524(android.content.DialogInterface a0, int a1) {  }
    public static void $r8$lambda$pj5OAkT2phmseGI4k0JEro2lZv8(android.content.DialogInterface a0, int a1) {  }
    public static void $r8$lambda$hEhLtbfaZLmmViwoepgrIPaqu04(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, java.lang.String a4, java.lang.String a5) {  }
    public static void $r8$lambda$QUQK41VMGAZqWh47QWC2eLuFsHo(kotlin.jvm.functions.Function0 a0, android.content.DialogInterface a1, int a2) {  }
    public static void $r8$lambda$qEts0j6vaLAKE07R2SlsMTj_Hnc(dev.togo.rider.offlinemap.MainActivity a0, android.content.DialogInterface a1, int a2) {  }
    public static void $r8$lambda$nra2KVp243Dd7uR3A6UxN79dS34(dev.togo.rider.offlinemap.DataApiClient.Outcome a0, dev.togo.rider.offlinemap.MainActivity a1, java.lang.String a2) {  }
    public static void $r8$lambda$Dm5itYe_d2TTOGwux57WIa75bLc(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, dev.togo.rider.offlinemap.LoginPage a3) {  }
    public static void $r8$lambda$1aKjTN0rlG3oJVJepZbAULVxWTM(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$cqKafyA4aJQ4VjH9gC417rZiYu0(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$_qmkU3uADH3EGF8dv17XuKxiUcQ(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.BundledMapSource a1, android.os.Bundle a2) {  }
    public static void $r8$lambda$Yc9hxhFAdWV2eARLZLl3GsLu7vU(dev.togo.rider.offlinemap.MainActivity a0, java.lang.Throwable a1) {  }
    public static void $r8$lambda$43GwUxvwLGtJ5U2hyUlu6T91A5w(dev.togo.rider.offlinemap.MainActivity a0, android.os.Bundle a1) {  }
    public static void $r8$lambda$BxMvZq_oxs9YrlgqPoTxbuKw77M(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$MfGqupt7Shx8zYgEAUe69sxeSRY(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2) {  }
    public static void $r8$lambda$NSmmE5lgD45QcrUp9tnQO9oKw6o(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.WalletPage.Period a1, dev.togo.rider.offlinemap.WalletPage a2) {  }
    public static void $r8$lambda$UNwD6dpAKTucWNM17xW8SKdbkHI(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void $r8$lambda$WlNdhtEfX5Hj7ngLjuwP_EdXghw(dev.togo.rider.offlinemap.AuthClient.Result a0, dev.togo.rider.offlinemap.MainActivity a1, dev.togo.rider.offlinemap.LoginPage a2, java.lang.String a3) {  }
    public static void $r8$lambda$uro2nxkrD35mZrjfxrKMrIFOLa8(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.DataApiClient.Outcome a1, java.lang.String a2, java.util.List a3, dev.togo.rider.offlinemap.Assignments.Result a4, org.json.JSONObject a5, boolean a6, java.lang.Integer a7, boolean a8, java.lang.Integer a9, boolean a10, dev.togo.rider.offlinemap.DataApiClient.Outcome a11) {  }
    public static void $r8$lambda$KfLMIMf1EquJeOuYswIhH636OfY(dev.togo.rider.offlinemap.MapInstaller a0, dev.togo.rider.offlinemap.MainActivity a1, dev.togo.rider.offlinemap.MapPendingView a2) {  }
    public static void $r8$lambda$bryXfxAauST1NcU2TERVzy6vhB0(dev.togo.rider.offlinemap.MainActivity a0, java.util.ArrayList a1, java.lang.String a2) {  }
    public static void $r8$lambda$vdzSCaOfGcsn4LcJZx2rqbuxfkY(dev.togo.rider.offlinemap.MainActivity a0, boolean a1) {  }
    public static void access$r8$lambda$R8NAOva_qunIMSBrBS_c5umDdPE(dev.togo.rider.offlinemap.MapInstaller a0) {  }
    public static void access$r8$lambda$i_kTm45G_Y3dP_WmewYmbcNzlWc(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, java.lang.Long a2, android.content.DialogInterface a3, int a4) {  }
    public static void access$r8$lambda$SoK2u_4Punwtjad_hoM2TyLtkYc(android.content.DialogInterface a0, int a1) {  }
    public static void access$r8$lambda$UCGs_7QoQK7dle6B_JTxU5omYtU(dev.togo.rider.offlinemap.MainActivity a0, android.content.DialogInterface a1, int a2) {  }
    public static void access$r8$lambda$JI_nOQolLmLxC_7PgfmXKWXM4HQ(dev.togo.rider.offlinemap.WalletPage a0, dev.togo.rider.offlinemap.WalletPage.Period a1, dev.togo.rider.offlinemap.MainActivity a2, dev.togo.rider.offlinemap.DataApiClient.Outcome a3) {  }
    public static void access$r8$lambda$u_nZ2VPNnrUzYBZb0LWvp6sLUaI(dev.togo.rider.offlinemap.WalletPage a0, dev.togo.rider.offlinemap.WalletPage.Summary a1, dev.togo.rider.offlinemap.WalletPage.Period a2) {  }
    public static boolean access$r8$lambda$Zz_apGwL03_FcOe4X_k_YKV_W3c(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.geometry.LatLng a1) { return false; }
    public static void access$r8$lambda$6nCRUCdqbdi3H6Zos_G9a6C54Hc(dev.togo.rider.offlinemap.MainActivity a0, org.maplibre.android.maps.MapLibreMap a1, dev.togo.rider.offlinemap.HomeOverlay a2, dev.togo.rider.offlinemap.LocationDot a3, org.maplibre.android.maps.Style a4) {  }
    public static void access$r8$lambda$5tO9FoZL_xCndlNVkC5UgVhgY_A(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void access$r8$lambda$BGn_GegSMiBg4CpkswoqReBXkFY(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, android.content.SharedPreferences a2, java.lang.String a3) {  }
    public static void access$r8$lambda$5xRBWFnT6s7h2B5LRMql_SYbWuU(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.DataApiClient.Outcome a1) {  }
    public static void access$r8$lambda$vJaFlXdum_4t87UPrlI0mZyySU4(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, long a2, long a3, java.lang.String a4, double[] a5, java.lang.String a6) {  }
    public static void access$r8$lambda$Djf6CE_RexrRWWcUk_JM0xvDnBM(dev.togo.rider.offlinemap.MainActivity a0, java.lang.String a1, java.lang.String a2, java.lang.String a3) {  }
    public static void access$r8$lambda$OVYRDkN33p_mY6WHYDqGkljsf0g(dev.togo.rider.offlinemap.MainActivity a0) {  }
    public static void access$r8$lambda$UuqPcIK2Xt8wWi_X0D0anh9soCw(dev.togo.rider.offlinemap.AccountPage a0, dev.togo.rider.offlinemap.WalletPage.Summary a1) {  }
    public static void access$r8$lambda$7mA5RLQHMnl_s0iSG0_UKmMGwaI(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.MapInstaller a1, android.os.Bundle a2) {  }
    public static void access$r8$lambda$udAkxuo5HB1Ek7Rd6kxdh_HiJyg(dev.togo.rider.offlinemap.MainActivity a0, java.util.List a1) {  }
    public static void access$r8$lambda$vEzIAsHwlIwiZxZtIX5v_ipo0gc(dev.togo.rider.offlinemap.MainActivity a0, dev.togo.rider.offlinemap.MapInstaller a1, boolean a2, dev.togo.rider.offlinemap.MapPendingView a3) {  }
    public static void access$r8$lambda$p64vyScnft3x_Wptu_wSJFMEJ08(dev.togo.rider.offlinemap.DataApiClient.Outcome a0, dev.togo.rider.offlinemap.MainActivity a1) {  }

    public boolean nav053AfterDelivery(String id) { return false; }
    public void nav053StampOthers(dev.togo.rider.offlinemap.LocationSource.Fix fix) { }

}
