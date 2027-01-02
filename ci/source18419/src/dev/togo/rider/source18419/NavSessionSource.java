package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.nav.NavSession$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.nav.NavSession$$ExternalSyntheticLambda1;
import dev.togo.rider.offlinemap.nav.NavSession$Frame101;
import dev.togo.rider.offlinemap.nav.NavSession$Gesture101;
import dev.togo.rider.offlinemap.nav.NavSession$Resume101;
import dev.togo.rider.offlinemap.nav.NavSession$start$2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Choreographer;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.offlinemap.nav.ArrivalRule;
import dev.togo.rider.offlinemap.nav.Nav053AltRunnable;
import dev.togo.rider.offlinemap.nav.NavCamera;
import dev.togo.rider.offlinemap.nav.NavDestination;
import dev.togo.rider.offlinemap.nav.NavFormat;
import dev.togo.rider.offlinemap.nav.NavLayers;
import dev.togo.rider.offlinemap.nav.NavOverlay;
import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.offlinemap.nav.NavSession$$ExternalSyntheticLambda0;
import dev.togo.rider.offlinemap.nav.NavSession$$ExternalSyntheticLambda1;
import dev.togo.rider.offlinemap.nav.NavSession$Frame101;
import dev.togo.rider.offlinemap.nav.NavSession$Gesture101;
import dev.togo.rider.offlinemap.nav.NavSession$Resume101;
import dev.togo.rider.offlinemap.nav.NavSession$start$2;
import dev.togo.rider.offlinemap.nav.NavState;
import dev.togo.rider.offlinemap.nav.NavStation;
import dev.togo.rider.offlinemap.nav.NavStyle;
import dev.togo.rider.offlinemap.nav.RouteStepView;
import dev.togo.rider.offlinemap.nav.RouteWindow;
import dev.togo.rider.offlinemap.nav.alert.OffRouteGate;
import dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer;
import dev.togo.rider.offlinemap.nav.voice.ProgressPhrase;
import dev.togo.rider.offlinemap.nav.voice.VoiceCatalog;
import dev.togo.rider.offlinemap.nav.voice.VoiceDurations;
import dev.togo.rider.offlinemap.nav.voice.VoiceRules;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.RouteAlternatives;
import dev.togo.rider.offlinemap.routing.RouteProjector;
import dev.togo.rider.offlinemap.routing.RouteStep;
import dev.togo.rider.offlinemap.routing.TurnSide;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.camera.CameraUpdate;
import org.maplibre.android.camera.CameraUpdateFactory;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.Style;
import org.maplibre.android.style.layers.Layer;
import org.maplibre.android.style.layers.PropertyFactory;
import org.maplibre.android.style.layers.PropertyValue;
import org.maplibre.android.style.layers.SymbolLayer;
import org.maplibre.android.style.sources.GeoJsonSource;
import org.maplibre.android.style.sources.Source;

/** 18467: نقل NavSession الرئيسي (ملاحة من الممنوعات شكلًا
 * وأداءً: بانر/بيل/أزرار/خلفية/خدمة/نص حالة) من smali إلى
 * سورس Java مترجم، نقل حرفي بلا تغيير منطق، بما فيه حلقة
 * statusText التاريخية المصلحة في 18379 كما هي. الغلاف
 * NavSession في smali بنفس الاسم والأعلام (public final)
 * والكونستركتورات ويرث هذا السورس؛ لا INSTANCE/Companion/
 * clinit في الأصل. حقول 101 مكررة 23 مرة في smali (عيب
 * ترقيع أصلي) تُعلن مرة واحدة. onFix ذيلها من smali
 * (jadx فشل)، و$r8/access$ من smali، وثوابت jadx المدمجة
 * رجعت قيم smali، وResult runCatching بtry/catch مكافئ.
 * الداخليات Frame/Gesture/Resume101 وstart$2 ولامبدتا
 * ExternalSynthetic غلافات بنفس الأسماء ترث سورسها. */
public class NavSessionSource {

    private final Regex LITE_LABELS;
    private String alternative;
    private List<BrouterRoute> alternatives;
    private boolean announcedKilometre;
    private boolean announcedStart;
    private int arrLow101;
    private boolean arrived;
    private double bearing;
    private int cameraFixes;
    private final MapLibreMap.OnCameraIdleListener cameraIdleListener;
    private final MapLibreMap.OnCameraMoveListener cameraListener;
    private String customer;
    private double dm101;
    private boolean fallbackArrived;
    private NavDestination fallbackTarget;
    private boolean far101;
    private boolean follow;
    private Choreographer.FrameCallback frameCb101;
    private boolean frameOn101;
    private double fs101;
    private long ft101;
    private MapLibreMap.OnCameraMoveStartedListener gestureListener101;
    private boolean headingUp;
    private double lastAccuracy;
    private long lastFixAt;
    private double lastLat;
    private double lastLng;
    private double lastMeters;
    private int lastOffCount;
    private double lastSpeedMps;
    private NavState lastState;
    private int lastStepIndex;
    private double legMeters;
    private long lf101;
    private final ArrayList<String> liteLayers;
    private final MapLibreMap map;
    private boolean muted;
    private int offRouteFixes;
    private final OffRouteGate offRouteGate;
    private Function1 onReroute;
    private final NavOverlay overlay;
    private int padBottom101;
    private int padCounter101;
    private int padTop101;
    private Handler pauseHandler101;
    private Runnable pauseRunnable101;
    private double posLat101;
    private double posLng101;
    private boolean posSet101;
    private double prevAlong101;
    private long prevFixT101;
    private long progressAt;
    private String progressMessage;
    private int quarterSpoken;
    private long quietUntil;
    private double rawLat101;
    private double rawLng101;
    private boolean rawSet101;
    private int rej101;
    private BrouterRoute route;
    private boolean running;
    private double sdp101;
    private boolean sdpSet101;
    private double smoothSpeedMps;
    private final HashMap<Integer, Integer> spokenLevel;
    private List<NavStation> stations;
    private Style style;
    private double tg101;
    private final NavVoicePlayer voice;
    private double zoom;




    private final void navArrowHide101() {
        Nav053.arrowGl101 = false;
        Style style = this.style;
        if (style != null) {
            try {
                style.removeLayer("rider-nav-arrow");
                style.removeSource("rider-nav-arrow-src");
            } catch (Throwable unused) {
            }
        }
    }

    private final void navArrowInstall101() {
        Style style = this.style;
        if (style != null) {
            try {
                if (style.getLayer("rider-nav-arrow") != null) {
                    Nav053.arrowGl101 = true;
                    return;
                }
                DisplayMetrics displayMetrics = this.overlay.getResources().getDisplayMetrics();
                float f = displayMetrics.density;
                int i = displayMetrics.densityDpi;
                int i2 = (int) (48.0f * f);
                Bitmap createBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
                createBitmap.setDensity(i);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(1);
                paint.setColor(639984619);
                float f2 = 24.0f * f;
                canvas.drawCircle(f2, f2, 22.0f * f, paint);
                Path path = new Path();
                float f3 = 24.0f * f;
                path.moveTo(f3, 5.0f * f);
                float f4 = 43.0f * f;
                path.lineTo(38.0f * f, f4);
                path.lineTo(f3, 33.0f * f);
                path.lineTo(10.0f * f, f4);
                path.close();
                Paint paint2 = new Paint(1);
                paint2.setColor(-890341);
                canvas.drawPath(path, paint2);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setColor(-1);
                paint2.setStrokeWidth(3.0f * f);
                paint2.setStrokeJoin(Paint.Join.ROUND);
                canvas.drawPath(path, paint2);
                style.addImage("rider-nav-arrow", createBitmap);
                style.addSource(new GeoJsonSource("rider-nav-arrow-src", "{\"type\":\"FeatureCollection\",\"features\":[]}"));
                style.addLayer(new SymbolLayer("rider-nav-arrow", "rider-nav-arrow-src").withProperties(PropertyFactory.iconImage("rider-nav-arrow"), PropertyFactory.iconAllowOverlap(Boolean.TRUE), PropertyFactory.iconIgnorePlacement(Boolean.TRUE), PropertyFactory.iconAnchor("center"), PropertyFactory.iconRotationAlignment("map"), PropertyFactory.iconPitchAlignment("map"), PropertyFactory.iconSize(Float.valueOf(1.0f)), PropertyFactory.iconRotate(Float.valueOf(0.0f))));
                Nav053.arrowGl101 = true;
            } catch (Throwable th) {
                Log.w("RiderNav", "nav-arrow101 install error", th);
            }
        }
    }

    private final void navArrowUpdate101(double d, double d2) {
        Style style = this.style;
        if (style != null) {
            try {
                Source sourceAs = style.getSourceAs("rider-nav-arrow-src");
                if (sourceAs == null) {
                    navArrowInstall101();
                } else {
                    ((GeoJsonSource) sourceAs).setGeoJson("{\"type\":\"FeatureCollection\",\"features\":[{\"type\":\"Feature\",\"geometry\":{\"type\":\"Point\",\"coordinates\":[" + d2 + "," + d + "]},\"properties\":{}}]}");
                    Layer layer = style.getLayer("rider-nav-arrow");
                    if (layer != null) {
                        layer.setProperties(PropertyFactory.iconRotate(Float.valueOf((float) this.bearing)));
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    private final void navInitRoute101(BrouterRoute brouterRoute) {
        try {
            CameraPosition cameraPosition = this.map.getCameraPosition();
            if (cameraPosition != null) {
                double d = cameraPosition.zoom;
                if (d > 0.0d) {
                    this.zoom = d;
                }
            }
            if (brouterRoute != null) {
                List points = brouterRoute.getPoints();
                if (points.size() >= 2) {
                    LatLng latLng = (LatLng) points.get(0);
                    LatLng latLng2 = (LatLng) points.get(1);
                    double bearing = NavCamera.INSTANCE.bearing(latLng.getLat(), latLng.getLng(), latLng2.getLat(), latLng2.getLng());
                    this.bearing = bearing;
                    this.tg101 = bearing;
                }
            }
        } catch (Throwable unused) {
        }
    }

    private final double navJump101(double d, double d2, double d3, long j) {
        long j2 = this.prevFixT101;
        if (j2 > 0 && j > j2) {
            double min = Math.min(Math.max((Math.max(d3, 0.0d) * Math.max((j - j2) / 1000.0d, 0.5d) * 2.0d) + (Math.max(d2, 15.0d) * 4.0d) + 120.0d, 150.0d), 2500.0d);
            double d4 = this.prevAlong101;
            if (d - d4 > min) {
                int i = this.rej101 + 1;
                this.rej101 = i;
                if (i < 3) {
                    this.prevFixT101 = j;
                    return d4;
                }
            }
        }
        this.rej101 = 0;
        this.prevAlong101 = d;
        this.prevFixT101 = j;
        return d;
    }

    private final void navResetVoice101() {
        this.announcedStart = false;
        this.announcedKilometre = false;
        this.quarterSpoken = 0;
        this.spokenLevel.clear();
    }

    private final void navWeak101(double d, double d2, double d3, double d4, long j) {
        NavVoicePlayer navVoicePlayer = this.voice;
        if (navVoicePlayer != null) {
            navVoicePlayer.stop101();
        }
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (currentTimeMillis >= 0 && currentTimeMillis <= 5000
                && d3 <= 100.0d && d4 < 3.0d && !this.arrived) {
            double roadMetersByPin;
            BrouterRoute brouterRoute = this.route;
            if (brouterRoute != null) {
                roadMetersByPin = brouterRoute.remainingMeters(this.lastMeters);
            } else {
                NavDestination navDestination = this.fallbackTarget;
                if (navDestination == null) {
                    this.arrLow101 = 0;
                    tick();
                    return;
                }
                roadMetersByPin = SpeedModel.roadMetersByPin(
                        navDestination.getLat(), navDestination.getLng());
            }
            if (!Double.isNaN(roadMetersByPin) && roadMetersByPin <= 15.0d) {
                int i = this.arrLow101 + 1;
                this.arrLow101 = i;
                if (i >= 2) {
                    this.arrLow101 = 0;
                    this.arrived = true;
                    this.fallbackArrived = true;
                    vibrateArrival();
                    NavVoicePlayer navVoicePlayer2;
                    if (!this.muted
                            && (navVoicePlayer2 = this.voice) != null) {
                        NavVoicePlayer.say$default(navVoicePlayer2,
                                new String[]{"arrived"}, false, 2,
                                (Object) null);
                    }
                }
                tick();
                return;
            }
        }
        this.arrLow101 = 0;
        tick();
    }

    public final void cancelPause101() {
        Runnable runnable;
        Handler handler = this.pauseHandler101;
        if (handler == null || (runnable = this.pauseRunnable101) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    public final void drawLegFull101() {
        Style style;
        int i;
        try {
            BrouterRoute brouterRoute = this.route;
            if (brouterRoute == null || (style = this.style) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            double d = this.lastLat;
            if (!Double.isNaN(d)) {
                arrayList.add(new org.maplibre.android.geometry.LatLng(d, this.lastLng));
            }
            List points = brouterRoute.getPoints();
            double[] cumulativeMeters = brouterRoute.getCumulativeMeters();
            double d2 = this.lastMeters;
            for (int i2 = 0; i2 < points.size(); i2++) {
                if (i2 >= cumulativeMeters.length || cumulativeMeters[i2] >= d2 || (i = i2 + 1) >= cumulativeMeters.length || cumulativeMeters[i] >= d2) {
                    LatLng latLng = (LatLng) points.get(i2);
                    arrayList.add(new org.maplibre.android.geometry.LatLng(latLng.getLat(), latLng.getLng()));
                }
            }
            NavLayers.INSTANCE.updateLeg(style, arrayList);
        } catch (Throwable unused) {
        }
    }

    public final void installGesture101() {
        try {
            MapLibreMap.OnCameraMoveStartedListener onCameraMoveStartedListener = this.gestureListener101;
            if (onCameraMoveStartedListener == null) {
                onCameraMoveStartedListener = new NavSession$Gesture101((NavSession) this);
                this.gestureListener101 = onCameraMoveStartedListener;
            }
            MapLibreMap mapLibreMap = this.map;
            mapLibreMap.removeOnCameraMoveStartedListener(onCameraMoveStartedListener);
            mapLibreMap.addOnCameraMoveStartedListener(onCameraMoveStartedListener);
        } catch (Throwable unused) {
        }
    }

    public final void nav053AltRefresh() {
        if (isRunning()) {
            if (Nav053.lastAltAt == 0) {
                Nav053.lastAltAt = System.currentTimeMillis();
            } else if (Nav053.altDue()) {
                Nav053.altBusy = true;
                Nav053.lastAltAt = System.currentTimeMillis();
                new Thread(new Nav053AltRunnable((NavSession) this)).start();
            }
        }
    }

    public final void nav053ApplyAlternatives(List list) {
        try {
            BrouterRoute brouterRoute = this.route;
            if (brouterRoute != null) {
                List<BrouterRoute> keep = RouteAlternatives.INSTANCE.keep(list, brouterRoute);
                this.alternatives = keep;
                Style style = this.style;
                if (style != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < keep.size(); i++) {
                        List points = keep.get(i).getPoints();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < points.size(); i2++) {
                            LatLng latLng = (LatLng) points.get(i2);
                            arrayList2.add(new org.maplibre.android.geometry.LatLng(latLng.getLat(), latLng.getLng()));
                        }
                        arrayList.add(arrayList2);
                    }
                    NavLayers.INSTANCE.updateAlternatives(style, arrayList);
                }
                Nav053.log("alternatives refreshed every 40s like 498");
                push$default((NavSession) this, null, null, 0.0d, null, 14, null);
            }
        } catch (Throwable unused) {
        }
        Nav053.altBusy = false;
    }

    public final double[] nav053DestLatLng() {
        List points;
        int size;
        BrouterRoute brouterRoute = this.route;
        if (brouterRoute == null || (size = (points = brouterRoute.getPoints()).size()) == 0) {
            return null;
        }
        LatLng latLng = (LatLng) points.get(size - 1);
        return new double[]{this.lastLat, this.lastLng, latLng.getLat(), latLng.getLng()};
    }

    public final void nav053RefreshStreet() {
        try {
            if (Nav053.navRunning) {
                BrouterRoute brouterRoute = this.route;
                if (brouterRoute == null) {
                    Nav053.street = null;
                    return;
                }
                int stepIndexAt = brouterRoute.stepIndexAt(this.lastMeters);
                List steps = brouterRoute.getSteps();
                if (stepIndexAt >= steps.size()) {
                    Nav053.street = null;
                    return;
                }
                String roadName = ((RouteStep) steps.get(stepIndexAt)).getManeuver().getRoadName();
                Nav053.street = roadName;
                Log.i("RiderNav053", "street idx=" + stepIndexAt + " name=" + roadName);
            }
        } catch (Throwable unused) {
        }
    }

    public void nav053Snapshot() {
        Nav053.snapshot(this.overlay.getContext(), this.route, this.muted, this.arrived);
    }

    public final void nav053Start() {
        Nav053.navRunning = true;
        Nav053.followActive = true;
        Nav053.lastSnapAt = 0L;
        nav053Snapshot();
        NavOverlay navOverlay = this.overlay;
        Context context = navOverlay.getContext();
        Nav053.startService(context);
        Nav053.batteryOnce(context);
        Nav053.keepScreen(navOverlay, true);
    }

    public final void nav053Stop() {
        Nav053.navRunning = false;
        Nav053.followActive = false;
        Nav053.street = null;
        NavOverlay navOverlay = this.overlay;
        Nav053.stopService(navOverlay.getContext());
        Nav053.keepScreen(navOverlay, false);
    }

    public final void navFrame101(long j) {
        double d;
        double d2;
        if (this.frameOn101) {
            Choreographer choreographer = Choreographer.getInstance();
            Choreographer.FrameCallback frameCallback = this.frameCb101;
            if (frameCallback != null) {
                choreographer.postFrameCallback(frameCallback);
                if (this.running) {
                    try {
                        long j2 = this.lf101;
                        if (j2 == 0 || j - j2 >= 45000000) {
                            double max = this.lf101 == 0 ? 0.016d : Math.max(Math.min((j - j2) / 1.0E9d, 0.2d), 0.0d);
                            if (this.route != null && !this.far101 && this.sdpSet101) {
                                this.lf101 = j;
                                double d3 = this.smoothSpeedMps;
                                double max2 = (d3 * Math.max(Math.min((SystemClock.uptimeMillis() - this.ft101) / 1000.0d, 2.5d), 0.0d)) + this.fs101;
                                double d4 = this.sdp101 + (d3 * max);
                                double min = Math.min(Math.max(d4 + ((max2 - d4) * Math.min(max * 2.5d, 1.0d)), 0.0d), this.route.getTotalMeters());
                                this.sdp101 = min;
                                LatLng pointAt = RouteWindow.INSTANCE.pointAt(this.route, min);
                                d = pointAt.getLat();
                                d2 = pointAt.getLng();
                                this.posLat101 = d;
                                this.posLng101 = d2;
                                if (this.smoothSpeedMps > 1.0d) {
                                    LatLng pointAt2 = RouteWindow.INSTANCE.pointAt(this.route, Math.min(this.sdp101 + 25.0d, this.route.getTotalMeters()));
                                    this.tg101 = NavCamera.INSTANCE.bearing(this.posLat101, this.posLng101, pointAt2.getLat(), pointAt2.getLng());
                                    d = this.posLat101;
                                    d2 = this.posLng101;
                                }
                            } else {
                                if (!this.rawSet101) {
                                    return;
                                }
                                this.lf101 = j;
                                double min2 = Math.min(max * 4.0d, 1.0d);
                                if (this.posSet101) {
                                    double d5 = this.posLat101;
                                    d = d5 + ((this.rawLat101 - d5) * min2);
                                    double d6 = this.posLng101;
                                    d2 = d6 + ((this.rawLng101 - d6) * min2);
                                } else {
                                    d = this.rawLat101;
                                    d2 = this.rawLng101;
                                }
                            }
                            this.posLat101 = d;
                            this.posLng101 = d2;
                            this.posSet101 = true;
                            this.lastLat = d;
                            this.lastLng = d2;
                            double d7 = this.bearing;
                            this.bearing = ((d7 + (((((this.tg101 - d7) + 540.0d) % 360.0d) - 180.0d) * Math.min(max * 3.0d, 1.0d))) + 360.0d) % 360.0d;
                            navArrowUpdate101(this.posLat101, this.posLng101);
                            if (this.follow) {
                                int i = this.padCounter101 + 1;
                                this.padCounter101 = i;
                                if (i % 90 == 1 || this.padTop101 == 0) {
                                    int height = this.overlay.getHeight();
                                    if (height <= 0) {
                                        return;
                                    }
                                    this.padTop101 = (int) (height * 0.4f);
                                    int i2 = (int) (10.0f * this.overlay.getResources().getDisplayMetrics().density);
                                    int sheetBottom101 = sheetBottom101(height, i2);
                                    if (sheetBottom101 <= 0) {
                                        sheetBottom101 = ((int) (height * 0.24f)) + i2;
                                    }
                                    this.padBottom101 = sheetBottom101;
                                }
                                this.zoom = NavCamera.INSTANCE.smoothZoom(this.zoom, NavCamera.INSTANCE.zoomFor(this.smoothSpeedMps, this.dm101), max);
                                CameraUpdate newCameraPosition = CameraUpdateFactory.newCameraPosition(new CameraPosition.Builder().target(new org.maplibre.android.geometry.LatLng(this.posLat101, this.posLng101)).zoom(this.zoom).tilt(40.0d).bearing(this.headingUp ? this.bearing : 0.0d).build());
                                MapLibreMap mapLibreMap = this.map;
                                mapLibreMap.setPadding(0, this.padTop101, 0, this.padBottom101);
                                mapLibreMap.moveCamera(newCameraPosition);
                            }
                        }
                    } catch (Throwable th) {
                        Log.w("RiderNav", "nav-frame101 error", th);
                    }
                }
            }
        }
    }

    public final void navFrameStart101() {
        if (this.frameOn101) {
            return;
        }
        this.frameOn101 = true;
        this.lf101 = 0L;
        Choreographer.FrameCallback frameCallback = this.frameCb101;
        if (frameCallback == null) {
            frameCallback = new NavSession$Frame101((NavSession) this);
            this.frameCb101 = frameCallback;
        }
        Choreographer.getInstance().postFrameCallback(frameCallback);
    }

    public final void navFrameStop101() {
        this.frameOn101 = false;
        Choreographer.FrameCallback frameCallback = this.frameCb101;
        if (frameCallback != null) {
            Choreographer.getInstance().removeFrameCallback(frameCallback);
        }
    }

    public final void navPause101() {
        if (this.running) {
            if (this.route == null && this.fallbackTarget == null) {
                return;
            }
            cancelPause101();
            this.follow = false;
            Nav053.followActive = false;
            if (!Nav053.navOverview101) {
                Nav053.navPaused101 = true;
            }
            Handler handler = this.pauseHandler101;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                this.pauseHandler101 = handler;
            }
            Runnable runnable = this.pauseRunnable101;
            if (runnable == null) {
                runnable = new NavSession$Resume101((NavSession) this);
                this.pauseRunnable101 = runnable;
            }
            handler.postDelayed(runnable, 20000L);
            push$default((NavSession) this, null, null, 0.0d, null, 14, null);
        }
    }

    public final void navResume101() {
        if (this.running) {
            Nav053.navPaused101 = false;
            Nav053.navOverview101 = false;
            setFollow(true);
        }
    }

    public final void overview() {
        LatLngBounds.Builder builder;
        double d;
        double d2;
        int i;
        double d3;
        double d4;
        Nav053.log("ov81 overview enter");
        try {
            BrouterRoute brouterRoute = this.route;
            if (brouterRoute == null) {
                NavDestination navDestination = this.fallbackTarget;
                if (navDestination == null) {
                    Nav053.log("ov81 overview early no-route-no-fallback");
                    return;
                }
                if (Double.isNaN(this.lastLat)) {
                    Nav053.log("ov81 overview early lastLat-nan fallback");
                    return;
                }
                builder = new LatLngBounds.Builder();
                if (Double.isNaN(this.rawLat101)) {
                    d3 = this.lastLat;
                    d4 = this.lastLng;
                } else {
                    d3 = this.rawLat101;
                    d4 = this.rawLng101;
                }
                builder.include(new org.maplibre.android.geometry.LatLng(d3, d4));
                builder.include(new org.maplibre.android.geometry.LatLng(navDestination.getLat(), navDestination.getLng()));
            } else {
                if (Double.isNaN(this.lastLat)) {
                    Nav053.log("ov81 overview early lastLat-nan route");
                    return;
                }
                builder = new LatLngBounds.Builder();
                if (Double.isNaN(this.rawLat101)) {
                    d = this.lastLat;
                    d2 = this.lastLng;
                } else {
                    d = this.rawLat101;
                    d2 = this.rawLng101;
                }
                builder.include(new org.maplibre.android.geometry.LatLng(d, d2));
                List points = brouterRoute.getPoints();
                double[] cumulativeMeters = brouterRoute.getCumulativeMeters();
                double d5 = this.lastMeters;
                for (int i2 = 0; i2 < points.size(); i2++) {
                    if (i2 >= cumulativeMeters.length || cumulativeMeters[i2] >= d5 || (i = i2 + 1) >= cumulativeMeters.length || cumulativeMeters[i] >= d5) {
                        LatLng latLng = (LatLng) points.get(i2);
                        builder.include(new org.maplibre.android.geometry.LatLng(latLng.getLat(), latLng.getLng()));
                    }
                }
            }
            LatLngBounds build = builder.build();
            NavOverlay navOverlay = this.overlay;
            int height = (int) (navOverlay.getHeight() * 0.28f);
            float f = navOverlay.getResources().getDisplayMetrics().density;
            int i3 = (int) (50.0f * f);
            int sheetBottom101 = sheetBottom101(navOverlay.getHeight(), (int) (30.0f * f));
            if (sheetBottom101 <= 0) {
                sheetBottom101 = (int) (180.0f * f);
            }
            this.map.setPadding(0, 0, 0, 0);
            MapLibreMap mapLibreMap = this.map;
            CameraPosition cameraForLatLngBounds = mapLibreMap.getCameraForLatLngBounds(build, new int[]{i3, height, i3, sheetBottom101}, 0.0d, 0.0d);
            if (cameraForLatLngBounds == null) {
                Nav053.log("ov81 overview early camera-null");
                return;
            }
            cancelPause101();
            drawLegFull101();
            setTripVisible101(true);
            double d6 = cameraForLatLngBounds.zoom;
            if (d6 > 17.0d) {
                d6 = 17.0d;
            }
            mapLibreMap.animateCamera(CameraUpdateFactory.newCameraPosition(new CameraPosition.Builder().target(cameraForLatLngBounds.target).zoom(d6).tilt(0.0d).bearing(0.0d).build()), 800);
            this.follow = false;
            Nav053.followActive = false;
            Nav053.navPaused101 = false;
            Nav053.navOverview101 = true;
            Nav053.log("ov81 overview fit done padding dp duration800 maxZoom17 rider+remaining like 498");
        } catch (Throwable th) {
            Nav053.log(th.toString());
        }
    }

    public final void removeGesture101() {
        cancelPause101();
        Nav053.navPaused101 = false;
        Nav053.navOverview101 = false;
        try {
            MapLibreMap.OnCameraMoveStartedListener onCameraMoveStartedListener = this.gestureListener101;
            if (onCameraMoveStartedListener != null) {
                this.map.removeOnCameraMoveStartedListener(onCameraMoveStartedListener);
            }
        } catch (Throwable unused) {
        }
    }

    public final void resetNav101() {
        cancelPause101();
        this.follow = true;
        Nav053.followActive = true;
        Nav053.navPaused101 = false;
        Nav053.navOverview101 = false;
        this.lastSpeedMps = 0.0d;
        this.smoothSpeedMps = 0.0d;
    }

    public final void sayNextOrder() {
        this.voice.say(new String[]{"next_order"}, false);
    }

    public final void setTripVisible101(boolean z) {
        Layer layer;
        try {
            Style style = this.style;
            if (style == null || (layer = style.getLayer("nav-trip-line")) == null) {
                return;
            }
            PropertyValue<?>[] propertyValueArr = new PropertyValue[1];
            propertyValueArr[0] = PropertyFactory.visibility(z ? "visible" : "none");
            layer.setProperties(propertyValueArr);
        } catch (Throwable unused) {
        }
    }

    public final int sheetBottom101(int i, int i2) {
        int sheetTopPx = NavStyle.INSTANCE.getSheetTopPx();
        if (sheetTopPx > 0 && sheetTopPx < i) {
            return (i - sheetTopPx) + i2;
        }
        int peekHeightPx = NavStyle.INSTANCE.getPeekHeightPx();
        if (peekHeightPx > 0) {
            return peekHeightPx + NavStyle.INSTANCE.getSafeAreaBottomPx() + i2;
        }
        return -1;
    }

    public final void showBannerProgress(String str) {
        this.overlay.show(true);
        showProgress(str);
    }

    protected NavSessionSource(MapLibreMap map, NavOverlay overlay, NavVoicePlayer voice) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        this.map = map;
        this.overlay = overlay;
        this.voice = voice;
        this.offRouteGate = new OffRouteGate(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, 0L, 127, null);
        this.spokenLevel = new HashMap<>();
        this.headingUp = true;
        this.follow = true;
        this.alternatives = CollectionsKt.emptyList();
        this.stations = CollectionsKt.emptyList();
        this.zoom = 17.0d;
        this.lastAccuracy = Double.NaN;
        this.lastLat = Double.NaN;
        this.lastLng = Double.NaN;
        this.rawLat101 = Double.NaN;
        this.rawLng101 = Double.NaN;
        this.posLat101 = Double.NaN;
        this.posLng101 = Double.NaN;
        this.dm101 = 9999.0d;
        this.lastStepIndex = -1;
        this.cameraListener = new NavSession$$ExternalSyntheticLambda0((NavSession) this);
        this.cameraIdleListener = new NavSession$$ExternalSyntheticLambda1((NavSession) this);
        this.liteLayers = new ArrayList<>();
        this.LITE_LABELS = new Regex("poi|housenumber|transit|airport|aeroway|mountain|park|water_name|waterway", RegexOption.IGNORE_CASE);
    }

    public NavSessionSource(MapLibreMap mapLibreMap, NavOverlay navOverlay, NavVoicePlayer navVoicePlayer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapLibreMap, navOverlay, (i & 4) != 0 ? null : navVoicePlayer);
    }

    public final Function1 getOnReroute() {
        return this.onReroute;
    }

    public final void setOnReroute(Function1 function1) {
        this.onReroute = function1;
    }

    public final boolean getHeadingUp() {
        return this.headingUp;
    }

    public final void setHeadingUp(boolean z) {
        this.headingUp = z;
    }

    public final boolean getFollow() {
        return this.follow;
    }

    public final boolean getMuted() {
        return this.muted;
    }

    public final void setMuted(boolean z) {
        this.muted = z;
        NavVoicePlayer navVoicePlayer = this.voice;
        if (navVoicePlayer == null) {
            return;
        }
        navVoicePlayer.setMuted(z);
    }

    public final String getAlternative() {
        return this.alternative;
    }

    public final void setAlternative(String str) {
        this.alternative = str;
    }

    public final void showProgress(String message) {
        this.progressMessage = message;
        this.progressAt = System.currentTimeMillis();
        this.overlay.showStatus(message);
    }

    private final String statusText(long now) {
        if (this.progressMessage != null) {
            if (now - this.progressAt <= 10000) {
                return this.progressMessage;
            }
            this.progressMessage = null;
        }
        long j = this.lastFixAt;
        if (j != 0 && (now - j > 8000L || this.lastAccuracy > 70.0d)) {
            return "إشارة ال GPS ضعيفة";
        }
        if (online()) {
            return null;
        }
        return "دون اتصال";
    }

    private final boolean online() {
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = this.overlay.getContext().getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null) {
                return true;
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasCapability(12);
        } catch (Exception unused) {
            return true;
        }
    }

    public final void tick() {
        this.overlay.refreshMarkers();
        nav053AltRefresh();
        nav053RefreshStreet();
        NavState navState = this.lastState;
        if (navState == null) {
            return;
        }
        String statusText = statusText(System.currentTimeMillis());
        if (Intrinsics.areEqual(statusText, navState.getStatus())) {
            return;
        }
        this.overlay.update(NavState.copy$default(navState, false, false, 0.0d, null, null, 0.0d, statusText, null, null, null, null, false, false, false, null, null, 0.0d, 0.0d, null, false, 0.0d, 2097087, null));
        this.lastState = NavState.copy$default(navState, false, false, 0.0d, null, null, 0.0d, statusText, null, null, null, null, false, false, false, null, null, 0.0d, 0.0d, null, false, 0.0d, 2097087, null);
    }

    public final boolean isRunning() {
        return this.running;
    }

    private static final void cameraListener$lambda$1(NavSession this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((NavSessionSource) this$0).overlay.refreshMarkers();
    }

    private static final void cameraIdleListener$lambda$2(NavSession this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((NavSessionSource) this$0).overlay.refreshMarkers();
    }

    public final void installLayers(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.style = style;
        NavLayers.INSTANCE.install(style, this.overlay.getResources().getDisplayMetrics().density);
        navArrowInstall101();
        BrouterRoute brouterRoute = this.route;
        if (brouterRoute != null) {
            drawRoute(brouterRoute);
        }
    }

    public static /* synthetic */ void start$default(NavSession navSession, BrouterRoute brouterRoute, List list, List list2, NavDestination navDestination, int i, Object obj) {
        if ((i & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((i & 8) != 0) {
            navDestination = null;
        }
        navSession.start(brouterRoute, list, list2, navDestination);
    }

    public final void start(BrouterRoute route, List<NavStation> stations, List<BrouterRoute> alternatives, NavDestination destination) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(stations, "stations");
        Intrinsics.checkNotNullParameter(alternatives, "alternatives");
        if (this.running) {
            String str = this.customer;
            if (destination != null && !Intrinsics.areEqual(str, destination.getName())) {
                navResetVoice101();
                this.sdpSet101 = false;
                this.arrLow101 = 0;
            }
        } else {
            navResetVoice101();
            this.sdpSet101 = false;
            this.posSet101 = false;
            this.far101 = false;
            this.rej101 = 0;
            this.arrLow101 = 0;
            this.prevFixT101 = 0L;
            navInitRoute101(route);
        }
        if ((destination != null ? destination.getName() : null) != null) {
            this.customer = destination.getName();
        }
        showProgress(null);
        this.quietUntil = System.currentTimeMillis() + 750;
        this.route = route;
        double remainingMeters = route.remainingMeters(0.0d);
        Nav053.updateSheetEta(remainingMeters);
        this.legMeters = remainingMeters;
        liteMap(true);
        this.alternatives = alternatives;
        Style style = this.style;
        if (style != null) {
            NavLayers navLayers = NavLayers.INSTANCE;
            List<BrouterRoute> list = alternatives;
            int i = 10;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List points = ((BrouterRoute) it.next()).getPoints();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, i));
                for (Iterator it2 = points.iterator(); it2.hasNext(); it2 = it2) {
                    LatLng latLng = (LatLng) it2.next();
                    arrayList2.add(new org.maplibre.android.geometry.LatLng(latLng.getLat(), latLng.getLng()));
                }
                arrayList.add(arrayList2);
                i = 10;
            }
            navLayers.updateAlternatives(style, arrayList);
        }
        this.stations = stations;
        this.arrived = false;
        this.lastMeters = 0.0d;
        this.fallbackArrived = false;
        Nav053.street = null;
        this.lastStepIndex = -1;
        if (!this.running) {
            resetNav101();
            setTripVisible101(false);
        }
        this.running = true;
        this.overlay.bindProjection(new NavSession$start$2((NavSession) this));
        MapLibreMap mapLibreMap = this.map;
        MapLibreMap.OnCameraMoveListener onCameraMoveListener = this.cameraListener;
        mapLibreMap.removeOnCameraMoveListener(onCameraMoveListener);
        mapLibreMap.addOnCameraMoveListener(onCameraMoveListener);
        MapLibreMap mapLibreMap2 = this.map;
        MapLibreMap.OnCameraIdleListener onCameraIdleListener = this.cameraIdleListener;
        mapLibreMap2.removeOnCameraIdleListener(onCameraIdleListener);
        mapLibreMap2.addOnCameraIdleListener(onCameraIdleListener);
        if (this.style != null) {
            drawRoute(route);
        }
        installGesture101();
        this.overlay.show(true);
        this.overlay.setStations(stations);
        if (stations.isEmpty()) {
            Log.w("NavSession", "nav-start without stations: no pins will draw");
        }
        push$default((NavSession) this, null, null, 0.0d, null, 14, null);
        boolean z = this.follow;
        String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(this.bearing)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        double d = this.follow ? 40.0d : 0.0d;
        String format2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(this.zoom)}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        double d2 = this.lastMeters;
        Log.i("RiderNav", "nav-camera-mode follow=" + z + " bearing=" + format + " tilt=" + d + " zoom=" + format2 + " at=" + ((int) d2) + " step=" + route.stepIndexAt(d2) + " entry=true");
        navArrowInstall101();
        navFrameStart101();
        nav053Start();
    }

    public final boolean switchToAlternative(int index) {
        BrouterRoute brouterRoute = (BrouterRoute) CollectionsKt.getOrNull(this.alternatives, index);
        if (brouterRoute == null) {
            return false;
        }
        Log.i("NavSession", "nav-alt-switch index=" + index + " meters=" + ((int) brouterRoute.getTotalMeters()) + " steps=" + brouterRoute.getSteps().size());
        this.route = brouterRoute;
        this.alternatives = CollectionsKt.emptyList();
        this.lastStepIndex = -1;
        Style style = this.style;
        if (style != null) {
            NavLayers.INSTANCE.updateAlternatives(style, CollectionsKt.emptyList());
        }
        if (this.style != null) {
            drawRoute(brouterRoute);
        }
        push$default((NavSession) this, null, null, 0.0d, null, 14, null);
        return true;
    }

    public final void setStations(List<NavStation> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.stations = list;
        this.overlay.setStations(list);
        BrouterRoute brouterRoute = this.route;
        if (brouterRoute == null || this.style == null) {
            return;
        }
        drawRoute(brouterRoute);
    }

    public final void startFallback(NavDestination destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.progressMessage = null;
        this.route = null;
        this.alternatives = CollectionsKt.emptyList();
        this.stations = destination.getStations();
        this.customer = destination.getName();
        this.fallbackTarget = destination;
        this.fallbackArrived = false;
        this.arrived = false;
        if (!this.running) {
            navResetVoice101();
            this.sdpSet101 = false;
            this.posSet101 = false;
            this.arrLow101 = 0;
            resetNav101();
            setTripVisible101(false);
        }
        this.running = true;
        this.overlay.setStations(destination.getStations());
        this.overlay.show(true);
        liteMap(true);
        Log.i("RiderNav", "nav-fallback on lat=" + destination.getLat() + " lng=" + destination.getLng() + " source=" + destination.getSource());
        this.overlay.bindProjection(new NavSession$start$2((NavSession) this));
        MapLibreMap mapLibreMap = this.map;
        MapLibreMap.OnCameraMoveListener onCameraMoveListener = this.cameraListener;
        mapLibreMap.removeOnCameraMoveListener(onCameraMoveListener);
        mapLibreMap.addOnCameraMoveListener(onCameraMoveListener);
        MapLibreMap mapLibreMap2 = this.map;
        MapLibreMap.OnCameraIdleListener onCameraIdleListener = this.cameraIdleListener;
        mapLibreMap2.removeOnCameraIdleListener(onCameraIdleListener);
        mapLibreMap2.addOnCameraIdleListener(onCameraIdleListener);
        installGesture101();
        navArrowInstall101();
        navFrameStart101();
        nav053Start();
    }

    public final void stop() {
        try {
            NavSessionSource navSession = this;
            this.map.removeOnCameraMoveListener(this.cameraListener);
            this.map.removeOnCameraIdleListener(this.cameraIdleListener);
            removeGesture101();
        } catch (Throwable th) {
        }
        this.running = false;
        this.route = null;
        this.fallbackTarget = null;
        this.stations = CollectionsKt.emptyList();
        Style style = this.style;
        if (style != null) {
            NavLayers.INSTANCE.clear(style);
        }
        this.overlay.show(false);
        liteMap(false);
        navFrameStop101();
        navArrowHide101();
        nav053Stop();
        resetNav101();
        setTripVisible101(true);
    }

    private final void liteMap(boolean on) {
        String id;
        Style style = this.style;
        if (style == null) {
            return;
        }
        if (on) {
            this.liteLayers.clear();
            try {
                NavSessionSource navSession = this;
                for (Layer layer : style.getLayers()) {
                    if ((layer instanceof SymbolLayer) && (id = ((SymbolLayer) layer).getId()) != null) {
                        Intrinsics.checkNotNull(id);
                        if (this.LITE_LABELS.containsMatchIn(id)) {
                            PropertyValue<String> visibility = ((SymbolLayer) layer).getVisibility();
                            if (!Intrinsics.areEqual(visibility != null ? visibility.value : null, "none")) {
                                layer.setProperties(PropertyFactory.visibility("none"));
                                this.liteLayers.add(id);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
            }
            Log.i("RiderNavMap", "nav-lite on hidden=" + this.liteLayers.size());
            return;
        }
        if (this.liteLayers.isEmpty()) {
            return;
        }
        try {
            NavSessionSource navSession2 = this;
            Iterator<String> it = this.liteLayers.iterator();
            while (it.hasNext()) {
                Layer layer2 = style.getLayer(it.next());
                if (layer2 != null) {
                    layer2.setProperties(PropertyFactory.visibility("visible"));
                }
            }
        } catch (Throwable th2) {
        }
        Log.i("RiderNavMap", "nav-lite off restored=" + this.liteLayers.size());
        this.liteLayers.clear();
    }

    /* onFix: ذيلها أُعيد بناؤه من smali (jadx فشل فيه) */
    public final void onFix(double lat, double lng, double accuracy, double speedMps, Double heading, long millis) {
        String str;
        double d;
        NavSessionSource navSession;
        String str2;
        double d2;
        double d3;
        BrouterRoute brouterRoute;
        String str3;
        this.lastFixAt = millis;
        this.lastAccuracy = accuracy;
        this.rawLat101 = lat;
        this.rawLng101 = lng;
        this.rawSet101 = true;
        NavDestination navDestination = this.fallbackTarget;
        BrouterRoute brouterRoute2 = this.route;
        if (brouterRoute2 == null && navDestination != null) {
            fallbackFix(navDestination, lat, lng, accuracy, speedMps, heading, millis);
            return;
        }
        if (brouterRoute2 != null && this.running) {
            if (Double.isInfinite(lat) || Double.isNaN(lat) || Double.isInfinite(lng) || Double.isNaN(lng)) {
                return;
            }
            this.lastFixAt = millis;
            this.lastAccuracy = accuracy;
            this.progressMessage = null;
            if (!Double.isNaN(accuracy) && !Double.isInfinite(accuracy) && accuracy <= 50.0d) {
                long currentTimeMillis = System.currentTimeMillis() - millis;
                if (currentTimeMillis >= 0 && currentTimeMillis <= 5000) {
                    RouteProjector routeProjector = RouteProjector.INSTANCE;
                    int segmentIndexAt = brouterRoute2.segmentIndexAt(this.lastMeters) - 3;
                    if (segmentIndexAt < 0) {
                        segmentIndexAt = 0;
                    }
                    RouteProjector.Fix project$default = RouteProjector.project$default(routeProjector, lat, lng, brouterRoute2, segmentIndexAt, 120, 0, null);
                    double routeMeters = project$default != null ? project$default.getRouteMeters() : 0.0d;
                    this.arrLow101 = 0;
                    if (project$default != null) {
                        routeMeters = navJump101(routeMeters, accuracy, speedMps, millis);
                        this.far101 = project$default.getOffRouteMeters() > RouteProjector.INSTANCE.corridorMeters(accuracy);
                    } else {
                        this.far101 = false;
                    }
                    this.fs101 = routeMeters;
                    this.ft101 = SystemClock.uptimeMillis();
                    if (!this.sdpSet101) {
                        this.sdp101 = routeMeters;
                        this.sdpSet101 = true;
                    }
                    if (project$default != null) {
                        double remainingMeters = brouterRoute2.remainingMeters(routeMeters);
                        Nav053.updateSheetEta(remainingMeters);
                        double d4 = routeMeters;
                        boolean update = this.offRouteGate.update(project$default.getOffRouteMeters(), accuracy, remainingMeters, Double.valueOf(speedMps), millis);
                        int i = this.offRouteFixes + 1;
                        this.offRouteFixes = i;
                        if (i % 5 == 1 || offCountChanged()) {
                            int offCount = this.offRouteGate.offCount();
                            int roundToInt = MathKt.roundToInt(project$default.getOffRouteMeters());
                            int roundToInt2 = MathKt.roundToInt(RouteProjector.INSTANCE.corridorMeters(accuracy));
                            int roundToInt3 = MathKt.roundToInt(remainingMeters);
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String format = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(speedMps)}, 1));
                            str2 = "format(...)";
                            Intrinsics.checkNotNullExpressionValue(format, str2);
                            brouterRoute = brouterRoute2;
                            str3 = " speed=";
                            Log.i("NavSession", "nav-offroute check off=" + offCount + " offset=" + roundToInt + " corridor=" + roundToInt2 + " remaining=" + roundToInt3 + str3 + format + " moving=" + (speedMps >= 1.5d) + " reroute=" + update);
                        } else {
                            brouterRoute = brouterRoute2;
                            str2 = "format(...)";
                            str3 = " speed=";
                        }
                        if (update) {
                            int roundToInt4 = MathKt.roundToInt(project$default.getOffRouteMeters());
                            int roundToInt5 = MathKt.roundToInt(RouteProjector.INSTANCE.corridorMeters(accuracy));
                            int roundToInt6 = MathKt.roundToInt(remainingMeters);
                            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                            str = "%.1f";
                            String format2 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{Double.valueOf(speedMps)}, 1));
                            Intrinsics.checkNotNullExpressionValue(format2, str2);
                            Log.i("NavSession", "nav-offroute reroute off=" + roundToInt4 + " corridor=" + roundToInt5 + " remaining=" + roundToInt6 + str3 + format2);
                            navSession = this;
                            d = speedMps;
                            navSession.vibrateMillis(120L, "nav-offroute-vibrate");
                            Function1 function1 = navSession.onReroute;
                            if (function1 != null) {
                                function1.invoke("deviation drift=" + MathKt.roundToInt(project$default.getOffRouteMeters()) + "m");
                            }
                        } else {
                            navSession = this;
                            d = speedMps;
                            str = "%.1f";
                        }
                        brouterRoute2 = brouterRoute;
                        d2 = d4;
                    } else {
                        str = "%.1f";
                        d = speedMps;
                        navSession = this;
                        str2 = "format(...)";
                        d2 = routeMeters;
                    }
                    int stepIndexAt = brouterRoute2.stepIndexAt(d2);
                    double distanceToNextStep = brouterRoute2.distanceToNextStep(d2);
                    navSession.smoothSpeedMps = (((float) d) * 0.6f) + (((float) navSession.smoothSpeedMps) * 0.4f);
                    navSession.dm101 = distanceToNextStep;
                    double d5 = d2;
                    if (speedMps >= 1.0d) {
                        if (!navSession.far101 && project$default != null) {
                            LatLng pointAt = RouteWindow.INSTANCE.pointAt(brouterRoute2, d5);
                            double lat2 = pointAt.getLat();
                            double lng2 = pointAt.getLng();
                            LatLng pointAt2 = RouteWindow.INSTANCE.pointAt(brouterRoute2, d5 + 25.0d);
                            navSession.tg101 = NavCamera.INSTANCE.bearing(lat2, lng2, pointAt2.getLat(), pointAt2.getLng());
                        } else if (heading != null) {
                            navSession.tg101 = heading.doubleValue();
                        }
                    }
                    if (!navSession.posSet101) {
                        navSession.bearing = navSession.tg101;
                    }
                    navSession.lastMeters = d5;
                    navSession.lastLat = project$default != null ? project$default.getLat() : lat;
                    navSession.lastLng = project$default != null ? project$default.getLng() : lng;
                    if (Nav053.navOverview101) {
                        drawLegFull101();
                    } else {
                        Style style = navSession.style;
                        if (style != null) {
                            List<LatLng> ahead$default = RouteWindow.ahead$default(RouteWindow.INSTANCE, brouterRoute2, d5, 0.0d, 4, null);
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(ahead$default, 10));
                            for (LatLng latLng : ahead$default) {
                                arrayList.add(new org.maplibre.android.geometry.LatLng(latLng.getLat(), latLng.getLng()));
                            }
                            NavLayers.INSTANCE.updateLeg(style, arrayList);
                        }
                    }
                    if (stepIndexAt != navSession.lastStepIndex) {
                        navSession.lastStepIndex = stepIndexAt;
                    }
                    push(Double.valueOf(navSession.headingUp ? navSession.bearing : 0.0d), Double.valueOf(d5), speedMps, heading);
                    return;
                }
            }
            navWeak101(lat, lng, accuracy, speedMps, millis);
        }
    }

    public final void recenter() {
        double lat;
        double lng;
        BrouterRoute brouterRoute = this.route;
        if (brouterRoute == null) {
            NavDestination navDestination = this.fallbackTarget;
            if (navDestination == null) {
                return;
            }
            lat = this.lastLat;
            if (Double.isNaN(lat)) {
                lat = navDestination.getLat();
                lng = navDestination.getLng();
            } else {
                lng = this.lastLng;
            }
        } else {
            double d = this.lastLat;
            lat = (Double.isInfinite(d) || Double.isNaN(d)) ? ((LatLng) CollectionsKt.first(brouterRoute.getPoints())).getLat() : this.lastLat;
            double d2 = this.lastLng;
            lng = (Double.isInfinite(d2) || Double.isNaN(d2)) ? ((LatLng) CollectionsKt.first(brouterRoute.getPoints())).getLng() : this.lastLng;
        }
        if (Nav053.navOverview101 || Nav053.navPaused101) {
            try {
                CameraPosition cameraPosition = this.map.getCameraPosition();
                if (cameraPosition != null) {
                    double d3 = cameraPosition.zoom;
                    if (d3 > 0.0d) {
                        this.zoom = d3;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        this.follow = true;
        cancelPause101();
        Nav053.navPaused101 = false;
        Nav053.navOverview101 = false;
        Nav053.followActive = true;
        CameraPosition build = new CameraPosition.Builder().target(new org.maplibre.android.geometry.LatLng(lat, lng)).zoom(this.zoom).tilt(40.0d).bearing(this.headingUp ? this.bearing : 0.0d).build();
        try {
            NavSessionSource navSession = this;
            MapLibreMap mapLibreMap = this.map;
            CameraUpdate newCameraPosition = CameraUpdateFactory.newCameraPosition(build);
            int height = this.overlay.getHeight();
            int i = (int) (10.0f * this.overlay.getResources().getDisplayMetrics().density);
            int sheetBottom101 = sheetBottom101(height, i);
            if (sheetBottom101 <= 0) {
                sheetBottom101 = ((int) (height * 0.24f)) + i;
            }
            mapLibreMap.setPadding(0, (int) (height * 0.4f), 0, sheetBottom101);
            mapLibreMap.moveCamera(newCameraPosition);
        } catch (Throwable th) {
        }
        push$default((NavSession) this, null, null, 0.0d, null, 14, null);
    }

    public final void toggleMute() {
        setMuted(!this.muted);
        Log.i("NavSession", "nav-mute muted=" + this.muted);
        push$default((NavSession) this, null, null, 0.0d, null, 14, null);
    }

    public final void setFollow(boolean on) {
        Style style;
        Nav053.log("ov81 setFollow enter");
        if (!on && ((this.route == null && this.fallbackTarget == null) || Double.isNaN(this.lastLat))) {
            Nav053.log("ov81 setFollow early no-route-or-lastLat-nan");
            return;
        }
        cancelPause101();
        boolean z = this.follow;
        if (on && z == on) {
            push$default((NavSession) this, null, null, 0.0d, null, 14, null);
            return;
        }
        if (on) {
            this.follow = on;
            double d = this.lastMeters;
            BrouterRoute brouterRoute = this.route;
            if (brouterRoute != null && (style = this.style) != null) {
                NavLayers navLayers = NavLayers.INSTANCE;
                List<LatLng> ahead$default = RouteWindow.ahead$default(RouteWindow.INSTANCE, brouterRoute, d, 0.0d, 4, null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(ahead$default, 10));
                for (LatLng latLng : ahead$default) {
                    arrayList.add(new org.maplibre.android.geometry.LatLng(latLng.getLat(), latLng.getLng()));
                }
                navLayers.updateLeg(style, arrayList);
            }
            setTripVisible101(false);
            recenter();
        } else {
            overview();
        }
        push$default((NavSession) this, null, null, 0.0d, null, 14, null);
        boolean z2 = this.follow;
        String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(this.bearing)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        double d2 = this.follow ? 40.0d : 0.0d;
        String format2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(this.zoom)}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        double d3 = this.lastMeters;
        int i = (int) d3;
        BrouterRoute brouterRoute2 = this.route;
        Log.i("RiderNav", "nav-camera-mode follow=" + z2 + " bearing=" + format + " tilt=" + d2 + " zoom=" + format2 + " at=" + i + " step=" + (brouterRoute2 != null ? brouterRoute2.stepIndexAt(d3) : -1));
    }

    private final void drawRoute(BrouterRoute route) {
        Style style = this.style;
        if (style == null) {
            return;
        }
        NavLayers navLayers = NavLayers.INSTANCE;
        List<LatLng> points = route.getPoints();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, 10));
        for (LatLng latLng : points) {
            arrayList.add(new org.maplibre.android.geometry.LatLng(latLng.getLat(), latLng.getLng()));
        }
        navLayers.updateLeg(style, arrayList);
        List<NavStation> list = this.stations;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (NavStation navStation : list) {
            arrayList2.add(new org.maplibre.android.geometry.LatLng(navStation.getLat(), navStation.getLng()));
        }
        NavLayers.INSTANCE.updateTrip(style, arrayList2);
    }

    private final void quarterMaybe(NavVoicePlayer player, double remaining, double toNextManeuver, double speedMps) {
        int min;
        ProgressPhrase.Phrase format;
        if (this.muted || this.arrived || !this.running || this.legMeters <= 0.0d || toNextManeuver <= 520.0d || remaining <= 35.0d || player.isSpeaking() || (min = Math.min(3, (int) Math.floor((1.0d - (remaining / this.legMeters)) * 4.0d))) <= 0 || min <= this.quarterSpoken || (format = ProgressPhrase.INSTANCE.format(remaining)) == null) {
            return;
        }
        this.quarterSpoken = min;
        NavVoicePlayer.say$default(player, format.getKeys(), false, 2, (Object) null);
        String joinToString$default = CollectionsKt.joinToString$default(format.getKeys(), "+", null, null, 0, null, null, 62, null);
        int roundToInt = MathKt.roundToInt(remaining);
        int roundToInt2 = MathKt.roundToInt(toNextManeuver);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format2 = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(speedMps)}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        Log.i("RiderNavVoice", "nav-voice key=" + joinToString$default + " reason=quarter q=" + min + " rd=" + roundToInt + " dm=" + roundToInt2 + " speed=" + format2 + " muted=" + this.muted);
    }

    private final void speakIfDue(BrouterRoute route, double at, int stepIndex, double speedMps) {
        RouteStep routeStep;
        int i;
        int i2;
        NavVoicePlayer navVoicePlayer = this.voice;
        if (navVoicePlayer == null || (routeStep = (RouteStep) CollectionsKt.getOrNull(route.getSteps(), stepIndex)) == null) {
            return;
        }
        double distanceToNextStep = route.distanceToNextStep(at);
        VoiceRules voiceRules = VoiceRules.INSTANCE;
        int i3 = (int) distanceToNextStep;
        List maneuverPrompt = VoiceCatalog.INSTANCE.maneuverPrompt(routeStep.getManeuver(), i3, true);
        VoiceDurations voiceDurations = VoiceDurations.INSTANCE;
        Context context = this.overlay.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        double phraseSeconds = voiceDurations.phraseSeconds(context, maneuverPrompt);
        int level = voiceRules.level(distanceToNextStep, speedMps, phraseSeconds);
        Integer num = this.spokenLevel.get(Integer.valueOf(stepIndex));
        if (num == null) {
            num = 0;
        }
        int intValue = num.intValue();
        if (System.currentTimeMillis() < this.quietUntil) {
            return;
        }
        if (voiceRules.speakable(level, intValue, this.arrived, this.offRouteGate.isOff(), this.lastFixAt == 0 ? Long.MAX_VALUE : System.currentTimeMillis() - this.lastFixAt, speedMps)) {
            if (level == 2) {
                i2 = level;
                i = i3;
                if (!VoiceRules.earlyBandAllowed$default(voiceRules, distanceToNextStep, speedMps, 0.0d, 4, null)) {
                    return;
                }
            } else {
                i = i3;
                i2 = level;
            }
            List maneuverPrompt2 = VoiceCatalog.INSTANCE.maneuverPrompt(routeStep.getManeuver(), i, i2 != 3);
            if (maneuverPrompt2.isEmpty()) {
                return;
            }
            this.spokenLevel.put(Integer.valueOf(stepIndex), Integer.valueOf(i2));
            NavVoicePlayer.say$default(navVoicePlayer, maneuverPrompt2, false, 2, (Object) null);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(phraseSeconds)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            Log.i("RiderNavVoice", "nav-voice level=" + i2 + " step=" + stepIndex + " at=" + ((int) at) + " distance=" + i + " clip_s=" + format + " clips=" + CollectionsKt.joinToString$default(maneuverPrompt2, "+", null, null, 0, null, null, 62, null));
        }
    }

    private final void vibrateMillis(long ms, String tag) {
        try {
            Object systemService = this.overlay.getContext().getSystemService("vibrator");
            Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
            if (vibrator != null && vibrator.hasVibrator()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    vibrator.vibrate(VibrationEffect.createOneShot(ms, -1));
                } else {
                    vibrator.vibrate(ms);
                }
                Log.i("NavSession", tag + " ms=" + ms);
                return;
            }
            Log.i("NavSession", tag + " skipped=no-vibrator");
        } catch (Exception e) {
            Log.i("NavSession", tag + " failed=" + e.getClass().getSimpleName());
        }
    }

    private final void vibrateArrival() {
        try {
            Object systemService = this.overlay.getContext().getSystemService("vibrator");
            Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
            if (vibrator != null && vibrator.hasVibrator()) {
                long[] jArr = {0, 200, 100, 200};
                if (Build.VERSION.SDK_INT >= 26) {
                    vibrator.vibrate(VibrationEffect.createWaveform(jArr, -1));
                } else {
                    vibrator.vibrate(jArr, -1);
                }
                Log.i("NavSession", "nav-arrive-vibrate pattern=200,100,200");
                return;
            }
            Log.i("NavSession", "nav-arrive-vibrate skipped=no-vibrator");
        } catch (Exception e) {
            Log.i("NavSession", "nav-arrive-vibrate failed=" + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    private final void fallbackFix(NavDestination target, double lat, double lng, double accuracy, double speedMps, Double heading, long millis) {
        NavVoicePlayer navVoicePlayer;
        if (!this.running || Double.isInfinite(lat) || Double.isNaN(lat) || Double.isInfinite(lng) || Double.isNaN(lng)) {
            return;
        }
        if (!Double.isNaN(accuracy) && accuracy <= 50.0d) {
            long currentTimeMillis = System.currentTimeMillis() - millis;
            if (currentTimeMillis >= 0 && currentTimeMillis <= 5000) {
                this.arrLow101 = 0;
                this.far101 = true;
                this.lastFixAt = millis;
                this.lastAccuracy = accuracy;
                double roadMetersByPin = SpeedModel.roadMetersByPin(target.getLat(), target.getLng());
                double bearingTo = bearingTo(lat, lng, target.getLat(), target.getLng());
                double limit = ArrivalRule.INSTANCE.limit(speedMps);
                if (!this.fallbackArrived && roadMetersByPin <= limit) {
                    this.fallbackArrived = true;
                    this.arrived = true;
                    Log.i("RiderNav", "nav-fallback arrived distance=" + MathKt.roundToInt(roadMetersByPin) + " limit=" + MathKt.roundToInt(limit));
                    vibrateArrival();
                    if (!this.muted && (navVoicePlayer = this.voice) != null) {
                        NavVoicePlayer.say$default(navVoicePlayer, new String[]{"arrived"}, false, 2, (Object) null);
                        Log.i("RiderNavVoice", "nav-voice key=arrived reason=arrival-fallback muted=false");
                    }
                }
                this.dm101 = roadMetersByPin;
                this.tg101 = bearingTo;
                if (!this.posSet101) {
                    this.bearing = bearingTo;
                }
                String str = accuracy > 70.0d ? "إشارة الـ GPS ضعيفة" : null;
                String valueOf = String.valueOf(Math.round(3.6d * speedMps));
                boolean z = this.muted;
                boolean z2 = this.follow;
                boolean z3 = this.fallbackArrived;
                String str2 = this.customer;
                List<NavStation> list = this.stations;
                boolean z4 = this.headingUp;
                this.overlay.update(new NavState(false, true, roadMetersByPin, null, null, 0.0d, str, null, null, null, valueOf, z, z2, z3, str2, list, lat, lng, heading, z4, z4 ? bearingTo : 0.0d, 440, null));
                int i = this.cameraFixes + 1;
                this.cameraFixes = i;
                if (i % 20 == 0) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String format = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(bearingTo)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String format2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(this.zoom)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                    Log.i("RiderNav", "nav-camera pitch=40.0 bearing=" + format + " zoom=" + format2 + " fallback=true distance=" + MathKt.roundToInt(roadMetersByPin));
                    return;
                }
                return;
            }
        }
        navWeak101(lat, lng, accuracy, speedMps, millis);
    }

    private final double haversine(double lat1, double lng1, double lat2, double lng2) {
        double radians = Math.toRadians(lat2 - lat1);
        double radians2 = Math.toRadians(lng2 - lng1);
        double d = 2;
        double d2 = radians / d;
        double d3 = radians2 / d;
        return d * 6371000.0d * Math.asin(Math.min(1.0d, Math.sqrt((Math.sin(d2) * Math.sin(d2)) + (Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) * Math.sin(d3) * Math.sin(d3)))));
    }

    private final double bearingTo(double lat1, double lng1, double lat2, double lng2) {
        double radians = Math.toRadians(lng2 - lng1);
        return (Math.toDegrees(Math.atan2(Math.sin(radians) * Math.cos(Math.toRadians(lat2)), (Math.cos(Math.toRadians(lat1)) * Math.sin(Math.toRadians(lat2))) - ((Math.sin(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))) * Math.cos(radians)))) + 360.0d) % 360.0d;
    }

    private final boolean offCountChanged() {
        int offCount = this.offRouteGate.offCount();
        if (offCount == this.lastOffCount) {
            return false;
        }
        this.lastOffCount = offCount;
        return true;
    }

    static /* synthetic */ void push$default(NavSession navSession, Double d, Double d2, double d3, Double d4, int i, Object obj) {
        Double d5 = (i & 2) != 0 ? null : d2;
        if ((i & 4) != 0) {
            d3 = ((NavSessionSource) navSession).lastSpeedMps;
        }
        ((NavSessionSource) navSession).push(d, d5, d3, (i & 8) != 0 ? null : d4);
    }

    private final void push(Double mapBearing, Double meters, double speedMps, Double heading) {
        int i;
        String str;
        int i2;
        TurnSide turnSide;
        double startMeters;
        String str2;
        List arrayList;
        String r38;
        Object m120constructorimpl;
        Maneuver maneuver;
        Maneuver maneuver2;
        Maneuver maneuver3;
        Maneuver maneuver4;
        ManeuverType type;
        NavVoicePlayer navVoicePlayer;
        long uptimeMillis = SystemClock.uptimeMillis();
        this.lastSpeedMps = speedMps;
        BrouterRoute brouterRoute = this.route;
        if (brouterRoute == null) {
            return;
        }
        double doubleValue = meters != null ? meters.doubleValue() : this.lastMeters;
        int stepIndexAt = brouterRoute.stepIndexAt(doubleValue);
        RouteStep routeStep = (RouteStep) CollectionsKt.getOrNull(brouterRoute.getSteps(), stepIndexAt);
        int i3 = stepIndexAt + 1;
        RouteStep routeStep2 = (RouteStep) CollectionsKt.getOrNull(brouterRoute.getSteps(), i3);
        double remainingMeters = brouterRoute.remainingMeters(doubleValue);
        SpeedModel.setRoadRemaining(remainingMeters);
        double effSec = SpeedModel.effSec(remainingMeters);
        double limit = ArrivalRule.INSTANCE.limit(speedMps);
        boolean justArrived = ArrivalRule.INSTANCE.justArrived(remainingMeters, speedMps, this.arrived);
        if (this.far101) {
            justArrived = false;
        }
        this.arrived = this.arrived || justArrived;
        if (justArrived) {
            int roundToInt = MathKt.roundToInt(limit);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(speedMps)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            Log.i("NavSession", "nav-arrive threshold=" + roundToInt + " speed=" + format + " remaining=" + MathKt.roundToInt(remainingMeters));
            vibrateArrival();
            boolean z = (this.muted || this.voice == null) ? false : true;
            if (!z || (navVoicePlayer = this.voice) == null) {
                i = i3;
            } else {
                i = i3;
                NavVoicePlayer.say$default(navVoicePlayer, new String[]{"arrived"}, false, 2, (Object) null);
            }
            Log.i("NavSession", "nav-arrive-voice played=" + z + " muted=" + this.muted);
        } else {
            i = i3;
        }
        NavVoicePlayer navVoicePlayer2 = this.voice;
        if (navVoicePlayer2 != null) {
            if (!this.announcedStart) {
                this.announcedStart = true;
                NavVoicePlayer.say$default(navVoicePlayer2, new String[]{"start_nav"}, false, 2, (Object) null);
                Log.i("RiderNavVoice", "nav-voice announce=start clip=start_nav");
            }
            if (!this.announcedKilometre && remainingMeters <= 1000.0d) {
                this.announcedKilometre = true;
                NavVoicePlayer.say$default(navVoicePlayer2, new String[]{"arrive_soon"}, false, 2, (Object) null);
                Log.i("RiderNavVoice", "nav-voice key=arrive_soon reason=kilometre muted=" + this.muted + " remaining=" + MathKt.roundToInt(remainingMeters));
            }
            turnSide = null;
            str = "NavSession";
            i2 = i;
            quarterMaybe(navVoicePlayer2, remainingMeters, brouterRoute.distanceToNextStep(doubleValue), speedMps);
        } else {
            str = "NavSession";
            i2 = i;
            turnSide = null;
        }
        speakIfDue(brouterRoute, doubleValue, stepIndexAt, speedMps);
        boolean areEqual = Intrinsics.areEqual((routeStep == null || (maneuver4 = routeStep.getManeuver()) == null || (type = maneuver4.getType()) == null) ? turnSide : type.name(), "DEPART");
        int i4 = (!areEqual || routeStep2 == null) ? stepIndexAt : i2;
        RouteStep routeStep3 = i4 == stepIndexAt ? routeStep : (RouteStep) CollectionsKt.getOrNull(brouterRoute.getSteps(), i4);
        RouteStep routeStep4 = (RouteStep) CollectionsKt.getOrNull(brouterRoute.getSteps(), i4 + 1);
        if (i4 == stepIndexAt) {
            startMeters = brouterRoute.distanceToNextStep(doubleValue);
        } else {
            startMeters = (routeStep3 != null ? routeStep3.getStartMeters() : 0.0d) - doubleValue;
        }
        double d = startMeters;
        String str3 = " at=";
        if (areEqual) {
            Log.i("RiderNav", "nav-banner skip=depart shown=" + ((routeStep3 == null || (maneuver3 = routeStep3.getManeuver()) == null) ? turnSide : maneuver3.getType()) + " at=" + ((int) doubleValue));
        }
        String str4 = this.customer;
        RouteStepView of = routeStep3 != null ? RouteStepView.Companion.of(routeStep3) : null;
        RouteStepView of2 = routeStep4 != null ? RouteStepView.Companion.of(routeStep4) : null;
        double startMeters2 = routeStep4 != null ? routeStep4.getStartMeters() - doubleValue : Double.NaN;
        if (this.arrived) {
            arrayList = CollectionsKt.emptyList();
            str2 = " at=";
        } else {
            double d2 = effSec;
            List<BrouterRoute> list = this.alternatives;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BrouterRoute brouterRoute2 = (BrouterRoute) it.next();
                arrayList2.add(RouteAlternatives.INSTANCE.label(RouteAlternatives.INSTANCE.minutesDelta(brouterRoute2, d2), NavFormat.INSTANCE.distance(brouterRoute2.getTotalMeters())));
                it = it;
                str3 = str3;
                d2 = d2;
            }
            str2 = str3;
            arrayList = arrayList2;
        }
        if (this.arrived || routeStep4 == null || routeStep4.getStartMeters() - doubleValue > 300.0d || d >= 400.0d) {
            r38 = null;
        } else {
            String instructionWithRoad = NavFormat.INSTANCE.instructionWithRoad(RouteStepView.Companion.of(routeStep4));
            String[] strArr = new String[2];
            strArr[0] = " إلى ";
            strArr[1] = " على ";
            r38 = "ثم " + CollectionsKt.first(StringsKt.split$default((CharSequence) instructionWithRoad, strArr, false, 0, 6, (Object) null));
        }
        String eta = NavFormat.INSTANCE.eta(effSec, remainingMeters, "");
        String speed = NavFormat.INSTANCE.speed(speedMps);
        String statusText = statusText(System.currentTimeMillis());
        boolean z2 = this.muted;
        boolean z3 = this.follow;
        boolean z4 = this.arrived;
        List<NavStation> list2 = this.stations;
        LatLng latLng = (LatLng) CollectionsKt.getOrNull(brouterRoute.getPoints(), brouterRoute.segmentIndexAt(doubleValue));
        double lat = latLng != null ? latLng.getLat() : Double.NaN;
        LatLng latLng2 = (LatLng) CollectionsKt.getOrNull(brouterRoute.getPoints(), brouterRoute.segmentIndexAt(doubleValue));
        double lng = latLng2 != null ? latLng2.getLng() : Double.NaN;
        double d3 = this.lastLat;
        if (!Double.isNaN(d3)) {
            lat = d3;
            lng = this.lastLng;
        }
        NavState navState = new NavState(true, false, d, of, of2, startMeters2, statusText, r38, arrayList, eta, speed, z2, z3, z4, str4, list2, lat, lng, heading, this.headingUp, mapBearing != null ? mapBearing.doubleValue() : 0.0d, 2, null);
        this.overlay.update(navState);
        this.lastState = navState;
        Nav053.updateSheetEta(remainingMeters);
        Log.i(str, "nav-banner i=" + stepIndexAt + " type=" + ((routeStep == null || (maneuver2 = routeStep.getManeuver()) == null) ? turnSide : maneuver2.getType()) + " side=" + ((routeStep == null || (maneuver = routeStep.getManeuver()) == null) ? turnSide : maneuver.getSide()) + str2 + MathKt.roundToInt(doubleValue) + " distance=" + NavFormat.INSTANCE.distance(brouterRoute.distanceToNextStep(doubleValue)) + " text=" + (routeStep != null ? NavFormat.INSTANCE.instructionWithRoad(RouteStepView.Companion.of(routeStep)) : turnSide));
        if (!this.stations.isEmpty()) {
            NavStation navStation = (NavStation) CollectionsKt.first((List) this.stations);
            try {
                m120constructorimpl = this.map.getProjection().toScreenLocation(new org.maplibre.android.geometry.LatLng(navStation.getLat(), navStation.getLng()));
            } catch (Throwable th) {
                m120constructorimpl = turnSide;
            }
            Object obj = m120constructorimpl;
            PointF pointF = (PointF) obj;
            boolean z5 = (pointF == null || pointF.x < 0.0f || pointF.y < 0.0f || pointF.x > ((float) this.overlay.getWidth()) || pointF.y > ((float) this.overlay.getHeight())) ? true : false;
            Log.i(str, "nav-pin lat=" + navStation.getLat() + " lng=" + navStation.getLng() + " screen=" + (pointF != null ? Float.valueOf(pointF.x) : turnSide) + "," + (pointF != null ? Float.valueOf(pointF.y) : turnSide) + " view=" + this.overlay.getWidth() + "x" + this.overlay.getHeight() + " offscreen=" + z5);
        }
        nav053RefreshStreet();
        nav053Snapshot();
        long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
        if (uptimeMillis2 > 500) {
            Log.w("RiderNav", "nav-push-slow ms=" + uptimeMillis2);
        }
    }

    public static void $r8$lambda$vNkMyZl9UHiKyft7M7Q51u7gJMU(NavSession navSession) {
        cameraListener$lambda$1(navSession);
    }

    public static void $r8$lambda$S7Ruw6m8bwKtIycCGsAfozkgUNo(NavSession navSession) {
        cameraIdleListener$lambda$2(navSession);
    }

    public static final MapLibreMap access$getMap$p(NavSession navSession) {
        return ((NavSessionSource) navSession).map;
    }
}
