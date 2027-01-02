import dev.togo.rider.offlinemap.Assignments.Result;
import dev.togo.rider.offlinemap.MapSheetOrder$WhenMappings;
import dev.togo.rider.offlinemap.MenuStats;
import dev.togo.rider.offlinemap.Movements.MutableDelivery;
import dev.togo.rider.offlinemap.nav.NavFormat$WhenMappings;
import dev.togo.rider.offlinemap.nav.NavState;
import dev.togo.rider.offlinemap.NextShift;
import dev.togo.rider.offlinemap.Safe114$1;
import dev.togo.rider.offlinemap.WayNameIndex;
import java.util.Arrays;
import java.util.Collections;
import dev.togo.rider.source18419.*;
import java.util.*;

/** اختبار وحدات 18483: ctor/clinit خارج MainActivity وCompanion
 * (9,009/850 في tree182). انعكاس: synthetic ‏28 في سورس الأب
 * وطرق إنشاء clinit ‏122 وحقلا WhenMappings. فحوص ذهبية نقية:
 * افتراضيات ماسك (emptyList/null/NaN/true) وzone/locale
 * وZOOMS وخريطة enum وحقول الكلاسات السبع. إنشاء INSTANCE/
 * Companion الحي وViews/خريطة لا يستدعى؛ بوابة محاكي لاحقًا. */
public class Units18483Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object got, Object want, String name) {
        n++; if (got == null ? want != null : !got.equals(want))
            throw new AssertionError(name + " got=" + got);
    }

    public static void main(String[] args) throws Exception {
        ok(dev.togo.rider.offlinemap.Assignments.Result.class.getDeclaredConstructor(java.util.List.class, int.class, int.class, int.class, java.util.List.class, java.util.List.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.Assignments$Result synthetic");
        ok(dev.togo.rider.offlinemap.AuthClient.Result.class.getDeclaredConstructor(boolean.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.AuthClient$Result synthetic");
        ok(dev.togo.rider.offlinemap.DataApiClient.Outcome.class.getDeclaredConstructor(boolean.class, java.lang.String.class, org.json.JSONObject.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.DataApiClient$Outcome synthetic");
        ok(dev.togo.rider.offlinemap.MainActivity.ShiftStart.class.getDeclaredConstructor(boolean.class, boolean.class, java.lang.String.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.MainActivity$ShiftStart synthetic");
        ok(dev.togo.rider.offlinemap.MapDownload.Result.class.getDeclaredConstructor(boolean.class, long.class, java.lang.String.class, int.class, int.class, int.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.MapDownload$Result synthetic");
        ok(dev.togo.rider.offlinemap.MapSheetOrder.Facts.class.getDeclaredConstructor(boolean.class, boolean.class, boolean.class, boolean.class, boolean.class, boolean.class, boolean.class, boolean.class, int.class, int.class, boolean.class, boolean.class, boolean.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.MapSheetOrder$Facts synthetic");
        ok(dev.togo.rider.offlinemap.MenuHeader.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, dev.togo.rider.offlinemap.CompletedGlyph.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.MenuHeader synthetic");
        ok(dev.togo.rider.offlinemap.MenuStats.class.getDeclaredConstructor(java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.MenuStats synthetic");
        ok(dev.togo.rider.offlinemap.Movements.Entry.class.getDeclaredConstructor(java.lang.String.class, dev.togo.rider.offlinemap.OrdersPage.Order.class, long.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.Movements$Entry synthetic");
        ok(dev.togo.rider.offlinemap.NotificationCenter.Item.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Long.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.NotificationCenter$Item synthetic");
        ok(dev.togo.rider.offlinemap.OrdersPage.Adjustment.class.getDeclaredConstructor(boolean.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.OrdersPage$Adjustment synthetic");
        ok(dev.togo.rider.offlinemap.OrdersPage.Order.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, boolean.class, java.lang.String.class, java.lang.Double.class, java.lang.Double.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Long.class, java.lang.String.class, dev.togo.rider.offlinemap.OrdersPage.Adjustment.class, boolean.class, java.lang.Long.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.OrdersPage$Order synthetic");
        ok(dev.togo.rider.offlinemap.OrdersPeek.Row.class.getDeclaredConstructor(java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, boolean.class, java.util.List.class, boolean.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.OrdersPeek$Row synthetic");
        ok(dev.togo.rider.offlinemap.ProfileData.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, dev.togo.rider.offlinemap.ShiftCounts.class, java.lang.Long.class, java.lang.Long.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, dev.togo.rider.offlinemap.ShiftWindow.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.ProfileData synthetic");
        ok(dev.togo.rider.offlinemap.ShiftAlarmPlan.Plan.class.getDeclaredConstructor(boolean.class, boolean.class, java.lang.String.class, java.util.List.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.ShiftAlarmPlan$Plan synthetic");
        ok(dev.togo.rider.offlinemap.ShiftCard.Badge.class.getDeclaredConstructor(java.lang.String.class, int.class, int.class, int.class, boolean.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.ShiftCard$Badge synthetic");
        ok(dev.togo.rider.offlinemap.ShiftCard.Model.class.getDeclaredConstructor(java.lang.String.class, int.class, java.lang.String.class, dev.togo.rider.offlinemap.ShiftCard.Badge.class, dev.togo.rider.offlinemap.ShiftCard.Orders.class, java.lang.String.class, boolean.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.ShiftCard$Model synthetic");
        ok(dev.togo.rider.offlinemap.Tour.Step.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, boolean.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.Tour$Step synthetic");
        ok(dev.togo.rider.offlinemap.UpdateCardContent.class.getDeclaredConstructor(dev.togo.rider.offlinemap.UpdateCardState.class, java.lang.String.class, java.lang.String.class, boolean.class, java.lang.String.class, boolean.class, java.lang.Float.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.UpdateCardContent synthetic");
        ok(dev.togo.rider.offlinemap.UpdateRelease.class.getDeclaredConstructor(int.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, long.class, java.lang.String.class, java.util.List.class, java.util.List.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.UpdateRelease synthetic");
        ok(dev.togo.rider.offlinemap.nav.NavDestination.class.getDeclaredConstructor(double.class, double.class, java.util.List.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.nav.NavDestination synthetic");
        ok(dev.togo.rider.offlinemap.nav.NavState.class.getDeclaredConstructor(boolean.class, boolean.class, double.class, dev.togo.rider.offlinemap.nav.RouteStepView.class, dev.togo.rider.offlinemap.nav.RouteStepView.class, double.class, java.lang.String.class, java.lang.String.class, java.util.List.class, java.lang.String.class, java.lang.String.class, boolean.class, boolean.class, boolean.class, java.lang.String.class, java.util.List.class, double.class, double.class, java.lang.Double.class, boolean.class, double.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.nav.NavState synthetic");
        ok(dev.togo.rider.offlinemap.nav.StopPins.Stop.class.getDeclaredConstructor(java.lang.String.class, double.class, double.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.nav.StopPins$Stop synthetic");
        ok(dev.togo.rider.offlinemap.nav.TurnIcon.Shape.class.getDeclaredConstructor(dev.togo.rider.offlinemap.nav.TurnIcon.Kind.class, java.util.List.class, java.util.List.class, java.util.List.class, kotlin.Triple.class, java.util.List.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.nav.TurnIcon$Shape synthetic");
        ok(dev.togo.rider.offlinemap.routing.Maneuver.class.getDeclaredConstructor(dev.togo.rider.offlinemap.routing.ManeuverType.class, dev.togo.rider.offlinemap.routing.TurnSide.class, java.lang.Integer.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.routing.Maneuver synthetic");
        ok(dev.togo.rider.offlinemap.routing.RouteBuilder.RawHint.class.getDeclaredConstructor(double.class, java.lang.String.class, int.class, int.class, java.lang.Double.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.routing.RouteBuilder$RawHint synthetic");
        ok(dev.togo.rider.offlinemap.ProfilePage.class.getDeclaredConstructor(android.content.Context.class, dev.togo.rider.offlinemap.ProfileStyle.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.ProfilePage synthetic");
        ok(dev.togo.rider.offlinemap.WalletPage.Summary.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Integer.class, java.lang.Long.class, java.lang.String.class, java.lang.Long.class, java.util.List.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.offlinemap.WalletPage$Summary synthetic");
        ok(dev.togo.rider.offlinemap.ArrivalStamp.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.ArrivalStamp clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.Assignments.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.Assignments clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.AuthClient.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.AuthClient clinit18483Companion");
        ok(dev.togo.rider.offlinemap.AuthDoor.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.AuthDoor clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.BreakFlag.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.BreakFlag clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.DataApiClient.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.DataApiClient clinit18483Companion");
        ok(dev.togo.rider.offlinemap.DeliveryGate.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.DeliveryGate clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.DownloadGuard.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.DownloadGuard clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.Dropdown.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.Dropdown clinit18483Companion");
        ok(dev.togo.rider.offlinemap.GatewayClient.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.GatewayClient clinit18483Companion");
        ok(dev.togo.rider.source18419.RemainingSmall18482Source.HarnessOrdersSmall.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RemainingSmall18482Source.HarnessOrdersSmall clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.HomeOverlay$setHeldReturns$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.HomeOverlay$setHeldReturns$1 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.HomeOverlay.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.HomeOverlay clinit18483Companion");
        ok(dev.togo.rider.offlinemap.InstallSession.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.InstallSession clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.LocationSource.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.LocationSource clinit18483Companion");
        ok(dev.togo.rider.offlinemap.LoginPage.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.LoginPage clinit18483Companion");
        ok(dev.togo.rider.offlinemap.MainActivity$confirmDelivery$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.MainActivity$confirmDelivery$1 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$legsSignature$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MainActivityLegsSignature1Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MainActivityMapKeptBytes11Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$notificationPanel$2.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MainActivityNotificationPanel2Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$notificationPanel$6.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MainActivityNotificationPanel6Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$11.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MainActivityOpenSettingsPage111Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$3.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MainActivityOpenSettingsPage13Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$openWallet$page$1$4.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MainActivityOpenWalletPage14Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$23$1$1$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MainActivityStartMap23111Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$startMap$6$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MainActivityStartMap61Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$supportPage$2.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MainActivitySupportPage2Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MainActivity$tour$4.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MainActivityTour4Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MapDownload$assemble$sha$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.MapDownload$assemble$sha$1 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MapDownload$download$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.MapDownload$download$1 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MapDownload$download$2.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.MapDownload$download$2 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MapDownload$sha256$2.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.MapDownload$sha256$2 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MapDownload.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.MapDownload clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MapInstaller.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.MapInstaller clinit18483Companion");
        ok(dev.togo.rider.offlinemap.MapMarkers.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.MapMarkers clinit18483Companion");
        ok(dev.togo.rider.offlinemap.MapPayload.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.MapPayload clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MapSheet$snapToLineBoundary$3.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.source18419.MapSheetSnapToLineBoundary3Source clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MapSheet.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.MapSheet clinit18483Companion");
        ok(dev.togo.rider.offlinemap.MapSheetOrder.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.MapSheetOrder clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.MenuDrawer.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.MenuDrawer clinit18483Companion");
        ok(dev.togo.rider.offlinemap.Movements.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.Movements clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.NewOrderAlert.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.NewOrderAlert clinit18483Companion");
        ok(dev.togo.rider.offlinemap.NextShift.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.NextShift clinit18483Companion");
        ok(dev.togo.rider.offlinemap.NextShift.class.getDeclaredMethod("access$getZone$cp") != null, "dev.togo.rider.offlinemap.NextShift clinit18483Zone");
        ok(dev.togo.rider.offlinemap.NextShift.class.getDeclaredMethod("access$getLocale$cp") != null, "dev.togo.rider.offlinemap.NextShift clinit18483Locale");
        ok(dev.togo.rider.offlinemap.NotificationCenter.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.NotificationCenter clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.Notifications.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.Notifications clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.OrderStops.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.OrderStops clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.OrdersPeek.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.OrdersPeek clinit18483Companion");
        ok(dev.togo.rider.offlinemap.PartPlan.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.PartPlan clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.PendingDelivery.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.PendingDelivery clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.PerformanceRating.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.PerformanceRating clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.PlaceStore.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.PlaceStore clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.RatingTint.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.RatingTint clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.ReturnPoint.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.ReturnPoint clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.RiderIdentity.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.RiderIdentity clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.RiderName.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.RiderName clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.RiderProfile.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.RiderProfile clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.RouteLegs$build$2.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.RouteLegs$build$2 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.RouteLegs$build$3.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.RouteLegs$build$3 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.RouteLegs.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.RouteLegs clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.RouteOrder$order$measure$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.RouteOrder$order$measure$1 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.RouteOrder$order$next$2.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.RouteOrder$order$next$2 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.RouteOrder$order$next$3.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.RouteOrder$order$next$3 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.RouteOrder.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.RouteOrder clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.Session.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.Session clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.SessionGate.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.SessionGate clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.SessionRecovery.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.SessionRecovery clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.SheetDrag.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.SheetDrag clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.ShiftAlarm.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.ShiftAlarm clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.ShiftAlarmPlan.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.ShiftAlarmPlan clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.ShiftCardText.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.ShiftCardText clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.ShiftCounts.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.ShiftCounts clinit18483Companion");
        ok(dev.togo.rider.offlinemap.ShiftGate.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.ShiftGate clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.Signing.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.Signing clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.SupportSheet.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.SupportSheet clinit18483Companion");
        ok(dev.togo.rider.offlinemap.Tour.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.Tour clinit18483Companion");
        ok(dev.togo.rider.offlinemap.Typefaces.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.Typefaces clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdateCardText.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.UpdateCardText clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdateController.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.UpdateController clinit18483Companion");
        ok(dev.togo.rider.offlinemap.UpdateJob.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.UpdateJob clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdateLog.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.UpdateLog clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdateParts$assemble$sha$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.UpdateParts$assemble$sha$1 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdateParts$sha256$2.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.UpdateParts$sha256$2 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdateParts.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.UpdateParts clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdatePatch$rebuild$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.UpdatePatch$rebuild$1 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdatePatch$rebuild$2.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.UpdatePatch$rebuild$2 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdatePatch$rebuild$actual$1.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.UpdatePatch$rebuild$actual$1 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdatePatch$sha256$2.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.UpdatePatch$sha256$2 clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdatePatch.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.UpdatePatch clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.UpdateService.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.UpdateService clinit18483Companion");
        ok(dev.togo.rider.offlinemap.WaLink.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.WaLink clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.WayNameIndex.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.WayNameIndex clinit18483Companion");
        ok(dev.togo.rider.offlinemap.WayNameIndex.class.getDeclaredMethod("access$getZOOMS$cp") != null, "dev.togo.rider.offlinemap.WayNameIndex clinit18483Zooms");
        ok(dev.togo.rider.offlinemap.WriteKey.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.WriteKey clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.ArrivalRule.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.ArrivalRule clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.HeadingArrow.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.HeadingArrow clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.ManeuverTypeNames.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.ManeuverTypeNames clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.NavCamera.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.NavCamera clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.NavFormat.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.NavFormat clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.NavLayers.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.NavLayers clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.NavRunner.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.nav.NavRunner clinit18483Companion");
        ok(dev.togo.rider.offlinemap.nav.NavState.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.nav.NavState clinit18483Companion");
        ok(dev.togo.rider.offlinemap.nav.NavStyle.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.NavStyle clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.RerouteAlert.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.RerouteAlert clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.RouteStepView.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.nav.RouteStepView clinit18483Companion");
        ok(dev.togo.rider.offlinemap.nav.RouteWindow.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.RouteWindow clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.StopPins.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.StopPins clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.TurnIcon.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.TurnIcon clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.alert.SpokenOnce.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.nav.alert.SpokenOnce clinit18483Companion");
        ok(dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer clinit18483Companion");
        ok(dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.voice.ProgressPhrase clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.voice.PromptPolicy.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.voice.PromptPolicy clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.voice.VoiceCatalog.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.voice.VoiceCatalog clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.voice.VoiceDurations.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.voice.VoiceDurations clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.nav.voice.VoiceRules.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.nav.voice.VoiceRules clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.routing.BrouterAssets.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.routing.BrouterAssets clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.routing.OsrmEngine.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.routing.OsrmEngine clinit18483Companion");
        ok(dev.togo.rider.offlinemap.routing.RouteAlternatives.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.routing.RouteAlternatives clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.routing.RouteBuilder.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.routing.RouteBuilder clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.routing.RouteNamer.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.routing.RouteNamer clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.routing.RouteProjector.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.routing.RouteProjector clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.routing.VoiceHintMapper.class.getDeclaredField("INSTANCE") != null, "dev.togo.rider.offlinemap.routing.VoiceHintMapper clinit18483INSTANCE");
        ok(dev.togo.rider.offlinemap.ProfilePage.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.ProfilePage clinit18483Companion");
        ok(dev.togo.rider.offlinemap.WalletPage.class.getDeclaredField("Companion") != null, "dev.togo.rider.offlinemap.WalletPage clinit18483Companion");
        ok(dev.togo.rider.offlinemap.MapSheetOrder$WhenMappings.class.getDeclaredField("$EnumSwitchMapping$0") != null, "dev.togo.rider.offlinemap.MapSheetOrder$WhenMappings field");
        ok(dev.togo.rider.offlinemap.nav.NavFormat$WhenMappings.class.getDeclaredField("$EnumSwitchMapping$0") != null, "dev.togo.rider.offlinemap.nav.NavFormat$WhenMappings field");
        ok(dev.togo.rider.offlinemap.DigitFaceSpan.class != null, "DigitFaceSpanSource");
        ok(dev.togo.rider.offlinemap.HeadsetIcon.class != null, "HeadsetIconSource");
        ok(dev.togo.rider.offlinemap.Movements.MutableDelivery.class != null, "MutableDeliverySource");
        ok(dev.togo.rider.offlinemap.WalletRefreshClick.class != null, "WalletRefreshClickSource");
        ok(dev.togo.rider.offlinemap.Copy113.class != null, "Copy113Source");
        ok(dev.togo.rider.offlinemap.Instapay102.RejOk.class != null, "Instapay102RejOkSource");
        ok(dev.togo.rider.offlinemap.Safe114$1.class != null, "Safe1141Source");
        // ذهبي: synthetic defaults
        dev.togo.rider.offlinemap.Assignments.Result ar = new dev.togo.rider.offlinemap.Assignments.Result(
                Collections.emptyList(), 1, 2, 3, null, null, 0x30, null);
        ok(ar.getWarehouse() != null && ar.getWarehouse().isEmpty(),
                "AssignmentsResult warehouse emptyList default");
        dev.togo.rider.offlinemap.MenuStats ms = new dev.togo.rider.offlinemap.MenuStats(
                Integer.valueOf(5), null, null, 0x1, null);
        ok(ms.getRemainingOrders() == null, "MenuStats mask null default");
        dev.togo.rider.offlinemap.nav.NavState ns = new dev.togo.rider.offlinemap.nav.NavState(
                false, false, 0, null, null, 0, null, null, null,
                null, null, false, false, false, null, null, 0, 0,
                null, false, 0, 0x1fffff, null);
        ok(ns.getFollow() && ns.getHeadingUp(),
                "NavState follow/headingUp true defaults");
        ok(Double.isNaN(ns.getDistanceToManeuver()),
                "NavState NaN default");
        eq(dev.togo.rider.offlinemap.NextShift.access$getZone$cp().getID(), "Africa/Cairo",
                "NextShift zone");
        eq(dev.togo.rider.offlinemap.NextShift.access$getLocale$cp().toLanguageTag(),
                "ar-EG-u-nu-latn", "NextShift locale");
        ok(Arrays.equals(dev.togo.rider.offlinemap.WayNameIndex.access$getZOOMS$cp(),
                new int[] {16, 15, 14}), "WayNameIndex ZOOMS");
        ok(dev.togo.rider.offlinemap.MapSheetOrder$WhenMappings.$EnumSwitchMapping$0[
                dev.togo.rider.offlinemap.MapSheetOrder.Card.BREAK
                .ordinal()] == 1, "MapSheetOrder WhenMappings BREAK=1");
        ok(dev.togo.rider.offlinemap.nav.NavFormat$WhenMappings.$EnumSwitchMapping$0[
                dev.togo.rider.offlinemap.routing.ManeuverType.DEPART
                .ordinal()] == 1, "NavFormat WhenMappings DEPART=1");
        dev.togo.rider.offlinemap.Movements.MutableDelivery md =
                new dev.togo.rider.offlinemap.Movements.MutableDelivery("o1", "r1");
        eq(md.at, "", "MutableDelivery at empty");
        eq(md.orderId, "o1", "MutableDelivery orderId");
        dev.togo.rider.offlinemap.Safe114$1 sf = new dev.togo.rider.offlinemap.Safe114$1(3, 4);
        ok(sf.baseTop == 3 && sf.baseBottom == 4, "Safe1141 fields");
        System.out.println("Units18483Test OK " + n);
    }
}
