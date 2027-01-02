package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MenuPage;

/** 18473: نقل MainActivity$drawer$2$WhenMappings حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. */
public class MainActivityDrawer2WhenMappingsSource {

    protected MainActivityDrawer2WhenMappingsSource() {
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
