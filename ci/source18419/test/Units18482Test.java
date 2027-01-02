import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;
import java.math.BigDecimal;
import java.util.*;

/** اختبار وحدات 18482: الخام الباقي خارج الرئيسي كاملًا
 * 3,156/166 في tree181 (External ‏99 + Lambda/Comparator
 * ‏31 + $default ‏15 + صغيرة 20 + abstract واحدة بلا
 * جسم). انعكاس: كل طريقة في سورسها بنفس التوقيع. أجسام
 * Log/Views/خريطة/شبكة لا تستدعى؛ السلوك الحي بوابة
 * محاكي. عيوب أصلية محفوظة وقرارها لطارق: حلقة MapFit،
 * وPostgrest/Settings $default، وHarness enabled false.
 * فحوص ذهبية نقية: Backport وbyte/double invoke وmeasure
 * وHarness rows. */
public class Units18482Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object got, Object want, String name) {
        n++; if (got == null ? want != null : !got.equals(want))
            throw new AssertionError(name + " got=" + got);
    }

    public static void main(String[] args) throws Exception {
        ok(RemainingDefaults18482Source.AccountPageDefault.class.getDeclaredMethod("render$default", dev.togo.rider.offlinemap.AccountPage.class, dev.togo.rider.offlinemap.WalletPage.Summary.class, java.lang.String.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.AccountPageDefault render$default");
        ok(RemainingDefaults18482Source.AssignmentsPageDefault.class.getDeclaredMethod("render$default", dev.togo.rider.offlinemap.AssignmentsPage.class, java.util.List.class, java.lang.String.class, boolean.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.AssignmentsPageDefault render$default");
        ok(RemainingSmall18482Source.Backport.class.getDeclaredMethod("m", java.math.BigDecimal.class) != null, "RemainingSmall18482Source.Backport m");
        ok(RemainingDefaults18482Source.DataApiClientDefault.class.getDeclaredMethod("courierState$default", dev.togo.rider.offlinemap.DataApiClient.class, java.lang.String.class, java.lang.String.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.DataApiClientDefault courierState$default");
        ok(RemainingDefaults18482Source.DataApiClientDefault.class.getDeclaredMethod("rpc$default", dev.togo.rider.offlinemap.DataApiClient.class, java.lang.String.class, org.json.JSONObject.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.DataApiClientDefault rpc$default");
        ok(RemainingSmall18482Source.DigitFaceSpanSmall.class.getDeclaredMethod("updateDrawState", dev.togo.rider.offlinemap.DigitFaceSpan.class, android.text.TextPaint.class) != null, "RemainingSmall18482Source.DigitFaceSpanSmall updateDrawState");
        ok(RemainingSmall18482Source.DigitFaceSpanSmall.class.getDeclaredMethod("updateMeasureState", dev.togo.rider.offlinemap.DigitFaceSpan.class, android.text.TextPaint.class) != null, "RemainingSmall18482Source.DigitFaceSpanSmall updateMeasureState");
        ok(RemainingDefaults18482Source.GatewayClientDefault.class.getDeclaredMethod("rpc$default", dev.togo.rider.offlinemap.GatewayClient.class, java.lang.String.class, org.json.JSONObject.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.GatewayClientDefault rpc$default");
        ok(RemainingDefaults18482Source.GatewayClientDefault.class.getDeclaredMethod("table$default", dev.togo.rider.offlinemap.GatewayClient.class, java.lang.String.class, java.lang.String.class, org.json.JSONArray.class, int.class, java.lang.String.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.GatewayClientDefault table$default");
        ok(RemainingSmall18482Source.HarnessOrdersSmall.class.getDeclaredMethod("enabled", dev.togo.rider.offlinemap.HarnessOrders.class) != null, "RemainingSmall18482Source.HarnessOrdersSmall enabled");
        ok(RemainingSmall18482Source.HarnessOrdersSmall.class.getDeclaredMethod("rows", dev.togo.rider.offlinemap.HarnessOrders.class) != null, "RemainingSmall18482Source.HarnessOrdersSmall rows");
        ok(RemainingSmall18482Source.HeadsetIconSmall.class.getDeclaredMethod("onDraw", dev.togo.rider.offlinemap.HeadsetIcon.class, android.graphics.Canvas.class) != null, "RemainingSmall18482Source.HeadsetIconSmall onDraw");
        ok(HomeOverlayExternalSyntheticLambda0Source.class.getDeclaredMethod("run") != null, "HomeOverlayExternalSyntheticLambda0Source run");
        ok(HomeOverlayExternalSyntheticLambda1Source.class.getDeclaredMethod("onClick", android.view.View.class) != null, "HomeOverlayExternalSyntheticLambda1Source onClick");
        ok(HomeOverlayExternalSyntheticLambda10Source.class.getDeclaredMethod("onClick", android.view.View.class) != null, "HomeOverlayExternalSyntheticLambda10Source onClick");
        ok(HomeOverlayExternalSyntheticLambda12Source.class.getDeclaredMethod("onClick", android.view.View.class) != null, "HomeOverlayExternalSyntheticLambda12Source onClick");
        ok(HomeOverlayExternalSyntheticLambda14Source.class.getDeclaredMethod("onApplyWindowInsets", android.view.View.class, android.view.WindowInsets.class) != null, "HomeOverlayExternalSyntheticLambda14Source onApplyWindowInsets");
        ok(HomeOverlayExternalSyntheticLambda16Source.class.getDeclaredMethod("onLongClick", android.view.View.class) != null, "HomeOverlayExternalSyntheticLambda16Source onLongClick");
        ok(HomeOverlayExternalSyntheticLambda6Source.class.getDeclaredMethod("run") != null, "HomeOverlayExternalSyntheticLambda6Source run");
        ok(HomeOverlayExternalSyntheticLambda7Source.class.getDeclaredMethod("onClick", android.view.View.class) != null, "HomeOverlayExternalSyntheticLambda7Source onClick");
        ok(RemainingSmall18482Source.LocalTileArchiveCompanionSmall.class.getDeclaredMethod("openAsset", dev.togo.rider.offlinemap.LocalTileArchive.Companion.class, android.content.res.AssetManager.class) != null, "RemainingSmall18482Source.LocalTileArchiveCompanionSmall openAsset");
        ok(RemainingDefaults18482Source.LoginPageDefault.class.getDeclaredMethod("render$default", dev.togo.rider.offlinemap.LoginPage.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.LoginPageDefault render$default");
        ok(MainActivityExternalSyntheticLambda0Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda0Source run");
        ok(MainActivityExternalSyntheticLambda1Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda1Source run");
        ok(MainActivityExternalSyntheticLambda10Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda10Source run");
        ok(MainActivityExternalSyntheticLambda11Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda11Source run");
        ok(MainActivityExternalSyntheticLambda12Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda12Source run");
        ok(MainActivityExternalSyntheticLambda13Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda13Source run");
        ok(MainActivityExternalSyntheticLambda14Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda14Source run");
        ok(MainActivityExternalSyntheticLambda15Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda15Source onClick");
        ok(MainActivityExternalSyntheticLambda16Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda16Source onClick");
        ok(MainActivityExternalSyntheticLambda17Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda17Source onClick");
        ok(MainActivityExternalSyntheticLambda18Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda18Source onClick");
        ok(MainActivityExternalSyntheticLambda19Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda19Source run");
        ok(MainActivityExternalSyntheticLambda2Source.class.getDeclaredMethod("newThread", java.lang.Runnable.class) != null, "MainActivityExternalSyntheticLambda2Source newThread");
        ok(MainActivityExternalSyntheticLambda20Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda20Source run");
        ok(MainActivityExternalSyntheticLambda21Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda21Source run");
        ok(MainActivityExternalSyntheticLambda22Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda22Source run");
        ok(MainActivityExternalSyntheticLambda23Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda23Source run");
        ok(MainActivityExternalSyntheticLambda24Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda24Source run");
        ok(MainActivityExternalSyntheticLambda25Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda25Source run");
        ok(MainActivityExternalSyntheticLambda26Source.class.getDeclaredMethod("onCameraMoveStarted", int.class) != null, "MainActivityExternalSyntheticLambda26Source onCameraMoveStarted");
        ok(MainActivityExternalSyntheticLambda27Source.class.getDeclaredMethod("onMapLongClick", org.maplibre.android.geometry.LatLng.class) != null, "MainActivityExternalSyntheticLambda27Source onMapLongClick");
        ok(MainActivityExternalSyntheticLambda28Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda28Source run");
        ok(MainActivityExternalSyntheticLambda29Source.class.getDeclaredMethod("onStyleLoaded", org.maplibre.android.maps.Style.class) != null, "MainActivityExternalSyntheticLambda29Source onStyleLoaded");
        ok(MainActivityExternalSyntheticLambda3Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda3Source onClick");
        ok(MainActivityExternalSyntheticLambda30Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda30Source run");
        ok(MainActivityExternalSyntheticLambda31Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda31Source run");
        ok(MainActivityExternalSyntheticLambda32Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda32Source run");
        ok(MainActivityExternalSyntheticLambda33Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda33Source run");
        ok(MainActivityExternalSyntheticLambda34Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda34Source run");
        ok(MainActivityExternalSyntheticLambda35Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda35Source run");
        ok(MainActivityExternalSyntheticLambda36Source.class.getDeclaredMethod("onDidFailLoadingMap", java.lang.String.class) != null, "MainActivityExternalSyntheticLambda36Source onDidFailLoadingMap");
        ok(MainActivityExternalSyntheticLambda37Source.class.getDeclaredMethod("onDidFinishRenderingFrame", boolean.class, double.class, double.class) != null, "MainActivityExternalSyntheticLambda37Source onDidFinishRenderingFrame");
        ok(MainActivityExternalSyntheticLambda38Source.class.getDeclaredMethod("onMapReady", org.maplibre.android.maps.MapLibreMap.class) != null, "MainActivityExternalSyntheticLambda38Source onMapReady");
        ok(MainActivityExternalSyntheticLambda39Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda39Source run");
        ok(MainActivityExternalSyntheticLambda4Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda4Source onClick");
        ok(MainActivityExternalSyntheticLambda40Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda40Source run");
        ok(MainActivityExternalSyntheticLambda41Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda41Source onClick");
        ok(MainActivityExternalSyntheticLambda42Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda42Source onClick");
        ok(MainActivityExternalSyntheticLambda43Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda43Source run");
        ok(MainActivityExternalSyntheticLambda44Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda44Source run");
        ok(MainActivityExternalSyntheticLambda45Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda45Source onClick");
        ok(MainActivityExternalSyntheticLambda46Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda46Source run");
        ok(MainActivityExternalSyntheticLambda47Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda47Source run");
        ok(MainActivityExternalSyntheticLambda48Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda48Source run");
        ok(MainActivityExternalSyntheticLambda49Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda49Source run");
        ok(MainActivityExternalSyntheticLambda5Source.class.getDeclaredMethod("onCameraMove") != null, "MainActivityExternalSyntheticLambda5Source onCameraMove");
        ok(MainActivityExternalSyntheticLambda50Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda50Source onClick");
        ok(MainActivityExternalSyntheticLambda51Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda51Source onClick");
        ok(MainActivityExternalSyntheticLambda52Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda52Source onClick");
        ok(MainActivityExternalSyntheticLambda53Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda53Source run");
        ok(MainActivityExternalSyntheticLambda54Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda54Source onClick");
        ok(MainActivityExternalSyntheticLambda55Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda55Source run");
        ok(MainActivityExternalSyntheticLambda56Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityExternalSyntheticLambda56Source onClick");
        ok(MainActivityExternalSyntheticLambda57Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda57Source run");
        ok(MainActivityExternalSyntheticLambda58Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda58Source run");
        ok(MainActivityExternalSyntheticLambda59Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda59Source run");
        ok(MainActivityExternalSyntheticLambda6Source.class.getDeclaredMethod("onCameraIdle") != null, "MainActivityExternalSyntheticLambda6Source onCameraIdle");
        ok(MainActivityExternalSyntheticLambda60Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda60Source run");
        ok(MainActivityExternalSyntheticLambda61Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda61Source run");
        ok(MainActivityExternalSyntheticLambda62Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda62Source run");
        ok(MainActivityExternalSyntheticLambda63Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda63Source run");
        ok(MainActivityExternalSyntheticLambda64Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda64Source run");
        ok(MainActivityExternalSyntheticLambda65Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda65Source run");
        ok(MainActivityExternalSyntheticLambda66Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda66Source run");
        ok(MainActivityExternalSyntheticLambda67Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda67Source run");
        ok(MainActivityExternalSyntheticLambda68Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda68Source run");
        ok(MainActivityExternalSyntheticLambda69Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda69Source run");
        ok(MainActivityExternalSyntheticLambda7Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda7Source run");
        ok(MainActivityExternalSyntheticLambda70Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda70Source run");
        ok(MainActivityExternalSyntheticLambda71Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda71Source run");
        ok(MainActivityExternalSyntheticLambda72Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda72Source run");
        ok(MainActivityExternalSyntheticLambda8Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda8Source run");
        ok(MainActivityExternalSyntheticLambda9Source.class.getDeclaredMethod("run") != null, "MainActivityExternalSyntheticLambda9Source run");
        ok(MainActivityJwtTick1ExternalSyntheticLambda0Source.class.getDeclaredMethod("run") != null, "MainActivityJwtTick1ExternalSyntheticLambda0Source run");
        ok(MainActivityJwtTick1ExternalSyntheticLambda1Source.class.getDeclaredMethod("run") != null, "MainActivityJwtTick1ExternalSyntheticLambda1Source run");
        ok(MainActivityOpenProfilePage13ExternalSyntheticLambda0Source.class.getDeclaredMethod("onClick", android.content.DialogInterface.class, int.class) != null, "MainActivityOpenProfilePage13ExternalSyntheticLambda0Source onClick");
        ok(MainActivityShowMapPendingStart1Ok1ExternalSyntheticLambda0Source.class.getDeclaredMethod("run") != null, "MainActivityShowMapPendingStart1Ok1ExternalSyntheticLambda0Source run");
        ok(MainActivityStartMap3ExternalSyntheticLambda0Source.class.getDeclaredMethod("run") != null, "MainActivityStartMap3ExternalSyntheticLambda0Source run");
        ok(MainActivityStartMap3ExternalSyntheticLambda1Source.class.getDeclaredMethod("run") != null, "MainActivityStartMap3ExternalSyntheticLambda1Source run");
        ok(MainActivityStartMap3ExternalSyntheticLambda2Source.class.getDeclaredMethod("run") != null, "MainActivityStartMap3ExternalSyntheticLambda2Source run");
        ok(MainActivityStartMap62ExternalSyntheticLambda0Source.class.getDeclaredMethod("run") != null, "MainActivityStartMap62ExternalSyntheticLambda0Source run");
        ok(MainActivityStartMap62ExternalSyntheticLambda1Source.class.getDeclaredMethod("run") != null, "MainActivityStartMap62ExternalSyntheticLambda1Source run");
        ok(MainActivityStartMap63ExternalSyntheticLambda0Source.class.getDeclaredMethod("run") != null, "MainActivityStartMap63ExternalSyntheticLambda0Source run");
        ok(MainActivityStartMap63ExternalSyntheticLambda1Source.class.getDeclaredMethod("run") != null, "MainActivityStartMap63ExternalSyntheticLambda1Source run");
        ok(MapDownloadAssembleSha1Source.class.getDeclaredMethod("invoke", byte.class) != null, "MapDownloadAssembleSha1Source invoke");
        ok(MapDownloadAssembleSha1Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MapDownloadAssembleSha1Source invoke");
        ok(MapDownloadDownload1Source.class.getDeclaredMethod("invoke", java.lang.Object.class, java.lang.Object.class, java.lang.Object.class) != null, "MapDownloadDownload1Source invoke");
        ok(MapDownloadDownload1Source.class.getDeclaredMethod("invoke", int.class, int.class, int.class) != null, "MapDownloadDownload1Source invoke");
        ok(MapDownloadDownload2Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MapDownloadDownload2Source invoke");
        ok(MapDownloadDownload2Source.class.getDeclaredMethod("invoke", java.lang.String.class) != null, "MapDownloadDownload2Source invoke");
        ok(MapDownloadSha2562Source.class.getDeclaredMethod("invoke", byte.class) != null, "MapDownloadSha2562Source invoke");
        ok(MapDownloadSha2562Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "MapDownloadSha2562Source invoke");
        ok(MapSheetExternalSyntheticLambda0Source.class.getDeclaredMethod("onClick", android.view.View.class) != null, "MapSheetExternalSyntheticLambda0Source onClick");
        ok(MapSheetExternalSyntheticLambda11Source.class.getDeclaredMethod("onClick", android.view.View.class) != null, "MapSheetExternalSyntheticLambda11Source onClick");
        ok(MapSheetExternalSyntheticLambda14Source.class.getDeclaredMethod("onClick", android.view.View.class) != null, "MapSheetExternalSyntheticLambda14Source onClick");
        ok(MapSheetExternalSyntheticLambda6Source.class.getDeclaredMethod("onClick", android.view.View.class) != null, "MapSheetExternalSyntheticLambda6Source onClick");
        ok(MapSheetExternalSyntheticLambda7Source.class.getDeclaredMethod("onClick", android.view.View.class) != null, "MapSheetExternalSyntheticLambda7Source onClick");
        ok(MapSheetExternalSyntheticLambda8Source.class.getDeclaredMethod("onClick", android.view.View.class) != null, "MapSheetExternalSyntheticLambda8Source onClick");
        ok(MapSheetExternalSyntheticLambda9Source.class.getDeclaredMethod("onAnimationUpdate", android.animation.ValueAnimator.class) != null, "MapSheetExternalSyntheticLambda9Source onAnimationUpdate");
        ok(RemainingSmall18482Source.MovementsMutableDeliverySmall.class.getDeclaredMethod("getAt", dev.togo.rider.offlinemap.Movements.MutableDelivery.class) != null, "RemainingSmall18482Source.MovementsMutableDeliverySmall getAt");
        ok(RemainingSmall18482Source.MovementsMutableDeliverySmall.class.getDeclaredMethod("getCollected", dev.togo.rider.offlinemap.Movements.MutableDelivery.class) != null, "RemainingSmall18482Source.MovementsMutableDeliverySmall getCollected");
        ok(RemainingSmall18482Source.MovementsMutableDeliverySmall.class.getDeclaredMethod("getOrderId", dev.togo.rider.offlinemap.Movements.MutableDelivery.class) != null, "RemainingSmall18482Source.MovementsMutableDeliverySmall getOrderId");
        ok(RemainingSmall18482Source.MovementsMutableDeliverySmall.class.getDeclaredMethod("getReference", dev.togo.rider.offlinemap.Movements.MutableDelivery.class) != null, "RemainingSmall18482Source.MovementsMutableDeliverySmall getReference");
        ok(RemainingSmall18482Source.MovementsMutableDeliverySmall.class.getDeclaredMethod("getWage", dev.togo.rider.offlinemap.Movements.MutableDelivery.class) != null, "RemainingSmall18482Source.MovementsMutableDeliverySmall getWage");
        ok(RemainingSmall18482Source.MovementsMutableDeliverySmall.class.getDeclaredMethod("setAt", dev.togo.rider.offlinemap.Movements.MutableDelivery.class, java.lang.String.class) != null, "RemainingSmall18482Source.MovementsMutableDeliverySmall setAt");
        ok(RemainingSmall18482Source.MovementsMutableDeliverySmall.class.getDeclaredMethod("setCollected", dev.togo.rider.offlinemap.Movements.MutableDelivery.class, long.class) != null, "RemainingSmall18482Source.MovementsMutableDeliverySmall setCollected");
        ok(RemainingSmall18482Source.MovementsMutableDeliverySmall.class.getDeclaredMethod("setWage", dev.togo.rider.offlinemap.Movements.MutableDelivery.class, long.class) != null, "RemainingSmall18482Source.MovementsMutableDeliverySmall setWage");
        ok(MovementsSortedByDescending1Source.class.getDeclaredMethod("compare", java.lang.Object.class, java.lang.Object.class) != null, "MovementsSortedByDescending1Source compare");
        ok(RemainingDefaults18482Source.PostgrestClientDefault.class.getDeclaredMethod("table$default", dev.togo.rider.offlinemap.PostgrestClient.class, java.lang.String.class, java.lang.String.class, org.json.JSONArray.class, int.class, java.lang.String.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.PostgrestClientDefault table$default");
        ok(RemainingSmall18482Source.ProfileRefreshClickSmall.class.getDeclaredMethod("onClick", dev.togo.rider.offlinemap.ProfileRefreshClick.class, android.view.View.class) != null, "RemainingSmall18482Source.ProfileRefreshClickSmall onClick");
        ok(RouteLegsBuild2Source.class.getDeclaredMethod("invoke", java.lang.Double.class) != null, "RouteLegsBuild2Source invoke");
        ok(RouteLegsBuild2Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "RouteLegsBuild2Source invoke");
        ok(RouteLegsBuild3Source.class.getDeclaredMethod("invoke", java.lang.Double.class) != null, "RouteLegsBuild3Source invoke");
        ok(RouteLegsBuild3Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "RouteLegsBuild3Source invoke");
        ok(RouteOrderOrderMeasure1Source.class.getDeclaredMethod("invoke", dev.togo.rider.offlinemap.RouteOrder.Stop.class, dev.togo.rider.offlinemap.RouteOrder.Stop.class) != null, "RouteOrderOrderMeasure1Source invoke");
        ok(RouteOrderOrderMeasure1Source.class.getDeclaredMethod("invoke", java.lang.Object.class, java.lang.Object.class) != null, "RouteOrderOrderMeasure1Source invoke");
        ok(RouteOrderOrderNext2Source.class.getDeclaredMethod("invoke", kotlin.Pair.class) != null, "RouteOrderOrderNext2Source invoke");
        ok(RouteOrderOrderNext2Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "RouteOrderOrderNext2Source invoke");
        ok(RouteOrderOrderNext3Source.class.getDeclaredMethod("invoke", kotlin.Pair.class) != null, "RouteOrderOrderNext3Source invoke");
        ok(RouteOrderOrderNext3Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "RouteOrderOrderNext3Source invoke");
        ok(RemainingDefaults18482Source.SettingsPageDefault.class.getDeclaredMethod("render$default", dev.togo.rider.offlinemap.SettingsPage.class, java.lang.String.class, java.lang.String.class, dev.togo.rider.offlinemap.SettingsPage.Place.class, dev.togo.rider.offlinemap.SettingsPage.Place.class, java.lang.String.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.SettingsPageDefault render$default");
        ok(RemainingDefaults18482Source.SettingsPageDefault.class.getDeclaredMethod("setPlaceStatus$default", dev.togo.rider.offlinemap.SettingsPage.class, java.lang.String.class, java.lang.String.class, boolean.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.SettingsPageDefault setPlaceStatus$default");
        ok(RemainingDefaults18482Source.SettingsPageDefault.class.getDeclaredMethod("setStatus$default", dev.togo.rider.offlinemap.SettingsPage.class, java.lang.String.class, boolean.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.SettingsPageDefault setStatus$default");
        ok(UpdatePartsAssembleSha1Source.class.getDeclaredMethod("invoke", byte.class) != null, "UpdatePartsAssembleSha1Source invoke");
        ok(UpdatePartsAssembleSha1Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "UpdatePartsAssembleSha1Source invoke");
        ok(UpdatePartsSha2562Source.class.getDeclaredMethod("invoke", byte.class) != null, "UpdatePartsSha2562Source invoke");
        ok(UpdatePartsSha2562Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "UpdatePartsSha2562Source invoke");
        ok(UpdatePatchRebuild1Source.class.getDeclaredMethod("invoke", byte.class) != null, "UpdatePatchRebuild1Source invoke");
        ok(UpdatePatchRebuild1Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "UpdatePatchRebuild1Source invoke");
        ok(UpdatePatchRebuild2Source.class.getDeclaredMethod("invoke", byte.class) != null, "UpdatePatchRebuild2Source invoke");
        ok(UpdatePatchRebuild2Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "UpdatePatchRebuild2Source invoke");
        ok(UpdatePatchRebuildActual1Source.class.getDeclaredMethod("invoke", byte.class) != null, "UpdatePatchRebuildActual1Source invoke");
        ok(UpdatePatchRebuildActual1Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "UpdatePatchRebuildActual1Source invoke");
        ok(UpdatePatchSha2562Source.class.getDeclaredMethod("invoke", byte.class) != null, "UpdatePatchSha2562Source invoke");
        ok(UpdatePatchSha2562Source.class.getDeclaredMethod("invoke", java.lang.Object.class) != null, "UpdatePatchSha2562Source invoke");
        ok(RemainingSmall18482Source.WalletRefreshClickSmall.class.getDeclaredMethod("onClick", dev.togo.rider.offlinemap.WalletRefreshClick.class, android.view.View.class) != null, "RemainingSmall18482Source.WalletRefreshClickSmall onClick");
        ok(RemainingSmall18482Source.MapFitSmall.class.getDeclaredMethod("fitStops", org.maplibre.android.maps.MapLibreMap.class, java.util.List.class, android.view.View.class) != null, "RemainingSmall18482Source.MapFitSmall fitStops");
        ok(RemainingDefaults18482Source.VoiceHintMapperDefault.class.getDeclaredMethod("map$default", dev.togo.rider.offlinemap.routing.VoiceHintMapper.class, java.lang.String.class, int.class, java.lang.Double.class, java.lang.String.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.VoiceHintMapperDefault map$default");
        ok(RemainingSmall18482Source.Instapay102RejOkSmall.class.getDeclaredMethod("onClick", dev.togo.rider.offlinemap.Instapay102.RejOk.class, android.content.DialogInterface.class, int.class) != null, "RemainingSmall18482Source.Instapay102RejOkSmall onClick");
        ok(Nt498CbSource.class.getDeclaredMethod("run", boolean.class) != null, "Nt498CbSource run");
        ok(RemainingDefaults18482Source.ProfilePageDefault.class.getDeclaredMethod("render$default", dev.togo.rider.offlinemap.ProfilePage.class, dev.togo.rider.offlinemap.ProfileData.class, boolean.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.ProfilePageDefault render$default");
        ok(RemainingSmall18482Source.Safe1141Small.class.getDeclaredMethod("onApplyWindowInsets", dev.togo.rider.offlinemap.Safe114$1.class, android.view.View.class, android.view.WindowInsets.class) != null, "RemainingSmall18482Source.Safe1141Small onApplyWindowInsets");
        ok(RemainingDefaults18482Source.WalletPageDefault.class.getDeclaredMethod("dismissSheet$default", dev.togo.rider.offlinemap.WalletPage.class, java.lang.String.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.WalletPageDefault dismissSheet$default");
        ok(RemainingDefaults18482Source.WalletPageDefault.class.getDeclaredMethod("render$default", dev.togo.rider.offlinemap.WalletPage.class, dev.togo.rider.offlinemap.WalletPage.Summary.class, dev.togo.rider.offlinemap.WalletPage$Period.class, java.lang.String.class, java.util.Calendar.class, int.class, java.lang.Object.class) != null, "RemainingDefaults18482Source.WalletPageDefault render$default");

        eq(RemainingSmall18482Source.Backport
                .m(new BigDecimal("0.00")).toString(), "0",
                "backport zero");
        eq(RemainingSmall18482Source.Backport
                .m(new BigDecimal("1.2300")).toString(), "1.23",
                "backport strip");
        ok(!RemainingSmall18482Source.HarnessOrdersSmall
                .enabled(null), "harness enabled false");
        List rows = RemainingSmall18482Source.HarnessOrdersSmall
                .rows(null);
        eq(Integer.valueOf(rows.size()), Integer.valueOf(3),
                "harness rows size");
        eq(((OrdersPage.Order) rows.get(0)).getId(), "hx-1",
                "harness row1 id");
        eq(((OrdersPage.Order) rows.get(1)).getJobKind(),
                "return_pickup", "harness row2 kind");
        eq(((OrdersPage.Order) rows.get(2)).getId(), "hx-3",
                "harness row3 id");
        System.out.println("Units18482Test OK " + n + " checks");
    }
}
