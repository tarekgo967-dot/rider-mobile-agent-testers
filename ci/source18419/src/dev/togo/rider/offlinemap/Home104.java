package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.SmallUnitsView;

import org.json.JSONObject;

/**
 * 18455: نقل بقايا Home104 من smali إلى سورس Java
 * مترجم؛ الجسم منقول أصلًا في SmallUnitsView فهذا نقل
 * الغلاف فقط بنفس توقيعي clean وwrap.
 */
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
