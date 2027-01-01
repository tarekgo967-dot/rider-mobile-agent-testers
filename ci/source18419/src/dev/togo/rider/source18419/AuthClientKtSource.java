package dev.togo.rider.source18419;

import okhttp3.MediaType;

/**
 * 18455: نقل AuthClientKt من smali إلى سورس Java مترجم
 * بنفس JSON_MEDIA الخاص وaccess$getJSON_MEDIA$p
 * وقيمة application/json.
 */
public class AuthClientKtSource {
    private static final MediaType JSON_MEDIA =
            MediaType.Companion.get("application/json");

    public AuthClientKtSource() {
    }

    public static final MediaType access$getJSON_MEDIA$p() {
        return JSON_MEDIA;
    }
}
