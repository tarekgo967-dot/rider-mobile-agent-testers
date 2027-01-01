package dev.togo.rider.source18419;

import android.content.Context;
import org.json.JSONObject;

/**
 * 18450: غلاف ReturnFix108 الأصلي كان مفوّضًا أصلًا إلى
 * SmallUnits18427View (منقول 18427)؛ نُقل التفويض نفسه سورسًا
 * بنفس التوقيعات، وiso/numText خاصتان كما في الأصل.
 */
public class ReturnFix108Source {
    public ReturnFix108Source() {}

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
}
