/**
 * These all compile fine, and fail only when they run.
 * Each one is caught so you can see the exception the JVM throws.
 * Tutorial: https://tech-learn.dev/java/introduction/java-compilation-process
 */
public class RuntimeErrors {

    public static void main(String[] args) {
        run("Null pointer", () -> {
            String s = null;
            s.length();
        });
        run("Array out of bounds", () -> {
            int[] arr = new int[3];
            arr[5] = 10;
        });
        run("Invalid cast", () -> {
            Object obj = "hello";
            Integer i = (Integer) obj;
        });
        run("Division by zero", () -> {
            int zero = 0;
            int result = 10 / zero;
        });
    }

    private static void run(String label, Runnable code) {
        try {
            code.run();
        } catch (RuntimeException e) {
            System.out.printf("%-20s -> %s%n", label, e.getClass().getSimpleName());
        }
    }
}
