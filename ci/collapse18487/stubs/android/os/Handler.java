package android.os;
/** Stub تجميع/اختبار فقط: التوقيعات الحقيقية، post لا ينفذ في الاختبار. */
public class Handler {
    public Handler() { }
    public Handler(Looper looper) { }
    public boolean post(Runnable runnable) { return true; }
    public boolean postDelayed(Runnable runnable, long delayMillis) { return true; }
    public void removeCallbacks(Runnable runnable) { }
    public void removeCallbacksAndMessages(Object token) { }
}
