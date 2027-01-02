package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
@kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
public final class MapSheetOrder$WhenMappings {


    public MapSheetOrder$WhenMappings() {
    }

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[dev.togo.rider.offlinemap.MapSheetOrder.Card.values().length];
        try {
            iArr[dev.togo.rider.offlinemap.MapSheetOrder.Card.BREAK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.MapSheetOrder.Card.NO_SHIFT_ASSIGNED.ordinal()] = 2;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.MapSheetOrder.Card.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.MapSheetOrder.Card.SHIFT.ordinal()] = 4;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.MapSheetOrder.Card.PREPARING.ordinal()] = 5;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.MapSheetOrder.Card.NO_LOCATION.ordinal()] = 6;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.MapSheetOrder.Card.ORDER_LOCK_GAP.ordinal()] = 7;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.MapSheetOrder.Card.RETURN_POINT.ordinal()] = 8;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.MapSheetOrder.Card.DONE.ordinal()] = 9;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.MapSheetOrder.Card.NO_NEXT_ORDER.ordinal()] = 10;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dev.togo.rider.offlinemap.MapSheetOrder.Card.NEXT_STOP.ordinal()] = 11;
        } catch (NoSuchFieldError unused) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
