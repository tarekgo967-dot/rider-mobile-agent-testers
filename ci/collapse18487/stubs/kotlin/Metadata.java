package kotlin;
import java.lang.annotation.*;
/** Stub تجميع فقط لإعادة إنتاج Metadata الأصلية في الكلاسات المدمجة. */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR,
        ElementType.FIELD})
public @interface Metadata {
    int[] mv() default {};
    int k() default 1;
    int xi() default 0;
    String[] d1() default {};
    String[] d2() default {};
    String pn() default "";
    String xs() default "";
}
