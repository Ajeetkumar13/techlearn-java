/*
 * Assignment Operators in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-assignment-operators
 *
 * Run:  java basics/java-assignment-operators/AssignmentOperators.java
 */
public class AssignmentOperators {

    public static void main(String[] args) {
        section("Basic and chained assignment");
        int a, b, c;
        a = b = c = 100;
        System.out.println(a + " " + b + " " + c);

        section("All compound operators");
        int x = 20;
        x += 5;  System.out.println("x += 5   -> " + x);
        x -= 3;  System.out.println("x -= 3   -> " + x);
        x *= 2;  System.out.println("x *= 2   -> " + x);
        x /= 4;  System.out.println("x /= 4   -> " + x);
        x %= 3;  System.out.println("x %= 3   -> " + x);
        x = 0b1010_1010;
        x &= 0b1111_0000; System.out.println("x &= mask -> " + x);
        x |= 0b0000_1111; System.out.println("x |= mask -> " + x);
        x ^= 0b0000_1111; System.out.println("x ^= mask -> " + x);
        x = 8;
        x <<= 2;  System.out.println("x <<= 2  -> " + x);
        x >>= 1;  System.out.println("x >>= 1  -> " + x);
        x >>>= 1; System.out.println("x >>>= 1 -> " + x);

        section("The hidden cast");
        byte small = 10;
        small += 5;              // means small = (byte)(small + 5)
        // small = small + 5;    // COMPILE ERROR — int can't go into byte
        System.out.println("byte += 5 -> " + small);
        byte wraps = 100;
        wraps += 100;            // (byte) 200
        System.out.println("byte 100 += 100 -> " + wraps + "  (silent overflow)");
        float f = 1.5f;
        f += 0.1;                // double result cast back to float
        System.out.println("float 1.5f += 0.1 -> " + f);

        section("+= with Strings");
        String s = "Count: ";
        s += 42;
        s += true;
        s += null;
        System.out.println(s);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) sb.append(i);
        System.out.println("StringBuilder in a loop: " + sb);

        section("Accumulators");
        int sum = 0;
        for (int n : new int[]{1, 2, 3, 4, 5}) sum += n;
        long factorial = 1;
        for (int i = 1; i <= 10; i++) factorial *= i;
        System.out.println("sum = " + sum + ", 10! = " + factorial);
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
