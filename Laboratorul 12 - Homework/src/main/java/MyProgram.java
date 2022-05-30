import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Test { }

public class MyProgram {
    @Test
    public static void m1(String s) {
        System.out.println("m1 got the String: " + s);
    }
    @Test public static void m2(int a) {
        System.out.println("m2 got the number: " + a);
    }
    @Test public static void m3() {
        throw new RuntimeException("Boom");
    }
    public static void m4() { }

    @Test public void m5() {
        System.out.println("m5 method was used");
    }
    public static void m6() { }
    @Test public static void m7() {
        throw new RuntimeException("Crash");
    }
    public static void m8() { }
}
