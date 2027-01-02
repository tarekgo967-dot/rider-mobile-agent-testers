package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MapSheetOrder;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة MapSheetOrder كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر: choose بنفس ترتيب الشروط والبطاقات، وsource بنفس
 * خريطة index.html لكل بطاقة (من WhenMappings والـpacked-switch).
 * MapSheetOrder في smali غلاف يرث MapSheetOrderSource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص. Card وWhenMappings باقية
 * smali زي ما هي.
 */
public class MapSheetOrderSource {
    protected MapSheetOrderSource() {
    }

    public final MapSheetOrder.Card choose(MapSheetOrder.Facts f) {
        Intrinsics.checkNotNullParameter(f, "f");
        if (f.getWork() && f.getBrk() && !f.getHasNextStop()) {
            return MapSheetOrder.Card.BREAK;
        }
        if (!f.getHasNextStop()) {
            if (!f.getWork() && !f.getShiftKnown()) {
                return MapSheetOrder.Card.NO_SHIFT_ASSIGNED;
            }
            if (!f.getHasData() && (f.getBooting() || f.getLoadError())) {
                return MapSheetOrder.Card.NONE;
            }
        }
        if (!f.getHasNextStop() && !f.getWork()) {
            return MapSheetOrder.Card.SHIFT;
        }
        if (f.getMembershipLag() && !f.getHasNextStop()) {
            return MapSheetOrder.Card.PREPARING;
        }
        if (!f.getHasNextStop() && f.getLeft() > 0
                && f.getNoLocationAll()) {
            return MapSheetOrder.Card.NO_LOCATION;
        }
        if (!f.getHasNextStop() && f.getLeft() > 0
                && f.getRouteLockGap()) {
            return MapSheetOrder.Card.ORDER_LOCK_GAP;
        }
        if (!f.getHasNextStop() && f.getLeft() > 0) {
            return MapSheetOrder.Card.NO_LOCATION;
        }
        if (!f.getHasNextStop() && f.getNavReturn()) {
            return MapSheetOrder.Card.RETURN_POINT;
        }
        if (!f.getHasNextStop() && f.getDone() > 0) {
            return MapSheetOrder.Card.DONE;
        }
        if (!f.getHasNextStop()) {
            return MapSheetOrder.Card.NO_NEXT_ORDER;
        }
        return MapSheetOrder.Card.NEXT_STOP;
    }

    public final String source(MapSheetOrder.Card card) {
        Intrinsics.checkNotNullParameter(card, "card");
        switch (card) {
            case BREAK: return "index.html:2037";
            case NO_SHIFT_ASSIGNED: return "index.html:2039";
            case NONE: return "index.html:2042";
            case SHIFT: return "index.html:2044";
            case PREPARING: return "index.html:2047";
            case NO_LOCATION: return "index.html:2050";
            case ORDER_LOCK_GAP: return "index.html:2054";
            case RETURN_POINT: return "index.html:2055";
            case DONE: return "index.html:2056";
            case NO_NEXT_ORDER: return "index.html:2060";
            case NEXT_STOP: return "index.html:2057";
            default: throw new NoWhenBranchMatchedException();
        }
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MapSheetOrder بنفس الترتيب
    public static dev.togo.rider.offlinemap.MapSheetOrder clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MapSheetOrder();
    }
}
