package dev.togo.rider.offlinemap;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$8 extends ViewOutlineProvider {


    public Nt498$8() {
    }

    @Override
    public void getOutline(View view, Outline outline) {
        outline.setAlpha(0.0f);
    }
}
