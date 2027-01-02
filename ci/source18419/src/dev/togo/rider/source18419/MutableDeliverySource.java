package dev.togo.rider.source18419;

/** 18483: نقل كونستركتور Movements$MutableDelivery وحقوله
 * الخمسة حرفيًا من smali tree182؛ الغلاف يرث هذا السورس،
 * وفحصا Intrinsics قبل super كما الأصل عبر check18483.
 * at تبدأ "" وcollected/wage صفر كما الأصل. */
public class MutableDeliverySource {
    public String at;
    public long collected;
    public final String orderId;
    public final String reference;
    public long wage;

    public static void check18483(String orderId, String reference) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(
                orderId, "orderId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(
                reference, "reference");
    }

    protected MutableDeliverySource(String orderId, String reference) {
        this.orderId = orderId;
        this.reference = reference;
        this.at = "";
    }
}
