package dev.togo.rider.offlinemap;
import android.content.Context;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/** Stub تجميع + Style enum سورس بنفس الاسم الكامل (يُdex صراحة). */
public final class NavBeacon extends dev.togo.rider.source18419.NavBeaconSource {
    public NavBeacon(Context context) { super(context); }
    public enum Style {
        PULSE, HALO;
        private static final EnumEntries $ENTRIES =
            EnumEntriesKt.enumEntries(values());
        public static EnumEntries getEntries() { return $ENTRIES; }
    }
}
