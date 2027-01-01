package dev.togo.rider.source18419;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

import dev.togo.rider.offlinemap.Fetch92;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Offline102;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.Session;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 18426: نقل وحدة Offline102 كاملة (كاش الطلبات دون اتصال) من smali
 * إلى سورس Java مترجم، تكافؤ سطر بسطر. الحقول الستاتيك في smali.
 */
public final class OfflineView implements Runnable {
    public Context ctx;
    public List orders;

    public OfflineView() {}

    public static void clearCache(Context context) {
        context.getSharedPreferences("rider-offline102", 0).edit().clear().apply();
    }

    public static boolean guard(Context context) {
        if (Offline102.stale) {
            Ui102View.toast(context,
                "البيانات قديمة وقد تكون الإدارة غيّرتها. التسليم والتحصيل وتغيير الترتيب يحتاجون اتصالًا وتأكيد الخادم.");
            return true;
        }
        return false;
    }

    public static boolean isStale() {
        return Offline102.stale;
    }

    public static OrdersPage.Order makeOrder(JSONObject json) {
        String id = str(json, "id");
        if (id == null || id.length() == 0) return null;
        OrdersPage.Order order = new OrdersPage.Order(
            id,
            str(json, "name"),
            str(json, "ref"),
            str(json, "zone"),
            str(json, "addr"),
            str(json, "due"),
            str(json, "fee"),
            false,
            str(json, "kind"),
            json.isNull("lat") ? null : Double.valueOf(json.optDouble("lat")),
            json.isNull("lng") ? null : Double.valueOf(json.optDouble("lng")),
            str(json, "zc"),
            str(json, "ls"),
            str(json, "nb"),
            str(json, "bld"),
            str(json, "apt"),
            str(json, "det"),
            str(json, "phone"),
            json.isNull("dm") ? null : Long.valueOf(json.optLong("dm", 0)),
            str(json, "pay"),
            null,
            json.optBoolean("wh", false),
            json.isNull("ver") ? null : Long.valueOf(json.optLong("ver", 0)),
            null);
        order.invoiceNo = str(json, "inv");
        order.deliveryDate = str(json, "dd");
        return order;
    }

    public static String onFail(Context context) {
        Offline102.stale = true;
        String message;
        try {
            ConnectivityManager cm = (ConnectivityManager)
                context.getSystemService("connectivity");
            if (cm == null) {
                message = "تعذّر تحديث الطلبات، تجري إعادة المحاولة";
            } else {
                NetworkInfo info = cm.getActiveNetworkInfo();
                if (info == null || !info.isConnected()) {
                    message = "لا يوجد اتصال بالإنترنت، تجري إعادة المحاولة";
                } else {
                    message = "تعذّر تحديث الطلبات، تجري إعادة المحاولة";
                }
            }
        } catch (Throwable t) {
            message = "تعذّر تحديث الطلبات، تجري إعادة المحاولة";
        }
        String cacheTime = Fetch92.cacheTime(context);
        if (cacheTime != null) {
            message = message + " آخر حالة محفوظة " + cacheTime;
        }
        return message;
    }

    public static void onFresh(Context context, List orders) {
        Offline102.stale = false;
        Offline102.fresh = true;
        if (orders != null) {
            OfflineView job = new OfflineView();
            job.ctx = context;
            job.orders = new ArrayList(orders);
            new Thread(job).start();
        }
    }

    public static void putStr(JSONObject json, String key, String value) {
        if (value != null) {
            try {
                json.put(key, value);
            } catch (Throwable ignored) {
            }
        }
    }

    public static void restoreInto(MainActivity activity) {
        if (Offline102.fresh || Offline102.restored) return;
        Offline102.restored = true;
        try {
            String subject = Session.INSTANCE.subject(activity);
            if (subject == null) return;
            android.content.SharedPreferences prefs =
                activity.getSharedPreferences("rider-offline102", 0);
            if (!subject.equals(prefs.getString("uid", null))) return;
            String rows = prefs.getString("rows", null);
            if (rows == null) return;
            JSONArray array = new JSONArray(rows);
            if (array.length() == 0) return;
            ArrayList list = new ArrayList();
            for (int i = 0; i < array.length(); i++) {
                JSONObject row = array.optJSONObject(i);
                if (row == null) continue;
                OrdersPage.Order order = makeOrder(row);
                if (order == null) continue;
                list.add(order);
            }
            if (list.isEmpty()) return;
            Offline102.stale = true;
            activity.home102SetOrders(list);
            Log.i("Offline102", "cache restored read-only");
        } catch (Throwable ignored) {
        }
    }

    public static String str(JSONObject json, String key) {
        if (!json.isNull(key)) return json.optString(key);
        return null;
    }

    @Override
    public void run() {
        try {
            String subject = Session.INSTANCE.subject(ctx);
            if (subject == null || subject.length() == 0) return;
            JSONArray array = new JSONArray();
            Iterator it = orders.iterator();
            int count = 0;
            while (it.hasNext() && count < 300) {
                OrdersPage.Order order = (OrdersPage.Order) it.next();
                if (order.getDone()) continue;
                JSONObject row = new JSONObject();
                putStr(row, "id", order.getId());
                putStr(row, "name", order.getCustomerName());
                putStr(row, "ref", order.getReference());
                putStr(row, "zone", order.getZoneName());
                putStr(row, "addr", order.getAddress());
                putStr(row, "due", order.getCustomerDue());
                putStr(row, "fee", order.getCourierFee());
                putStr(row, "kind", order.getJobKind());
                putStr(row, "zc", order.getZoneColor());
                putStr(row, "ls", order.getLocationSource());
                putStr(row, "nb", order.getNotBefore());
                putStr(row, "bld", order.getBuilding());
                putStr(row, "apt", order.getApartment());
                putStr(row, "det", order.getOrderDetails());
                putStr(row, "phone", order.getPhone());
                putStr(row, "pay", order.getPaymentMode());
                putStr(row, "inv", order.invoiceNo);
                putStr(row, "dd", order.deliveryDate);
                if (order.getLat() != null) row.put("lat", order.getLat());
                if (order.getLng() != null) row.put("lng", order.getLng());
                if (order.getDueMinor() != null) row.put("dm", order.getDueMinor());
                if (order.getVersion() != null) row.put("ver", order.getVersion());
                row.put("wh", order.getWarehousePending());
                array.put(row);
                count++;
            }
            ctx.getSharedPreferences("rider-offline102", 0).edit()
                .putString("uid", subject)
                .putLong("at", System.currentTimeMillis())
                .putString("rows", array.toString())
                .apply();
        } catch (Throwable ignored) {
        }
    }
}
