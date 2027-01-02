package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MenuPage;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$drawer$2$WhenMappings {


    public MainActivity$drawer$2$WhenMappings() {
    }

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[MenuPage.values().length];
        try {
            iArr[MenuPage.ASSIGNED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuPage.ORDERS.ordinal()] = 2;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuPage.WALLET.ordinal()] = 3;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuPage.ACCOUNT.ordinal()] = 4;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuPage.ABOUT.ordinal()] = 5;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuPage.DESTINATION.ordinal()] = 6;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuPage.SUPPORT.ordinal()] = 7;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuPage.PROFILE.ordinal()] = 8;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuPage.SETTINGS.ordinal()] = 9;
        } catch (NoSuchFieldError unused) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
