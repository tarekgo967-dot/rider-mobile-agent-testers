package dev.togo.rider.offlinemap;

import android.content.Context;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.source18419.*;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class ReturnFix108 {

    public ReturnFix108() {}

    public static boolean enrich108(Context context, JSONObject out,
            String decision, String orderId, String jwt) {
        return SmallUnits18427View.enrich108(context, out, decision,
                                             orderId, jwt);
    }

    private static String iso(long millis) {
        return SmallUnits18427View.iso(millis);
    }

    private static String numText(double value) {
        return SmallUnits18427View.numText(value);
    }
    public static class Cb implements Function1 {

        private final LocationSource.Fix[] holder;
        private final CountDownLatch latch;

        public Cb(CountDownLatch latch,
                                    LocationSource.Fix[] holder) {
            this.latch = latch;
            this.holder = holder;
        }

        @Override public Object invoke(Object value) {
            return new SmallUnits18427View.Cb(latch, holder).invoke(value);
        }
    }
}
