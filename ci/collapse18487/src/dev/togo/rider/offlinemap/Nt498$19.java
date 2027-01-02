package dev.togo.rider.offlinemap;

import android.view.View;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$19 implements View.OnClickListener {

    // عيب أصلي محفوظ: $19$1 الميت يقرأ val$n غير
    // الموجود في $19 أصلًا؛ يُعلن هنا ولا يُسند أبدًا
    // حتى يتجمع الكود الميت. قراره لطارق.
    protected NotificationCenter.Item val$n;

    public Nt498$19() {
    }

    @Override
    public void onClick(View view) {
        String str = Nt498.access$2100();
        Nt498.celClose();
        if (str != null) {
            Nt498.detail(str);
        }
    }
}
