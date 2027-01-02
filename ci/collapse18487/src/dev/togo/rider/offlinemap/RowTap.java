package dev.togo.rider.offlinemap;

import android.util.Log;
import android.view.View;
import dev.togo.rider.offlinemap.OrderCard;
import dev.togo.rider.offlinemap.OrdersPeek;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class RowTap implements View.OnClickListener {

    private final OrdersPeek.Row row;

    public RowTap(OrdersPeek.Row row) {
        this.row = row;
    }

    public void onClick(View view) {
        OrdersPeek.Row row = this.row;
        if (row == null) {
            view.getContext();
            row.getId();
            Log.i("RiderCard", "rowtap id=" + row.getId());
            OrderCard.showById(view.getContext(), row.getId());
        }
    }
}
