package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import okhttp3.MediaType;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class AuthClientKt {

    private static final MediaType JSON_MEDIA =
            MediaType.Companion.get("application/json");

    public AuthClientKt() {
    }

    public static final MediaType access$getJSON_MEDIA$p() {
        return JSON_MEDIA;
    }
}
