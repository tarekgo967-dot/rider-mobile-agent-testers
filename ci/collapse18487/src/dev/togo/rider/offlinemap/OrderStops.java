package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.nav.StopPins;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class OrderStops {

    public OrderStops() {
    }

    public final Triple read(JSONObject row) {
        Intrinsics.checkNotNullParameter(row, "row");
        Double number = number(row, "lat");
        if (number == null) {
            number = number(row, "latitude");
        }
        Double number2 = number(row, "lng");
        if (number2 == null) {
            number2 = number(row, "longitude");
        }
        String optString = row.optString("zone_color", "");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        String obj = StringsKt.trim(optString).toString();
        if (StringsKt.isBlank(obj)) {
            obj = null;
        }
        return new Triple(number, number2, obj);
    }

    public final List of(List orders) {
        Intrinsics.checkNotNullParameter(orders, "orders");
        ArrayList arrayList = new ArrayList();
        for (Object item : orders) {
            OrdersPage.Order order = (OrdersPage.Order) item;
            StopPins.Stop stop = null;
            if (order.getAdjustment() == null) {
                Double lat = order.getLat();
                Double lng = order.getLng();
                if (lat != null && lng != null) {
                    double doubleValue = lat.doubleValue();
                    if (!Double.isInfinite(doubleValue)
                            && !Double.isNaN(doubleValue)) {
                        double doubleValue2 = lng.doubleValue();
                        if (!Double.isInfinite(doubleValue2)
                                && !Double.isNaN(doubleValue2)
                                && (!Intrinsics.areEqual(lat, Double.valueOf(0.0d))
                                        || !Intrinsics.areEqual(
                                                lng, Double.valueOf(0.0d)))) {
                            stop = new StopPins.Stop(order.getId(),
                                    lat.doubleValue(), lng.doubleValue(),
                                    order.getZoneColor());
                        }
                    }
                }
            }
            if (stop != null) {
                arrayList.add(stop);
            }
        }
        return arrayList;
    }

    private final Double number(JSONObject row, String key) {
        if (!row.has(key) || row.isNull(key)) {
            return null;
        }
        double optDouble = row.optDouble(key, Double.NaN);
        if (Double.isInfinite(optDouble) || Double.isNaN(optDouble)) {
            return null;
        }
        return Double.valueOf(optDouble);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.OrderStops بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.OrderStops INSTANCE = new dev.togo.rider.offlinemap.OrderStops();
}
