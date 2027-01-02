package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MapSheetOrder;

/** 18474: نقل MainActivity$WhenMappings حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityWhenMappingsSource {

    protected MainActivityWhenMappingsSource() {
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
