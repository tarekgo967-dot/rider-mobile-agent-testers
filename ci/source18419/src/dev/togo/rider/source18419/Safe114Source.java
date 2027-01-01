package dev.togo.rider.source18419;

import android.view.View;

/**
 * 18458: نقل بقايا Safe114 (عنقود C4، 19 سطر smali) حرفيًا:
 * attach يفوّض لـSmallUnits18427View.attachSafe كما في
 * الأصل. الغلاف في smali يرث هذا السورس.
 */
public class Safe114Source {
    public Safe114Source() {
    }

    public static void attach(View view) {
        SmallUnits18427View.attachSafe(view);
    }
}
