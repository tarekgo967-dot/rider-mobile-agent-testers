package dev.togo.rider.offlinemap.routing;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/**
 * 18445: نقل enum ManeuverType من smali إلى سورس Java مترجم بنفس الاسم
 * الكامل وترتيب الثوابت حرفيًا من clinit الأصلي (الترتيب بيحكم
 * ordinal في WhenMappings) ونفس values/valueOf وgetEntries و$ENTRIES.
 * ملف smali اتحذف والكلاس بييجي من classes5.dex؛ $ENTRIES مش
 * synthetic في السورس (فرق ميتاداتا بس، بلا أثر وظيفي).
 * الملف ساكن في stubs/ لأن ده مكان الـstub القديم في ريبو CI
 * (الكوميت upsert بس بلا حذف)، لكنه سورس حقيقي وبيتdex صراحةً
 * في خطوة d8، مش stub تجميع.
 */
public enum ManeuverType {
    DEPART, TURN, SLIGHT, SHARP, STRAIGHT, UTURN, ROUNDABOUT, EXIT_ROUNDABOUT, MERGE, ON_RAMP, OFF_RAMP, FORK, END_OF_ROAD, ARRIVE;

    private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
