package dev.togo.rider.offlinemap;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.source18419.*;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class First102 implements View.OnClickListener {

    public static boolean canOp;
    public static String firstId;
    public static boolean known;
    public static HashSet planIds;
    public static HashSet unconfirmed;
    public View btnView;
    public LinearLayout container;
    public Context ctx;
    public View lineView;
    public OrdersPage.Order order;

    public First102() {
    }

    public static int applyFirst(List list) {
        return FirstView.applyFirst(list);
    }

    public static void maybeButton(
            Context context, LinearLayout layout, OrdersPage.Order order) {
        FirstView.maybeButton(context, layout, order,
                Typefaces.INSTANCE.bold());
    }

    public static void onState(Context context, JSONObject first,
            JSONObject second, boolean z) {
        FirstView.onState(context, first, second, z);
    }

    public void onClick(View view) {
        FirstView firstView = new FirstView();
        firstView.btnView = this.btnView;
        firstView.container = this.container;
        firstView.ctx = this.ctx;
        firstView.lineView = this.lineView;
        firstView.order = this.order;
        firstView.bold = Typefaces.INSTANCE.bold();
        firstView.onClick(view);
    }
}
