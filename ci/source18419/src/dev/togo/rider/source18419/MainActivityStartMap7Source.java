package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.SupportSheet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/** 18475: نقل MainActivity$startMap$7 حرفيًا من smali tree174 (نصف startMap الأول)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap7Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityStartMap7Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        if (this.this$0.consumeOutsideClose("support")) {
            return Unit.INSTANCE;
        }
        String currentOrderId =
                MainActivity.access$getCurrentOrderId$p(this.this$0);
        if (currentOrderId != null
                && !StringsKt.isBlank(currentOrderId)) {
            SupportSheet supportSheet =
                    MainActivity.access$getSupportSheet$p(this.this$0);
            if (supportSheet != null) {
                StringBuilder details = new StringBuilder(
                        "\u0631\u0642\u0645 \u0627\u0644\u0623\u0648\u0631\u062f\u0631: ")
                        .append(currentOrderId);
                List stopOrders = MainActivity
                        .access$getStopOrders$p(this.this$0);
                if (stopOrders != null) {
                    Iterator it = stopOrders.iterator();
                    while (it.hasNext()) {
                        OrdersPage$Order order =
                                (OrdersPage$Order) it.next();
                        String id = order.getId();
                        if (id != null
                                && currentOrderId.equals(id)) {
                            String invoiceNo = order.getInvoiceNo();
                            if ((invoiceNo == null
                                    || invoiceNo.length() == 0
                                    || invoiceNo.equals("null"))
                                    && ((invoiceNo =
                                            order.getReference())
                                            == null
                                            || invoiceNo.length() == 0
                                            || invoiceNo.equals(
                                                    "null"))) {
                                invoiceNo = currentOrderId;
                            }
                            String customerName =
                                    order.getCustomerName();
                            if (customerName == null
                                    || customerName.equals("null")) {
                                customerName = "\u2014";
                            }
                            String address = order.getAddress();
                            if (address == null
                                    || address.equals("null")) {
                                address = "\u2014";
                            }
                            StringBuilder rebuilt = new StringBuilder(
                                    "\u0631\u0642\u0645 \u0627\u0644\u0623\u0648\u0631\u062f\u0631: ")
                                    .append(invoiceNo)
                                    .append("\n\u0627\u0644\u0639\u0645\u064a\u0644: ")
                                    .append(customerName)
                                    .append("\n\u0627\u0644\u0639\u0646\u0648\u0627\u0646: ")
                                    .append(address);
                            String building = order.getBuilding();
                            if (building != null
                                    && building.length() != 0
                                    && !building.equals("null")) {
                                rebuilt = rebuilt.append(
                                        " \u0645\u0628\u0646\u0649 ")
                                        .append(building);
                            }
                            String apartment = order.getApartment();
                            if (apartment != null
                                    && apartment.length() != 0
                                    && !apartment.equals("null")) {
                                rebuilt = rebuilt.append(
                                        " \u0634\u0642\u0629 ")
                                        .append(apartment);
                            }
                            String customerDue =
                                    order.getCustomerDue();
                            if (customerDue == null
                                    || customerDue.equals("null")) {
                                customerDue = "\u2014";
                            }
                            rebuilt = rebuilt.append(
                                    "\n\u0627\u0644\u0645\u0637\u0644\u0648\u0628 \u0645\u0646 \u0627\u0644\u0639\u0645\u064a\u0644: ")
                                    .append(customerDue);
                            String phone = order.getPhone();
                            if (phone != null && phone.length() != 0
                                    && !phone.equals("null")) {
                                rebuilt = rebuilt.append(
                                        "\n\u0631\u0642\u0645 \u0627\u0644\u0639\u0645\u064a\u0644: ")
                                        .append(phone);
                            }
                            details = rebuilt;
                        }
                    }
                }
                supportSheet.setOrderDetails118(details.toString());
                supportSheet.open(currentOrderId);
            }
            return Unit.INSTANCE;
        }
        Log.i("RiderOfflineMap",
                "support-sheet refused reason=no-next-order");
        return Unit.INSTANCE;
    }
}
