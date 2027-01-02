package dev.togo.rider.offlinemap;

/** 18461: enum سورس بنفس الاسم الكامل في classes5 (عنقود C7 قائمة
 * التنقل) بترتيب clinit الأصلي ASSIGNED/ORDERS/WALLET/ACCOUNT/
 * PROFILE/SUPPORT/DESTINATION/SETTINGS/ABOUT ونفس label/icon/open
 * لكل صف وgetEntries؛ ملف smali اتحذف. نقل حرفي بلا تغيير. */
public enum MenuPage {
    ASSIGNED("\u0645\u0634\u0627\u0648\u064a\u0631\u064a", R.drawable.ic_mi_orders, true),
    ORDERS("\u0627\u0644\u0637\u0644\u0628\u0627\u062a", R.drawable.ic_mi_orders, true),
    WALLET("\u0627\u0644\u0645\u062d\u0641\u0638\u0629", R.drawable.ic_mi_wallet, false),
    ACCOUNT("\u062d\u0633\u0627\u0628\u064a", R.drawable.ic_mi_person, false),
    PROFILE("\u0627\u0644\u0645\u0644\u0641 \u0627\u0644\u0634\u062e\u0635\u064a", R.drawable.ic_mi_person, false),
    SUPPORT("\u0627\u0644\u062f\u0639\u0645 \u0641\u064a \u0631\u062d\u0644\u062a\u064a", R.drawable.ic_mi_support, false),
    DESTINATION("\u0627\u0644\u062a\u0648\u062c\u0647 \u0625\u0644\u0649 \u0648\u062c\u0647\u0629", R.drawable.ic_mi_destnav, false),
    SETTINGS("\u0627\u0644\u0625\u0639\u062f\u0627\u062f\u0627\u062a", R.drawable.ic_settings, true),
    ABOUT("\u0639\u0646 \u0627\u0644\u062a\u0637\u0628\u064a\u0642", R.drawable.ic_about, true);

    private final String label;
    private final int icon;
    private final boolean open;

    MenuPage(String label, int icon, boolean open) {
        this.label = label;
        this.icon = icon;
        this.open = open;
    }

    public final String getLabel() {
        return label;
    }

    public final int getIcon() {
        return icon;
    }

    public final boolean getOpen() {
        return open;
    }

    private static final kotlin.enums.EnumEntries $ENTRIES =
        kotlin.enums.EnumEntriesKt.enumEntries(values());
    public static kotlin.enums.EnumEntries getEntries() {
        return $ENTRIES;
    }
}
