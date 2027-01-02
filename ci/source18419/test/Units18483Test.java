import dev.togo.rider.source18419.AssignmentsResultSource;
import dev.togo.rider.source18419.MapSheetOrderWhenMappingsSource;
import dev.togo.rider.source18419.MenuStatsSource;
import dev.togo.rider.source18419.MutableDeliverySource;
import dev.togo.rider.source18419.NavFormatWhenMappingsSource;
import dev.togo.rider.source18419.NavStateSource;
import dev.togo.rider.source18419.NextShiftSource;
import dev.togo.rider.source18419.Safe1141Source;
import dev.togo.rider.source18419.WayNameIndexSource;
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
        ok(dev.togo.rider.source18419.AssignmentsResultSource.class.getDeclaredConstructor(java.util.List.class, int.class, int.class, int.class, java.util.List.class, java.util.List.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.AssignmentsResultSource synthetic");
        ok(dev.togo.rider.source18419.AuthResultSource.class.getDeclaredConstructor(boolean.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.AuthResultSource synthetic");
        ok(dev.togo.rider.source18419.DataApiOutcomeSource.class.getDeclaredConstructor(boolean.class, java.lang.String.class, org.json.JSONObject.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.DataApiOutcomeSource synthetic");
        ok(dev.togo.rider.source18419.ShiftStartSource.class.getDeclaredConstructor(boolean.class, boolean.class, java.lang.String.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.ShiftStartSource synthetic");
        ok(dev.togo.rider.source18419.MapDownloadResultSource.class.getDeclaredConstructor(boolean.class, long.class, java.lang.String.class, int.class, int.class, int.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.MapDownloadResultSource synthetic");
        ok(dev.togo.rider.source18419.MapSheetFactsSource.class.getDeclaredConstructor(boolean.class, boolean.class, boolean.class, boolean.class, boolean.class, boolean.class, boolean.class, boolean.class, int.class, int.class, boolean.class, boolean.class, boolean.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.MapSheetFactsSource synthetic");
        ok(dev.togo.rider.source18419.MenuHeaderSource.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, dev.togo.rider.offlinemap.CompletedGlyph.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.MenuHeaderSource synthetic");
        ok(dev.togo.rider.source18419.MenuStatsSource.class.getDeclaredConstructor(java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.MenuStatsSource synthetic");
        ok(dev.togo.rider.source18419.MovementsEntrySource.class.getDeclaredConstructor(java.lang.String.class, dev.togo.rider.offlinemap.OrdersPage.Order.class, long.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.MovementsEntrySource synthetic");
        ok(dev.togo.rider.source18419.NotificationItemSource.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Long.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.NotificationItemSource synthetic");
        ok(dev.togo.rider.source18419.AdjustmentSource.class.getDeclaredConstructor(boolean.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.AdjustmentSource synthetic");
        ok(dev.togo.rider.source18419.OrderSource.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, boolean.class, java.lang.String.class, java.lang.Double.class, java.lang.Double.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Long.class, java.lang.String.class, dev.togo.rider.offlinemap.OrdersPage.Adjustment.class, boolean.class, java.lang.Long.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.OrderSource synthetic");
        ok(dev.togo.rider.source18419.OrdersPeekRowSource.class.getDeclaredConstructor(java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, boolean.class, java.util.List.class, boolean.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.OrdersPeekRowSource synthetic");
        ok(dev.togo.rider.source18419.ProfileDataSource.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, dev.togo.rider.offlinemap.ShiftCounts.class, java.lang.Long.class, java.lang.Long.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, dev.togo.rider.offlinemap.ShiftWindow.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.ProfileDataSource synthetic");
        ok(dev.togo.rider.source18419.AlarmPlanSource.class.getDeclaredConstructor(boolean.class, boolean.class, java.lang.String.class, java.util.List.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.AlarmPlanSource synthetic");
        ok(dev.togo.rider.source18419.ShiftCardBadgeSource.class.getDeclaredConstructor(java.lang.String.class, int.class, int.class, int.class, boolean.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.ShiftCardBadgeSource synthetic");
        ok(dev.togo.rider.source18419.ShiftCardModelSource.class.getDeclaredConstructor(java.lang.String.class, int.class, java.lang.String.class, dev.togo.rider.offlinemap.ShiftCard.Badge.class, dev.togo.rider.offlinemap.ShiftCard.Orders.class, java.lang.String.class, boolean.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.ShiftCardModelSource synthetic");
        ok(dev.togo.rider.source18419.TourStepSource.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, boolean.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.TourStepSource synthetic");
        ok(dev.togo.rider.source18419.UpdateCardContentSource.class.getDeclaredConstructor(dev.togo.rider.offlinemap.UpdateCardState.class, java.lang.String.class, java.lang.String.class, boolean.class, java.lang.String.class, boolean.class, java.lang.Float.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.UpdateCardContentSource synthetic");
        ok(dev.togo.rider.source18419.UpdateReleaseSource.class.getDeclaredConstructor(int.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, long.class, java.lang.String.class, java.util.List.class, java.util.List.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.UpdateReleaseSource synthetic");
        ok(dev.togo.rider.source18419.NavDestinationSource.class.getDeclaredConstructor(double.class, double.class, java.util.List.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.NavDestinationSource synthetic");
        ok(dev.togo.rider.source18419.NavStateSource.class.getDeclaredConstructor(boolean.class, boolean.class, double.class, dev.togo.rider.offlinemap.nav.RouteStepView.class, dev.togo.rider.offlinemap.nav.RouteStepView.class, double.class, java.lang.String.class, java.lang.String.class, java.util.List.class, java.lang.String.class, java.lang.String.class, boolean.class, boolean.class, boolean.class, java.lang.String.class, java.util.List.class, double.class, double.class, java.lang.Double.class, boolean.class, double.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.NavStateSource synthetic");
        ok(dev.togo.rider.source18419.StopPinSource.class.getDeclaredConstructor(java.lang.String.class, double.class, double.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.StopPinSource synthetic");
        ok(dev.togo.rider.source18419.TurnShapeSource.class.getDeclaredConstructor(dev.togo.rider.offlinemap.nav.TurnIcon.Kind.class, java.util.List.class, java.util.List.class, java.util.List.class, kotlin.Triple.class, java.util.List.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.TurnShapeSource synthetic");
        ok(dev.togo.rider.source18419.ManeuverSource.class.getDeclaredConstructor(dev.togo.rider.offlinemap.routing.ManeuverType.class, dev.togo.rider.offlinemap.routing.TurnSide.class, java.lang.Integer.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.ManeuverSource synthetic");
        ok(dev.togo.rider.source18419.RawHintSource.class.getDeclaredConstructor(double.class, java.lang.String.class, int.class, int.class, java.lang.Double.class, java.lang.String.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.RawHintSource synthetic");
        ok(dev.togo.rider.source18419.ProfileView.class.getDeclaredConstructor(android.content.Context.class, dev.togo.rider.offlinemap.ProfileStyle.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.ProfileView synthetic");
        ok(dev.togo.rider.source18419.WalletSummarySource.class.getDeclaredConstructor(java.lang.String.class, java.lang.String.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Long.class, java.lang.Integer.class, java.lang.Long.class, java.lang.String.class, java.lang.Long.class, java.util.List.class, int.class, kotlin.jvm.internal.DefaultConstructorMarker.class) != null, "dev.togo.rider.source18419.WalletSummarySource synthetic");
        ok(dev.togo.rider.source18419.ArrivalStampSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.ArrivalStampSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.AssignmentsSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.AssignmentsSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.AuthSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.AuthSource clinit18483Companion");
        ok(dev.togo.rider.source18419.AuthDoorSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.AuthDoorSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.BreakFlagSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.BreakFlagSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.DataApiSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.DataApiSource clinit18483Companion");
        ok(dev.togo.rider.source18419.DeliveryGateSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.DeliveryGateSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.DownloadGuardSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.DownloadGuardSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.DropdownSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.DropdownSource clinit18483Companion");
        ok(dev.togo.rider.source18419.GatewaySource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.GatewaySource clinit18483Companion");
        ok(dev.togo.rider.source18419.RemainingSmall18482Source.HarnessOrdersSmall.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RemainingSmall18482Source.HarnessOrdersSmall clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.HomeOverlaySetHeldReturns1Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.HomeOverlaySetHeldReturns1Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.HomeOverlaySource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.HomeOverlaySource clinit18483Companion");
        ok(dev.togo.rider.source18419.InstallSessionSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.InstallSessionSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.LocationSourceSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.LocationSourceSource clinit18483Companion");
        ok(dev.togo.rider.source18419.LoginView.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.LoginView clinit18483Companion");
        ok(dev.togo.rider.source18419.MainActivityConfirmDelivery1Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivityConfirmDelivery1Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MainActivityLegsSignature1Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivityLegsSignature1Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MainActivityMapKeptBytes11Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivityMapKeptBytes11Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MainActivityNotificationPanel2Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivityNotificationPanel2Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MainActivityNotificationPanel6Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivityNotificationPanel6Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MainActivityOpenSettingsPage111Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivityOpenSettingsPage111Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MainActivityOpenSettingsPage13Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivityOpenSettingsPage13Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MainActivityOpenWalletPage14Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivityOpenWalletPage14Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MainActivityStartMap23111Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivityStartMap23111Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MainActivityStartMap61Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivityStartMap61Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MainActivitySupportPage2Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivitySupportPage2Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MainActivityTour4Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MainActivityTour4Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MapDownloadAssembleSha1Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MapDownloadAssembleSha1Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MapDownloadDownload1Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MapDownloadDownload1Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MapDownloadDownload2Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MapDownloadDownload2Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MapDownloadSha2562Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MapDownloadSha2562Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MapDownloadSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MapDownloadSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MapInstallerSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.MapInstallerSource clinit18483Companion");
        ok(dev.togo.rider.source18419.MapMarkersSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.MapMarkersSource clinit18483Companion");
        ok(dev.togo.rider.source18419.MapPayloadSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MapPayloadSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MapSheetSnapToLineBoundary3Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MapSheetSnapToLineBoundary3Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MapSheetSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.MapSheetSource clinit18483Companion");
        ok(dev.togo.rider.source18419.MapSheetOrderSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MapSheetOrderSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.MenuDrawerSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.MenuDrawerSource clinit18483Companion");
        ok(dev.togo.rider.source18419.MovementsSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.MovementsSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.NewOrderAlertSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.NewOrderAlertSource clinit18483Companion");
        ok(dev.togo.rider.source18419.NextShiftSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.NextShiftSource clinit18483Companion");
        ok(dev.togo.rider.source18419.NextShiftSource.class.getDeclaredMethod("clinit18483Zone") != null, "dev.togo.rider.source18419.NextShiftSource clinit18483Zone");
        ok(dev.togo.rider.source18419.NextShiftSource.class.getDeclaredMethod("clinit18483Locale") != null, "dev.togo.rider.source18419.NextShiftSource clinit18483Locale");
        ok(dev.togo.rider.source18419.NotificationCenterSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.NotificationCenterSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.NotificationsSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.NotificationsSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.OrderStopsSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.OrderStopsSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.OrdersPeekSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.OrdersPeekSource clinit18483Companion");
        ok(dev.togo.rider.source18419.PartPlanSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.PartPlanSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.PendingDeliverySource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.PendingDeliverySource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.PerformanceRatingSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.PerformanceRatingSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.PlaceStoreSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.PlaceStoreSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RatingTintSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RatingTintSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.ReturnPointObjectSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.ReturnPointObjectSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RiderIdentitySource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RiderIdentitySource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RiderNameSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RiderNameSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RiderProfileSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RiderProfileSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RouteLegsBuild2Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteLegsBuild2Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RouteLegsBuild3Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteLegsBuild3Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RouteLegsSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteLegsSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RouteOrderOrderMeasure1Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteOrderOrderMeasure1Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RouteOrderOrderNext2Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteOrderOrderNext2Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RouteOrderOrderNext3Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteOrderOrderNext3Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RouteOrderSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteOrderSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.SessionSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.SessionSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.SessionGateSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.SessionGateSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.SessionRecoverySource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.SessionRecoverySource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.SheetDragSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.SheetDragSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.ShiftAlarmSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.ShiftAlarmSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.ShiftAlarmPlanSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.ShiftAlarmPlanSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.ShiftCardTextSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.ShiftCardTextSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.ShiftCountsSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.ShiftCountsSource clinit18483Companion");
        ok(dev.togo.rider.source18419.ShiftGateSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.ShiftGateSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.SigningSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.SigningSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.SupportSheetSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.SupportSheetSource clinit18483Companion");
        ok(dev.togo.rider.source18419.TourSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.TourSource clinit18483Companion");
        ok(dev.togo.rider.source18419.TypefacesSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.TypefacesSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdateCardTextSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.UpdateCardTextSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdateControllerSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.UpdateControllerSource clinit18483Companion");
        ok(dev.togo.rider.source18419.UpdateJobSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.UpdateJobSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdateLogSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.UpdateLogSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdatePartsAssembleSha1Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.UpdatePartsAssembleSha1Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdatePartsSha2562Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.UpdatePartsSha2562Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdatePartsSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.UpdatePartsSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdatePatchRebuild1Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.UpdatePatchRebuild1Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdatePatchRebuild2Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.UpdatePatchRebuild2Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdatePatchRebuildActual1Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.UpdatePatchRebuildActual1Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdatePatchSha2562Source.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.UpdatePatchSha2562Source clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdatePatchSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.UpdatePatchSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.UpdateServiceSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.UpdateServiceSource clinit18483Companion");
        ok(dev.togo.rider.source18419.WaLinkSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.WaLinkSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.WayNameIndexSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.WayNameIndexSource clinit18483Companion");
        ok(dev.togo.rider.source18419.WayNameIndexSource.class.getDeclaredMethod("clinit18483Zooms") != null, "dev.togo.rider.source18419.WayNameIndexSource clinit18483Zooms");
        ok(dev.togo.rider.source18419.WriteKeySource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.WriteKeySource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.ArrivalRuleSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.ArrivalRuleSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.HeadingArrowSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.HeadingArrowSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.ManeuverTypeNamesSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.ManeuverTypeNamesSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.NavCameraSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.NavCameraSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.NavFormatSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.NavFormatSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.NavLayersSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.NavLayersSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.NavRunnerSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.NavRunnerSource clinit18483Companion");
        ok(dev.togo.rider.source18419.NavStateSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.NavStateSource clinit18483Companion");
        ok(dev.togo.rider.source18419.NavStyleSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.NavStyleSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RerouteAlertSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RerouteAlertSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RouteStepViewSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.RouteStepViewSource clinit18483Companion");
        ok(dev.togo.rider.source18419.RouteWindowSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteWindowSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.StopPinsSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.StopPinsSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.TurnIconSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.TurnIconSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.SpokenOnceSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.SpokenOnceSource clinit18483Companion");
        ok(dev.togo.rider.source18419.NavVoicePlayerSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.NavVoicePlayerSource clinit18483Companion");
        ok(dev.togo.rider.source18419.ProgressPhraseObjectSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.ProgressPhraseObjectSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.PromptPolicySource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.PromptPolicySource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.VoiceCatalogSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.VoiceCatalogSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.VoiceDurationsSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.VoiceDurationsSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.VoiceRulesSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.VoiceRulesSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.BrouterAssetsSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.BrouterAssetsSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.OsrmEngineSource.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.OsrmEngineSource clinit18483Companion");
        ok(dev.togo.rider.source18419.RouteAlternativesSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteAlternativesSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RouteBuilderSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteBuilderSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RouteNamerSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteNamerSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.RouteProjectorSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.RouteProjectorSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.VoiceHintSource.class.getDeclaredMethod("clinit18483INSTANCE") != null, "dev.togo.rider.source18419.VoiceHintSource clinit18483INSTANCE");
        ok(dev.togo.rider.source18419.ProfileView.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.ProfileView clinit18483Companion");
        ok(dev.togo.rider.source18419.WalletView.class.getDeclaredMethod("clinit18483Companion") != null, "dev.togo.rider.source18419.WalletView clinit18483Companion");
        ok(dev.togo.rider.source18419.MapSheetOrderWhenMappingsSource.class.getDeclaredField("$EnumSwitchMapping$0") != null, "dev.togo.rider.source18419.MapSheetOrderWhenMappingsSource field");
        ok(dev.togo.rider.source18419.NavFormatWhenMappingsSource.class.getDeclaredField("$EnumSwitchMapping$0") != null, "dev.togo.rider.source18419.NavFormatWhenMappingsSource field");
        ok(dev.togo.rider.source18419.DigitFaceSpanSource.class != null, "DigitFaceSpanSource");
        ok(dev.togo.rider.source18419.HeadsetIconSource.class != null, "HeadsetIconSource");
        ok(dev.togo.rider.source18419.MutableDeliverySource.class != null, "MutableDeliverySource");
        ok(dev.togo.rider.source18419.WalletRefreshClickSource.class != null, "WalletRefreshClickSource");
        ok(dev.togo.rider.source18419.Copy113Source.class != null, "Copy113Source");
        ok(dev.togo.rider.source18419.Instapay102RejOkSource.class != null, "Instapay102RejOkSource");
        ok(dev.togo.rider.source18419.Safe1141Source.class != null, "Safe1141Source");
        // ذهبي: synthetic defaults
        AssignmentsResultSource ar = new AssignmentsResultSource(
                Collections.emptyList(), 1, 2, 3, null, null, 0x30, null);
        ok(ar.getWarehouse() != null && ar.getWarehouse().isEmpty(),
                "AssignmentsResult warehouse emptyList default");
        MenuStatsSource ms = new MenuStatsSource(
                Integer.valueOf(5), null, null, 0x1, null);
        ok(ms.getRemainingOrders() == null, "MenuStats mask null default");
        NavStateSource ns = new NavStateSource(
                false, false, 0, null, null, 0, null, null, null,
                null, null, false, false, false, null, null, 0, 0,
                null, false, 0, 0x1fffff, null);
        ok(ns.getFollow() && ns.getHeadingUp(),
                "NavState follow/headingUp true defaults");
        ok(Double.isNaN(ns.getDistanceToManeuver()),
                "NavState NaN default");
        eq(NextShiftSource.clinit18483Zone().getID(), "Africa/Cairo",
                "NextShift zone");
        eq(NextShiftSource.clinit18483Locale().toLanguageTag(),
                "ar-EG-u-nu-latn", "NextShift locale");
        ok(Arrays.equals(WayNameIndexSource.clinit18483Zooms(),
                new int[] {16, 15, 14}), "WayNameIndex ZOOMS");
        ok(MapSheetOrderWhenMappingsSource.$EnumSwitchMapping$0[
                dev.togo.rider.offlinemap.MapSheetOrder.Card.BREAK
                .ordinal()] == 1, "MapSheetOrder WhenMappings BREAK=1");
        ok(NavFormatWhenMappingsSource.$EnumSwitchMapping$0[
                dev.togo.rider.offlinemap.routing.ManeuverType.DEPART
                .ordinal()] == 1, "NavFormat WhenMappings DEPART=1");
        MutableDeliverySource md =
                new MutableDeliverySource("o1", "r1") { };
        eq(md.at, "", "MutableDelivery at empty");
        eq(md.orderId, "o1", "MutableDelivery orderId");
        Safe1141Source sf = new Safe1141Source(3, 4) { };
        ok(sf.baseTop == 3 && sf.baseBottom == 4, "Safe1141 fields");
        System.out.println("Units18483Test OK " + n);
    }
}
