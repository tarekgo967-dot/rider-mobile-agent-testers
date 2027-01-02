package dev.togo.rider.source18419;

import android.content.SharedPreferences;
import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$24$4$5 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap2445Source extends Lambda implements Function0 {
    public final dev.togo.rider.offlinemap.nav.NavSession $session;
    public final SharedPreferences $voicePrefs;

    protected MainActivityStartMap2445Source(dev.togo.rider.offlinemap.nav.NavSession session, SharedPreferences voicePrefs) {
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
}
