package dev.togo.rider.source18419;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.WaLink;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openAssignments$page$1$4 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenAssignmentsPage14Source extends Lambda implements Function1 {
    public final MainActivity this$0;

    protected MainActivityOpenAssignmentsPage14Source(MainActivity this$0) {
        super(1);
        this.this$0 = this$0;
    }

    public final void invoke(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        WaLink waLink = WaLink.INSTANCE;
        String name = RiderProfile.INSTANCE.name(this.this$0);
        if (name == null) {
            name = "";
        }
        String waUrl = waLink.waUrl(phone, name);
        Log.i("RiderOfflineMap", "assignments-whatsapp number=" + WaLink.INSTANCE.waNum(phone));
        if (waUrl != null) {
            MainActivity mainActivity = this.this$0;
            try {
                mainActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(waUrl)));
        
            } catch (Throwable th) {
                ResultKt.createFailure(th); // constructor-impl هوية مهملة في الأصل
            }
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
