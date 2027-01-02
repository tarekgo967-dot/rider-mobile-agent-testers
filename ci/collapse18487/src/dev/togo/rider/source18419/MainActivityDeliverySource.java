package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda13;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda15;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda16;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda23;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda24;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda3;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda4;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda40;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda41;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda42;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda47;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda48;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda52;
import dev.togo.rider.offlinemap.MainActivity$askReturnPoint$prompt$1$1;
import dev.togo.rider.offlinemap.MainActivity$askReturnPoint$prompt$1$2;
import dev.togo.rider.offlinemap.MainActivity$confirmDelivery$1;
import dev.togo.rider.offlinemap.MainActivity$confirmDelivery$2;
import dev.togo.rider.offlinemap.MainActivity$confirmDelivery$3;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import dev.togo.rider.offlinemap.ArrivalStamp;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.Capsule498;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda13;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda15;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda16;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda23;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda24;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda3;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda4;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda40;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda41;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda42;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda47;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda48;
import dev.togo.rider.offlinemap.MainActivity$$ExternalSyntheticLambda52;
import dev.togo.rider.offlinemap.MainActivity$askReturnPoint$prompt$1$1;
import dev.togo.rider.offlinemap.MainActivity$askReturnPoint$prompt$1$2;
import dev.togo.rider.offlinemap.MainActivity$confirmDelivery$1;
import dev.togo.rider.offlinemap.MainActivity$confirmDelivery$2;
import dev.togo.rider.offlinemap.MainActivity$confirmDelivery$3;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.Offline102;
import dev.togo.rider.offlinemap.OrderCard;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.OrdersPeek;
import dev.togo.rider.offlinemap.PendingDelivery;
import dev.togo.rider.offlinemap.ReturnPoint;
import dev.togo.rider.offlinemap.ReturnPointPrompt;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.RouteOrder;
import dev.togo.rider.offlinemap.SessionGate;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.Ui102;
import dev.togo.rider.offlinemap.WriteKey;
import dev.togo.rider.offlinemap.nav.NavDestination;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/** 18478: مجموعة توصيل/فاتورة من methods الرئيسي
 * MainActivity (خام 4,914 سطر smali/25 method في tree177)
 * منقولة حرفيًا من smali/jadx177؛ الغلاف في MainActivity.smali
 * بنفس التوقيع والأعلام يفوّض لهذه static. الحقول تبقى في
 * الرئيسي وتُقرأ/تُكتب عبر access$get/set$p (قائمة + جديدة
 * موثقة في patch178: getArrivalCandidates/setReturnPrompt و
 * access$askConfirm/access$holdKindSend/
 * access$requireFreshFix/access$updateNearButton).
 * الداخليات المجهولة عادت لغلافاتها القائمة بنفس أسرها من
 * smali (INSTANCE للمفردة confirmDelivery$1). فشل jadx في
 * confirmDelivery/askReturnPoint أُعيدت أسره من smali؛
 * showInvoice فقدت نصي pickup فاستُعيدا من smali؛ visitOrder
 * فقدت goto الحفظ فأُعيدت من smali. الممنوعات لم تُلمس
 * شكلًا ولا أداءً؛ النقل حرفي. رفع علم فقط: private final
 * -> public static في السورس لعبور الباكدجة. */
public final class MainActivityDeliverySource {
    private MainActivityDeliverySource() {
    }

    public static void confirmDelivery(MainActivity self) {
        OrdersPage.Order order;
        String str;
        String str2;
        String str3 = MainActivity.access$getCurrentOrderId$p(self);
        if (str3 == null) {
            return;
        }
        Iterator it = MainActivity.access$getStopOrders$p(self).iterator();
        while (true) {
            if (!it.hasNext()) {
                order = null;
                break;
            } else {
                order = (OrdersPage.Order) it.next();
                if (Intrinsics.areEqual(((OrdersPage.Order) order).getId(), str3)) {
                    break;
                }
            }
        }
        final OrdersPage.Order order2 = order;
        if (order2 == null) {
            Nav053.log("deliver blocked reason=stale-current-order");
            Toast.makeText(self, "الطلب الحالي لم يعد متاحًا. حدّث وحاول مرة أخرى.", 0).show();
            MainActivity.access$renderMapSheet(self);
            return;
        }
        if (order2.getDone()) {
            return;
        }
        Long version = order2.getVersion();
        if (version == null || (str = version.toString()) == null) {
            str = "-";
        }
        Long dueMinor = order2.getDueMinor();
        if (dueMinor == null || (str2 = dueMinor.toString()) == null) {
            str2 = "null";
        }
        String jobKind = order2.getJobKind();
        Log.i(MainActivity.TAG, "deliver tapped id=" + str3 + " version=" + str + " due_minor=" + str2 + " job_kind=" + (jobKind != null ? jobKind : "-"));
        if (version == null) {
            Log.w(MainActivity.TAG, "deliver refused reason=no-version id=" + str3);
            Toast.makeText(self, "حدّث الطلبات وحاول تاني.", 1).show();
            return;
        }
        Long dueMinor2 = order2.getDueMinor();
        if (dueMinor2 == null) {
            Log.w(MainActivity.TAG, "deliver refused reason=due-unverified id=" + str3);
            Toast.makeText(self, "المبلغ المطلوب غير متحقق. حدّث الطلب قبل تأكيد التسليم.", 1).show();
            return;
        }
        if (MainActivity.access$requireFreshFix(self, str3) && MainActivityHelpersSource.withinDeliverySquare(self, order2, str3, "before-window")) {
            LocationSource locationSource = MainActivity.access$getLocation$p(self);
            if (locationSource != null) {
                LocationSource.requestOneShot$default(locationSource, 0L, MainActivity$confirmDelivery$1.INSTANCE, 1, null);
            }
            boolean areEqual = Intrinsics.areEqual(order2.getJobKind(), "return_pickup");
            boolean areEqual2 = Intrinsics.areEqual(order2.getJobKind(), "exchange");
            if (areEqual) {
                MainActivity.access$askConfirm(self, "استلام المرتجع", "استلمت المرتجع من العميلة؟ سيبقى في عهدتك حتى تسليمه للشركة.", "تأكيد الاستلام", new MainActivity$confirmDelivery$2(str3, self, order2, version, dueMinor2));
            } else if (areEqual2) {
                MainActivity.access$askConfirm(self, "تأكيد التبديل", "هل سلّمت البديل فعلًا، واستلمت القطعة القديمة من العميلة فعلًا، وحصّلت " + (dueMinor2.longValue() > 0 ? MainActivityHelpersSource.money(self, dueMinor2.longValue()) : "المطلوب") + " من العميلة؟ لا تؤكد إلا بعد تنفيذ الثلاثة.", "تم التبديل والتحصيل", new MainActivity$confirmDelivery$3(str3, self, order2, version, dueMinor2));
            } else {
                showInvoice(self, order2, version.longValue(), dueMinor2.longValue(), false, false);
            }
        }
    }

    public static void sendDelivery(MainActivity self, OrdersPage.Order order, long version, long due) {
        LocationSource.Fix lastKnown;
        if (MainActivityHelpersSource.withinDeliverySquare(self, order, order.getId(), "after-confirm")) {
            LocationSource locationSource = MainActivity.access$getLocation$p(self);
            if (locationSource == null || (lastKnown = locationSource.getLastFix()) == null) {
                LocationSource locationSource2 = MainActivity.access$getLocation$p(self);
                lastKnown = locationSource2 != null ? locationSource2.lastKnown() : null;
            }
            if (lastKnown == null || System.currentTimeMillis() - lastKnown.getTimeMillis() > 120000 || (!Float.isNaN(lastKnown.getAccuracyMeters()) && lastKnown.getAccuracyMeters() > 100.0f)) {
                Log.w(MainActivity.TAG, "deliver refused reason=no-fix id=" + order.getId());
                Toast.makeText(self, "تعذر تحديد موقعك. فعّل GPS.", 1).show();
                return;
            }
            Intrinsics.checkNotNull(lastKnown);
            double[] dArr = {lastKnown.getLat(), lastKnown.getLng(), Float.isNaN(lastKnown.getAccuracyMeters()) ? 0.0d : lastKnown.getAccuracyMeters(), lastKnown.getTimeMillis()};
            String str = due > 0 ? "أكّد استلام " + MainActivityHelpersSource.money(self, due) + " نقدًا من التطبيق" : "أكّد التسليم من التطبيق";
            HomeOverlay homeOverlay = MainActivity.access$getHome$p(self);
            if (homeOverlay != null) {
                homeOverlay.setDeliverVisible(true, "تسليم الطلب", true);
            }
            MainActivity mainActivity = self;
            String keyFor = WriteKey.INSTANCE.keyFor(mainActivity, "rider_report", order.getId(), "v=" + version + ";due=" + due);
            PendingDelivery.INSTANCE.save(mainActivity, order.getId(), version, due);
            Log.i(MainActivity.TAG, "deliver send id=" + order.getId() + " version=" + version + " due_minor=" + due + " pending_saved=1");
            new Thread(new MainActivity$$ExternalSyntheticLambda47(self, order, version, due, str, dArr, keyFor)).start();
        }
    }

    public static void sendDelivery$lambda$116(MainActivity this$0, OrdersPage.Order order, long j, long j2, String evidence, double[] gps, String key) throws org.json.JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(order, "$order");
        Intrinsics.checkNotNullParameter(evidence, "$evidence");
        Intrinsics.checkNotNullParameter(gps, "$gps");
        Intrinsics.checkNotNullParameter(key, "$key");
        MainActivity mainActivity = this$0;
        String ensureFresh = SessionGate.INSTANCE.ensureFresh(mainActivity);
        if (ensureFresh == null) {
            ensureFresh = new AuthClient(mainActivity).refreshJwt(mainActivity);
        }
        String str = ensureFresh;
        if (str == null || StringsKt.isBlank(str)) {
            Log.i(MainActivity.access$getDATA_TAG$p(this$0), "deliver skip reason=no-session id=" + order.getId());
            this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda23(this$0));
            return;
        }
        final DataApiClient.Outcome deliver = new DataApiClient(ensureFresh).deliver(order.getId(), j, j2, evidence, gps, key);
        if (deliver.getOk()) {
            WriteKey.INSTANCE.clear(mainActivity, "rider_report", order.getId());
            PendingDelivery.INSTANCE.clear(mainActivity);
        }
        boolean ok = deliver.getOk();
        String error = deliver.getError();
        if (error == null) {
            error = "-";
        }
        Log.i(MainActivity.TAG, "deliver done ok=" + ok + " code=" + error + " id=" + order.getId());
        this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda24(this$0, deliver, order));
    }

    public static void sendDelivery$lambda$116$lambda$114(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(this$0);
        if (homeOverlay != null) {
            HomeOverlay.setDeliverVisible$default(homeOverlay, true, null, false, 6, null);
        }
    }

    public static void sendDelivery$lambda$116$lambda$115(MainActivity this$0, DataApiClient.Outcome out, OrdersPage.Order order) {
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(out, "$out");
        Intrinsics.checkNotNullParameter(order, "$order");
        HomeOverlay homeOverlay = MainActivity.access$getHome$p(this$0);
        if (homeOverlay != null) {
            HomeOverlay.setDeliverVisible$default(homeOverlay, false, null, false, 6, null);
        }
        if (out.getOk()) {
            MainActivity.access$setCurrentOrderId$p(this$0, null);
            MainActivity.access$getArrivalCandidates$p(this$0).clear();
            String id = order.getId();
            Nav053.lastDeliveredId = id;
            Log.i(MainActivity.TAG, "deliver ok id=" + id);
            Toast.makeText(this$0, "تم التسليم", 1).show();
            if (!this$0.nav053AfterDelivery(Nav053.lastDeliveredId)) {
                askReturnPoint(this$0);
            }
        } else {
            String error = out.getError();
            if (error == null) {
                error = "-";
            }
            Log.w(MainActivity.TAG, "deliver failed code=" + error + " id=" + order.getId());
            if (MainActivityHelpersSource.isOutsideDeliverySquare(this$0, out.getError())) {
                str = "أنت خارج مربع التسليم حول العميل. اقترب من موقع العميل ثم سجّل.";
            } else {
                str = "لم يُحفظ، حاول مجددًا";
            }
            Toast.makeText(this$0, str, 1).show();
        }
        MainActivity.access$loadOrders(this$0);
    }

    public static void showInvoice(MainActivity self, OrdersPage.Order order, long version, long due, boolean pickup, boolean exchange) {
        if (Offline102.guard(self)) {
            return;
        }
        String id = order.getId();
        MainActivity mainActivity = self;
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        int i = (int) (16 * linearLayout.getResources().getDisplayMetrics().density);
        linearLayout.setPadding(i, i, i, i);
        String clean = RiderName.INSTANCE.clean(order.getCustomerName());
        if (clean == null) {
            clean = "—";
        }
        showInvoice$line(self, linearLayout, "العميل", clean);
        String clean2 = RiderName.INSTANCE.clean(order.getPhone());
        if (clean2 == null) {
            clean2 = "—";
        }
        showInvoice$line(self, linearLayout, "الهاتف", clean2);
        String[] strArr = new String[3];
        strArr[0] = RiderName.INSTANCE.clean(order.getAddress());
        String clean3 = RiderName.INSTANCE.clean(order.getBuilding());
        strArr[1] = clean3 != null ? "عمارة " + clean3 : null;
        String clean4 = RiderName.INSTANCE.clean(order.getApartment());
        strArr[2] = clean4 != null ? "شقة " + clean4 : null;
        String joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "، ", null, null, 0, null, null, 62, null);
        if (StringsKt.isBlank(joinToString$default)) {
            joinToString$default = "—";
        }
        showInvoice$line(self, linearLayout, "العنوان", joinToString$default);
        String clean5 = RiderName.INSTANCE.clean(order.getOrderDetails());
        showInvoice$line(self, linearLayout, "الطلب", clean5 != null ? clean5 : "—");
        showInvoice$line(self, linearLayout, "الدفع", MainActivityHelpersSource.dueText(self, order));
        TextView textView = new TextView(mainActivity);
        // نصا pickup/تسليم مستعيدان من smali (فقدهما jadx)
        textView.setText(pickup
                ? "تأكيد الاستلام يسجل المرتجع في عهدتك فقط. "
                        + "لا تحصيل من العميلة أو أجر مسجل الآن."
                : "تأكيد التسليم يسجّل الطلب ويحدّث المحفظة فورًا. "
                        + "راجع العميل والمبلغ قبل التأكيد.");
        textView.setTextSize(13.0f);
        textView.setTextColor(-15656921);
        textView.setPadding(0, (int) (12 * textView.getResources().getDisplayMetrics().density), 0, 0);
        linearLayout.addView(textView);
        linearLayout.setPadding(0, 0, 0, 0);
        Ui102.sheet(self, pickup ? "مهمة استلام مرتجع" : "فاتورة الطلب", linearLayout, pickup ? "تأكيد استلام المرتجع" : "تأكيد التسليم", new MainActivity$$ExternalSyntheticLambda3(id, order, pickup, exchange, self, due, version), "رجوع", new MainActivity$$ExternalSyntheticLambda4(id), -15368131, 0);
    }

    public static void showInvoice$lambda$107(String orderId, OrdersPage.Order order, boolean z, boolean z2, MainActivity this$0, long j, long j2, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(orderId, "$orderId");
        Intrinsics.checkNotNullParameter(order, "$order");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String jobKind = order.getJobKind();
        if (jobKind == null) {
            jobKind = "delivered";
        }
        Log.i(MainActivity.TAG, "deliver confirm=ok id=" + orderId + " kind=" + jobKind);
        if (z || z2) {
            MainActivity.access$holdKindSend(this$0, order, z);
        } else if (j > 0) {
            askCashThenSend(this$0, order, j2, j);
        } else {
            sendDelivery(this$0, order, j2, j);
        }
    }

    public static void showInvoice$lambda$108(String orderId, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(orderId, "$orderId");
        Log.i(MainActivity.TAG, "deliver confirm=back id=" + orderId);
    }

    public static void showInvoice$line(MainActivity mainActivity, LinearLayout linearLayout, String str, String str2) {
        MainActivity mainActivity2 = mainActivity;
        LinearLayout linearLayout2 = new LinearLayout(mainActivity2);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        TextView textView = new TextView(mainActivity2);
        textView.setText(str);
        textView.setTextSize(13.0f);
        textView.setTextColor(dev.togo.rider.offlinemap.ProfilePage.MUTED);
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(mainActivity2);
        textView2.setText(str2);
        textView2.setTextSize(13.0f);
        textView2.setTypeface(Typefaces.INSTANCE.bold());
        textView2.setTextColor(-15656921);
        textView2.setPadding((int) (8 * textView2.getResources().getDisplayMetrics().density), 0, 0, 0);
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) (6 * mainActivity.getResources().getDisplayMetrics().density);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(linearLayout2, layoutParams);
    }

    public static void askCashThenSend(MainActivity self, OrdersPage.Order order, long version, long due) {
        String clean = RiderName.INSTANCE.clean(order.getCustomerName());
        if (clean == null) {
            clean = "—";
        }
        Log.i(MainActivity.TAG, "deliver cash-ask shown id=" + order.getId() + " due_minor=" + due);
        MainActivity mainActivity = self;
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        int i = (int) (20 * linearLayout.getResources().getDisplayMetrics().density);
        linearLayout.setPadding(i, i, i, i);
        TextView textView = new TextView(mainActivity);
        textView.setText("هل استلمت النقدية من " + clean + "؟");
        textView.setTextSize(15.0f);
        textView.setTextColor(-15656921);
        textView.setGravity(17);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(mainActivity);
        textView2.setText(MainActivityHelpersSource.money(self, due));
        textView2.setTextSize(26.0f);
        textView2.setTypeface(Typefaces.INSTANCE.bold());
        textView2.setTextColor(-15656921);
        textView2.setGravity(17);
        textView2.setTextDirection(3);
        textView2.setPadding(0, (int) (12 * textView2.getResources().getDisplayMetrics().density), 0, 0);
        linearLayout.addView(textView2);
        linearLayout.setPadding(0, 0, 0, 0);
        Ui102.sheet(mainActivity, "تأكيد استلام النقدية", linearLayout, "تأكيد الاستلام", new MainActivity$$ExternalSyntheticLambda41(order, self, version, due), "إلغاء", new MainActivity$$ExternalSyntheticLambda42(order), -15368131, 0);
    }

    public static void askCashThenSend$lambda$112(OrdersPage.Order order, MainActivity this$0, long j, long j2, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(order, "$order");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(MainActivity.TAG, "deliver cash-ask answer=ok id=" + order.getId());
        sendDelivery(this$0, order, j, j2);
    }

    public static void askCashThenSend$lambda$113(OrdersPage.Order order, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(order, "$order");
        Log.i(MainActivity.TAG, "deliver cash-ask answer=cancel id=" + order.getId());
    }

    public static void stampArrival(MainActivity self, LocationSource.Fix fix) {
        Object obj;
        self.nav053StampOthers(fix);
        String str = MainActivity.access$getCurrentOrderId$p(self);
        if (str == null) {
            return;
        }
        Iterator it = MainActivity.access$getStopOrders$p(self).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (Intrinsics.areEqual(((OrdersPage.Order) obj).getId(), str)) {
                    break;
                }
            }
        }
        OrdersPage.Order order = (OrdersPage.Order) obj;
        if (order == null || order.getDone()) {
            return;
        }
        MainActivity.access$updateNearButton(self, fix, order);
        MainActivity mainActivity = self;
        String decide = ArrivalStamp.INSTANCE.decide(mainActivity, str, fix.getLat(), fix.getLng(), Float.isNaN(fix.getAccuracyMeters()) ? Double.NaN : fix.getAccuracyMeters(), fix.getTimeMillis(), System.currentTimeMillis(), order.getLat(), order.getLng(), MainActivity.access$getArrivalCandidates$p(self), Intrinsics.areEqual(order.getLocationSource(), dev.togo.rider.offlinemap.DeliveryGate.APPROXIMATE));
        if (decide == null) {
            return;
        }
        Log.i(MainActivity.TAG, "stop-arrive send order=" + str + " at=" + decide + " basis=road");
        new Thread(new MainActivity$$ExternalSyntheticLambda48(self, str, decide, WriteKey.INSTANCE.keyFor(mainActivity, "stop_arrive", str, "at=" + decide))).start();
    }

    public static void stampArrival$lambda$278(MainActivity this$0, String orderId, String at, String key) throws org.json.JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(orderId, "$orderId");
        Intrinsics.checkNotNullParameter(at, "$at");
        Intrinsics.checkNotNullParameter(key, "$key");
        MainActivity mainActivity = this$0;
        String ensureFresh = SessionGate.INSTANCE.ensureFresh(mainActivity);
        if (ensureFresh == null) {
            ensureFresh = new AuthClient(mainActivity).refreshJwt(mainActivity);
        }
        String str = ensureFresh;
        if (str == null || StringsKt.isBlank(str)) {
            Log.i(MainActivity.access$getDATA_TAG$p(this$0), "stop-arrive skip reason=no-session order=" + orderId);
            return;
        }
        DataApiClient.Outcome stopArrive = new DataApiClient(ensureFresh).stopArrive(orderId, at, key);
        if (stopArrive.getOk()) {
            ArrivalStamp.INSTANCE.markSent(mainActivity, orderId, at);
        }
        boolean ok = stopArrive.getOk();
        String error = stopArrive.getError();
        if (error == null) {
            error = "-";
        }
        Log.i(MainActivity.TAG, "stop-arrive done ok=" + ok + " code=" + error + " order=" + orderId);
    }

    public static List<OrdersPage.Order> visitOrder(MainActivity self, List<OrdersPage.Order> orders, JSONObject state) {
        String str;
        Object obj;
        if (orders.isEmpty()) {
            return orders;
        }
        List<OrdersPage.Order> list = orders;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (true ^ ((OrdersPage.Order) obj2).getDone()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((OrdersPage.Order) it.next()).getId());
        }
        List locked = RouteOrder.INSTANCE.locked(state, arrayList3);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OrdersPage.Order order : list) {
            arrayList4.add(new RouteOrder.Stop(order.getId(), order.getLat(), order.getLng()));
        }
        ArrayList arrayList5 = arrayList4;
        String str2 = null;
        String optString = state != null ? state.optString("next_order_id") : null;
        if (optString == null) {
            optString = "";
        }
        String obj3 = StringsKt.trim((CharSequence) optString).toString();
        // goto الحفظ في smali: obj3 يبقى إن وُجد طلب غير منجز
        boolean foundNext = false;
        if ((!StringsKt.isBlank(obj3)) && (!(list instanceof Collection) || !list.isEmpty())) {
            for (OrdersPage.Order order2 : list) {
                if (Intrinsics.areEqual(order2.getId(), obj3) && !order2.getDone()) {
                    foundNext = true;
                    break;
                }
            }
        }
        if (!foundNext) {
            obj3 = null;
        }
        if (obj3 == null) {
            NavDestination navDestination = MainActivity.access$getCurrentDestination$p(self);
            if (navDestination != null) {
                if (!Intrinsics.areEqual(navDestination.getSource(), "order")) {
                    navDestination = null;
                }
                if (navDestination != null) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        OrdersPage.Order order3 = (OrdersPage.Order) obj;
                        if (Intrinsics.areEqual(order3.getLat(), navDestination.getLat()) && Intrinsics.areEqual(order3.getLng(), navDestination.getLng())) {
                            break;
                        }
                    }
                    OrdersPage.Order order4 = (OrdersPage.Order) obj;
                    if (order4 != null) {
                        str2 = order4.getId();
                    }
                }
            }
            str = str2;
        } else {
            str = obj3;
        }
        RouteOrder.Result order$default = RouteOrder.order$default(RouteOrder.INSTANCE, arrayList5, str, locked, null, 8, null);
        String basis = order$default.getBasis();
        int size = orders.size();
        int withoutPosition = order$default.getWithoutPosition();
        boolean z = locked != null;
        if (str == null) {
            str = "-";
        }
        Log.i(MainActivity.TAG, "nav-order basis=" + basis + " stops=" + size + " without_position=" + withoutPosition + " locked=" + z + " first=" + str + " source=" + (obj3 == null ? "destination" : "next_order_id"));
        if (order$default.getIds().isEmpty()) {
            return orders;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj4 : list) {
            linkedHashMap.put(((OrdersPage.Order) obj4).getId(), obj4);
        }
        List ids = order$default.getIds();
        ArrayList arrayList6 = new ArrayList();
        Iterator it3 = ids.iterator();
        while (it3.hasNext()) {
            OrdersPage.Order order5 = (OrdersPage.Order) linkedHashMap.get((String) it3.next());
            if (order5 != null) {
                arrayList6.add(order5);
            }
        }
        ArrayList arrayList7 = arrayList6;
        ArrayList arrayList8 = new ArrayList();
        for (Object obj5 : list) {
            if (!order$default.getIds().contains(((OrdersPage.Order) obj5).getId())) {
                arrayList8.add(obj5);
            }
        }
        return CollectionsKt.plus((Collection) arrayList7, (Iterable) arrayList8);
    }

    public static List<OrdersPeek.Row> peekRows(MainActivity self) {
        int i;
        int i2;
        String str;
        Map<String, Integer> routeNumbers = MainActivityHelpersSource.routeNumbers(self);
        Map<String, Pair<String, String>> routeTravel = MainActivityHelpersSource.routeTravel(self);
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        for (OrdersPage.Order order : (java.util.List<OrdersPage.Order>) MainActivity.access$getStopOrders$p(self)) {
            if (!order.getDone()) {
                i4++;
                Pair<String, String> pair = routeTravel.get(order.getId());
                boolean z = order.getLat() == null || order.getLng() == null;
                if (pair == null) {
                    Log.i(MainActivity.TAG, "peek-travel id=" + order.getId() + " time=none pin=" + (!z));
                }
                String id = order.getId();
                Integer num = routeNumbers.get(order.getId());
                Integer valueOf = Integer.valueOf(num != null ? num.intValue() : i4);
                String clean = RiderName.INSTANCE.clean(order.getCustomerName());
                if (clean == null) {
                    clean = "عميل";
                }
                String str2 = clean;
                RiderName.INSTANCE.clean(order.getReference());
                if (pair == null || (str = pair.getFirst()) == null) {
                    str = "—";
                }
                String str3 = str;
                String str4 = null;
                if (!z && pair != null) {
                    str4 = pair.getSecond();
                }
                String str5 = str4;
                String clean2 = RiderName.INSTANCE.clean(order.getPhone());
                String id2 = order.getId();
                OrderCard.put(id2, order);
                Capsule498.putZone(id2, order.getZoneColor());
                List createListBuilder = CollectionsKt.createListBuilder();
                if (z) {
                    createListBuilder.add("بدون موقع");
                }
                String notBefore = order.getNotBefore();
                if (notBefore != null && !StringsKt.isBlank(notBefore) && !MainActivityHelpersSource.pastNotBefore(self, order.getNotBefore())) {
                    createListBuilder.add("بعد " + MainActivityHelpersSource.clockText(self, order.getNotBefore()));
                }
                Unit unit = Unit.INSTANCE;
                arrayList.add(new OrdersPeek.Row(id, valueOf, str2, str3, str5, clean2, z, CollectionsKt.build(createListBuilder), false, 256, null));
            }
        }
        ReturnPoint.Point load = ReturnPoint.INSTANCE.load(self);
        if (load != null) {
            arrayList.add(new OrdersPeek.Row("return-point", null, dev.togo.rider.offlinemap.ReturnPoint.TITLE, null, null, null, false, CollectionsKt.listOf("سنسألك عنه بعد كل تسليم — يُزال عند وصولك"), true, 64, null));
            Log.i(MainActivity.TAG, "peek-return row=true lat=" + load.getLat() + " lng=" + load.getLng());
        }
        int size = arrayList.size();
        ArrayList arrayList2 = arrayList;
        boolean z2 = arrayList2 instanceof Collection;
        if (z2 && arrayList2.isEmpty()) {
            i = 0;
        } else {
            Iterator it = arrayList2.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((OrdersPeek.Row) it.next()).getNumber() != null && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (z2 && arrayList2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it2 = arrayList2.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (((OrdersPeek.Row) it2.next()).getNoLocation() && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (!z2 || !arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if ((!((OrdersPeek.Row) it3.next()).getNotes().isEmpty()) && (i3 = i3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        Log.i(MainActivity.TAG, "peek-rows count=" + size + " numbered=" + i + " no_location=" + i2 + " notes=" + i3);
        return arrayList;
    }

    public static void sendWarehouseReceive(MainActivity self, String orderId, long version) {
        String keyFor = WriteKey.INSTANCE.keyFor(self, "warehouse_receive", orderId, "v=" + version);
        new Thread(new MainActivity$$ExternalSyntheticLambda13(self, orderId, version, keyFor)).start();
    }

    public static void sendWarehouseReceive$lambda$88(MainActivity this$0, String orderId, long j, String key) throws org.json.JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(orderId, "$orderId");
        Intrinsics.checkNotNullParameter(key, "$key");
        MainActivity mainActivity = this$0;
        String ensureFresh = SessionGate.INSTANCE.ensureFresh(mainActivity);
        if (ensureFresh == null) {
            ensureFresh = new AuthClient(mainActivity).refreshJwt(mainActivity);
        }
        String str = ensureFresh;
        if (str == null || StringsKt.isBlank(str)) {
            Log.i(MainActivity.access$getDATA_TAG$p(this$0), "warehouse-receive skip reason=no-session");
            return;
        }
        final DataApiClient.Outcome warehouseReceive = new DataApiClient(ensureFresh).warehouseReceive(orderId, j, key);
        if (warehouseReceive.getOk()) {
            WriteKey.INSTANCE.clear(mainActivity, "warehouse_receive", orderId);
        }
        boolean ok = warehouseReceive.getOk();
        String error = warehouseReceive.getError();
        if (error == null) {
            error = "-";
        }
        Log.i(MainActivity.TAG, "warehouse-receive done ok=" + ok + " code=" + error);
        this$0.runOnUiThread(new MainActivity$$ExternalSyntheticLambda40(this$0, warehouseReceive));
    }

    public static void sendWarehouseReceive$lambda$88$lambda$87(MainActivity this$0, DataApiClient.Outcome out) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(out, "$out");
        Toast.makeText(this$0, out.getOk() ? "تم تسجيل الاستلام" : "لم يتم تسجيل الاستلام. حاول تاني.", 1).show();
        MainActivity.access$loadOrders(this$0);
    }

    public static void confirmWarehouseReceive(MainActivity self, OrdersPage.Order order) {
        String str;
        Long version = order.getVersion();
        String id = order.getId();
        if (version == null || (str = version.toString()) == null) {
            str = "-";
        }
        Log.i(MainActivity.TAG, "warehouse-receive tapped id=" + id + " version=" + str);
        if (version == null) {
            Log.w(MainActivity.TAG, "warehouse-receive refused reason=no-version id=" + order.getId());
            Toast.makeText(self, "حدّث الطلبات وحاول تاني.", 1).show();
        } else {
            new AlertDialog.Builder(self).setMessage("هل استلمت جميع طرود هذا الطلب فعليًا من المخزن؟ لا تؤكد قبل الاستلام.").setPositiveButton("موافق", new MainActivity$$ExternalSyntheticLambda15(self, order, version)).setNegativeButton("إلغاء", new MainActivity$$ExternalSyntheticLambda16(order)).show();
        }
    }

    public static void confirmWarehouseReceive$lambda$85(MainActivity this$0, OrdersPage.Order order, Long l, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(order, "$order");
        sendWarehouseReceive(this$0, order.getId(), l.longValue());
    }

    public static void confirmWarehouseReceive$lambda$86(OrdersPage.Order order, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(order, "$order");
        Log.i(MainActivity.TAG, "warehouse-receive answer=cancel id=" + order.getId());
    }

    public static void askReturnPoint(MainActivity self) {
        MainActivity mainActivity = self;
        final ReturnPoint.Point load = ReturnPoint.INSTANCE.load(mainActivity);
        if (load == null) {
            return;
        }
        ReturnPointPrompt returnPointPrompt = new ReturnPointPrompt(mainActivity);
        MainActivity.access$setReturnPrompt$p(self, returnPointPrompt);
        returnPointPrompt.setOnGoNow(new MainActivity$askReturnPoint$prompt$1$1(load, self));
        returnPointPrompt.setOnContinue(new MainActivity$askReturnPoint$prompt$1$2(load, self));
        self.addContentView(returnPointPrompt, new ViewGroup.LayoutParams(-1, -1));
        returnPointPrompt.show();
    }

    public static void showHeldReturns(MainActivity self) {
        MainActivity mainActivity = self;
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(48, 24, 48, 0);
        Iterator it = MainActivity.access$getHeldReturns$p(self).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            TextView textView = new TextView(mainActivity);
            String[] strArr = new String[2];
            if (str == null || !(!StringsKt.isBlank(str))) {
                str = null;
            }
            strArr[0] = str;
            if (str2 == null || !(!StringsKt.isBlank(str2))) {
                str2 = null;
            }
            strArr[1] = str2;
            textView.setText(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null) + "\nالمرتجع مسجل في عهدتك بالفعل، وبانتظار تسليمه للشركة. ليس زيارة للعميلة أو استلامًا جديدًا منها.\nلا تحصيل جديد من العميلة، ولا أجر أو سداد جديد مسجل من هذا العرض. لا يؤكد هذا العرض تسليم الشركة.");
            textView.setTextSize(13.5f);
            textView.setTextColor(-15656921);
            textView.setGravity(5);
            textView.setTextDirection(4);
            textView.setPadding(0, 0, 0, 20);
            linearLayout.addView(textView);
        }
        AlertDialog.Builder title = new AlertDialog.Builder(mainActivity).setTitle("مرتجعات موجودة معك");
        ScrollView scrollView = new ScrollView(mainActivity);
        scrollView.addView(linearLayout);
        title.setView(scrollView).setPositiveButton("إغلاق", new MainActivity$$ExternalSyntheticLambda52()).show();
    }

    public static void showHeldReturns$lambda$182(DialogInterface dialogInterface, int i) {
        Log.i(MainActivity.TAG, "held-home closed");
        dialogInterface.dismiss();
    }

}
