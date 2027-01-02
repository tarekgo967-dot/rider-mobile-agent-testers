package dev.togo.rider.offlinemap;

import android.view.View;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$15 implements View.OnClickListener {

    // عيب أصلي محفوظ: $15$1 الميت يقرأ val$okBtn
    // غير الموجود في $15 أصلًا؛ يُعلن هنا ولا يُسند
    // أبدًا حتى يتجمع الكود الميت. قراره لطارق.
    protected TextView val$okBtn;

    public Nt498$15() {
    }

    @Override
    public void onClick(View view) {
        Nt498.detailClose(false);
    }
}
