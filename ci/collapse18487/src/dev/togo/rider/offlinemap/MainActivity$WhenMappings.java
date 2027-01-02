package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MapSheetOrder;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$WhenMappings {


    public MainActivity$WhenMappings() {
    }

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[MapSheetOrder.Card.values().length];
        try {
            iArr[MapSheetOrder.Card.BREAK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapSheetOrder.Card.NO_SHIFT_ASSIGNED.ordinal()] = 2;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapSheetOrder.Card.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapSheetOrder.Card.PREPARING.ordinal()] = 4;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapSheetOrder.Card.NO_LOCATION.ordinal()] = 5;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapSheetOrder.Card.ORDER_LOCK_GAP.ordinal()] = 6;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapSheetOrder.Card.RETURN_POINT.ordinal()] = 7;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapSheetOrder.Card.DONE.ordinal()] = 8;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapSheetOrder.Card.NO_NEXT_ORDER.ordinal()] = 9;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapSheetOrder.Card.SHIFT.ordinal()] = 10;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapSheetOrder.Card.NEXT_STOP.ordinal()] = 11;
        } catch (NoSuchFieldError unused) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
