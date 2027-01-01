package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: التوقيعات الحقيقية من smali. */
public class UpdateCardText {
    public static final UpdateCardText INSTANCE = new UpdateCardText();
    public UpdateCardContent of(UpdateCardState state, String detail,
            Float progress, String button) { return null; }
    public static UpdateCardContent of$default(UpdateCardText self,
            UpdateCardState state, String detail, Float progress, String button,
            int mask, Object marker) {
        return self.of(state, detail, progress, button);
    }
}
