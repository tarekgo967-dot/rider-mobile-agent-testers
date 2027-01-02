package dev.togo.rider.source18419;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.WayNameIndex;
import dev.togo.rider.offlinemap.nav.NavDestination;
import dev.togo.rider.offlinemap.nav.NavRunner;
import dev.togo.rider.offlinemap.routing.AndroidAssetSource;
import dev.togo.rider.offlinemap.routing.BrouterAssets;
import dev.togo.rider.offlinemap.routing.BrouterEngine;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.OsrmEngine;
import dev.togo.rider.offlinemap.routing.RouteAlternatives;
import dev.togo.rider.offlinemap.routing.RouteNamer;
import dev.togo.rider.offlinemap.routing.RouteStep;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18451: نقل NavRunner كاملة من smali إلى سورس Java مترجم
 * (jadx exit 0 متقاطعًا مع smali tree150). إصلاح jadx من smali:
 * فرع catch الثاني «nav-route crashed» + NoRoute("crash") وbusy
 * finally في الفرعين أسقطهما jadx فأُعيدا؛ BrouterEngine يُبنى
 * قبل فرع OSRM كما في smali. الغلاف يحتفظ بـCompanion والثوابت
 * وclinit والكونستركتور العام؛ access$getOnStarted$p/
 * access$getOnFailed$p هنا بنفس الاسمين، و$r8$lambda الثلاثة
 * حُذفت مع synthetics (صفر مراجع خارجية، واحد منها فيه شرطة
 * لا يقبلها Java). صادر غير منقول بتوقيعات حرفية: Nav053
 * (prepareGate/mergeGateSteps/brouterRoute) وWayNameIndex
 * (منقول في نفس البناء) وBrouterAssets.ensure.
 */
public class NavRunnerSource {
    public static final long OSRM_SLOW_MS = 4000L;
    public static final String TAG = "NavRunner";

    private final AtomicBoolean busy;
    private final Context context;
    private final Function0 fixProvider;
    private final Handler main;
    private final Function2 onFailed;
    private final Function4 onStarted;
    private final Function0 wayNames;
    private final File workDir;
    private final ExecutorService worker;

    public NavRunnerSource(Context context, File workDir, Function0 fixProvider,
            Function0 wayNames, Function4 onStarted, Function2 onFailed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workDir, "workDir");
        Intrinsics.checkNotNullParameter(fixProvider, "fixProvider");
        Intrinsics.checkNotNullParameter(wayNames, "wayNames");
        Intrinsics.checkNotNullParameter(onStarted, "onStarted");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        this.context = context;
        this.workDir = workDir;
        this.fixProvider = fixProvider;
        this.wayNames = wayNames;
        this.onStarted = onStarted;
        this.onFailed = onFailed;
        this.worker = Executors.newSingleThreadExecutor(new ThreadFactory() {
            @Override
            public Thread newThread(Runnable runnable) {
                return NavRunnerSource.worker$lambda$0(runnable);
            }
        });
        this.main = new Handler(Looper.getMainLooper());
        this.busy = new AtomicBoolean(false);
    }

    public static final Thread worker$lambda$0(Runnable runnable) {
        return new Thread(runnable, "nav-route");
    }

    public static final Function4 access$getOnStarted$p(NavRunner navRunner) {
        return ((NavRunnerSource) navRunner).onStarted;
    }

    public static final Function2 access$getOnFailed$p(NavRunner navRunner) {
        return ((NavRunnerSource) navRunner).onFailed;
    }

    private final void onMain(final Function0 block) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            block.invoke();
        } else {
            this.main.post(new Runnable() {
                @Override
                public void run() {
                    NavRunnerSource.onMain$lambda$1(block);
                }
            });
        }
    }

    public static final void onMain$lambda$1(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public final boolean start(final NavDestination destination) {
        if (destination == null || destination.getStations().isEmpty()) {
            fail(new NavRunner.Failure.NoDestination());
            return false;
        }
        LocationSource.Fix invoke = (LocationSource.Fix) this.fixProvider.invoke();
        if (invoke == null) {
            fail(new NavRunner.Failure.NoFix());
            return false;
        }
        if (!this.busy.compareAndSet(false, true)) {
            fail(new NavRunner.Failure.Busy());
            return false;
        }
        final LatLng latLng = new LatLng(invoke.getLat(), invoke.getLng());
        final LatLng latLng2 = new LatLng(destination.getLat(), destination.getLng());
        Log.i(TAG, "nav-route start from=" + latLng.getLat() + "," + latLng.getLng()
                + " to=" + latLng2.getLat() + "," + latLng2.getLng()
                + " stations=" + destination.getStations().size()
                + " source=" + destination.getSource());
        final NavRunnerSource self = this;
        this.worker.execute(new Runnable() {
            @Override
            public void run() {
                NavRunnerSource.start$lambda$4((NavRunner) self, latLng, latLng2, destination);
            }
        });
        return true;
    }

    public static final void start$lambda$4(final NavRunner this$0, LatLng from,
            LatLng to, final NavDestination destination) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(from, "$from");
        Intrinsics.checkNotNullParameter(to, "$to");
        final NavRunnerSource self = this$0;
        try {
            try {
                BrouterAssets.INSTANCE.ensure(new AndroidAssetSource(self.context),
                        self.workDir, new Function1() {
                            @Override
                            public Object invoke(Object num) {
                                if (((Integer) num).intValue() == 100) {
                                    Log.i(TAG, "nav-router-assets ready");
                                }
                                return Unit.INSTANCE;
                            }
                        });
            } catch (Throwable th) {
                Log.w(TAG, "nav-router-assets failed " + th.getClass().getSimpleName()
                        + ": " + th.getMessage());
                self.fail(new NavRunner.Failure.NoRoute("router-assets"));
                return;
            }
            try {
                CollectionsKt.emptyList();
                long currentTimeMillis = System.currentTimeMillis();
                Nav053.prepareGate(self.context, from.getLat(), from.getLng(),
                        to.getLat(), to.getLng());
                OsrmEngine.Outcome route = new OsrmEngine(null, null, 3, null).route(from, to);
                BrouterRoute brouterRoute;
                if (route instanceof OsrmEngine.Outcome.Ok) {
                    brouterRoute = Nav053.mergeGateSteps(
                            ((OsrmEngine.Outcome.Ok) route).getPrimary());
                    ((OsrmEngine.Outcome.Ok) route).getAlternatives();
                    Log.i(TAG, "osrm ok routes="
                            + (((OsrmEngine.Outcome.Ok) route).getAlternatives().size() + 1)
                            + " ms=" + (System.currentTimeMillis() - currentTimeMillis));
                } else {
                    if (route instanceof OsrmEngine.Outcome.Failed) {
                        Log.w(TAG, "osrm fail reason="
                                + ((OsrmEngine.Outcome.Failed) route).getReason()
                                + " ms=" + (System.currentTimeMillis() - currentTimeMillis));
                    }
                    brouterRoute = null;
                }
                long elapsed = System.currentTimeMillis() - currentTimeMillis;
                if (elapsed > 4000L) {
                    Log.w(TAG, "osrm slow ms=" + elapsed);
                }
                BrouterEngine engine = new BrouterEngine(self.workDir);
                BrouterEngine.Result result = brouterRoute != null
                        ? new BrouterEngine.Result.Ok(brouterRoute)
                        : Nav053.brouterRoute(engine, from, to);
                if (result instanceof BrouterEngine.Result.Failed) {
                    Log.w(TAG, "nav-route failed reason="
                            + ((BrouterEngine.Result.Failed) result).getReason());
                    self.fail(new NavRunner.Failure.NoRoute(
                            ((BrouterEngine.Result.Failed) result).getReason()));
                } else if (result instanceof BrouterEngine.Result.Ok) {
                    final WayNameIndex lookup = (WayNameIndex) self.wayNames.invoke();
                    final BrouterRoute named;
                    if (lookup == null) {
                        Log.w(TAG, "nav-route names unavailable: instructions go out without streets");
                        named = ((BrouterEngine.Result.Ok) result).getRoute();
                    } else {
                        named = RouteNamer.named$default(RouteNamer.INSTANCE,
                                ((BrouterEngine.Result.Ok) result).getRoute(), 0.0d,
                                new Function2() {
                                    @Override
                                    public Object invoke(Object d, Object d2) {
                                        return WayNameIndex.nameAt$default(lookup,
                                                ((Double) d).doubleValue(),
                                                ((Double) d2).doubleValue(), 0.0d, 4, null);
                                    }
                                }, 2, null);
                    }
                    List steps = named.getSteps();
                    int namedCount;
                    if ((steps instanceof Collection) && steps.isEmpty()) {
                        namedCount = 0;
                    } else {
                        Iterator it = steps.iterator();
                        namedCount = 0;
                        while (it.hasNext()) {
                            if (((RouteStep) it.next()).getManeuver().getRoadName() != null
                                    && (namedCount = namedCount + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    Log.i(TAG, "nav-names named=" + namedCount + " of "
                            + named.getSteps().size() + " lookup="
                            + (lookup == null ? "none" : "ready"));
                    final List keep;
                    if (brouterRoute == null) {
                        keep = CollectionsKt.emptyList();
                    } else {
                        keep = RouteAlternatives.INSTANCE.keep(
                                new OsrmEngine(null, null, 3, null).alternatives(from, to),
                                named);
                    }
                    Log.i(TAG, "nav-route ok steps=" + named.getSteps().size()
                            + " named=" + namedCount + " meters="
                            + ((int) named.getTotalMeters()) + " source="
                            + named.getStepSource() + " alternatives=" + keep.size());
                    self.onMain(new Function0() {
                        @Override
                        public Object invoke() {
                            self.onStarted.invoke(named, destination.getStations(),
                                    destination, keep);
                            return Unit.INSTANCE;
                        }
                    });
                }
            } catch (Throwable th) {
                Log.w(TAG, "nav-route crashed " + th.getClass().getSimpleName()
                        + ": " + th.getMessage());
                self.fail(new NavRunner.Failure.NoRoute("crash"));
            }
        } finally {
            self.busy.set(false);
        }
    }

    private final void fail(final NavRunner.Failure failure) {
        Log.w(TAG, "nav-fail code=" + failure.getCode() + " message=" + failure.getMessage());
        final NavRunnerSource self = this;
        onMain(new Function0() {
            @Override
            public Object invoke() {
                self.onFailed.invoke(failure.getCode(), failure.getMessage());
                return Unit.INSTANCE;
            }
        });
    }

    public final void release() {
        this.busy.set(false);
        this.worker.shutdown();
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.nav.NavRunner بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.NavRunner.Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.nav.NavRunner.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
