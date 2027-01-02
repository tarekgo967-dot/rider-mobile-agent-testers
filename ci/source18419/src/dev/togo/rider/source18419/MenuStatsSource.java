package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MenuStats;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18461: نقل MenuStats (عنقود C7 قائمة التنقل) من smali إلى سورس
 * Java مترجم، نقل حرفي: نفس الحقول الثلاثة (remainingOrders و
 * successTotal وsuccessMonth) والكونستركتورات وcomponent1..3 و
 * copy/copy$default وequals/hashCode/toString بنفس النص. غلاف
 * MenuStats في smali يرث هذا السورس ويحتفظ بالكونستركتورات
 * الثلاثة بنفس التوقيعات. jadx فكّ الكلاس (96 سطرًا) واتحقق ضد
 * smali tree160؛ component أُعيدت من smali لأن jadx دمجها في
 * الـgetters.
 */
public class MenuStatsSource {
    private final Integer remainingOrders;
    private final Integer successTotal;
    private final Integer successMonth;

    protected MenuStatsSource(Integer remainingOrders,
            Integer successTotal, Integer successMonth) {
        this.remainingOrders = remainingOrders;
        this.successTotal = successTotal;
        this.successMonth = successMonth;
    }

    public static MenuStats copy$default(MenuStats self,
            Integer remainingOrders, Integer successTotal,
            Integer successMonth, int mask, Object marker) {
        if ((mask & 1) != 0) {
            remainingOrders = self.getRemainingOrders();
        }
        if ((mask & 2) != 0) {
            successTotal = self.getSuccessTotal();
        }
        if ((mask & 4) != 0) {
            successMonth = self.getSuccessMonth();
        }
        return self.copy(remainingOrders, successTotal, successMonth);
    }

    public final Integer component1() {
        return this.remainingOrders;
    }

    public final Integer component2() {
        return this.successTotal;
    }

    public final Integer component3() {
        return this.successMonth;
    }

    public final MenuStats copy(Integer remainingOrders,
            Integer successTotal, Integer successMonth) {
        return new MenuStats(remainingOrders, successTotal, successMonth);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuStats)) {
            return false;
        }
        MenuStats o = (MenuStats) other;
        return Intrinsics.areEqual(this.remainingOrders,
                o.getRemainingOrders())
                && Intrinsics.areEqual(this.successTotal,
                o.getSuccessTotal())
                && Intrinsics.areEqual(this.successMonth,
                o.getSuccessMonth());
    }

    @Override
    public int hashCode() {
        Integer num = this.remainingOrders;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.successTotal;
        int hashCode2 = (hashCode
                + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.successMonth;
        return hashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override
    public String toString() {
        return "MenuStats(remainingOrders=" + this.remainingOrders
                + ", successTotal=" + this.successTotal
                + ", successMonth=" + this.successMonth + ")";
    }

    public final Integer getRemainingOrders() {
        return this.remainingOrders;
    }

    public final Integer getSuccessTotal() {
        return this.successTotal;
    }

    public final Integer getSuccessMonth() {
        return this.successMonth;
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.MenuStats
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ MenuStatsSource(java.lang.Integer a0, java.lang.Integer a1, java.lang.Integer a2, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this((mask & 1) != 0 ? null : a0, (mask & 2) != 0 ? null : a1, (mask & 4) != 0 ? null : a2);
    }
}
