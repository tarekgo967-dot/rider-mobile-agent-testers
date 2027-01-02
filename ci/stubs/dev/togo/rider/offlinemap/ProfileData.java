package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.ProfileDataSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث ProfileDataSource. */
public class ProfileData extends ProfileDataSource {
    public ProfileData(String name, String phone, ShiftCounts counts,
            Long buildNumber, Long mapBytes, Integer totalSuccess,
            Integer monthSuccess, Integer rating, ShiftWindow shift) {
        super(name, phone, counts, buildNumber, mapBytes, totalSuccess,
            monthSuccess, rating, shift);
    }
    public ProfileData(String name, String phone, ShiftCounts counts,
            Long buildNumber, Long mapBytes, Integer totalSuccess,
            Integer monthSuccess, Integer rating, ShiftWindow shift,
            int mask, DefaultConstructorMarker marker) {
        super(name, phone, counts, buildNumber, mapBytes, totalSuccess,
            monthSuccess, rating, shift, mask, marker);
    }
}
