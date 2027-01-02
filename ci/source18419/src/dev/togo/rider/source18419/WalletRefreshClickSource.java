package dev.togo.rider.source18419;

/** 18483: نقل كونستركتور WalletRefreshClick وحقله page
 * حرفيًا من smali tree182؛ الغلاف يرث هذا السورس ويحتفظ
 * بـimplements OnClickListener وتفويض onClick كما 18482. */
public class WalletRefreshClickSource {
    public final dev.togo.rider.offlinemap.WalletPage page;

    protected WalletRefreshClickSource(
            dev.togo.rider.offlinemap.WalletPage page) {
        this.page = page;
    }
}
