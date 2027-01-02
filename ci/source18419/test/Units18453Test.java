import dev.togo.rider.source18419.ExpandableSurfaceCompanionSource;
import dev.togo.rider.source18419.ExpandableSurfaceSource;
import dev.togo.rider.source18419.FlowRowSource;
import dev.togo.rider.source18419.MapInstallerCompanionSource;
import dev.togo.rider.source18419.MapInstallerSource;
import dev.togo.rider.source18419.MapPendingViewSource;
import dev.togo.rider.source18419.SheetDragSource;
import dev.togo.rider.source18419.StartupSplashViewCompanionSource;
import dev.togo.rider.source18419.StartupSplashViewSource;
import dev.togo.rider.source18419.StatusStripSource;
import dev.togo.rider.source18419.SurfaceDrawableSource;
import dev.togo.rider.offlinemap.ExpandableSurface;
import dev.togo.rider.offlinemap.FlowRow;
import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.offlinemap.MapPendingView;
import dev.togo.rider.offlinemap.SheetDrag;
import dev.togo.rider.offlinemap.StartupSplashView;
import dev.togo.rider.offlinemap.SurfaceDrawable;
import dev.togo.rider.offlinemap.nav.StatusStrip;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Modifier;

/** اختبار وحدات 18453: MapInstaller وExpandableSurface و
 * SurfaceDrawable وFlowRow وSheetDrag وStartupSplashView و
 * MapPendingView وStatusStrip. قيم ذهبية من smali؛ الـViews لا
 * تُنشأ هنا (android.jar stub) — توقيعاتها هنا وبوابة Revyl
 * للحي، وSheetDrag تُمرّن منطقيًا كاملة. */
public class Units18453Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات
        ok(MapInstaller.class.getSuperclass() == MapInstallerSource.class,
           "MapInstaller wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.MapInstaller.Companion")
                .getSuperclass() == MapInstallerCompanionSource.class,
           "MapInstaller Companion wrapper");
        ok(ExpandableSurface.class.getSuperclass()
                == ExpandableSurfaceSource.class, "Expandable wrapper");
        ok(Class.forName(
                "dev.togo.rider.offlinemap.ExpandableSurface.Companion")
                .getSuperclass() == ExpandableSurfaceCompanionSource.class,
           "Expandable Companion wrapper");
        ok(SurfaceDrawable.class.getSuperclass()
                == SurfaceDrawableSource.class, "SurfaceDrawable wrapper");
        ok(FlowRow.class.getSuperclass() == FlowRowSource.class,
           "FlowRow wrapper");
        ok(SheetDrag.class.getSuperclass() == SheetDragSource.class,
           "SheetDrag wrapper");
        ok(StartupSplashView.class.getSuperclass()
                == StartupSplashViewSource.class, "Startup wrapper");
        ok(Class.forName(
                "dev.togo.rider.offlinemap.StartupSplashView.Companion")
                .getSuperclass() == StartupSplashViewCompanionSource.class,
           "Startup Companion wrapper");
        ok(MapPendingView.class.getSuperclass() == MapPendingViewSource.class,
           "MapPending wrapper");
        ok(StatusStrip.class.getSuperclass() == StatusStripSource.class,
           "StatusStrip wrapper");
        ok(ExpandableSurfaceSource.class.getSuperclass()
                == android.widget.FrameLayout.class, "Expandable FrameLayout");
        ok(SurfaceDrawableSource.class.getSuperclass()
                == android.graphics.drawable.Drawable.class,
           "SurfaceDrawable Drawable");
        ok(FlowRowSource.class.getSuperclass()
                == android.view.ViewGroup.class, "FlowRow ViewGroup");
        ok(StartupSplashViewSource.class.getSuperclass()
                == android.view.View.class, "Startup View");
        ok(MapPendingViewSource.class.getSuperclass()
                == android.view.View.class, "MapPending View");
        ok(StatusStripSource.class.getSuperclass()
                == android.view.View.class, "StatusStrip View");

        // SheetDrag منطق ذهبي
        ok(SheetDrag.INSTANCE != null
                && SheetDrag.INSTANCE.getClass() == SheetDrag.class,
           "SheetDrag INSTANCE");
        ok(SheetDrag.DURATION_MS == 550L, "SheetDrag duration");
        ok(SheetDrag.SLOP_PX == 6.0f && SheetDrag.VELOCITY_CLOSE == 0.3f
                && SheetDrag.VELOCITY_OPEN == -0.3f, "SheetDrag thresholds");
        ok(SheetDrag.CURVE_X1 == 0.22f && SheetDrag.CURVE_X2 == 0.36f
                && SheetDrag.CURVE_Y1 == 1.0f && SheetDrag.CURVE_Y2 == 1.0f,
           "SheetDrag curve");
        ok(SheetDrag.INSTANCE.settleOpen(-0.31f, 999f, 100),
           "settle fast up opens");
        ok(!SheetDrag.INSTANCE.settleOpen(0.31f, 0f, 100),
           "settle fast down closes");
        ok(SheetDrag.INSTANCE.settleOpen(0f, 49f, 100),
           "settle above half opens");
        ok(!SheetDrag.INSTANCE.settleOpen(0f, 50f, 100),
           "settle at half closes");
        ok(!SheetDrag.INSTANCE.settleOpen(0.3f, 60f, 100),
           "settle edge velocity below half closes");
        ok(SheetDrag.INSTANCE.clampY(10f, 5f, 100) == 15f, "clampY mid");
        ok(SheetDrag.INSTANCE.clampY(10f, -20f, 100) == 0f, "clampY low");
        ok(SheetDrag.INSTANCE.clampY(90f, 20f, 100) == 100f, "clampY high");
        eq(SheetDrag.INSTANCE.line(-0.5f, 12.9f, 100, true, "test"),
           "map-sheet snap=open source=test v=-0.50 y=12 offset=100",
           "line open");
        eq(SheetDrag.INSTANCE.line(0.123f, 0f, 7, false, "x"),
           "map-sheet snap=collapsed source=x v=0.12 y=0 offset=7",
           "line collapsed");

        // ثوابت ExpandableSurface وenumاها
        ok(ExpandableSurface.DURATION_MS == 400
                && ExpandableSurface.PANEL_DURATION_MS == 320
                && ExpandableSurface.HEADER_DP == 43
                && ExpandableSurface.RADIUS_DP == 48
                && ExpandableSurface.TOP_RADIUS_DP == 24
                && ExpandableSurface.PANEL_RADIUS_DP == 22
                && ExpandableSurface.PANEL_COLOR == -1
                && ExpandableSurface.SURFACE_COLOR == -15656921,
           "Expandable constants");
        ok(ExpandableSurface.CURVE_X1 == 0.22f
                && ExpandableSurface.CURVE_X2 == 0.36f
                && ExpandableSurface.CURVE_Y1 == 1.0f
                && ExpandableSurface.CURVE_Y2 == 1.0f, "Expandable curve");
        ok(ExpandableSurface.Style.values().length == 2
                && ExpandableSurface.Style.CARD.ordinal() == 0
                && ExpandableSurface.Style.PANEL.ordinal() == 1,
           "Style order");
        ok(ExpandableSurface.Style.CARD.getColor() == -15656921
                && ExpandableSurface.Style.CARD.getRadiusDp() == 48
                && ExpandableSurface.Style.CARD.getTopRadiusDp() == 24,
           "Style CARD values");
        ok(ExpandableSurface.Style.PANEL.getColor() == -1
                && ExpandableSurface.Style.PANEL.getRadiusDp() == 22
                && ExpandableSurface.Style.PANEL.getTopRadiusDp() == 22,
           "Style PANEL values");
        ok(ExpandableSurface.Motion.values().length == 2
                && ExpandableSurface.Motion.MORPH.ordinal() == 0
                && ExpandableSurface.Motion.SCALE.ordinal() == 1,
           "Motion order");
        ok(ExpandableSurface.Style.getEntries().size() == 2
                && ExpandableSurface.Motion.getEntries().size() == 2,
           "enum entries");
        ok(ExpandableSurface.Companion != null
                && ExpandableSurface.Companion.getClass()
                        == ExpandableSurface.Companion.class,
           "Expandable Companion instance");

        // MapInstaller ثوابت وتوقيعات
        ok(MapInstaller.MEGABYTE == 1048576L, "MEGABYTE");
        ok(MapInstaller.class.getConstructor(android.content.Context.class)
                != null, "MapInstaller ctor");
        ok(MapInstaller.class.getMethod("ensure",
                kotlin.jvm.functions.Function2.class).getReturnType()
                == boolean.class, "ensure signature");
        ok(MapInstaller.class.getMethod("refresh",
                kotlin.jvm.functions.Function1.class) != null,
           "refresh signature");
        ok(MapInstaller.class.getMethod("refresh$orig112",
                kotlin.jvm.functions.Function1.class) != null,
           "refresh$orig112 signature");
        ok(MapInstaller.class.getMethod("fetchManifest").getReturnType()
                == dev.togo.rider.offlinemap.MapPayload.Manifest.class,
           "fetchManifest signature");
        ok(MapInstaller.class.getMethod("ready").getReturnType()
                == boolean.class, "ready signature");
        ok(MapInstaller.class.getMethod("getArchive").getReturnType()
                == java.io.File.class, "getArchive signature");
        ok(MapInstaller.class.getMethod("manifestUrl").getReturnType()
                == String.class, "manifestUrl signature");
        ok(MapInstaller.class.getMethod("installedVersion").getReturnType()
                == String.class, "installedVersion signature");
        ok(Modifier.isStatic(MapInstaller.class.getMethod("refresh$default",
                MapInstaller.class, kotlin.jvm.functions.Function1.class,
                int.class, Object.class).getModifiers()),
           "refresh$default static");

        // توقيعات السطح والـViews
        ok(ExpandableSurface.class.getConstructor(
                android.content.Context.class,
                ExpandableSurface.Style.class) != null, "Expandable ctor");
        ok(ExpandableSurface.class.getMethod("open", int.class, int.class,
                int.class, int.class) != null, "open signature");
        ok(Modifier.isStatic(ExpandableSurface.class.getMethod(
                "setNotch$default", ExpandableSurface.class, int.class,
                int.class, int.class, int.class, int.class, int.class,
                Object.class).getModifiers()), "setNotch$default static");
        ok(Modifier.isStatic(ExpandableSurface.class.getMethod(
                "open$default", ExpandableSurface.class, int.class,
                int.class, int.class, int.class, int.class,
                Object.class).getModifiers()), "open$default static");
        ok(ExpandableSurface.class.getMethod("getContent").getReturnType()
                == android.widget.FrameLayout.class, "getContent signature");
        ok(ExpandableSurface.class.getMethod("getMotion").getReturnType()
                == ExpandableSurface.Motion.class, "getMotion signature");
        ok(SurfaceDrawable.class.getConstructor(int.class) != null,
           "SurfaceDrawable ctor");
        ok(SurfaceDrawable.class.getMethod("getOpacity").getReturnType()
                == int.class, "getOpacity signature");
        ok(FlowRow.class.getConstructor(android.content.Context.class)
                != null, "FlowRow ctor");
        ok(StartupSplashView.class.getConstructor(
                android.content.Context.class,
                android.graphics.Bitmap.class) != null, "Startup ctor");
        ok(StartupSplashView.class.getMethod("complete",
                kotlin.jvm.functions.Function0.class) != null,
           "complete signature");
        ok(StartupSplashView.class.getMethod("setRealProgress", int.class)
                != null, "setRealProgress signature");
        ok(StartupSplashView.class.getMethod("showError") != null,
           "showError signature");
        ok(MapPendingView.class.getConstructor(
                android.content.Context.class) != null, "MapPending ctor");
        ok(MapPendingView.class.getMethod("progress", int.class, long.class)
                != null, "progress signature");
        ok(MapPendingView.class.getMethod("fail") != null, "fail signature");
        ok(StatusStrip.class.getConstructor(android.content.Context.class)
                != null, "StatusStrip ctor");
        ok(StatusStrip.class.getMethod("getText").getReturnType()
                == String.class, "getText signature");
        ok(StatusStrip.class.getMethod("getWeakFix").getReturnType()
                == boolean.class, "getWeakFix signature");
        ok(StatusStrip.class.getMethod("setTf",
                android.graphics.Typeface.class) != null, "setTf signature");

        System.out.println("Units18453Test OK " + n + " checks");
    }
}
