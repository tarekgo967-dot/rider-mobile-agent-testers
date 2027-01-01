package dev.togo.rider.source18419;

import android.util.Log;
import android.view.View;
import dev.togo.rider.offlinemap.OrderCard;

/**
 * 18455: نقل CardLong من smali إلى سورس Java مترجم
 * بنفس اللوج وOrderCard.showFirst وإرجاع true.
 */
public class CardLongSource implements View.OnLongClickListener {
    public CardLongSource() {
    }

    public boolean onLongClick(View view) {
        Log.i("RiderCard", "longclick card");
        OrderCard.showFirst(view.getContext());
        return true;
    }
}
