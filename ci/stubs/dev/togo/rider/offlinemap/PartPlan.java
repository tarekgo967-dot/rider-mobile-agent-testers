package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.PartPlanPartSource;
import dev.togo.rider.source18419.PartPlanSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: PartPlan وPart غلافات smali ترث السورس،
 * وAction باقية smali زي ما هي. */
public class PartPlan extends PartPlanSource {
    public static final PartPlan INSTANCE = new PartPlan();
    private PartPlan() { super(); }
    public enum Action { FETCH, KEEP }
    public static class Part extends PartPlanPartSource {
        public Part(String name, long size, String sha256) {
            super(name, size, sha256);
        }
    }
}
