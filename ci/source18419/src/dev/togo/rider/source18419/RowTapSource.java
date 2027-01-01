package dev.togo.rider.source18419;

import android.util.Log;
import android.view.View;
import dev.togo.rider.offlinemap.OrderCard;
import dev.togo.rider.offlinemap.OrdersPeek;

/**
 * 18455: نقل RowTap من smali إلى سورس Java مترجم
 * بتكافؤ حرفي، ومنه عيب الأصل الموثق: الجسم يعمل فقط
 * عند row == null فيرمي NPE عند getId، وعند row غير
 * فارغ لا يعمل شيئًا؛ لم يُصلح هنا لأن كبسولة
 * الأوردرات ممنوعة شكلًا وأداءً وقرار إصلاحه لطارق.
 * jadx عرض الشرط كما هو في smali.
 */
public class RowTapSource implements View.OnClickListener {
    private final OrdersPeek.Row row;

    public RowTapSource(OrdersPeek.Row row) {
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
