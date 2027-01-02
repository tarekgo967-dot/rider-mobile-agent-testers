package dev.togo.rider.offlinemap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الغلاف الحقيقي يرث AssignmentsSource (18454)
 * والحقول والتفويضات موروثة منه. */
public final class Assignments
        extends dev.togo.rider.source18419.AssignmentsSource {
    public static final Assignments INSTANCE = new Assignments();
    public Assignments() { super(); }
    public static final class Result
            extends dev.togo.rider.source18419.AssignmentsResultSource {
        public Result(List orders, int dropped, int held, int pending,
                      List heldReturns, List warehouse) {
            super(orders, dropped, held, pending, heldReturns, warehouse);
        }
        public Result(List orders, int dropped, int held, int pending,
                      List heldReturns, List warehouse, int mask,
                      DefaultConstructorMarker marker) {
            super(orders, dropped, held, pending, heldReturns, warehouse, mask, marker);
        }
    }
}
