package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.BundledMapSource;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.LocationDot;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda14;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda26;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda27;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda28;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda29;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda36;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda37;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda38;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda5;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda6;
import dev.togo.rider.offlinemap.MainActivity$RiderAttribution;
import dev.togo.rider.offlinemap.MainActivity$startMap$10;
import dev.togo.rider.offlinemap.MainActivity$startMap$11;
import dev.togo.rider.offlinemap.MainActivity$startMap$12;
import dev.togo.rider.offlinemap.MainActivity$startMap$13;
import dev.togo.rider.offlinemap.MainActivity$startMap$15;
import dev.togo.rider.offlinemap.MainActivity$startMap$16;
import dev.togo.rider.offlinemap.MainActivity$startMap$17;
import dev.togo.rider.offlinemap.MainActivity$startMap$18;
import dev.togo.rider.offlinemap.MainActivity$startMap$19;
import dev.togo.rider.offlinemap.MainActivity$startMap$2;
import dev.togo.rider.offlinemap.MainActivity$startMap$20;
import dev.togo.rider.offlinemap.MainActivity$startMap$21;
import dev.togo.rider.offlinemap.MainActivity$startMap$22;
import dev.togo.rider.offlinemap.MainActivity$startMap$23$1$1$1;
import dev.togo.rider.offlinemap.MainActivity$startMap$23$2;
import dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$1;
import dev.togo.rider.offlinemap.MainActivity$startMap$23$controller$1$2;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$1;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$10;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$14;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$15;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$16;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$17;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$18;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$2;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$3;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$4;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$5;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$6;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$7;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$8;
import dev.togo.rider.offlinemap.MainActivity$startMap$24$4$9;
import dev.togo.rider.offlinemap.MainActivity$startMap$3;
import dev.togo.rider.offlinemap.MainActivity$startMap$4;
import dev.togo.rider.offlinemap.MainActivity$startMap$5;
import dev.togo.rider.offlinemap.MainActivity$startMap$6$1;
import dev.togo.rider.offlinemap.MainActivity$startMap$6$2;
import dev.togo.rider.offlinemap.MainActivity$startMap$6$3;
import dev.togo.rider.offlinemap.MainActivity$startMap$7;
import dev.togo.rider.offlinemap.MainActivity$startMap$8;
import dev.togo.rider.offlinemap.MainActivity$startMap$9;
import dev.togo.rider.offlinemap.MainActivity$startMap$finishStart$1;
import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.offlinemap.MapMarkers;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.ShiftAlarm;
import dev.togo.rider.offlinemap.ShiftState;
import dev.togo.rider.offlinemap.StartupSplashView;
import dev.togo.rider.offlinemap.SupportSheet;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.UpdateCardView;
import dev.togo.rider.offlinemap.UpdateController;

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

/** 18481: startMap من الرئيسي MainActivity (خام 1,646/11 سطر smali في tree180) منقولة حرفيًا؛ الغلاف في MainActivity.smali بنفس التوقيع والأعلام يفوّض لهذه static. الحقول تبقى في الرئيسي عبر access$get/set$p (قائمة + جديدة موثقة في patch181) وlocation العامة مباشرة. الخريطة والممنوعات والمطوية حرفيًا بلا تغيير شكل/أداء. رفع علم فقط: private final -> public static. */
public final class MainActivityStartMapSource {
    private MainActivityStartMapSource() {
    }

    public static void startMap(MainActivity self, BundledMapSource prepared, Bundle state) {
        HttpRequestUtil.setOkHttpClient(prepared.client());
        MapLibre.setConnected(true);
        Context context = (Context) self;
        MapView mapView = new MapView(context);
        MainActivity.access$setView$p(self, mapView);
        mapView.setId(R.id.rider_offline_map);
        mapView.setImportantForAccessibility(4);
        mapView.onCreate(state);
        FrameLayout frameLayout = MainActivity.access$getRoot$p(self);
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.addView(mapView, 0, new FrameLayout.LayoutParams(-1, -1));
        mapView.addOnDidFailLoadingMapListener(new MainActivity$$ExternalSyntheticLambda36(self));
        LocationDot locationDot = new LocationDot(context);
        MainActivity.access$setLocationDot$p(self, locationDot);
        FrameLayout frameLayout3 = MainActivity.access$getRoot$p(self);
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout3 = null;
        }
        frameLayout3.addView(locationDot, 1, new FrameLayout.LayoutParams(-1, -1));
        MapMarkers mapMarkers = new MapMarkers(context);
        MainActivity.access$setMarkers$p(self, mapMarkers);
        FrameLayout frameLayout4 = MainActivity.access$getRoot$p(self);
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout4 = null;
        }
        frameLayout4.addView(mapMarkers, 2, new FrameLayout.LayoutParams(-1, -1));
        HomeOverlay homeOverlay = new HomeOverlay(context);
        MainActivity.access$setHome$p(self, homeOverlay);
        homeOverlay.setVisibility(8);
        homeOverlay.render(ShiftState.NONE, MainActivityHelpersSource.shiftCounts(self));
        homeOverlay.setOnRefreshClick(new MainActivity$startMap$2(homeOverlay, self));
        FrameLayout frameLayout5 = MainActivity.access$getRoot$p(self);
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout5 = null;
        }
        frameLayout5.addView(homeOverlay, new FrameLayout.LayoutParams(-1, -1));
        if (Build.VERSION.SDK_INT >= 30) {
            self.getWindow().setDecorFitsSystemWindows(false);
            self.getWindow().setStatusBarColor(0);
            self.getWindow().setNavigationBarColor(0);
        }
        ShiftAlarm.INSTANCE.ensureChannel(context);
        Log.i(MainActivity.TAG, "alarm-permissions-at-start notifications=" + (ShiftAlarm.INSTANCE.canNotify(context) && NotificationManagerCompat.from(context).areNotificationsEnabled()) + " exact=" + MainActivityHelpersSource.exactAlarmAllowed(self));
        homeOverlay.setOnStartWork(new MainActivity$startMap$3(self, homeOverlay, new MainActivity$startMap$finishStart$1(self, homeOverlay)));
        homeOverlay.setOnMenuClick(new MainActivity$startMap$4(self));
        homeOverlay.setOnDeliverClick(new MainActivity$startMap$5(self));
        SupportSheet supportSheet = new SupportSheet(context);
        FrameLayout frameLayout6 = MainActivity.access$getRoot$p(self);
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            frameLayout2 = frameLayout6;
        }
        frameLayout2.addView((View) supportSheet, new FrameLayout.LayoutParams(-1, -1));
        supportSheet.setOnClose(MainActivity$startMap$6$1.INSTANCE);
        supportSheet.setOnInstapayChannel(new MainActivity$startMap$6$2(self));
        supportSheet.setOnClaim(new MainActivity$startMap$6$3(self));
        MainActivity.access$setSupportSheet$p(self, supportSheet);
        homeOverlay.setOnSupportClick(new MainActivity$startMap$7(self));
        homeOverlay.setOnShareClick(new MainActivity$startMap$8(self));
        homeOverlay.setOnEndShift(new MainActivity$startMap$9(self));
        homeOverlay.setOnCallClick(new MainActivity$startMap$10(self));
        homeOverlay.setOnLocateClick(new MainActivity$startMap$11(self));
        homeOverlay.setOnBellClick(new MainActivity$startMap$12(self));
        homeOverlay.setOnPillClick(new MainActivity$startMap$13(homeOverlay, self));
        homeOverlay.setOnPeekRow(new MainActivity$startMap$15(self, homeOverlay));
        homeOverlay.setOnPeekNumber(new MainActivity$startMap$16(self));
        homeOverlay.setOnPeekWhatsApp(new MainActivity$startMap$17(self));
        homeOverlay.setOnPeekCall(new MainActivity$startMap$18(self));
        homeOverlay.setOnBreakStartClick(new MainActivity$startMap$19(self));
        homeOverlay.setOnBreakEndClick(new MainActivity$startMap$20(self));
        homeOverlay.setOnStartNavClick(new MainActivity$startMap$21(self));
        homeOverlay.setOnHeldClick(new MainActivity$startMap$22(self));
        MainActivitySessionSource.showLoginIfNeeded(self);
        MainActivityNavSource.applyMapCreditMargins(self);
        mapView.addOnDidFinishRenderingFrameListener(new MainActivity$$ExternalSyntheticLambda37(self, prepared, mapView));
        mapView.getMapAsync(new MainActivity$$ExternalSyntheticLambda38(self, prepared, homeOverlay, locationDot));
        if (MainActivity.access$getStarted$p(self)) {
            mapView.onStart();
        }
        if (MainActivity.access$getResumed$p(self)) {
            mapView.onResume();
        }
    }

    public static void startMap$lambda$20(MainActivity mainActivity, String str) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        MainActivityRemainingSource.failStartup$default(mainActivity, "map-load-failed: " + str, null, 2, null);
    }

    public static void startMap$lambda$30(MainActivity mainActivity, BundledMapSource bundledMapSource, org.maplibre.android.maps.MapView mapView, boolean z, double d, double d2) {
        MapInstaller mapInstaller;
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        Intrinsics.checkNotNullParameter(bundledMapSource, "$prepared");
        Intrinsics.checkNotNullParameter(mapView, "$mapView");
        if (z && MainActivity.access$getStyleReady$p(mainActivity) && bundledMapSource.getTileServed() && MainActivity.access$getFirstFullFrameNs$p(mainActivity) == 0 && !MainActivity.access$getStartupFailed$p(mainActivity)) {
            MainActivity.access$setFirstFullFrameNs$p(mainActivity, SystemClock.elapsedRealtimeNanos());
            Log.i(MainActivity.TAG, "first-full-frame sinceProcessStartMs=" + ((MainActivity.access$getFirstFullFrameNs$p(mainActivity) / 1000000) - MainActivity.access$getProcessStartMs$p(mainActivity)));
            MainActivityRemainingSource.stage(mainActivity, 100, "first-render-complete");
            MainActivityRemainingSource.recordStartupNumbers(mainActivity);
            if (MainActivity.access$getMapRefreshed$p(mainActivity).compareAndSet(false, true) && (mapInstaller = MainActivity.access$getMapInstaller$p(mainActivity)) != null) {
                Thread thread = new Thread((Runnable) new MainActivity$$ExternalSyntheticLambda14(mapInstaller), "rider-map-refresh");
                thread.setDaemon(true);
                thread.start();
            }
            if (MainActivity.access$getUpdates$p(mainActivity) == null) {
                UpdateCardView updateCardView = new UpdateCardView((Context) mainActivity);
                MainActivity.access$setCard$p(mainActivity, updateCardView);
                updateCardView.setElevation(32.0f);
                FrameLayout frameLayout = MainActivity.access$getRoot$p(mainActivity);
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("root");
                    frameLayout = null;
                }
                frameLayout.addView(updateCardView, new FrameLayout.LayoutParams(-1, -1));
                UpdateController updateController = new UpdateController((Activity) mainActivity, updateCardView);
                MainActivity.access$setUpdates$p(mainActivity, updateController);
                updateController.setForeground(new MainActivity$startMap$23$controller$1$1(mainActivity));
                updateController.setOnResult(new MainActivity$startMap$23$controller$1$2(mainActivity));
                updateController.start();
            }
            StartupSplashView startupSplashView = MainActivity.access$getSplash$p(mainActivity);
            if (startupSplashView == null) {
                MainActivityNavSource.revealMap(mainActivity, mapView);
            } else {
                startupSplashView.complete(new MainActivity$startMap$23$2(mainActivity, mapView));
            }
        }
    }

    public static void startMap$lambda$30$lambda$27$lambda$25(MapInstaller mapInstaller) {
        Intrinsics.checkNotNullParameter(mapInstaller, "$installer");
        mapInstaller.refresh(MainActivity$startMap$23$1$1$1.INSTANCE);
    }

    public static void startMap$lambda$40(MainActivity mainActivity, BundledMapSource bundledMapSource, HomeOverlay homeOverlay, LocationDot locationDot, org.maplibre.android.maps.MapLibreMap mapLibreMap) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        Intrinsics.checkNotNullParameter(bundledMapSource, "$prepared");
        Intrinsics.checkNotNullParameter(homeOverlay, "$homeOverlay");
        Intrinsics.checkNotNullParameter(locationDot, "$dot");
        Intrinsics.checkNotNullParameter(mapLibreMap, "map");
        if (mainActivity.isDestroyed() || mainActivity.isFinishing() || MainActivity.access$getStartupFailed$p(mainActivity)) {
            return;
        }
        MainActivityNavSource.applyDefaultCamera(mainActivity, mapLibreMap, "before-style");
        mapLibreMap.getUiSettings().setAttributionDialogManager(new MainActivity$RiderAttribution(mainActivity, (Context) mainActivity, mapLibreMap));
        mapLibreMap.getUiSettings().setCompassEnabled(false);
        mapLibreMap.addOnCameraMoveStartedListener(new MainActivity$$ExternalSyntheticLambda26(mainActivity));
        Log.i(MainActivity.TAG, "map-compass enabled=false");
        MainActivity.access$setMapRef$p(mainActivity, mapLibreMap);
        mapLibreMap.addOnMapLongClickListener(new MainActivity$$ExternalSyntheticLambda27(mainActivity));
        MainActivityNavSource.applyMapCreditMargins(mainActivity);
        FrameLayout frameLayout = MainActivity.access$getRoot$p(mainActivity);
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.post(new MainActivity$$ExternalSyntheticLambda28(mainActivity));
        mapLibreMap.setMinZoomPreference(0.0d);
        mapLibreMap.setMaxZoomPreference(19.0d);
        MainActivityRemainingSource.stage(mainActivity, 60, "renderer-and-initial-camera-ready");
        mapLibreMap.setStyle(new Style.Builder().fromJson(bundledMapSource.style()), new MainActivity$$ExternalSyntheticLambda29(mainActivity, mapLibreMap, homeOverlay, locationDot));
    }

    public static void startMap$lambda$40$lambda$31(MainActivity mainActivity, int i) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        if (i == 1) {
            if (MainActivity.access$getFollowRider$p(mainActivity)) {
                Log.i(MainActivity.TAG, "camera-follow-off reason=gesture");
            }
            HomeOverlay homeOverlay = MainActivity.access$getHome$p(mainActivity);
            if (homeOverlay != null) {
                homeOverlay.foldSheet();
            }
            MainActivity.access$setFollowRider$p(mainActivity, false);
            Nav053.userMoved = true;
            Nav053.followActive = false;
        }
    }

    public static boolean startMap$lambda$40$lambda$32(MainActivity mainActivity, org.maplibre.android.geometry.LatLng latLng) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        Intrinsics.checkNotNullParameter(latLng, "point");
        MainActivityNavSource.onMapLongPress(mainActivity, latLng);
        return true;
    }

    public static void startMap$lambda$40$lambda$33(MainActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        MainActivityNavSource.applyMapCreditMargins(mainActivity);
    }

    public static void startMap$lambda$40$lambda$39(MainActivity mainActivity, org.maplibre.android.maps.MapLibreMap mapLibreMap, HomeOverlay homeOverlay, LocationDot locationDot, org.maplibre.android.maps.Style style) throws org.json.JSONException {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        Intrinsics.checkNotNullParameter(mapLibreMap, "$map");
        Intrinsics.checkNotNullParameter(homeOverlay, "$homeOverlay");
        Intrinsics.checkNotNullParameter(locationDot, "$dot");
        Intrinsics.checkNotNullParameter(style, "style");
        MainActivity.access$setStyleReady$p(mainActivity, true);
        MainActivityRemainingSource.stage(mainActivity, 78, "local-style-loaded");
        MainActivityNavSource.applyDefaultCamera(mainActivity, mapLibreMap, "after-style");
        Log.i(MainActivity.TAG, "style-ready");
        MainActivityRemainingSource.renderStops(mainActivity, style);
        if (MainActivity.access$getNavOverlay$p(mainActivity) == null) {
            Context context = (Context) mainActivity;
            NavOverlay navOverlay = new NavOverlay(context);
            navOverlay.setTypeface(Typefaces.INSTANCE.regular());
            navOverlay.setOnVisible(new MainActivity$startMap$24$4$1(mainActivity));
            MainActivity.access$setNavOverlay$p(mainActivity, navOverlay);
            FrameLayout frameLayout = MainActivity.access$getRoot$p(mainActivity);
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            int coerceAtMost = RangesKt.coerceAtMost(MainActivity.access$getNAV_Z$p(), frameLayout.getChildCount());
            FrameLayout frameLayout2 = MainActivity.access$getRoot$p(mainActivity);
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout2 = null;
            }
            frameLayout2.addView(navOverlay, coerceAtMost, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayout3 = MainActivity.access$getRoot$p(mainActivity);
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout3 = null;
            }
            int indexOfChild = frameLayout3.indexOfChild((View) MainActivity.access$getCard$p(mainActivity));
            FrameLayout frameLayout4 = MainActivity.access$getRoot$p(mainActivity);
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout4 = null;
            }
            Log.i(MainActivity.TAG, "nav-z overlay=" + coerceAtMost + " card=" + indexOfChild + " children=" + frameLayout4.getChildCount());
            SharedPreferences sharedPreferences = mainActivity.getSharedPreferences("rider-voice", 0);
            NavSession navSession = new NavSession(mapLibreMap, navOverlay, new NavVoicePlayer(context, (String) null, 2, (DefaultConstructorMarker) null));
            boolean z = sharedPreferences.getBoolean("muted", false);
            navSession.setMuted(z);
            Log.i(MainActivity.TAG, "nav-voice-restore muted=" + z + " source=prefs");
            navSession.installLayers(style);
            MainActivity.access$setNavSession$p(mainActivity, navSession);
            UpdateCardView updateCardView = MainActivity.access$getCard$p(mainActivity);
            if (updateCardView != null) {
                updateCardView.setPadding(0, navOverlay.topBlockHeightPx(), 0, 0);
            }
            homeOverlay.applyNavCap(Integer.valueOf(navOverlay.topBlockHeightPx()));
            MainActivity.access$getNavTicker$p(mainActivity).removeCallbacks((Runnable) MainActivity.access$getNavTick$p(mainActivity));
            MainActivity.access$getNavTicker$p(mainActivity).postDelayed((Runnable) MainActivity.access$getNavTick$p(mainActivity), 3000L);
            navSession.setOnReroute(new MainActivity$startMap$24$4$2(mainActivity));
            navOverlay.setOnFollowMode(new MainActivity$startMap$24$4$3(navSession));
            navOverlay.setOnRecenter(new MainActivity$startMap$24$4$4(navSession));
            navOverlay.setOnMuteToggle(new MainActivity$startMap$24$4$5(navSession, sharedPreferences));
            navOverlay.setOnAlternative(new MainActivity$startMap$24$4$6(navSession, mainActivity));
            navOverlay.setOnClose(new MainActivity$startMap$24$4$7(navSession, mainActivity, homeOverlay, mapLibreMap));
            locationDot.bindProjection(new MainActivity$startMap$24$4$8(mainActivity, mapLibreMap));
            MapMarkers mapMarkers = MainActivity.access$getMarkers$p(mainActivity);
            if (mapMarkers != null) {
                mapMarkers.bindProjection(new MainActivity$startMap$24$4$9(mainActivity, mapLibreMap));
            }
            MapMarkers mapMarkers2 = MainActivity.access$getMarkers$p(mainActivity);
            if (mapMarkers2 != null) {
                mapMarkers2.setOnReturnCleared(new MainActivity$startMap$24$4$10(mainActivity));
            }
            MainActivityNavSource.refreshMapMarkers(mainActivity);
            mapLibreMap.addOnCameraMoveListener(new MainActivity$$ExternalSyntheticLambda5(mainActivity));
            mapLibreMap.addOnCameraIdleListener(new MainActivity$$ExternalSyntheticLambda6(mainActivity));
            LocationSource locationSource = new LocationSource(context);
            mainActivity.location = locationSource;
            if (locationSource.hasPermission()) {
                LocationSource$Fix lastKnown = locationSource.lastKnown();
                if (lastKnown != null) {
                    MainActivityNavSource.onLocationFix(mainActivity, lastKnown);
                }
                locationSource.start(new MainActivity$startMap$24$4$14(mainActivity));
                Log.i(MainActivity.TAG, "location-started enabled=" + locationSource.isEnabled());
            } else {
                Log.w(MainActivity.TAG, "location-permission-missing");
                MainActivityRemainingSource.requestLocationPermission(mainActivity);
            }
            MainActivity.access$setNavRunner$p(mainActivity, new NavRunner(context, new File(mainActivity.getFilesDir(), "routing"), new MainActivity$startMap$24$4$15(mainActivity), new MainActivity$startMap$24$4$16(mainActivity), new MainActivity$startMap$24$4$17(mainActivity, navSession, homeOverlay), new MainActivity$startMap$24$4$18(mainActivity, navSession, homeOverlay)));
        }
        mapLibreMap.triggerRepaint();
    }

    public static void startMap$lambda$40$lambda$39$lambda$35(MainActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        LocationDot locationDot = MainActivity.access$getLocationDot$p(mainActivity);
        if (locationDot != null) {
            locationDot.invalidate();
        }
        MapMarkers mapMarkers = MainActivity.access$getMarkers$p(mainActivity);
        if (mapMarkers != null) {
            mapMarkers.invalidate();
        }
    }

    public static void startMap$lambda$40$lambda$39$lambda$36(MainActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        LocationDot locationDot = MainActivity.access$getLocationDot$p(mainActivity);
        if (locationDot != null) {
            locationDot.invalidate();
        }
        MapMarkers mapMarkers = MainActivity.access$getMarkers$p(mainActivity);
        if (mapMarkers != null) {
            mapMarkers.invalidate();
        }
    }

}
