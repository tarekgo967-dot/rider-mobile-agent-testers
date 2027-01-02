package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.BundledMapSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda59;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda60;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda61;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda62;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda63;
import dev.togo.rider.offlinemap.MainActivity$onCreate$4;
import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.offlinemap.OrderCard;
import dev.togo.rider.offlinemap.Signing;
import dev.togo.rider.offlinemap.StartupSplashView;
import dev.togo.rider.offlinemap.Typefaces;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.offlinemap.nav.NavDestination;
import dev.togo.rider.offlinemap.nav.NavOverlay;
import dev.togo.rider.offlinemap.nav.NavRunner;
import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.offlinemap.nav.StopPins;
import dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import org.maplibre.android.MapLibre;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.MapView;
import org.maplibre.android.maps.Style;
import org.maplibre.android.module.http.HttpRequestUtil;

/** 18481: onCreate من الرئيسي MainActivity (خام 525/6 سطر smali في tree180) منقولة حرفيًا؛ الغلاف في MainActivity.smali بنفس التوقيع والأعلام يفوّض لهذه static، وsuper.onCreate عبر access$superOnCreate الموثقة في patch181. الحقول تبقى في الرئيسي عبر access$get/set$p. الممنوعات والخريطة والمطوية حرفيًا. رفع علم فقط: protected/private -> public static. */
public final class MainActivityOnCreateSource {
    private MainActivityOnCreateSource() {
    }

    public static void onCreate$lambda$14(MainActivity mainActivity, MapInstaller mapInstaller, Bundle bundle) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        Intrinsics.checkNotNullParameter(mapInstaller, "$installer");
        try {
            AssetManager assets = mainActivity.getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            BundledMapSource bundledMapSource = new BundledMapSource(assets, mapInstaller.getArchive());
            mainActivity.runOnUiThread(new MainActivity$$ExternalSyntheticLambda59(mainActivity));
            bundledMapSource.prefetchInitialView();
            mainActivity.runOnUiThread(new MainActivity$$ExternalSyntheticLambda60(mainActivity, bundledMapSource, bundle));
        } catch (Throwable th) {
            mainActivity.runOnUiThread(new MainActivity$$ExternalSyntheticLambda61(mainActivity, th));
        }
    }

    public static void onCreate$lambda$14$lambda$11(MainActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        if (mainActivity.isDestroyed() || mainActivity.isFinishing()) {
            return;
        }
        MainActivityRemainingSource.stage(mainActivity, 25, "offline-pack-header-validated");
    }

    public static void onCreate$lambda$14$lambda$12(MainActivity mainActivity, BundledMapSource bundledMapSource, Bundle bundle) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        Intrinsics.checkNotNullParameter(bundledMapSource, "$prepared");
        if (mainActivity.isDestroyed() || mainActivity.isFinishing()) {
            bundledMapSource.close();
        } else {
            MainActivity.access$setSource$p(mainActivity, bundledMapSource);
            MainActivityRemainingSource.startWhenReady(mainActivity, bundle);
        }
    }

    public static void onCreate$lambda$14$lambda$13(MainActivity mainActivity, Throwable th) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        Intrinsics.checkNotNullParameter(th, "$e");
        if (mainActivity.isDestroyed() || mainActivity.isFinishing()) {
            return;
        }
        MainActivityRemainingSource.failStartup(mainActivity, "map-start-failed", th);
    }

    public static void onCreate$lambda$15(MainActivity mainActivity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        if (mainActivity.isDestroyed() || mainActivity.isFinishing() || MainActivity.access$getStartupFailed$p(mainActivity)) {
            return;
        }
        try {
            int i = 2;
            if (!Log.isLoggable("MapLibre", 2)) {
                i = MainActivity.access$getSCOPE_RETRY_LIMIT$p();
            }
            Logger.setVerbosity(i);
            MapLibre.getInstance((Context) mainActivity);
            MainActivity.access$setRendererReady$p(mainActivity, true);
            MainActivityRemainingSource.startWhenReady(mainActivity, bundle);
        } catch (Throwable th) {
            MainActivityRemainingSource.failStartup(mainActivity, "map-start-failed", th);
        }
    }

    public static void onCreate(MainActivity self, Bundle state) {
        Context context;
        Bitmap bitmap;
        MainActivity.access$superOnCreate(self, state);
        OrderCard.setActivity(self);
        try {
            context = (Context) self;
            Typefaces.INSTANCE.init(context);
            MainActivityRemainingSource.installBackStack(self);
            String installed = Signing.INSTANCE.installed(context);
            MainActivity.access$setSigningCert$p(self, installed);
            MainActivityRemainingSource.recordSigningCert(self, installed);
            self.getWindow().clearFlags(8192);
            self.getWindow().getDecorView().setSystemUiVisibility(MainActivityHelpersSource.layoutFlags(self));
        } catch (Throwable th) {
            context = (Context) self;
            MainActivityRemainingSource.recordStartupDiag(self, "pre-content-failed", th);
        }
        FrameLayout frameLayout = null;
        try {
            InputStream open = self.getAssets().open("startup-logo.png");
            Throwable pending = null;
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = false;
                Unit unit = Unit.INSTANCE;
                bitmap = BitmapFactory.decodeStream(open, null, options);
            } catch (Throwable th) {
                pending = th;
                throw th;
            } finally {
                CloseableKt.closeFinally(open, pending);
            }
        } catch (IOException unused) {
            bitmap = null;
        }
        StartupSplashView startupSplashView = new StartupSplashView(context, bitmap);
        startupSplashView.setId(R.id.rider_startup_splash);
        MainActivity.access$setSplash$p(self, startupSplashView);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setBackgroundColor(StartupSplashView.Companion.getGROUND());
        frameLayout2.addView(startupSplashView, new FrameLayout.LayoutParams(-1, -1));
        MainActivity.access$setRoot$p(self, frameLayout2);
        self.setContentView(frameLayout2);
        MainActivityRemainingSource.stage(self, 0, "startup-view-attached");
        if (bitmap == null) {
            MainActivityRemainingSource.failStartup$default(self, "map-start-failed: startup-logo missing or unreadable", null, 2, null);
            return;
        }
        MapInstaller mapInstaller = new MapInstaller(context);
        MainActivity.access$setMapInstaller$p(self, mapInstaller);
        if (!mapInstaller.ready()) {
            MainActivityPagesSource.showMapPending(self, mapInstaller);
            return;
        }
        MainActivity.access$getWorker$p(self).execute(new MainActivity$$ExternalSyntheticLambda62(self, mapInstaller, state));
        FrameLayout frameLayout3 = MainActivity.access$getRoot$p(self);
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout3 = null;
        }
        frameLayout3.postDelayed(new MainActivity$$ExternalSyntheticLambda63(self, state), 16L);
        FrameLayout frameLayout4 = MainActivity.access$getRoot$p(self);
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            frameLayout = frameLayout4;
        }
        frameLayout.postDelayed((Runnable) new MainActivity$onCreate$4(self), MainActivity.access$getSTARTUP_TIMEOUT_MS$p());
    }

}
