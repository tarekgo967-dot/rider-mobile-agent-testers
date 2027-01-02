package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Home104 {

    public Home104() {
    }

    public static String clean(String str) {
        return SmallUnitsView.homeClean(str);
    }

    public static JSONObject wrap(JSONObject object) {
        try {
            return SmallUnitsView.homeWrap(object);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
