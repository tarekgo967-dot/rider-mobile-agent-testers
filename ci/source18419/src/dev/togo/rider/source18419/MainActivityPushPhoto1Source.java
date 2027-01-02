package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.RiderProfile;

/** 18474: نقل MainActivity$pushPhoto$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityPushPhoto1Source implements Runnable {
    public final String $path;
    public final MainActivity this$0;

    protected MainActivityPushPhoto1Source(MainActivity this_0, String path) {
        this.this$0 = this_0;
        this.$path = path;
    }

    @Override
    public final void run() {
        try {
            run$orig111();
        } catch (Throwable e) {
            Log.e("RiderOfflineMap", "async-guard111 pushPhoto", e);
        }
    }

    public final void run$orig111() {
        String name = RiderProfile.INSTANCE.name(this.this$0);
        boolean ok = new AuthClient(this.this$0)
                .updateUser(this.this$0, name, this.$path);
        Log.i("RiderOfflineMap", "profile-photo-push ok=" + ok);
    }
}
