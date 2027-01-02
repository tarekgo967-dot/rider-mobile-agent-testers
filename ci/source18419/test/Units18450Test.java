import dev.togo.rider.source18419.DestinationSheetSource;
import dev.togo.rider.source18419.FreshFixSource;
import dev.togo.rider.source18419.LocationDotSource;
import dev.togo.rider.source18419.LocationSourceCompanionSource;
import dev.togo.rider.source18419.LocationSourceSource;
import dev.togo.rider.source18419.NavBeaconSource;
import dev.togo.rider.source18419.ReturnFix108CbSource;
import dev.togo.rider.source18419.ReturnFix108Source;
import dev.togo.rider.offlinemap.DestinationSheet;
import dev.togo.rider.offlinemap.FreshFix;
import dev.togo.rider.offlinemap.LocationDot;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.NavBeacon;
import dev.togo.rider.offlinemap.ReturnFix108;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/** اختبار وحدات 18450: Location (LocationSource+Companion+FreshFix+
 * ReturnFix108+Cb+NavBeacon+Style+LocationDot) + DestinationSheet.
 * قيم ذهبية من smali؛ acceptFix/GPS الحي لا يثبت هنا (android.jar
 * stub) — بوابة Revyl بحدودها. */
public class Units18450Test {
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
        ok(LocationSource.class.getSuperclass() == LocationSourceSource.class, "LocationSource wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.LocationSource.Companion").getSuperclass() == LocationSourceCompanionSource.class, "Companion wrapper");
        ok(FreshFix.class.getSuperclass() == FreshFixSource.class, "FreshFix wrapper");
        ok(ReturnFix108.class.getSuperclass() == ReturnFix108Source.class, "ReturnFix108 wrapper");
        ok(ReturnFix108.Cb.class.getSuperclass() == ReturnFix108CbSource.class, "Cb wrapper");
        ok(NavBeacon.class.getSuperclass() == NavBeaconSource.class, "NavBeacon wrapper");
        ok(LocationDot.class.getSuperclass() == LocationDotSource.class, "LocationDot wrapper");
        ok(DestinationSheet.class.getSuperclass() == DestinationSheetSource.class, "DestinationSheet wrapper");
        ok(NavBeaconSource.class.getSuperclass() == android.view.View.class, "NavBeacon View");
        ok(LocationDotSource.class.getSuperclass() == android.view.View.class, "LocationDot View");
        ok(DestinationSheetSource.class.getSuperclass() == android.widget.FrameLayout.class, "DestinationSheet FrameLayout");
        ok(Function1.class.isAssignableFrom(FreshFix.class), "FreshFix Function1");
        ok(Function1.class.isAssignableFrom(ReturnFix108.Cb.class), "Cb Function1");
        ok(Modifier.isPublic(LocationSource.class.getDeclaredConstructor(android.content.Context.class).getModifiers()), "LocationSource public ctor");
        ok(Modifier.isPrivate(Class.forName("dev.togo.rider.offlinemap.LocationSource.Companion").getDeclaredConstructor().getModifiers()), "Companion private ctor");
        ok(Modifier.isPublic(FreshFix.class.getDeclaredConstructor().getModifiers()), "FreshFix public ctor");
        ok(Modifier.isPublic(ReturnFix108.class.getDeclaredConstructor().getModifiers()), "ReturnFix108 public ctor");
        ok(Modifier.isPublic(NavBeacon.class.getDeclaredConstructor(android.content.Context.class).getModifiers()), "NavBeacon public ctor");
        ok(Modifier.isPublic(LocationDot.class.getDeclaredConstructor(android.content.Context.class).getModifiers()), "LocationDot public ctor");
        ok(Modifier.isPublic(DestinationSheet.class.getDeclaredConstructor(android.content.Context.class).getModifiers()), "DestinationSheet public ctor");

        // ثوابت مكشوفة
        eq(LocationSource.TAG, "RiderLocation", "TAG");
        eq(LocationSourceSource.TAG, "RiderLocation", "TAG source");
        ok(LocationSource.MIN_DISTANCE_M == 1.0f, "MIN_DISTANCE_M");
        ok(LocationSource.MIN_TIME_MS == 1000L, "MIN_TIME_MS");
        ok(LocationSourceSource.MIN_DISTANCE_M == 1.0f
           && LocationSourceSource.MIN_TIME_MS == 1000L, "source constants");

        // توقيعات مكشوفة حرفية
        ok(LocationSource.class.getMethod("acceptFix", android.location.Location.class).getReturnType() == LocationSource.Fix.class, "acceptFix sig");
        ok(LocationSource.class.getMethod("getLastFix").getReturnType() == LocationSource.Fix.class, "getLastFix sig");
        ok(LocationSource.class.getMethod("hasPermission").getReturnType() == boolean.class, "hasPermission sig");
        ok(LocationSource.class.getMethod("isEnabled").getReturnType() == boolean.class, "isEnabled sig");
        ok(LocationSource.class.getMethod("lastKnown").getReturnType() == LocationSource.Fix.class, "lastKnown sig");
        ok(LocationSource.class.getMethod("requestOneShot", long.class, Function1.class) != null, "requestOneShot sig");
        ok(LocationSource.class.getMethod("start", Function1.class) != null, "start sig");
        ok(LocationSource.class.getMethod("stop") != null, "stop sig");
        ok(LocationSource.class.getMethod("requestOneShot$default", LocationSource.class, long.class, Function1.class, int.class, Object.class) != null, "requestOneShot$default sig");
        ok(LocationSource.class.getMethod("access$setLastFix$p", LocationSource.class, LocationSource.Fix.class) != null, "access$setLastFix$p sig");
        ok(LocationSource.class.getMethod("access$toFix", LocationSource.class, android.location.Location.class).getReturnType() == LocationSource.Fix.class, "access$toFix sig");
        ok(FreshFix.class.getMethod("await").getReturnType() == LocationSource.Fix.class, "FreshFix await sig");
        ok(ReturnFix108.class.getMethod("enrich108", android.content.Context.class, org.json.JSONObject.class, String.class, String.class, String.class).getReturnType() == boolean.class, "enrich108 sig");
        ok(NavBeacon.class.getMethod("getStyle").getReturnType() == NavBeacon.Style.class, "getStyle sig");
        ok(NavBeacon.class.getMethod("setStyle", NavBeacon.Style.class) != null, "setStyle sig");
        ok(NavBeacon.class.getMethod("setPoint", float.class, float.class) != null, "setPoint sig");
        ok(NavBeacon.class.getMethod("hide") != null
           && NavBeacon.class.getMethod("start") != null
           && NavBeacon.class.getMethod("stop") != null, "NavBeacon sigs");
        ok(LocationDot.class.getMethod("bindProjection", Function2.class) != null, "bindProjection sig");
        ok(LocationDot.class.getMethod("hasFix").getReturnType() == boolean.class, "hasFix sig");
        ok(LocationDot.class.getMethod("setFix", double.class, double.class) != null, "setFix sig");
        ok(LocationDot.class.getMethod("setNavHidden", boolean.class) != null, "setNavHidden sig");
        ok(DestinationSheet.class.getMethod("dismiss") != null
           && DestinationSheet.class.getMethod("show") != null, "sheet show/dismiss sigs");
        ok(DestinationSheet.class.getMethod("isSheetOpen").getReturnType() == boolean.class, "isSheetOpen sig");
        ok(DestinationSheet.class.getMethod("sheetContains", float.class, float.class).getReturnType() == boolean.class, "sheetContains sig");
        ok(DestinationSheet.class.getMethod("getOnGo").getReturnType() == Function4.class, "getOnGo sig");
        ok(DestinationSheet.class.getMethod("setOnGo", Function4.class) != null, "setOnGo sig");
        ok(DestinationSheet.class.getMethod("getOnCancel").getReturnType() == kotlin.jvm.functions.Function0.class, "getOnCancel sig");
        ok(DestinationSheet.class.getMethod("access$goToLink", DestinationSheet.class) != null, "access$goToLink sig");
        ok(DestinationSheet.class.getMethod("access$start", DestinationSheet.class,
            dev.togo.rider.offlinemap.PlaceStore.Place.class, String.class, String.class) != null, "access$start sig");

        // Style enum: ترتيب clinit وordinal وentries
        eq(Arrays.toString(NavBeacon.Style.values()), "[PULSE, HALO]", "Style order");
        ok(NavBeacon.Style.PULSE.ordinal() == 0
           && NavBeacon.Style.HALO.ordinal() == 1, "Style ordinals");
        eq(NavBeacon.Style.valueOf("HALO"), NavBeacon.Style.HALO, "Style valueOf");
        ok(NavBeacon.Style.getEntries().size() == 2
           && NavBeacon.Style.getEntries().get(0) == NavBeacon.Style.PULSE
           && NavBeacon.Style.getEntries().get(1) == NavBeacon.Style.HALO, "Style entries");

        // FreshFix سلوك ذهبي
        FreshFix fresh = new FreshFix();
        LocationSource.Fix fix = new LocationSource.Fix(30.0, 31.0, 5.0f, 2.0f, Float.valueOf(90.0f), 123456L);
        eq(fresh.invoke(fix), Unit.INSTANCE, "FreshFix invoke Unit");
        eq(fresh.await(), fix, "FreshFix await fix");
        FreshFix freshNull = new FreshFix();
        eq(freshNull.invoke(null), Unit.INSTANCE, "FreshFix invoke null Unit");
        eq(freshNull.await(), null, "FreshFix await null");

        // ReturnFix108.Cb سلوك ذهبي
        CountDownLatch latch = new CountDownLatch(1);
        LocationSource.Fix[] holder = new LocationSource.Fix[1];
        ReturnFix108.Cb cb = new ReturnFix108.Cb(latch, holder);
        eq(cb.invoke(fix), Unit.INSTANCE, "Cb invoke Unit");
        eq(holder[0], fix, "Cb holder");
        ok(latch.getCount() == 0, "Cb latch counted down");

        System.out.println("Units18450Test OK " + n + " checks");
    }
}
