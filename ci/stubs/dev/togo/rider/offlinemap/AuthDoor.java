package dev.togo.rider.offlinemap;
/** Stub تجميع + Step enum سورس بنفس الاسم الكامل (يُdex صراحة،
 * 18454)؛ الغلاف الحقيقي يرث AuthDoorSource. */
public final class AuthDoor
        extends dev.togo.rider.source18419.AuthDoorSource {
    public static final AuthDoor INSTANCE = new AuthDoor();
    private AuthDoor() { super(); }
    public enum Step {
        IGNORE, OPEN_DOOR, STAY_WITH_STRIP;
        private static final kotlin.enums.EnumEntries $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
        public static kotlin.enums.EnumEntries getEntries() {
            return $ENTRIES;
        }
    }
}
