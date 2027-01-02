package kotlin.jvm.internal;
/** Stub تجميع فقط: توقيع Kotlin الحقيقي Lambda(int). */
public abstract class Lambda {
    private final int arity;
    protected Lambda(int arity) { this.arity = arity; }
    public String toString() {
        return getClass().getName() + "/" + arity;
    }
}
