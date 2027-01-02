package dev.togo.rider.source18419;

import android.content.Intent;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.SettingsPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18474: نقل MainActivity$pickImage$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityPickImage1Source extends Lambda implements Function0 {
    public final SettingsPage $it;
    public final MainActivity this$0;

    protected MainActivityPickImage1Source(SettingsPage it, MainActivity this_0) {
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
}
