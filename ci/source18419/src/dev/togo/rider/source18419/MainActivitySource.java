package dev.togo.rider.source18419;
import kotlin.Result.Companion;

/**
 * 18484: هيكل MainActivity الأخير منقول حرفيًا من smali
 * tree183 (ctor ‏273 سطرًا + clinit ‏13 + حقول 149 + Companion)
 * إلى سورس Java حقيقي يرث ComponentActivity بنفس الحقول
 * والترتيب والتهيئة والكونستركتور. غلاف MainActivity.smali
 * بنفس الاسم والتوقيعات يرث هذا الكلاس بلا تغيير سلوك أو
 * مانيفست؛ access$ ‏338 و$r8 ‏73 والغلافات 268 تبقى في
 * الغلاف الآن وخطة حذفها بعد dex وبوابة في REPORT-18484.
 *
 * رفع علم فقط موثق: الحقول private ‏144 صارت protected
 * لوصول الغلاف (subclass) للحقول الموروثة في access$/
 * الغلافات الباقية (مراجع الحقول كلها داخل MainActivity
 * نفسه، صفر مرجع خارجي)؛ public ‏5 كما هي حرفيًا
 * (Companion/TAG/currentOrder/location/ratingJson).
 * الكونستركتور protected بسابقة سورسات الأب والغلاف
 * public كما الأصل. الثوابت compile-time كما هي فلا
 * clinit لها؛ clinit الوحيد إنشاء Companion بنفس الوسيط
 * (marker null) كما الأصل. ترتيب تهيئة ctor كما smali
 * حرفيًا لا ترتيب إعلان الحقول الأبجدي، وفحصا Intrinsics
 * (apply/synchronizedSet) بنفس الموضع والنص. حقول tick
 * الثلاثة تستقبل (MainActivity) this بنفس توقيع
 * كونستركتورها الأصلي (الكائن الحي MainActivity دائمًا).
 * عيوب أصلية محفوظة كما هي بلا إصلاح.
 */
public class MainActivitySource
        extends androidx.activity.ComponentActivity {

    public static final dev.togo.rider.offlinemap.MainActivity$Companion Companion = new dev.togo.rider.offlinemap.MainActivity$Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    protected static final double FOLLOW_ZOOM = 15.5;
    protected static final double LOCATE_ZOOM = 15.5;
    protected static final int LOCATION_REQUEST = 0x1005;
    protected static final long MAP_DOWNLOAD_STALL_MS = 0x4e20L;
    protected static final int NAV_Z = 0x3;
    protected static final int NOTIF_REQUEST = 0x1006;
    protected static final int SCOPE_RETRY_LIMIT = 0x5;
    protected static final long STARTUP_TIMEOUT_MS = 0x1770L;
    public static final java.lang.String TAG = "RiderOfflineMap";
    protected static final long WATCHDOG_MS = 0x7d0L;
    public static dev.togo.rider.offlinemap.OrdersPage.Order currentOrder;
    protected final java.lang.String DATA_TAG;
    protected final double MAP_REGION_LAT_MAX;
    protected final double MAP_REGION_LAT_MIN;
    protected final double MAP_REGION_LNG_MAX;
    protected final double MAP_REGION_LNG_MIN;
    protected dev.togo.rider.offlinemap.AboutPage about;
    protected dev.togo.rider.offlinemap.AccountPage account;
    protected java.util.List<java.lang.String> activeOrderIds;
    protected final long activityStartMs;
    protected boolean adminWorkNow;
    protected long archiveMs;
    protected final java.util.HashMap<java.lang.String, java.lang.Long> arrivalCandidates;
    protected dev.togo.rider.offlinemap.AssignmentsPage assignmentsPage;
    protected boolean authExpiredShown;
    protected int backPresses;
    protected boolean canOperate;
    protected java.lang.Boolean canOperateNow;
    protected boolean canStartNow;
    protected dev.togo.rider.offlinemap.UpdateCardView card;
    protected boolean coverageInside;
    protected dev.togo.rider.offlinemap.nav.NavDestination currentDestination;
    protected java.lang.String currentOrderId;
    protected boolean defaultCameraApplied;
    protected boolean defaultCameraReapplied;
    protected java.util.List<dev.togo.rider.offlinemap.Movements.Entry> deliveryLog;
    protected dev.togo.rider.offlinemap.OrdersPage.Order demoOrderRow;
    protected dev.togo.rider.offlinemap.DestinationSheet dest;
    protected volatile long firstFullFrameNs;
    protected int followLogs;
    protected volatile boolean followRider;
    protected int followSkips;
    protected java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> heldReturns;
    protected dev.togo.rider.offlinemap.HomeOverlay home;
    protected final dev.togo.rider.offlinemap.MainActivity$jwtTick$1 jwtTick;
    protected final android.os.Handler jwtTicker;
    protected long lastBackPress;
    protected volatile long lastMapProgressMs;
    protected java.lang.Boolean lastNear;
    protected java.util.List<dev.togo.rider.offlinemap.routing.LatLng> lastRouteGeometry;
    protected org.json.JSONObject lastState;
    protected boolean legsBusy;
    protected boolean legsPending;
    public dev.togo.rider.offlinemap.LocationSource location;
    protected dev.togo.rider.offlinemap.LocationDot locationDot;
    protected dev.togo.rider.offlinemap.LoginPage loginPage;
    protected volatile boolean mapDownloading;
    protected dev.togo.rider.offlinemap.MapInstaller mapInstaller;
    protected org.maplibre.android.maps.MapLibreMap mapRef;
    protected final java.util.concurrent.atomic.AtomicBoolean mapRefreshed;
    protected boolean mapStarted;
    protected dev.togo.rider.offlinemap.MapMarkers markers;
    protected dev.togo.rider.offlinemap.MenuDrawer menu;
    protected dev.togo.rider.offlinemap.nav.NavOverlay navOverlay;
    protected dev.togo.rider.offlinemap.nav.NavRunner navRunner;
    protected dev.togo.rider.offlinemap.nav.NavSession navSession;
    protected final dev.togo.rider.offlinemap.MainActivity$navTick$1 navTick;
    protected final android.os.Handler navTicker;
    protected dev.togo.rider.offlinemap.NewOrderAlert newOrderAlert;
    protected java.util.List<dev.togo.rider.offlinemap.NotificationCenter.Item> notificationItems;
    protected dev.togo.rider.offlinemap.NotificationPanel notificationPanelView;
    protected final java.util.concurrent.atomic.AtomicBoolean notificationsLoadedOnce;
    protected dev.togo.rider.offlinemap.NotificationsPage notificationsPage;
    protected java.lang.String openShiftId;
    protected java.util.List<dev.togo.rider.offlinemap.OrdersPage.AdminAssignment> ordersAdmin;
    protected java.util.Calendar ordersDate;
    protected java.lang.String ordersError;
    protected dev.togo.rider.offlinemap.OrdersPage.Filter ordersFilter;
    protected java.lang.String ordersLoadedFrom;
    protected dev.togo.rider.offlinemap.OrdersPage ordersPage;
    protected int ordersPageIndex;
    protected boolean ordersReading;
    protected boolean ordersRetried;
    protected long outsideCloseAt;
    protected java.lang.String outsideCloseWhich;
    protected java.lang.Integer performanceRating;
    protected int plannedOrdersCount;
    protected final long processStartMs;
    protected dev.togo.rider.offlinemap.ProfilePage profile;
    protected dev.togo.rider.offlinemap.RatingPage rating;
    public org.json.JSONObject ratingJson;
    protected java.lang.String ratingRecord;
    protected java.lang.String ratingScore;
    protected java.lang.String ratingShift;
    protected java.lang.String ratingWork;
    protected final android.os.Handler readPoll;
    protected final dev.togo.rider.offlinemap.MainActivity$readPollTick$1 readPollTick;
    protected boolean refreshAsked;
    protected java.util.Set<java.lang.String> refreshBefore;
    protected long rendererMs;
    protected boolean rendererReady;
    protected boolean reroutePending;
    protected boolean resumed;
    protected dev.togo.rider.offlinemap.ReturnPointPrompt returnPrompt;
    protected dev.togo.rider.offlinemap.RewardDialog rewardDialog;
    protected java.util.Set<java.lang.String> rewardShownIds;
    protected android.widget.FrameLayout root;
    protected boolean routeHold;
    protected java.lang.String routeHoldStatus;
    protected long routeOriginRetryAt;
    protected dev.togo.rider.offlinemap.RouteLegs.Plan routePlan;
    protected boolean routePlanHasOrigin;
    protected java.lang.String routePlanSig;
    protected java.lang.String routeWaitReason;
    protected java.lang.String routeWaitUntil;
    protected boolean scopeDeniedShown;
    protected final android.os.Handler scopeRetry;
    protected int scopeRetryCount;
    protected boolean scopeRetryPending;
    protected dev.togo.rider.offlinemap.SettingsPage settings;
    protected long shiftCardCheckedAtMillis;
    protected long shiftCardEndMillis;
    protected long shiftCardServerNowMillis;
    protected long shiftCardStartMillis;
    protected long shiftStartsAtMillis;
    protected java.lang.String signingCert;
    protected java.lang.String signingHistory;
    protected dev.togo.rider.offlinemap.BundledMapSource source;
    protected dev.togo.rider.offlinemap.StartupSplashView splash;
    protected volatile boolean startInFlight;
    protected boolean started;
    protected boolean startupFailed;
    protected final java.util.List<java.lang.Integer> startupHistory;
    protected java.lang.String startupInfo;
    protected final java.util.List<java.lang.String> startupTimeline;
    protected java.util.List<dev.togo.rider.offlinemap.OrdersPage.Order> stopOrders;
    protected long styleMs;
    protected boolean styleReady;
    protected java.lang.Integer successMonth;
    protected java.lang.Integer successTotal;
    protected dev.togo.rider.offlinemap.SupportPage support;
    protected dev.togo.rider.offlinemap.SupportSheet supportSheet;
    protected boolean tourAsked;
    protected dev.togo.rider.offlinemap.Tour tourView;
    protected dev.togo.rider.offlinemap.UpdateController updates;
    protected org.maplibre.android.maps.MapView view;
    protected dev.togo.rider.offlinemap.WalletPage wallet;
    protected final java.util.concurrent.ExecutorService worker;

    protected MainActivitySource() {
        super();
        this.navTicker = new android.os.Handler(android.os.Looper.getMainLooper());
        this.navTick = new dev.togo.rider.offlinemap.MainActivity$navTick$1(
                (dev.togo.rider.offlinemap.MainActivity) this);
        this.startupInfo = "";
        this.deliveryLog = kotlin.collections.CollectionsKt.emptyList();
        this.ordersDate = java.util.Calendar.getInstance();
        this.ordersDate.set(11, 12);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(
                this.ordersDate, "apply(...)");
        this.ordersFilter = dev.togo.rider.offlinemap.OrdersPage.Filter.ACTIVE;
        this.signingCert = "unknown";
        this.signingHistory = "";
        this.followRider = true;
        this.mapRefreshed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.startupHistory = java.util.Collections.synchronizedList(
                new java.util.ArrayList<Integer>());
        this.startupTimeline = java.util.Collections.synchronizedList(
                new java.util.ArrayList<String>());
        this.processStartMs = android.os.Process.getStartElapsedRealtime();
        this.activityStartMs = android.os.SystemClock.elapsedRealtime();
        this.worker = java.util.concurrent.Executors.newSingleThreadExecutor(
                new dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda2());
        this.jwtTicker = new android.os.Handler(android.os.Looper.getMainLooper());
        this.jwtTick = new dev.togo.rider.offlinemap.MainActivity$jwtTick$1(
                (dev.togo.rider.offlinemap.MainActivity) this);
        this.DATA_TAG = "rider-data";
        java.util.Set<String> rewardShownIdsInit = java.util.Collections.synchronizedSet(
                new java.util.LinkedHashSet<String>());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(
                rewardShownIdsInit, "synchronizedSet(...)");
        this.rewardShownIds = rewardShownIdsInit;
        this.ordersAdmin = kotlin.collections.CollectionsKt.emptyList();
        this.heldReturns = kotlin.collections.CollectionsKt.emptyList();
        this.stopOrders = kotlin.collections.CollectionsKt.emptyList();
        this.readPoll = new android.os.Handler(android.os.Looper.getMainLooper());
        this.readPollTick = new dev.togo.rider.offlinemap.MainActivity$readPollTick$1(
                (dev.togo.rider.offlinemap.MainActivity) this);
        this.refreshBefore = kotlin.collections.SetsKt.emptySet();
        this.scopeRetry = new android.os.Handler(android.os.Looper.getMainLooper());
        this.MAP_REGION_LNG_MIN = 30.855;
        this.MAP_REGION_LAT_MIN = 29.905;
        this.MAP_REGION_LNG_MAX = 31.045;
        this.MAP_REGION_LAT_MAX = 30.095;
        this.activeOrderIds = kotlin.collections.CollectionsKt.emptyList();
        this.notificationsLoadedOnce =
                new java.util.concurrent.atomic.AtomicBoolean(false);
        this.arrivalCandidates = new java.util.HashMap<String, Long>();
    }
}
