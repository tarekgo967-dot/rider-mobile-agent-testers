package org.json;
/** Stub تجميع واختبار فقط: الكلاس الحقيقي من أندرويد وقت التشغيل.
 * 18484: RuntimeException في stub التجميع فقط حتى لا يفرض checked
 * على سورس Kotlin الأصلي؛ لا يدخل dex ولا يغير توقيعًا. */
public class JSONException extends RuntimeException {
    public JSONException(String message) { super(message); }
    public JSONException(String message, Throwable cause) { super(message, cause); }
}
