package dev.togo.rider.offlinemap;

import android.util.Log;
import android.view.View;
import dev.togo.rider.offlinemap.OrderCard;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class CardLong implements View.OnLongClickListener {

    public CardLong() {
    }

    public boolean onLongClick(View view) {
        Log.i("RiderCard", "longclick card");
        OrderCard.showFirst(view.getContext());
        return true;
    }
}
