package dev.togo.rider.source18419;

import android.content.Context;
import android.util.Log;
import dev.togo.rider.offlinemap.Assignments;
import dev.togo.rider.offlinemap.BreakFlag;
import dev.togo.rider.offlinemap.EtaFmt;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapSheetOrder;
import dev.togo.rider.offlinemap.NextShift;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.ReturnPoint;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.RouteLegs;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.offlinemap.nav.NavDestination;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/** 18480: renderMapSheet من الرئيسي MainActivity (خام
 * 1,675 سطر smali في tree179) منقولة حرفيًا؛ الغلاف في
 * MainActivity.smali بنفس التوقيع والأعلام يفوّض لهذه
 * static. فشل jadx177 كليًا فأُعيدت من smali عبر jadx180
 * --show-bad-code/-m simple مع مراجعة smali: noLocationAll
 * = متبقٍ غير فارغ ولا واحد بإحداثيين كاملين، وذيل
 * BreakFlag بعد NEXT_STOP/default فقط، وباقي البطاقات
 * ترجع مباشرة. الحقول تبقى في الرئيسي عبر access$get$p
 * (قائمة + جديدة موثقة في patch180) وcurrentOrder العامة
 * مباشرة. الممنوعات والخريطة والمطوية حرفيًا بلا تغيير
 * شكل/أداء. رفع علم فقط: private final -> public static. */
public final class MainActivityRenderMapSheetSource {
    private MainActivityRenderMapSheetSource() {
    }

    public static void renderMapSheet(MainActivity self) {
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
        if (homeOverlay == null) {
            return;
        }
        boolean work = MainActivity.access$getOpenShiftId$p(self) != null
                || MainActivity.access$getCanOperate$p(self);
        Context context = (Context) self;
        if (work != RiderProfile.INSTANCE.working(context)) {
            RiderProfile.INSTANCE.saveWorking(context, work);
        }
        Log.i(MainActivity.TAG, "work-source server open_shift="
                + (MainActivity.access$getOpenShiftId$p(self) != null)
                + " can_operate="
                + MainActivity.access$getCanOperate$p(self)
                + " work=" + work + " local_synced="
                + RiderProfile.INSTANCE.working(context));
        Object obj = null;
        Iterator it = MainActivity.access$getStopOrders$p(self)
                .iterator();
        while (it.hasNext()) {
            obj = it.next();
            OrdersPage.Order order = (OrdersPage.Order) obj;
            if (!order.getDone()
                    && (MainActivity.access$getCurrentOrderId$p(self)
                            == null
                        || Intrinsics.areEqual(order.getId(),
                            MainActivity.access$getCurrentOrderId$p(
                                    self)))
                    && order.getLat() != null) {
                break;
            }
            obj = null;
        }
        OrdersPage.Order next = (OrdersPage.Order) obj;
        if (next == null) {
            Object obj2 = null;
            Iterator it2 = MainActivity.access$getStopOrders$p(self)
                    .iterator();
            while (it2.hasNext()) {
                obj2 = it2.next();
                OrdersPage.Order order = (OrdersPage.Order) obj2;
                if (!order.getDone() && order.getLat() != null) {
                    break;
                }
                obj2 = null;
            }
            next = (OrdersPage.Order) obj2;
        }
        List stopOrders = MainActivity.access$getStopOrders$p(self);
        int left;
        if ((stopOrders instanceof Collection)
                && stopOrders.isEmpty()) {
            left = 0;
        } else {
            Iterator it3 = stopOrders.iterator();
            int count = 0;
            while (it3.hasNext()) {
                if (!((OrdersPage.Order) it3.next()).getDone()
                        && ++count < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            left = count;
        }
        boolean brk = BreakFlag.INSTANCE.isOn(context);
        boolean shiftKnown =
                MainActivity.access$getOpenShiftId$p(self) != null
                || MainActivity.access$getShiftStartsAtMillis$p(self)
                        > 0;
        String loadedFrom =
                MainActivity.access$getOrdersLoadedFrom$p(self);
        boolean hasData = loadedFrom != null;
        boolean booting = loadedFrom == null
                && MainActivity.access$getOrdersError$p(self) == null;
        boolean loadError =
                MainActivity.access$getOrdersError$p(self) != null;
        boolean membershipLag =
                !MainActivity.access$getOrdersAdmin$p(self).isEmpty()
                && MainActivity.access$getStopOrders$p(self).isEmpty();
        boolean hasNextStop = next != null;
        int done;
        if ((stopOrders instanceof Collection)
                && stopOrders.isEmpty()) {
            done = 0;
        } else {
            Iterator it4 = stopOrders.iterator();
            int count = 0;
            while (it4.hasNext()) {
                if (((OrdersPage.Order) it4.next()).getDone()
                        && ++count < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            done = count;
        }
        ArrayList remaining = new ArrayList();
        for (Object item : stopOrders) {
            if (!((OrdersPage.Order) item).getDone()) {
                remaining.add(item);
            }
        }
        boolean noLocationAll = false;
        if (!remaining.isEmpty()) {
            noLocationAll = true;
            for (Object item : remaining) {
                OrdersPage.Order order = (OrdersPage.Order) item;
                if (order.getLat() != null
                        && order.getLng() != null) {
                    noLocationAll = false;
                    break;
                }
            }
        }
        NavDestination destination =
                MainActivity.access$getCurrentDestination$p(self);
        MapSheetOrder.Facts facts = new MapSheetOrder.Facts(work, brk,
                shiftKnown, hasData, booting, loadError,
                membershipLag, hasNextStop, left, done,
                Intrinsics.areEqual(destination != null
                        ? destination.getSid() : null, "ret"),
                MainActivityNavSource.routeLockGap(self),
                noLocationAll);
        MapSheetOrder.Card choose =
                MapSheetOrder.INSTANCE.choose(facts);
        Log.i(MainActivity.TAG, "map-card choose=" + choose
                + " source=" + MapSheetOrder.INSTANCE.source(choose)
                + " work=" + work + " left=" + left + " data="
                + facts.getHasData() + " next="
                + facts.getHasNextStop());
        switch (dev.togo.rider.offlinemap.MainActivity$WhenMappings
                .$EnumSwitchMapping$0[choose.ordinal()]) {
            case 1:
                homeOverlay.showBreakCard();
                return;
            case 2:
                if (NextShift.Companion.of(
                        MainActivity.access$getOrdersLoadedFrom$p(self)
                                != null,
                        MainActivity.access$getCanOperateNow$p(self),
                        MainActivity.access$getOpenShiftId$p(self),
                        MainActivity.access$getCanStartNow$p(self),
                        MainActivity.access$getAdminWorkNow$p(self),
                        MainActivity.access$getShiftCardStartMillis$p(
                                self),
                        MainActivity.access$getShiftCardEndMillis$p(
                                self),
                        MainActivity
                                .access$getShiftCardServerNowMillis$p(
                                        self),
                        MainActivity
                                .access$getShiftCardCheckedAtMillis$p(
                                        self),
                        MainActivity.access$getPlannedOrdersCount$p(
                                self),
                        System.currentTimeMillis()) != null) {
                    homeOverlay.showShiftCard();
                } else {
                    homeOverlay.showNoShiftCard();
                }
                return;
            case 3:
                homeOverlay.hideMapSheet();
                return;
            case 4:
                homeOverlay.showPreparingCard(left);
                return;
            case 5:
                homeOverlay.showNoLocationCard(left);
                return;
            case 6:
                homeOverlay.showLockGapCard();
                return;
            case 7:
                homeOverlay.showReturnPointCard("");
                return;
            case 8:
                homeOverlay.showDoneCard(
                        ReturnPoint.INSTANCE.load(context) != null);
                return;
            case 9:
                homeOverlay.showNoNextOrder(
                        ReturnPoint.INSTANCE.load(context) != null);
                return;
            case 10:
                homeOverlay.setWorking(work);
                homeOverlay.setShiftOpen(
                        MainActivity.access$getOpenShiftId$p(self)
                                != null);
                MainActivity.access$renderShiftOrNextCard(self,
                        homeOverlay);
                return;
            case 11:
                if (next == null) {
                    homeOverlay.hideMapSheet();
                    break;
                }
                boolean near = Intrinsics.areEqual(
                        MainActivity.access$getLastNear$p(self), true)
                        && Intrinsics.areEqual(next.getId(),
                            MainActivity.access$getCurrentOrderId$p(
                                    self));
                String name =
                        RiderName.INSTANCE.clean(next.getCustomerName());
                if (name == null) {
                    name = "عميل";
                }
                String phone =
                        RiderName.INSTANCE.clean(next.getPhone());
                String[] parts = new String[3];
                parts[0] = RiderName.INSTANCE.clean(next.getAddress());
                String buildingPart =
                        RiderName.INSTANCE.clean(next.getBuilding());
                parts[1] = buildingPart != null
                        ? "عمارة " + buildingPart : null;
                String apartmentPart =
                        RiderName.INSTANCE.clean(next.getApartment());
                parts[2] = apartmentPart != null
                        ? "شقة " + apartmentPart : null;
                String address = CollectionsKt.joinToString$default(
                        CollectionsKt.listOfNotNull(parts), "، ",
                        (CharSequence) null, (CharSequence) null, 0,
                        (CharSequence) null, (Function1) null, 62,
                        (Object) null);
                String building =
                        RiderName.INSTANCE.clean(next.getBuilding());
                String apartment =
                        RiderName.INSTANCE.clean(next.getApartment());
                String invoice =
                        RiderName.INSTANCE.clean(next.getReference());
                String dueText =
                        MainActivityHelpersSource.dueText(self, next);
                Long dueMinor = next.getDueMinor();
                boolean cash = (dueMinor != null
                        ? dueMinor.longValue() : 0L) > 0;
                String details = RiderName.INSTANCE.clean(
                        next.getOrderDetails());
                boolean pickup = Intrinsics.areEqual(next.getJobKind(),
                        "return_pickup");
                String holdStatus;
                if (MainActivity.access$getRouteHold$p(self)) {
                    holdStatus =
                            MainActivity.access$getRouteHoldStatus$p(
                                    self);
                    if (holdStatus == null) {
                        holdStatus = "unknown_pending_review";
                    }
                } else {
                    holdStatus = null;
                }
                String waitUntil =
                        MainActivity.access$getRouteWaitUntil$p(self);
                String waitReason =
                        MainActivity.access$getRouteWaitReason$p(self);
                String notBefore = next.getNotBefore();
                String eta = "";
                RouteLegs.Plan plan =
                        MainActivity.access$getRoutePlan$p(self);
                if (plan == null) {
                    MainActivityNavSource.rebuildRouteLegs(self);
                } else if (MainActivity
                                .access$getRoutePlanHasOrigin$p(self)
                        && stopOrders != null) {
                    ArrayList located = new ArrayList();
                    for (Object item : stopOrders) {
                        OrdersPage.Order order =
                                (OrdersPage.Order) item;
                        if (!order.getDone() && order.getLat() != null
                                && order.getLng() != null) {
                            located.add(item);
                        }
                    }
                    Object orNull;
                    if (Intrinsics.areEqual(
                                MainActivityHelpersSource
                                        .legsSignature(self, located),
                                MainActivity.access$getRoutePlanSig$p(
                                        self))
                            && !located.isEmpty()
                            && Intrinsics.areEqual(
                                ((OrdersPage.Order) located.get(0))
                                        .getId(), next.getId())
                            && (orNull = CollectionsKt.getOrNull(
                                    plan.getDistances(), 0)) != null) {
                        double distance =
                                ((Double) orNull).doubleValue();
                        eta = EtaFmt.sheetTxt(
                                SpeedModel.effSec(distance), distance);
                    }
                }
                MainActivity.currentOrder = next;
                // 18396: admin note, never overwrite eta
                Assignments.currentAdminNote91 = next.adminNote91;
                homeOverlay.showNextStop(name, eta, phone, address,
                        building, apartment, invoice, dueText, cash,
                        details, near, false, pickup, holdStatus,
                        waitUntil, waitReason, notBefore);
                MainActivityNavSource.nav053EnsureStartButton(self,
                        next);
                Long dueMinor2 = next.getDueMinor();
                Log.i(MainActivity.TAG, "map-sheet id=" + next.getId()
                        + " near=" + near + " cash="
                        + ((dueMinor2 != null
                                ? dueMinor2.longValue() : 0L) > 0)
                        + " lat=" + (next.getLat() != null));
                break;
            default:
                break;
        }
        if (BreakFlag.INSTANCE.isOn(self)) {
            HomeOverlay home = MainActivity.access$getHome$p(self);
            if (home != null) {
                home.showBreakCard();
            }
        }
    }
}
