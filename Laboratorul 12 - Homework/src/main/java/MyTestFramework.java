import java.lang.reflect.Method;

public class MyTestFramework {
    public static void test(String nameFile) throws Exception {
        int passed = 0, failed = 0;
        for (Method m : Class.forName(nameFile).getMethods()) {
            if (m.isAnnotationPresent(Test.class)) {
                try {
                    m.invoke(null);
                    passed++;
                } catch (Throwable ex) {
                    System.out.printf("Test %s failed: %s %n",
                            m, ex.getCause());
                    failed++;
                }
            }
        }
        System.out.printf("Passed: %d, Failed %d%n", passed, failed);
    }
}
