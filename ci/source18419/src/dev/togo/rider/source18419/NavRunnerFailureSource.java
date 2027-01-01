package dev.togo.rider.source18419;

/**
 * 18451: نقل NavRunner$Failure (abstract) من smali إلى سورس Java
 * مترجم (jadx exit 0 متقاطعًا مع smali tree150). الغلاف بنفس
 * الاسم والكونستركتورين (الخاص والـsynthetic بالماركر)؛ الأبناء
 * يرثون الغلاف نفسه فتبقى instanceof Failure كما في الأصل.
 */
public abstract class NavRunnerFailureSource {
    private final String code;
    private final String message;

    public NavRunnerFailureSource(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }
}
