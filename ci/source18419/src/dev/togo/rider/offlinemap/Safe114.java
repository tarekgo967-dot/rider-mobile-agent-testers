package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.SmallUnits18427View;

import android.view.View;

/**
 * 18458: نقل بقايا Safe114 (عنقود C4، 19 سطر smali) حرفيًا:
 * attach يفوّض لـSmallUnits18427View.attachSafe كما في
 * الأصل. الغلاف في smali يرث هذا السورس.
 */
public final class Safe114 {
    public Safe114() {
    }

    public static void attach(View view) {
        SmallUnits18427View.attachSafe(view);
    }
}
