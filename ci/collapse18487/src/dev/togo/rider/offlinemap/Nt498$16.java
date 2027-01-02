package dev.togo.rider.offlinemap;

import android.view.View;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$16 implements View.OnClickListener {

    protected final TextView val$okBtn;

    public Nt498$16(TextView val$okBtn) {
        this.val$okBtn = val$okBtn;
    }

    @Override
    public void onClick(View view) {
        val$okBtn.setEnabled(false);
        Nt498.detailClose(true, new Nt498$16$1((Nt498$16) this));
    }
}
