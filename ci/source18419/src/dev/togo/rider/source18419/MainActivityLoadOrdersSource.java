package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda46;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda64;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda65;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda71;
import dev.togo.rider.offlinemap.MainActivity$loadOrders$2$9$2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import dev.togo.rider.offlinemap.Assignments;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.Capsule498;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.Fetch92;
import dev.togo.rider.offlinemap.First102;
import dev.togo.rider.offlinemap.HarnessOrders;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda46;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda64;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda65;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda71;
import dev.togo.rider.offlinemap.MainActivity$loadOrders$2$9$2;
import dev.togo.rider.offlinemap.Movements;
import dev.togo.rider.offlinemap.NewOrderAlert;
import dev.togo.rider.offlinemap.Offline102;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.PerformanceRating;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.SessionGate;
import dev.togo.rider.offlinemap.ShiftAlarm;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.offlinemap.ZoneColor;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.Style;

/** 18480: loadOrders ومجموعتها من الرئيسي MainActivity
 * (خام 4,430 سطر smali/8 methods في tree179) منقولة
 * حرفيًا؛ الغلافات في MainActivity.smali بنفس التوقيعات
 * والأعلام تفوّض لهذه static. فشل jadx177 كليًا في
 * orig110×2 (3,969 سطرًا) فأُعيدتا من smali عبر jadx180
 * --show-bad-code/-m simple مع مراجعة smali لكل فرع
 * (admin_work||admin_work_enabled، وmissing block
 * num3<=(num2?:0)، وrunCatching shift-card). عيب أصلي
 * محفوظ وقراره لطارق: part ترجع "-" عند غير null وتفك
 * null كما في smali حرفيًا. الداخليات Lambda46/64/65/71
 * وloadOrders$2$9$2 غلافاتها قائمة بنفس أسرها. الحقول
 * تبقى في الرئيسي عبر access$get/set$p (قائمة + جديدة
 * موثقة في patch180؛ ratingJson العامة مباشرة).
 * الممنوعات والمطوية حرفيًا بلا تغيير شكل/أداء. رفع علم
 * فقط: private final -> public static في السورس. */
public final class MainActivityLoadOrdersSource {
    private MainActivityLoadOrdersSource() {
    }

    public static void loadOrders(MainActivity self) {
        if (MainActivity.access$getOrdersReading$p(self)) {
            Log.i(MainActivity.TAG,
                    "orders-read skip reason=already-reading");
            return;
        }
        MainActivity.access$setOrdersReading$p(self, true);
        Fetch92.onLoading(self);
        if (HarnessOrders.INSTANCE.enabled()) {
            self.runOnUiThread(
                    new MainActivity$$ExternalSyntheticLambda64(self,
                            HarnessOrders.INSTANCE.rows()));
            return;
        }
        Thread thread = new Thread(
                new MainActivity$$ExternalSyntheticLambda65(self),
                "rider-orders-read");
        thread.setDaemon(true);
        thread.start();
    }

    public static void loadOrders$lambda$184(MainActivity self,
            List rows) {
        Intrinsics.checkNotNullParameter(self, "this$0");
        Intrinsics.checkNotNullParameter(rows, "$rows");
        MainActivity.access$setOrdersReading$p(self, false);
        MainActivity.access$setStopOrders$p(self,
                Capsule498.applyPick(
                        MainActivityDeliverySource.visitOrder(self,
                                rows, null)));
        MainActivity.access$setDeliveryLog$p(self,
                CollectionsKt.emptyList());
        MainActivity.access$setOrdersError$p(self, null);
        MainActivity.access$setOrdersLoadedFrom$p(self, "harness");
        MainActivity.access$refreshOpenPeek(self);
        MainActivity.access$setHeldReturns$p(self,
                CollectionsKt.emptyList());
        MainActivity.access$setOrdersAdmin$p(self,
                CollectionsKt.emptyList());
        MainActivity.access$setOrdersPageIndex$p(self, 0);
        HomeOverlay home = MainActivity.access$getHome$p(self);
        if (home != null) {
            home.setHeldReturns(CollectionsKt.emptyList());
        }
        Log.i(MainActivity.TAG,
                "harness-orders injected=" + rows.size());
        Log.i(MainActivity.TAG, "orders-open rows=" + rows.size()
                + " source=harness");
        OrdersPage ordersPage =
                MainActivity.access$getOrdersPage$p(self);
        if (ordersPage != null) {
            OrdersPage.render$default(ordersPage,
                    MainActivityPagesSource.pageOrders(self,
                            MainActivity.access$getOrdersFilter$p(
                                    self)),
                    MainActivity.access$getOrdersFilter$p(self), "",
                    MainActivity.access$getOrdersDate$p(self),
                    MainActivityHelpersSource.deliveryCounts(self),
                    MainActivity.access$getOrdersError$p(self),
                    MainActivity.access$getOrdersAdmin$p(self),
                    MainActivity.access$getOrdersPageIndex$p(self),
                    (List) null,
                    MainActivityHelpersSource.routeNumbers(self),
                    MainActivityHelpersSource.routeTravel(self),
                    MainActivity.access$getDeliveryLog$p(self), 256,
                    (Object) null);
        }
        MainActivityNavSource.drawPill(self);
        MapLibreMap mapRef = MainActivity.access$getMapRef$p(self);
        Style style;
        if (mapRef == null || (style = mapRef.getStyle()) == null) {
            return;
        }
        MainActivity.access$renderStops(self, style);
    }

    public static void loadOrders$lambda$234(MainActivity self) {
        try {
            loadOrders$lambda$234$orig110(self);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard110 loadOrders", th);
            MainActivity.access$setOrdersReading$p(self, false);
            MainActivity.access$guardDiag110(self, "loadOrders", th);
        }
    }

    public static void loadOrders$lambda$234$lambda$233(
            MainActivity self, DataApiClient$Outcome outcome,
            String str, List list, Assignments$Result result,
            JSONObject jSONObject, boolean z, Integer num,
            boolean z2, Integer num2, boolean z3,
            DataApiClient$Outcome outcome2) {
        try {
            loadOrders$lambda$234$lambda$233$orig110(self, outcome,
                    str, list, result, jSONObject, z, num, z2, num2,
                    z3, outcome2);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard110 loadOrdersUI", th);
            MainActivity.access$setOrdersReading$p(self, false);
            MainActivity.access$guardDiag110(self, "loadOrdersUI",
                    th);
        }
    }

    public static void loadOrders$lambda$234$lambda$233$lambda$199(
            MainActivity self) {
        Intrinsics.checkNotNullParameter(self, "this$0");
        loadOrders(self);
    }

    public static String loadOrders$lambda$234$part(
            JSONObject jSONObject, String str) {
        JSONObject part;
        if (jSONObject != null) {
            JSONObject components =
                    jSONObject.optJSONObject("components");
            if (components != null) {
                jSONObject = components;
            }
            part = jSONObject.optJSONObject(str);
        } else {
            part = null;
        }
        // عيب أصلي محفوظ حرفيًا من smali (if-eqz): غير null
        // يرجع "-" وnull يُفك في السطر التالي. قراره لطارق.
        if (part != null) {
            return "-";
        }
        String state = part.optString("state");
        String result = state.length() != 0 ? state : "-";
        String model = part.has("model") ? part.optString("model")
                : "";
        Intrinsics.checkNotNull(model);
        if (model.length() != 0) {
            return result + "/m" + model;
        }
        Intrinsics.checkNotNull(result);
        return result;
    }

    public static void loadOrders$lambda$234$orig110(
            MainActivity self) throws org.json.JSONException {
        Intrinsics.checkNotNullParameter(self, "this$0");
        Context context = (Context) self;
        String jwt = SessionGate.INSTANCE.ensureFresh(context);
        if (jwt == null) {
            jwt = new AuthClient(context).refreshJwt(context);
        }
        if (jwt == null || StringsKt.isBlank(jwt)) {
            MainActivity.access$setOrdersReading$p(self, false);
            Log.i(MainActivity.access$getDATA_TAG$p(self),
                    "orders-read skip reason=no-session");
            Fetch92.onNoSession(self);
            return;
        }
        DataApiClient$Outcome state = new DataApiClient(jwt).state();
        JSONObject stateOf = Assignments.INSTANCE.stateOf(
                state.getRow());
        ZoneColor.apply(stateOf);
        SpeedModel.applyState(stateOf);
        Assignments$Result parsed =
                Assignments.INSTANCE.parseDetailed(stateOf);
        List log = Movements.INSTANCE.of(stateOf);
        Integer today = (Integer) Movements.INSTANCE.counts(log)
                .get(MainActivityHelpersSource.ordersDayKey(self));
        Log.i(MainActivity.access$getDATA_TAG$p(self),
                "delivery-log rows=" + log.size() + " days="
                + Movements.INSTANCE.counts(log).size() + " today="
                + (today != null ? today.intValue() : 0));
        String planId = "-";
        if (stateOf != null) {
            String text = MainActivityHelpersSource.text(self, stateOf,
                    "plan_id");
            if (text != null) {
                planId = text.length() == 0 ? "-" : text;
            }
        }
        String startsAt = "-";
        if (stateOf != null) {
            String text = MainActivityHelpersSource.text(self, stateOf,
                    "starts_at");
            if (text != null) {
                startsAt = text.length() == 0 ? "-" : text;
            }
        }
        String endsAt = "-";
        if (stateOf != null) {
            String text = MainActivityHelpersSource.text(self, stateOf,
                    "ends_at");
            if (text != null) {
                endsAt = text.length() == 0 ? "-" : text;
            }
        }
        Log.i(MainActivity.access$getDATA_TAG$p(self),
                "state-plan id=" + planId + " starts_at=" + startsAt
                + " ends_at=" + endsAt);
        JSONObject counterParams = new JSONObject().put("p",
                new JSONObject());
        Intrinsics.checkNotNullExpressionValue(counterParams,
                "put(...)");
        DataApiClient$Outcome counter = new DataApiClient(jwt)
                .rpc("rider_success_counter", counterParams);
        JSONObject cardParams = new JSONObject().put("p",
                new JSONObject());
        Intrinsics.checkNotNullExpressionValue(cardParams, "put(...)");
        DataApiClient$Outcome card = new DataApiClient(jwt)
                .rpc("rider_shift_card", cardParams);
        // runCatching shift-card كما الأصل: أي Throwable يتحول
        // Failure ثم log بعدها والباقي يكمل.
        Object cardResult;
        try {
            JSONObject row = card.getRow();
            if (row != null) {
                JSONObject result = row.optJSONObject("result");
                if (result != null) {
                    JSONObject data = result.optJSONObject("data");
                    if (data != null) {
                        row = data;
                    }
                }
            }
            JSONObject plan = row != null ? row.optJSONObject("plan")
                    : null;
            JSONObject openShift = row != null
                    ? row.optJSONObject("open_shift") : null;
            String planStart = null;
            if (plan != null) {
                String opt = plan.optString("starts_at");
                if (opt != null) {
                    Intrinsics.checkNotNull(opt);
                    planStart = StringsKt.isBlank(opt) ? null : opt;
                }
            }
            String planEnd = null;
            if (plan != null) {
                String opt = plan.optString("ends_at");
                if (opt != null) {
                    Intrinsics.checkNotNull(opt);
                    planEnd = StringsKt.isBlank(opt) ? null : opt;
                }
            }
            String openShiftEnds = null;
            if (openShift != null) {
                String opt = openShift.optString("readiness_ends_at");
                if (opt != null) {
                    Intrinsics.checkNotNull(opt);
                    openShiftEnds = StringsKt.isBlank(opt) ? null
                            : opt;
                }
            }
            int orderCount = plan != null
                    ? plan.optInt("order_count", -1) : -1;
            String serverNow = "-";
            if (row != null) {
                String opt = row.optString("server_now");
                if (opt != null) {
                    Intrinsics.checkNotNull(opt);
                    serverNow = StringsKt.isBlank(opt) ? "-" : opt;
                }
            }
            Log.i(MainActivity.TAG, "shift-card plan_start="
                    + (planStart != null ? planStart : "-")
                    + " plan_end=" + (planEnd != null ? planEnd : "-")
                    + " open_shift_ends="
                    + (openShiftEnds != null ? openShiftEnds : "-")
                    + " order_count=" + orderCount + " server_now="
                    + serverNow);
            MainActivity.access$setShiftCardStartMillis$p(self,
                    MainActivityHelpersSource.parseWhen(self,
                            planStart != null ? planStart : ""));
            String endText = openShiftEnds != null ? openShiftEnds
                    : (planEnd != null ? planEnd : "");
            MainActivity.access$setShiftCardEndMillis$p(self,
                    MainActivityHelpersSource.parseWhen(self, endText));
            String serverNowText = "";
            if (row != null) {
                String opt = row.optString("server_now");
                if (opt != null) {
                    serverNowText = opt;
                }
            }
            long serverNowMillis = MainActivityHelpersSource
                    .parseWhen(self, serverNowText);
            MainActivity.access$setShiftCardServerNowMillis$p(self,
                    serverNowMillis);
            MainActivity.access$setShiftCardCheckedAtMillis$p(self,
                    serverNowMillis > 0 ? System.currentTimeMillis()
                            : 0L);
            cardResult = Unit.INSTANCE;
        } catch (Throwable th) {
            cardResult = ResultKt.createFailure(th);
        }
        Throwable cardFailure = cardResult instanceof Result.Failure
                ? ((Result.Failure) cardResult).exception : null;
        if (cardFailure != null) {
            Log.w(MainActivity.TAG, "shift-card parse failed: "
                    + cardFailure.getMessage());
        }
        JSONObject ratingParams = new JSONObject().put("p",
                new JSONObject());
        Intrinsics.checkNotNullExpressionValue(ratingParams,
                "put(...)");
        DataApiClient$Outcome rating = new DataApiClient(jwt)
                .rpc("rider_weekly_rating_score", ratingParams);
        if (rating.getOk()) {
            JSONObject ratingState =
                    Assignments.INSTANCE.stateOf(rating.getRow());
            String score = "null";
            if (ratingState != null) {
                Object opt = ratingState.opt("score");
                if (opt != null && opt.toString() != null) {
                    score = opt.toString();
                }
            }
            String shiftPart = loadOrders$lambda$234$part(ratingState,
                    "shift_start");
            String workPart = loadOrders$lambda$234$part(ratingState,
                    "work_execution");
            String recordPart = loadOrders$lambda$234$part(
                    ratingState, "recording_accuracy");
            self.ratingJson = ratingState;
            MainActivity.access$setRatingScore$p(self, score);
            MainActivity.access$setRatingShift$p(self, shiftPart);
            MainActivity.access$setRatingWork$p(self, workPart);
            MainActivity.access$setRatingRecord$p(self, recordPart);
            String breakPart = loadOrders$lambda$234$part(ratingState,
                    "break_excess");
            String status = "-";
            if (ratingState != null) {
                String opt = ratingState.optString("score_status");
                if (opt != null
                        && StringsKt.take(opt, 40) != null) {
                    status = StringsKt.take(opt, 40);
                }
            }
            int measured = -1;
            int unmeasured = -1;
            if (ratingState != null) {
                JSONObject shiftStart =
                        ratingState.optJSONObject("shift_start");
                if (shiftStart != null) {
                    measured = shiftStart.optInt("shifts_measured",
                            -1);
                    unmeasured = shiftStart.optInt(
                            "shifts_unmeasured", -1);
                }
            }
            Log.i(MainActivity.TAG, "rating-official score=" + score
                    + " shift_start=" + shiftPart + " work=" + workPart
                    + " recording=" + recordPart + " break_excess="
                    + breakPart + " status=" + status + " measured="
                    + measured + "/" + unmeasured);
        } else {
            Log.i(MainActivity.TAG, "rating-official unavailable code="
                    + rating.getError());
        }
        JSONObject counterRow = counter.getRow();
        JSONObject counterState = counterRow != null
                ? Assignments.INSTANCE.stateOf(counterRow) : null;
        boolean counterAvailable = counter.getOk()
                && counterState != null
                && counterState.optBoolean("available", false);
        Integer total;
        Integer month;
        if (!counterAvailable) {
            total = Integer.valueOf(-1);
            month = Integer.valueOf(-1);
        } else if (counterState != null) {
            total = Integer.valueOf(
                    counterState.optInt("total_success", -1));
            month = Integer.valueOf(
                    counterState.optInt("month_success", -1));
        } else {
            total = null;
            month = null;
        }
        boolean totalKnown = total != null && total.intValue() >= 0;
        boolean monthKnown = month != null && month.intValue() >= 0
                && (!totalKnown
                    || month.intValue()
                            <= (total != null ? total.intValue() : 0));
        self.runOnUiThread(new MainActivity$$ExternalSyntheticLambda71(
                self, state, jwt, log, parsed, stateOf, totalKnown,
                total, monthKnown, month, counterAvailable, counter));
    }

    public static void loadOrders$lambda$234$lambda$233$orig110(
            MainActivity self, DataApiClient$Outcome outcome,
            String jwt, List log, Assignments$Result parsed,
            JSONObject state, boolean totalKnown, Integer total,
            boolean monthKnown, Integer month,
            boolean counterAvailable, DataApiClient$Outcome counter) {
        Intrinsics.checkNotNullParameter(self, "this$0");
        Intrinsics.checkNotNullParameter(outcome, "$outcome");
        Intrinsics.checkNotNullParameter(log, "$log");
        Intrinsics.checkNotNullParameter(parsed, "$parsed");
        Intrinsics.checkNotNullParameter(counter, "$counter");
        MainActivity.access$setOrdersReading$p(self, false);
        if (outcome.getOk()) {
            HomeOverlay home = MainActivity.access$getHome$p(self);
            if (home != null) {
                home.clearStateStrip();
            }
            MainActivity.access$setDeliveryLog$p(self, log);
            List previous = MainActivity.access$getStopOrders$p(self);
            ArrayList previousIds = new ArrayList(
                    CollectionsKt.collectionSizeOrDefault(previous,
                            10));
            Iterator previousIt = previous.iterator();
            while (previousIt.hasNext()) {
                previousIds.add(((OrdersPage$Order) previousIt.next())
                        .getId());
            }
            Set previousSet = CollectionsKt.toSet(previousIds);
            List orders = parsed.getOrders();
            int newCount;
            if ((orders instanceof Collection) && orders.isEmpty()) {
                newCount = 0;
            } else {
                Iterator ordersIt = orders.iterator();
                int count = 0;
                while (ordersIt.hasNext()) {
                    if (!previousSet.contains(
                                ((OrdersPage$Order) ordersIt.next())
                                        .getId())
                            && ++count < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                newCount = count;
            }
            boolean hadOrders =
                    !MainActivity.access$getStopOrders$p(self)
                            .isEmpty();
            List activeIds = MainActivityHelpersSource
                    .parseActiveIds(self, state);
            List visitOrder = MainActivityDeliverySource.visitOrder(
                    self, parsed.getOrders(), state);
            if (activeIds == null) {
                Log.i(MainActivity.TAG, "active-order-ids none rows="
                        + visitOrder.size() + " filter=off");
            } else {
                ArrayList kept = new ArrayList();
                Iterator visitIt = visitOrder.iterator();
                while (visitIt.hasNext()) {
                    Object item = visitIt.next();
                    if (activeIds.contains(
                            ((OrdersPage$Order) item).getId())) {
                        kept.add(item);
                    }
                }
                Log.i(MainActivity.TAG, "active-order-ids ids="
                        + activeIds.size() + " rows="
                        + visitOrder.size() + " kept=" + kept.size()
                        + " dropped=" + (visitOrder.size() - kept.size())
                        + " filter="
                        + (kept.isEmpty() ? "off-no-match" : "on"));
                if (!kept.isEmpty()) {
                    visitOrder = kept;
                }
                visitOrder = MainActivityDeliverySource.visitOrder(
                        self, visitOrder, state);
            }
            List applyPick = Capsule498.applyPick(visitOrder);
            MainActivity.access$setStopOrders$p(self, applyPick);
            Offline102.onFresh(self, applyPick);
            if (hadOrders && newCount > 0) {
                Log.i(MainActivity.TAG,
                        "new-order detected count=" + newCount);
                NewOrderAlert alert =
                        MainActivity.access$getNewOrderAlert$p(self);
                if (alert != null) {
                    alert.start(self.getSharedPreferences(
                            "rider-voice", 0)
                            .getBoolean("muted", false));
                }
            }
            JSONObject workPermission = state != null
                    ? state.optJSONObject("work_permission") : null;
            if (workPermission == null) {
                workPermission = state;
            }
            String openShiftId = null;
            if (workPermission != null) {
                String text = MainActivityHelpersSource.text(self,
                        workPermission, "open_shift_id");
                if (text != null) {
                    openShiftId = StringsKt.isBlank(text) ? null
                            : text;
                }
            }
            MainActivityNavSource.nav053ShiftChanged(self,
                    openShiftId);
            MainActivity.access$setOpenShiftId$p(self, openShiftId);
            MainActivity.access$setRouteHold$p(self,
                    workPermission != null && workPermission
                            .optBoolean("route_hold", false));
            String routeHoldStatus = null;
            if (workPermission != null) {
                String text = MainActivityHelpersSource.text(self,
                        workPermission, "route_hold_status");
                if (text != null) {
                    routeHoldStatus = StringsKt.isBlank(text) ? null
                            : text;
                }
            }
            MainActivity.access$setRouteHoldStatus$p(self,
                    routeHoldStatus);
            String routeWaitUntil = null;
            if (workPermission != null) {
                String text = MainActivityHelpersSource.text(self,
                        workPermission, "route_wait_until");
                if (text != null) {
                    routeWaitUntil = StringsKt.isBlank(text) ? null
                            : text;
                }
            }
            MainActivity.access$setRouteWaitUntil$p(self,
                    routeWaitUntil);
            String routeWaitReason = null;
            if (workPermission != null) {
                String text = MainActivityHelpersSource.text(self,
                        workPermission, "route_wait_reason");
                if (text != null) {
                    routeWaitReason = StringsKt.isBlank(text) ? null
                            : text;
                }
            }
            MainActivity.access$setRouteWaitReason$p(self,
                    routeWaitReason);
            Log.i(MainActivity.TAG, "route-hold hold="
                    + MainActivity.access$getRouteHold$p(self)
                    + " status="
                    + (routeHoldStatus != null ? routeHoldStatus : "-")
                    + " wait_until="
                    + (routeWaitUntil != null ? routeWaitUntil : "-")
                    + " reason="
                    + (routeWaitReason != null ? routeWaitReason
                            : "-"));
            MainActivity.access$setCanStartNow$p(self,
                    workPermission != null && workPermission
                            .optBoolean("can_start", false));
            // من smali حرفيًا: admin_work || admin_work_enabled
            MainActivity.access$setAdminWorkNow$p(self,
                    workPermission != null
                    && (workPermission.optBoolean("admin_work", false)
                        || workPermission.optBoolean(
                                "admin_work_enabled", false)));
            JSONArray planned = state != null
                    ? state.optJSONArray("planned_orders") : null;
            if (planned == null && workPermission != null) {
                planned = workPermission.optJSONArray(
                        "planned_orders");
            }
            MainActivity.access$setPlannedOrdersCount$p(self,
                    planned != null ? planned.length() : 0);
            List activeOrderIds;
            JSONArray activeArray = workPermission != null
                    ? workPermission.optJSONArray("active_order_ids")
                    : null;
            if (activeArray == null) {
                activeOrderIds = CollectionsKt.emptyList();
            } else {
                ArrayList ids = new ArrayList();
                Iterator rangeIt = RangesKt.until(0,
                        activeArray.length()).iterator();
                while (rangeIt.hasNext()) {
                    String id = activeArray.optString(
                            ((kotlin.collections.IntIterator) rangeIt)
                                    .nextInt());
                    if (StringsKt.isBlank(id)) {
                        id = null;
                    }
                    if (id != null) {
                        ids.add(id);
                    }
                }
                activeOrderIds = ids;
            }
            MainActivity.access$setActiveOrderIds$p(self,
                    activeOrderIds);
            String rootKeys = MainActivityHelpersSource.rootKeys(self,
                    state);
            JSONObject rootWorkPermission = state != null
                    ? state.optJSONObject("work_permission") : null;
            Log.i(MainActivity.TAG, "state-root keys=" + rootKeys
                    + " work_permission=" + (rootWorkPermission != null)
                    + " can_operate=" + (workPermission != null
                            && workPermission.optBoolean("can_operate",
                                    false))
                    + " open_shift_id="
                    + (MainActivity.access$getOpenShiftId$p(self)
                            != null
                            ? MainActivity
                                    .access$getOpenShiftId$p(self)
                            : "-")
                    + " active_order_ids="
                    + MainActivity.access$getActiveOrderIds$p(self)
                            .size()
                    + " wp_keys=" + MainActivityHelpersSource
                            .rootKeys(self, workPermission));
            MainActivityNavSource.rebuildRouteLegs(self);
            MainActivity.access$refreshOpenPeek(self);
            if (!MainActivity.access$getNotificationsLoadedOnce$p(
                    self).get()) {
                MainActivity.access$getNotificationsLoadedOnce$p(self)
                        .set(true);
                MainActivityNotificationsSource.loadNotifications(
                        self);
            }
            String endsAt = null;
            if (workPermission != null) {
                String text = MainActivityHelpersSource.text(self,
                        workPermission, "ends_at");
                if (text != null) {
                    endsAt = StringsKt.isBlank(text) ? null : text;
                }
            }
            String cardEndsAt = null;
            if (workPermission != null) {
                String text = MainActivityHelpersSource.text(self,
                        workPermission, "card_ends_at");
                if (text != null) {
                    cardEndsAt = StringsKt.isBlank(text) ? null
                            : text;
                }
            }
            String endsField = "ends_at";
            if (endsAt == null) {
                endsField = cardEndsAt != null ? "card_ends_at" : "-";
            }
            String startsAt = null;
            if (workPermission != null) {
                String text = MainActivityHelpersSource.text(self,
                        workPermission, "starts_at");
                if (text != null) {
                    startsAt = StringsKt.isBlank(text) ? null : text;
                }
            }
            if (startsAt == null && workPermission != null) {
                String text = MainActivityHelpersSource.text(self,
                        workPermission, "card_starts_at");
                if (text != null) {
                    startsAt = StringsKt.isBlank(text) ? null : text;
                }
            }
            Long startValue = Long.valueOf(MainActivityHelpersSource
                    .parseWhen(self, startsAt != null ? startsAt : ""));
            long parsedStart = startValue.longValue() > 0
                    ? startValue.longValue()
                    : MainActivity.access$getShiftCardStartMillis$p(
                            self);
            String endText = endsAt != null ? endsAt
                    : (cardEndsAt != null ? cardEndsAt : "");
            Long endValue = Long.valueOf(MainActivityHelpersSource
                    .parseWhen(self, endText));
            long parsedEnd = endValue.longValue() > 0
                    ? endValue.longValue()
                    : MainActivity.access$getShiftCardEndMillis$p(
                            self);
            MainActivity.access$setLastState$p(self, state);
            boolean canOperate = workPermission != null
                    && workPermission.optBoolean("can_operate", false);
            MainActivity.access$setCanOperate$p(self, canOperate);
            First102.onState(self, state, workPermission, canOperate);
            MainActivity.access$setShiftStartsAtMillis$p(self,
                    parsedStart);
            String startsRaw = "-";
            if (workPermission != null) {
                String text = MainActivityHelpersSource.text(self,
                        workPermission, "starts_at");
                if (text != null) {
                    startsRaw = StringsKt.isBlank(text) ? "-" : text;
                }
            }
            String planId = "-";
            if (workPermission != null) {
                String text = MainActivityHelpersSource.text(self,
                        workPermission, "plan_id");
                if (text != null) {
                    planId = StringsKt.isBlank(text) ? "-" : text;
                }
            }
            Log.i(MainActivity.TAG, "shift-window starts_at_raw="
                    + startsRaw + " ends_at_raw="
                    + (endsAt != null ? endsAt : "-")
                    + " card_ends_at_raw="
                    + (cardEndsAt != null ? cardEndsAt : "-")
                    + " ends_field=" + endsField + " parsed_start="
                    + parsedStart + " parsed_end=" + parsedEnd
                    + " plan_id=" + planId);
            if (parsedStart > 0 && parsedEnd > 0
                    && parsedStart > parsedEnd) {
                Log.w(MainActivity.TAG,
                        "shift-window inconsistent start_after_end=true start="
                        + parsedStart + " end=" + parsedEnd
                        + " action=window-hidden");
            }
            HomeOverlay home2 = MainActivity.access$getHome$p(self);
            if (home2 != null) {
                long factsStart = parsedStart;
                if (factsStart > 0 && parsedEnd > 0
                        && factsStart > parsedEnd) {
                    factsStart = 0;
                }
                home2.setShiftFacts(factsStart, parsedEnd);
            }
            HomeOverlay home3 = MainActivity.access$getHome$p(self);
            if (home3 != null) {
                home3.setEndShiftVisible(
                        MainActivity.access$getOpenShiftId$p(self)
                                != null);
            }
            Log.i(MainActivity.TAG, "shift-open id="
                    + (MainActivity.access$getOpenShiftId$p(self)
                            != null
                            ? MainActivity
                                    .access$getOpenShiftId$p(self)
                            : "-"));
            MainActivity.access$setOrdersAdmin$p(self,
                    Assignments.INSTANCE.parseAdmin(state));
            MainActivityRenderMapSheetSource.renderMapSheet(self);
            MainActivity.access$setHeldReturns$p(self,
                    parsed.getHeldReturns());
            HomeOverlay home4 = MainActivity.access$getHome$p(self);
            if (home4 != null) {
                home4.setHeldReturns(parsed.getHeldReturns());
            }
            MainActivity.access$setOrdersPageIndex$p(self, 0);
            MainActivity.access$setOrdersError$p(self, null);
            MainActivity.access$setOrdersLoadedFrom$p(self,
                    "leader_v2_state");
            MainActivity.access$refreshOpenPeek(self);
            Context context = (Context) self;
            ShiftAlarm.INSTANCE.fromState(context, state,
                    Session.INSTANCE.subject(context));
            Integer performance = PerformanceRating.INSTANCE.read(
                    state);
            MainActivity.access$setPerformanceRating$p(self,
                    performance);
            Log.i(MainActivity.TAG,
                    "profile-rating source=leader_v2_state.performance_rating value="
                    + (performance != null ? performance.toString()
                            : "unavailable"));
            Log.i(MainActivity.TAG, "orders-open rows="
                    + parsed.getOrders().size()
                    + " source=leader_v2_state");
            if (MainActivity.access$getRefreshAsked$p(self)) {
                MainActivity.access$setRefreshAsked$p(self, false);
                List resultOrders = parsed.getOrders();
                ArrayList resultIds = new ArrayList(
                        CollectionsKt.collectionSizeOrDefault(
                                resultOrders, 10));
                Iterator resultIt = resultOrders.iterator();
                while (resultIt.hasNext()) {
                    resultIds.add(((OrdersPage$Order) resultIt.next())
                            .getId());
                }
                Set resultSet = CollectionsKt.toSet(resultIds);
                boolean changed = !Intrinsics.areEqual(resultSet,
                        MainActivity.access$getRefreshBefore$p(self));
                String toast = changed ? "تم التحديث"
                        : "لا توجد طلبات جديدة";
                Log.i(MainActivity.TAG, "refresh done changed="
                        + changed + " rows=" + resultSet.size()
                        + " toast=" + toast);
                HomeOverlay home5 =
                        MainActivity.access$getHome$p(self);
                if (home5 != null) {
                    HomeOverlay.toast$default(home5, toast, null, null,
                            6, null);
                }
            }
            Log.i(MainActivity.TAG, "orders-filter dropped="
                    + parsed.getDropped() + " held=" + parsed.getHeld()
                    + " pending=" + parsed.getPending());
        } else if (Intrinsics.areEqual(outcome.getError(), "HTTP_409")
                || Intrinsics.areEqual(outcome.getError(), "PT409")
                || Intrinsics.areEqual(outcome.getError(),
                        "STATE_VERSION")) {
            Log.i(MainActivity.access$getDATA_TAG$p(self),
                    "data-409 stale re-read now code="
                    + outcome.getError());
            MainActivity.access$setOrdersReading$p(self, false);
            new Handler(Looper.getMainLooper()).postDelayed(
                    new MainActivity$$ExternalSyntheticLambda46(self),
                    300);
            return;
        } else {
            if (Intrinsics.areEqual(outcome.getError(),
                        "AUTH_REQUIRED")
                    || Intrinsics.areEqual(outcome.getError(),
                            "HTTP_401")) {
                String freshJwt = SessionGate.INSTANCE.freshJwt(
                        (Context) self, jwt);
                if (freshJwt != null
                        && !Intrinsics.areEqual(freshJwt, jwt)
                        && !MainActivity.access$getOrdersRetried$p(
                                self)) {
                    MainActivity.access$setOrdersRetried$p(self, true);
                    Log.i(MainActivity.access$getDATA_TAG$p(self),
                            "data-retry reason=401 path=orders after=refresh");
                    loadOrders(self);
                    return;
                }
                MainActivitySessionSource.sessionGone(self,
                        "orders-read");
            }
            MainActivity.access$setOrdersError$p(self,
                    MainActivityHelpersSource.ordersReason(self,
                            outcome.getError()));
            OrdersPage ordersPage =
                    MainActivity.access$getOrdersPage$p(self);
            if (ordersPage != null) {
                OrdersPage.render$default(ordersPage,
                        MainActivityPagesSource.pageOrders(self,
                                MainActivity
                                        .access$getOrdersFilter$p(
                                                self)),
                        MainActivity.access$getOrdersFilter$p(self),
                        "",
                        MainActivity.access$getOrdersDate$p(self),
                        MainActivityHelpersSource
                                .deliveryCounts(self),
                        MainActivity.access$getOrdersError$p(self),
                        MainActivity.access$getOrdersAdmin$p(self),
                        MainActivity.access$getOrdersPageIndex$p(
                                self),
                        (List) null, (Map) null, (Map) null,
                        MainActivity.access$getDeliveryLog$p(self),
                        1792, (Object) null);
            }
            MainActivityNavSource.drawPill(self);
            MainActivityPagesSource.logPageEmpty(self, "orders",
                    MainActivityHelpersSource.emptyReason(self,
                            outcome.getError()));
            if (MainActivity.access$getRefreshAsked$p(self)) {
                MainActivity.access$setRefreshAsked$p(self, false);
                HomeOverlay home = MainActivity.access$getHome$p(self);
                if (home != null) {
                    home.setRefreshSpinning(false);
                }
                String error = outcome.getError();
                Log.i(MainActivity.TAG, "refresh failed code="
                        + (error != null ? error : "-"));
                Toast.makeText((Context) self,
                        "تعذّر تحديث الطلبات، تجري إعادة المحاولة", 1)
                        .show();
            }
            String error = outcome.getError();
            Log.i(MainActivity.TAG, "orders-open rows="
                    + MainActivity.access$getStopOrders$p(self).size()
                    + " source=failed code="
                    + (error != null ? error : "-"));
            HomeOverlay home = MainActivity.access$getHome$p(self);
            if (home != null) {
                home.setStateStrip(HomeOverlay.Strip.FAILED,
                        Offline102.onFail(self), "إعادة المحاولة",
                        new MainActivity$loadOrders$2$9$2(self));
                HomeOverlay homeAgain =
                        MainActivity.access$getHome$p(self);
                if (homeAgain != null) {
                    homeAgain.setCapsuleError();
                }
            }
        }
        Integer successTotal = totalKnown ? total : null;
        MainActivity.access$setSuccessTotal$p(self, successTotal);
        MainActivity.access$setSuccessMonth$p(self,
                monthKnown ? month : null);
        String totalText = successTotal != null
                ? successTotal.toString() : "unavailable";
        Integer successMonth =
                MainActivity.access$getSuccessMonth$p(self);
        String monthText = successMonth != null
                ? successMonth.toString() : "unavailable";
        String counterCode;
        if (counter.getOk()) {
            counterCode = "ok";
        } else {
            String error = counter.getError();
            counterCode = error != null ? error : "-";
        }
        Log.i(MainActivity.TAG, "success-counter available="
                + counterAvailable + " total=" + totalText
                + " month=" + monthText + " code=" + counterCode);
        OrdersPage ordersPage =
                MainActivity.access$getOrdersPage$p(self);
        if (ordersPage != null) {
            List warehouse = RiderProfile.INSTANCE.working(
                    (Context) self) ? CollectionsKt.emptyList()
                    : parsed.getWarehouse();
            OrdersPage.render$default(ordersPage,
                    MainActivityPagesSource.pageOrders(self,
                            MainActivity.access$getOrdersFilter$p(
                                    self)),
                    MainActivity.access$getOrdersFilter$p(self), "",
                    MainActivity.access$getOrdersDate$p(self),
                    MainActivityHelpersSource.deliveryCounts(self),
                    MainActivity.access$getOrdersError$p(self),
                    MainActivity.access$getOrdersAdmin$p(self),
                    MainActivity.access$getOrdersPageIndex$p(self),
                    warehouse, (Map) null, (Map) null,
                    MainActivity.access$getDeliveryLog$p(self), 1536,
                    (Object) null);
        }
        MainActivityNavSource.drawPill(self);
        MapLibreMap mapRef = MainActivity.access$getMapRef$p(self);
        if (mapRef == null) {
            return;
        }
        Style style = mapRef.getStyle();
        if (style == null) {
            return;
        }
        MainActivity.access$renderStops(self, style);
    }
}
