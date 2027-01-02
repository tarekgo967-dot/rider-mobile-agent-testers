package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.MainActivity$legsSignature$1;
import dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1;

import android.app.AlarmManager;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.Log;
import android.widget.Toast;
import dev.togo.rider.offlinemap.DeliveryGate;
import dev.togo.rider.offlinemap.EtaFmt;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$legsSignature$1;
import dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1;
import dev.togo.rider.offlinemap.Movements;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.ProfileData;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.RouteLegs;
import dev.togo.rider.offlinemap.ShiftCounts;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.offlinemap.nav.NavStation;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/** 18477: أول مجموعة methods الرئيسي MainActivity (مساعدات نقية/
 * حسابية، خام 3,058 سطر smali/30 method في tree176) منقولة
 * حرفيًا من smali/jadx177؛ الغلاف في MainActivity.smali بنفس
 * التوقيع والأعلام (private final) يفوّض لهذه static. الحقول
 * تبقى في الرئيسي وتُقرأ عبر access$get$p (قائمة + جديدة
 * موثقة في patch177: canOperateNow/lastState/openShiftId/
 * ordersLoadedFrom/performanceRating/plannedOrdersCount/
 * routePlan/routePlanHasOrigin/routePlanSig/successMonth/
 * successTotal). رفع علم فقط: private final -> public static
 * في السورس. walletReason أُعيدت من smali بعد فشل jadx؛
 * Result/runCatching بُسّطت try/catch مكافئة في clockText/
 * pastNotBefore/mapKeptBytes/parseWhen؛ عيب shiftCounts
 * الأصلي (فرع canOperateNow/openShiftId بلا أثر) محفوظ
 * وقراره لطارق. الممنوعات لم تُلمس شكلًا ولا أداءً. */
public final class MainActivityHelpersSource {
    private MainActivityHelpersSource() {
    }

    public static String clockText(MainActivity self, String iso) {
        try {
            String format = Instant.parse(iso)
                    .atZone(ZoneId.of("Africa/Cairo"))
                    .format(DateTimeFormatter.ofPattern("h:mm a",
                            Locale.US));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return StringsKt.replace$default(
                    StringsKt.replace$default(format, "AM", "ص", false, 4,
                            (Object) null),
                    "PM", "م", false, 4, (Object) null);
        } catch (Throwable th) {
            return iso;
        }
    }

    public static Map<String, Integer> deliveryCounts(MainActivity self) {
        return Movements.INSTANCE.counts(MainActivity.access$getDeliveryLog$p(self));
    }

    public static String dueText(MainActivity self, OrdersPage.Order order) {
        Long dueMinor = order.getDueMinor();
        if (dueMinor == null) {
            return "المبلغ غير متحقق، حدّث الطلب";
        }
        long longValue = dueMinor.longValue();
        if (longValue == 0) {
            return Intrinsics.areEqual(order.getPaymentMode(), "prepaid_company") ? "مدفوع مسبقًا" : "لا يوجد مبلغ مطلوب من العميل";
        }
        return money(self, longValue) + (Intrinsics.areEqual(order.getPaymentMode(), "mixed_company") ? " متبقي بعد دفع جزء للشركة" : "");
    }

    public static String emptyReason(MainActivity self, String code) {
        if (code == null) {
            return "failed";
        }
        String str = code;
        return (StringsKt.contains$default((CharSequence) str, (CharSequence) "403", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "PT403", false, 2, (Object) null) || Intrinsics.areEqual(code, "AUTH_REQUIRED")) ? "no-permission" : "failed";
    }

    public static boolean exactAlarmAllowed(MainActivity self) {
        if (Build.VERSION.SDK_INT < 31) {
            return true;
        }
        AlarmManager alarmManager = (AlarmManager) self.getSystemService(AlarmManager.class);
        if (alarmManager == null) {
            return false;
        }
        return alarmManager.canScheduleExactAlarms();
    }

    public static String existingInstallReason(MainActivity self) {
        List emptyList;
        try {
            PackageInfo packageInfo = self.getPackageManager().getPackageInfo(self.getPackageName(), 0);
            if (packageInfo.lastUpdateTime - packageInfo.firstInstallTime > 60000) {
                return "updated";
            }
        } catch (Exception e) {
            Log.i(MainActivity.TAG, "tour-check install-read failed=" + e.getMessage());
        }
        File[] listFiles = new File(self.getApplicationInfo().dataDir, "shared_prefs").listFiles();
        if (listFiles != null) {
            ArrayList arrayList = new ArrayList(listFiles.length);
            for (File file : listFiles) {
                arrayList.add(file.getName());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!Intrinsics.areEqual((String) obj, "rider-tour.xml")) {
                    arrayList2.add(obj);
                }
            }
            emptyList = arrayList2;
        } else {
            emptyList = CollectionsKt.emptyList();
        }
        if (emptyList.isEmpty()) {
            return null;
        }
        return "keys=" + CollectionsKt.joinToString$default(emptyList, ",", null, null, 0, null, null, 62, null);
    }

    public static Long installedBuild(MainActivity self) {
        try {
            PackageInfo packageInfo = self.getPackageManager()
                    .getPackageInfo(self.getPackageName(), 0);
            return Long.valueOf(Build.VERSION.SDK_INT >= 28
                    ? packageInfo.getLongVersionCode()
                    : packageInfo.versionCode);
        } catch (Exception e) {
            Log.w(MainActivity.TAG,
                    "build-number-unavailable " + e.getMessage());
            return null;
        }
    }

    public static boolean isOutsideDeliverySquare(MainActivity self, String code) {
        if (code == null) {
            return false;
        }
        String str = code;
        return StringsKt.contains((CharSequence) str, (CharSequence) "inside", true) || StringsKt.contains((CharSequence) str, (CharSequence) "OUTSIDE", true) || StringsKt.contains((CharSequence) str, (CharSequence) "DELIVERY_RADIUS", true);
    }

    public static boolean isReplayConflict(MainActivity self, String code) {
        if (code == null) {
            return false;
        }
        String str = code;
        return StringsKt.contains$default((CharSequence) str, (CharSequence) "409", false, 2, (Object) null) || StringsKt.contains((CharSequence) str, (CharSequence) "REUSE", true);
    }

    public static int layoutFlags(MainActivity self) {
        return 1792;
    }

    public static String legsSignature(MainActivity self, List<OrdersPage.Order> ordered) {
        return CollectionsKt.joinToString$default(ordered, "|", null, null, 0, null, MainActivity$legsSignature$1.INSTANCE, 30, null);
    }

    public static long mapKeptBytes(MainActivity self) {
        try {
            Iterator it = SequencesKt.filter(
                    FilesKt.walkTopDown(new File(self.getFilesDir(), "map")),
                    MainActivity$mapKeptBytes$1$1.INSTANCE).iterator();
            long j = 0;
            while (it.hasNext()) {
                j += ((File) it.next()).length();
            }
            return j;
        } catch (Throwable th) {
            return 0L;
        }
    }

    public static String money(MainActivity self, long minor) {
        Object[] copyOf;
        String str;
        long abs = Math.abs(minor);
        String str2 = minor < 0 ? "-" : "";
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        long j = 100;
        Long valueOf = Long.valueOf(abs / j);
        long j2 = abs % j;
        if (j2 == 0) {
            copyOf = Arrays.copyOf(new Object[]{valueOf}, 1);
            str = "%,d";
        } else {
            copyOf = Arrays.copyOf(new Object[]{valueOf, Long.valueOf(j2)}, 2);
            str = "%,d.%02d";
        }
        String format = String.format(locale, str, copyOf);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return str2 + format + " ج.م";
    }

    public static String ordersDayKey(MainActivity self) {
        return ordersDayKeyOf(self, MainActivity.access$getOrdersDate$p(self));
    }

    public static String ordersDayKeyOf(MainActivity self, Calendar day) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(day.get(1)), Integer.valueOf(day.get(2) + 1), Integer.valueOf(day.get(5))}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public static String ordersReason(MainActivity self, String code) {
        if (code == null) {
            return "حاول تاني بعد شوية.";
        }
        String str = code;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "PT403", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "403", false, 2, (Object) null)) {
            return "مفيش صلاحية لعرض طلباتك.";
        }
        return Intrinsics.areEqual(code, "NETWORK") ? "مفيش اتصال بالإنترنت." : Intrinsics.areEqual(code, "AUTH_REQUIRED") ? "سجّل دخولك تاني." : "حاول تاني بعد شوية.";
    }

    public static List parseActiveIds(MainActivity self, JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONArray optJSONArray;
        if (jSONObject == null || (((optJSONObject = jSONObject.optJSONObject("work_permission")) == null || (optJSONArray = optJSONObject.optJSONArray("active_order_ids")) == null) && (optJSONArray = jSONObject.optJSONArray("active_order_ids")) == null)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            String optString = optJSONArray.optString(i);
            if (optString != null && optString.length() != 0) {
                arrayList.add(optString);
            }
        }
        return arrayList;
    }

    public static long parseWhen(MainActivity self, String value) {
        if (StringsKt.isBlank(value)) {
            return 0L;
        }
        String obj = StringsKt.trim((CharSequence) value).toString();
        for (int i = 0; i < obj.length(); i++) {
            if (!Character.isDigit(obj.charAt(i))) {
                Iterator it = CollectionsKt.listOf((Object[]) new String[]{
                        "yyyy-MM-dd'T'HH:mm:ss.SSSXXX",
                        "yyyy-MM-dd'T'HH:mm:ssXXX",
                        "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
                        "yyyy-MM-dd'T'HH:mm:ss'Z'",
                        "yyyy-MM-dd HH:mm:ssXXX",
                        "yyyy-MM-dd HH:mm:ss"}).iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    try {
                        SimpleDateFormat simpleDateFormat =
                                new SimpleDateFormat(str3, Locale.US);
                        simpleDateFormat.setTimeZone(
                                TimeZone.getTimeZone("Africa/Cairo"));
                        Date parse = simpleDateFormat.parse(obj);
                        if (parse != null) {
                            return parse.getTime();
                        }
                    } catch (Throwable th) {
                        // runCatching: فشل صيغة يكمل للتي بعدها كما الأصل
                    }
                }
                Log.i(MainActivity.TAG, "sheet-when unreadable value="
                        + StringsKt.take(obj, 32));
                return 0L;
            }
        }
        Long longOrNull = StringsKt.toLongOrNull(obj);
        if (longOrNull == null) {
            return 0L;
        }
        long longValue = longOrNull.longValue();
        return longValue > 1000000000000L ? longValue : longValue * 1000;
    }

    public static boolean pastNotBefore(MainActivity self,
            String iso) {
        try {
            return Instant.parse(iso).toEpochMilli()
                    <= System.currentTimeMillis();
        } catch (Throwable th) {
            return true;
        }
    }

    public static ProfileData profileData(MainActivity self) {
        MainActivity mainActivity = self;
        return new ProfileData(RiderProfile.INSTANCE.name(mainActivity), RiderProfile.INSTANCE.phone(mainActivity), shiftCounts(self), installedBuild(self), null, null, null, null, null, 496, null);
    }

    public static Integer ratingPercent(MainActivity self) {
        return MainActivity.access$getPerformanceRating$p(self);
    }

    public static String rootKeys(MainActivity self, JSONObject state) {
        if (state == null) {
            return "-";
        }
        Iterator<String> keys = state.keys();
        ArrayList arrayList = new ArrayList();
        while (keys.hasNext()) {
            arrayList.add(keys.next());
        }
        return CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    public static Map<String, Integer> routeNumbers(MainActivity self) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        for (Object obj : MainActivity.access$getStopOrders$p(self)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrdersPage.Order order = (OrdersPage.Order) obj;
            if (!order.getDone()) {
                linkedHashMap.put(order.getId(), Integer.valueOf(i2));
            }
            i = i2;
        }
        return linkedHashMap;
    }

    public static Map<String, Pair<String, String>> routeTravel(MainActivity self) {
        Pair pair;
        RouteLegs.Plan plan = MainActivity.access$getRoutePlan$p(self);
        if (plan == null) {
            return MapsKt.emptyMap();
        }
        List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(self);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            OrdersPage.Order order = (OrdersPage.Order) obj;
            if (!order.getDone() && order.getLat() != null && order.getLng() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!Intrinsics.areEqual(legsSignature(self, arrayList2), MainActivity.access$getRoutePlanSig$p(self))) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        double d = 0.0d;
        int i = 0;
        double d2 = 0.0d;
        boolean z = plan.getDistances().isEmpty() ? false : true;
        for (Object obj2 : arrayList2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrdersPage.Order order2 = (OrdersPage.Order) obj2;
            if (!MainActivity.access$getRoutePlanHasOrigin$p(self)) {
                i--;
            }
            if (i >= 0) {
                if (i2 > 1) {
                    d2 += 0.0d;
                }
                Double d3 = (Double) CollectionsKt.getOrNull(plan.getDistances(), i);
                if (d3 != null) {
                    d += d3.doubleValue();
                } else {
                    z = false;
                }
            }
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            String id = order2.getId();
            if (z) {
                d2 = SpeedModel.effSec(d);
                pair = TuplesKt.to(Double.isFinite(d2) ? EtaFmt.durTxt(d2) : "—", EtaFmt.kmTxt(d));
            } else {
                pair = TuplesKt.to(RouteLegs.INSTANCE.timeText(null), RouteLegs.INSTANCE.distanceText(null));
            }
            linkedHashMap2.put(id, pair);
            i = i2;
        }
        return linkedHashMap;
    }

    public static ShiftCounts shiftCounts(MainActivity self) {
        int i;
        int optInt;
        if (MainActivity.access$getOrdersLoadedFrom$p(self) == null) {
            return null;
        }
        int i2 = 0;
        if (!Intrinsics.areEqual((Object) MainActivity.access$getCanOperateNow$p(self), (Object) false) || MainActivity.access$getOpenShiftId$p(self) == null) {
        }
        List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(self);
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((OrdersPage.Order) it.next()).getDone() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        List<OrdersPage.Order> list2 = MainActivity.access$getStopOrders$p(self);
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if ((!((OrdersPage.Order) it2.next()).getDone()) && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        JSONObject jSONObject = MainActivity.access$getLastState$p(self);
        if (jSONObject != null && (optInt = jSONObject.optInt("progress_done", -1)) > i) {
            i = optInt;
        }
        if (i + i2 == 0) {
            i2 = MainActivity.access$getPlannedOrdersCount$p(self);
        }
        return new ShiftCounts(i, i2);
    }

    public static List<NavStation> stationsFor(MainActivity self, String orderId, double lat, double lng) {
        String str = orderId;
        List<OrdersPage.Order> list = MainActivity.access$getStopOrders$p(self);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            OrdersPage.Order order = (OrdersPage.Order) obj;
            if (!order.getDone() && order.getLat() != null && order.getLng() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        int i = 0;
        for (Object obj2 : arrayList2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrdersPage.Order order2 = (OrdersPage.Order) obj2;
            String zoneColor = order2.getZoneColor();
            Double lat2 = order2.getLat();
            Intrinsics.checkNotNull(lat2);
            double doubleValue = lat2.doubleValue();
            Double lng2 = order2.getLng();
            Intrinsics.checkNotNull(lng2);
            arrayList3.add(new NavStation(doubleValue, lng2.doubleValue(), i2, str != null && Intrinsics.areEqual(order2.getId(), str), zoneColor));
            i = i2;
        }
        List arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            arrayList4 = CollectionsKt.listOf(new NavStation(lat, lng, 1, true));
        }
        int size = arrayList4.size();
        if (str == null) {
            str = "-";
        }
        Log.i(MainActivity.TAG, "nav-stations count=" + size + " current=" + str);
        return arrayList4;
    }

    public static String text(MainActivity self, JSONObject o, String key) {
        if (!o.has(key) || o.isNull(key)) {
            return "";
        }
        String optString = o.optString(key);
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        return optString;
    }

    public static String walletReason(MainActivity self,
            String code, String what) {
        // أُعيدت من smali بعد فشل jadx (switch-over-string)
        if (code != null) {
            switch (code) {
                case "PT403":
                case "403":
                case "401":
                    return "مفيش صلاحية لعرض " + what + ".";
                case "NETWORK":
                    return "مفيش نت. اتأكد من الاتصال وجرب تاني.";
                default:
                    break;
            }
        }
        return "حصلت مشكلة في التحميل. جرب تاني.";
    }

    public static String walletReason$default(
            MainActivity mainActivity, String str, String str2, int i,
            Object obj) {
        if ((i & 2) != 0) {
            str2 = "المحفظة";
        }
        return walletReason(mainActivity, str, str2);
    }

    public static boolean withinDeliverySquare(MainActivity self, OrdersPage.Order order, String orderId, String whenLabel) {
        LocationSource.Fix lastKnown;
        LocationSource locationSource = MainActivity.access$getLocation$p(self);
        if (locationSource == null || (lastKnown = locationSource.getLastFix()) == null) {
            LocationSource locationSource2 = MainActivity.access$getLocation$p(self);
            lastKnown = locationSource2 != null ? locationSource2.lastKnown() : null;
        }
        Double metersToCustomer = DeliveryGate.INSTANCE.metersToCustomer(order.getLat(), order.getLng(), order.getLocationSource(), lastKnown != null ? Double.valueOf(lastKnown.getLat()) : null, lastKnown != null ? Double.valueOf(lastKnown.getLng()) : null);
        if (metersToCustomer == null) {
            Log.i(MainActivity.TAG, "deliver distance=skipped when=" + whenLabel + " reason=" + (DeliveryGate.INSTANCE.isApproximate(order.getLocationSource()) ? dev.togo.rider.offlinemap.DeliveryGate.APPROXIMATE : "no-pin-or-fix") + " id=" + orderId);
            return true;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{metersToCustomer}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        if (metersToCustomer.doubleValue() <= 250.0d) {
            Log.i(MainActivity.TAG, "deliver distance=ok when=" + whenLabel + " meters=" + format + " id=" + orderId);
            return true;
        }
        Log.i(MainActivity.TAG, "deliver refused reason=far when=" + whenLabel + " meters=" + format + " limit=" + Math.round(250.0d) + " basis=road id=" + orderId);
        Toast.makeText(self, "أنت بعيد " + Math.round(metersToCustomer.doubleValue()) + " مترًا عن العميل. اقترب حتى " + Math.round(250.0d) + " مترًا ثم سجّل التسليم.", 1).show();
        return false;
    }

}
