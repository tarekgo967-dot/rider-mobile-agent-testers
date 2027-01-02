package dev.togo.rider.offlinemap;

import android.content.Context;
import android.view.View;
import android.widget.ScrollView;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$CapScroll extends ScrollView {

    public int capPx;

    public Nt498$CapScroll(Context context) {
        super(context);
        this.capPx = Integer.MAX_VALUE;
    }

    @Override
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.capPx,
                Integer.MIN_VALUE));
    }
}
