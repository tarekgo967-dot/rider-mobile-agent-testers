package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.UpdateControllerSource;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import dev.togo.rider.offlinemap.UpdateService;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18449: نقل UpdateService$Companion من smali إلى سورس Java
 * مترجم، تكافؤ حرفي: begin بتعمل startForegroundService بـIntent
 * على كلاس UpdateService المكشوف في المانيفست بنفس الاسم.
 * الغلاف في smali بيحتفظ بالكونستركتورين الخاص والـsynthetic
 * بنفس التوقيعين. الوارد من سورس classes5.dex
 * (UpdateControllerSource) بتوقيع حرفي.
 */
public final class UpdateService$Companion {
    private UpdateService$Companion() {
    }

    public final void begin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContextCompat.startForegroundService(context,
            new Intent(context, (Class<?>) UpdateService.class));
    }

    public UpdateService$Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this();
    }
}
