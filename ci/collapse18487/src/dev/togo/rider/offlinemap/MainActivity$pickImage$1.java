package dev.togo.rider.offlinemap;

import android.content.Intent;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.SettingsPage;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$pickImage$1 extends Lambda implements Function0 {

    public final SettingsPage $it;
    public final MainActivity this$0;

    public MainActivity$pickImage$1(SettingsPage it, MainActivity this_0) {
        super(0);
        this.$it = it;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "settings-pick-image-tapped");
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        this.this$0.startActivityForResult(intent, 4703);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
