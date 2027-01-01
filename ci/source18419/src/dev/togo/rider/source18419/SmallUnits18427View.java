package dev.togo.rider.source18419;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;

import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Offline102;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * 18427: نقل Fetch92 + Safe114 + ReturnFix108 كاملة من smali إلى
 * سورس Java مترجم، تكافؤ سطر بسطر.
 */
public final class SmallUnits18427View implements Runnable {
    public MainActivity act;
    public int mode;

    public SmallUnits18427View() {}

    // Fetch92
    public static String cacheTime(Context context) {
        try {
            long at = context.getSharedPreferences("rider-offline102", 0)
                .getLong("at", 0);
            if (at > 0) {
                return new SimpleDateFormat("HH:mm", Locale.US)
                    .format(new Date(at));
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    public static void onLoading(MainActivity activity) {
        if (!Offline102.fresh) {
            SmallUnits18427View job = new SmallUnits18427View();
            job.act = activity;
            job.mode = 0;
            activity.runOnUiThread(job);
        }
    }

    public static void onNoSession(MainActivity activity) {
        SmallUnits18427View job = new SmallUnits18427View();
        job.act = activity;
        job.mode = 1;
        activity.runOnUiThread(job);
    }

    @Override
    public void run() {
        try {
            MainActivity activity = act;
            if (activity == null) return;
            if (mode == 0) {
                if (Offline102.fresh) return;
                OfflineView.restoreInto(activity);
                HomeOverlay home = MainActivity.access$getHome$p(activity);
                if (home == null) return;
                String time = cacheTime(activity);
                String text = time != null
                    ? "جاري تحديث الطلبات… آخر حالة محفوظة " + time
                    : "جاري تحديث الطلبات…";
                home.setStateStrip(HomeOverlay.Strip.FAILED, text, "إعادة المحاولة",
                    new dev.togo.rider.offlinemap.MainActivity$loadOrders$2$9$2(activity));
                List stopOrders = MainActivity.access$getStopOrders$p(activity);
                if (stopOrders == null || stopOrders.isEmpty()) {
                    home.setCapsuleError();
                }
                return;
            }
            HomeOverlay home = MainActivity.access$getHome$p(activity);
            if (home == null) return;
            home.setStateStrip(HomeOverlay.Strip.AUTH,
                "انتهت الجلسة. سجّل الدخول من جديد.", "تسجيل الدخول",
                new dev.togo.rider.offlinemap.MainActivity$onAuthExpired$2(activity));
        } catch (Throwable ignored) {
        }
    }

    // Safe114
    public static void attachSafe(final View view) {
        if (view == null) return;
        final int baseTop = view.getPaddingTop();
        final int baseBottom = view.getPaddingBottom();
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @Override
            public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                if (Build.VERSION.SDK_INT >= 30) {
                    android.graphics.Insets bars = insets.getInsets(
                        WindowInsets.Type.systemBars()
                            | WindowInsets.Type.displayCutout());
                    v.setPadding(v.getPaddingLeft(), baseTop + bars.top,
                        v.getPaddingRight(), baseBottom + bars.bottom);
                }
                return insets;
            }
        });
        view.requestApplyInsets();
    }

    // ReturnFix108
    public static class Cb implements Function1 {
        public final LocationSource.Fix[] holder;
        public final CountDownLatch latch;

        public Cb(CountDownLatch latch, LocationSource.Fix[] holder) {
            this.latch = latch;
            this.holder = holder;
        }

        @Override
        public Object invoke(Object fix) {
            holder[0] = (LocationSource.Fix) fix;
            latch.countDown();
            return Unit.INSTANCE;
        }
    }

    public static boolean enrich108(Context context, JSONObject out, String decision,
                                    String orderId, String jwt) {
        try {
            DataApiClient.Outcome outcome = new DataApiClient(jwt).state();
            if (!outcome.getOk() || outcome.getRow() == null) {
                Log.w("RiderOfflineMap", "returnfix108 fail reason=state");
                return false;
            }
            JSONArray orders = outcome.getRow().optJSONArray("orders");
            if (orders == null) {
                Log.w("RiderOfflineMap", "returnfix108 fail reason=state");
                return false;
            }
            boolean found = false;
            for (int i = 0; i < orders.length(); i++) {
                JSONObject row = orders.optJSONObject(i);
                if (row == null) continue;
                if (!orderId.equals(row.optString("id"))) continue;
                if (!row.has("version")) break;
                long version = row.optLong("version", -1);
                if (version < 0) break;
                out.put("expected_version", version);
                found = true;
                break;
            }
            if (!found) {
                Log.w("RiderOfflineMap",
                    "returnfix108 fail reason=order-not-in-state");
                return false;
            }
            if ("partial_return".equals(decision)) {
                CountDownLatch latch = new CountDownLatch(1);
                LocationSource.Fix[] holder = new LocationSource.Fix[1];
                new LocationSource(context).requestOneShot(10000,
                    new Cb(latch, holder));
                latch.await(12000, TimeUnit.MILLISECONDS);
                LocationSource.Fix fix = holder[0];
                if (fix == null) {
                    Log.w("RiderOfflineMap", "returnfix108 fail reason=no-fresh-gps");
                    return false;
                }
                out.put("gps_latitude", numText(fix.getLat()));
                out.put("gps_longitude", numText(fix.getLng()));
                out.put("gps_accuracy_m", numText(fix.getAccuracyMeters()));
                long time = fix.getTimeMillis();
                if (time <= 0) time = System.currentTimeMillis();
                out.put("gps_fix_at", iso(time));
            }
            Log.i("RiderOfflineMap", "returnfix108 enriched expected_version+gps ok");
            return true;
        } catch (Throwable t) {
            Log.w("RiderOfflineMap", "returnfix108 fail reason=exception");
            return false;
        }
    }

    public static String iso(long millis) {
        SimpleDateFormat format = new SimpleDateFormat(
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        return format.format(new Date(millis));
    }

    public static String numText(double value) {
        String text = String.format(Locale.US, "%.6f", value);
        while (text.endsWith("0") && text.contains(".")) {
            text = text.substring(0, text.length() - 1);
        }
        if (text.endsWith(".")) text = text.substring(0, text.length() - 1);
        if (text.length() == 0) text = "0";
        return text;
    }
}
