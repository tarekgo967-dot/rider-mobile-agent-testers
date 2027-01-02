package dev.togo.rider.offlinemap;

import android.content.SharedPreferences;
import android.util.Log;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$24$4$5 extends Lambda implements Function0 {

    public final dev.togo.rider.offlinemap.nav.NavSession $session;
    public final SharedPreferences $voicePrefs;

    public MainActivity$startMap$24$4$5(dev.togo.rider.offlinemap.nav.NavSession session, SharedPreferences voicePrefs) {
        super(0);
        this.$session = session;
        this.$voicePrefs = voicePrefs;
    }

    @Override
    public final Object invoke() {
        this.$session.toggleMute();
        this.$voicePrefs.edit()
                .putBoolean("muted", this.$session.getMuted()).apply();
        Log.i("RiderOfflineMap", "nav-voice muted="
                + this.$session.getMuted()
                + " persisted=true source=tap");
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
