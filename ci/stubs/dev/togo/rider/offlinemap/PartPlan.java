package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.PartPlanPartSource;
import dev.togo.rider.source18419.PartPlanSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: PartPlan وPart غلافات smali ترث السورس،
 * وAction سورس بنفس الاسم الكامل في classes5 (18455)
 * بترتيب clinit الأصلي KEEP ثم FETCH. */
public class PartPlan extends PartPlanSource {
    public static final PartPlan INSTANCE = new PartPlan();
    private PartPlan() { super(); }
    public enum Action {
        KEEP, FETCH;
        private static final kotlin.enums.EnumEntries $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
        public static kotlin.enums.EnumEntries getEntries() {
            return $ENTRIES;
        }
    }
    public static class Part extends PartPlanPartSource {
        public Part(String name, long size, String sha256) {
            super(name, size, sha256);
        }
    }
}
