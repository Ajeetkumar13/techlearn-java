/*
 * Arithmetic Operators in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-arithmetic-operators
 *
 * Run:  java basics/java-arithmetic-operators/ArithmeticOperators.java
 */
public class ArithmeticOperators {

    public static void main(String[] args) {
        section("The five basic operators");
        int a = 17, b = 5;
        System.out.println(a + b + " " + (a - b) + " " + (a * b) + " " + (a / b) + " " + (a % b));
        double x = 17.0, y = 5.0;
        System.out.println((x / y) + " " + (x % y));

        section("Integer division truncates toward zero");
        System.out.println("7/2=" + (7 / 2) + " -7/2=" + (-7 / 2) + " 1/3=" + (1 / 3));
        int total = 7, count = 2;
        double wrongAvg = total / count, rightAvg = (double) total / count;
        System.out.println("average wrong = " + wrongAvg + ", right = " + rightAvg);
        try {
            int zero = 0;
            System.out.println(5 / zero);
        } catch (ArithmeticException e) {
            System.out.println("5 / 0 -> ArithmeticException: " + e.getMessage());
        }
        System.out.println("5.0 / 0.0 = " + (5.0 / 0.0) + ", 0.0 / 0.0 = " + (0.0 / 0.0));

        section("Modulo — sign follows the dividend");
        System.out.println("-10%3=" + (-10 % 3) + " 10%-3=" + (10 % -3) + " -10%-3=" + (-10 % -3));
        System.out.println("5.5 % 2.2 = " + (5.5 % 2.2));
        int n = -3;
        System.out.println("always-positive mod: ((-3 % 7) + 7) % 7 = " + ((n % 7) + 7) % 7);

        section("Increment / decrement");
        int p = 5;
        int pre = ++p;
        int q = 5;
        int post = q++;
        System.out.println("++p -> " + pre + " (p=" + p + "), q++ -> " + post + " (q=" + q + ")");
        int i = 5;
        i = i++;   // trap: i stays 5
        System.out.println("i = i++ leaves i = " + i);

        section("Mixed types");
        byte b1 = 10;
        b1 += 5;   // compound assignment hides a cast
        System.out.println("byte b += 5 -> " + b1);
        char c = 'A';
        System.out.println("'A' + 1 = " + (c + 1) + ", (char)('A' + 1) = " + (char) (c + 1));

        section("Overflow");
        System.out.println("MAX + 1 = " + (Integer.MAX_VALUE + 1) + ", MIN - 1 = " + (Integer.MIN_VALUE - 1));
        try {
            Math.multiplyExact(Integer.MAX_VALUE, 2);
        } catch (ArithmeticException e) {
            System.out.println("multiplyExact: " + e.getMessage());
        }
        double nan = Double.NaN;
        System.out.println("Double.MAX_VALUE * 2 = " + (Double.MAX_VALUE * 2) + ", NaN == NaN: " + (nan == nan));

        section("String concatenation with +");
        System.out.println("Sum: " + 1 + 2);
        System.out.println("Sum: " + (1 + 2));
        System.out.println(1 + 2 + " sum");
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
