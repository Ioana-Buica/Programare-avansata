import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Test { }

public class MyProgram {
    @Test
    public static void m1() { }
    public static void m2() { }
    @Test public static void m3(int a) {
        throw new RuntimeException("Boom");
    }
    public static void m4() { }
    @Test public static void m5() {
        System.out.println("m5 method was used");
    }
    public static void m6() { }
    @Test public static void m7() {
        throw new RuntimeException("Crash");
    }
    public static void m8() { }
}
