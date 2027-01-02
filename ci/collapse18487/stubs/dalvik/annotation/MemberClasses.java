package dalvik.annotation;
import java.lang.annotation.*;
/** Stub تجميع فقط؛ الكلاس الحقيقي في boot classpath. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface MemberClasses {
    Class<?>[] value();
}
