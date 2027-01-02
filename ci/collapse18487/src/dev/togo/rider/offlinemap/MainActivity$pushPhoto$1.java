package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$pushPhoto$1 implements Runnable {

    public final String $path;
    public final MainActivity this$0;

    public MainActivity$pushPhoto$1(MainActivity this_0, String path) {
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
