/*
 * Unary Operators in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-unary-operators
 *
 * Run:  java basics/java-unary-operators/UnaryOperators.java
 */
public class UnaryOperators {

    public static void main(String[] args) {
        section("Unary + and -");
        int a = 5;
        System.out.println("-a = " + (-a) + ", -(-5) = " + (-(-5)) + ", -(3 + 4) = " + (-(3 + 4)));
        byte b = 42;
        int promoted = +b;       // unary + promotes byte to int
        System.out.println("+b (byte promoted to int) = " + promoted);

        section("Prefix vs postfix");
        int x = 5;
        int pre = ++x;
        System.out.println("++x -> value " + pre + ", x now " + x);
        int y = 5;
        int post = y++;
        System.out.println("y++ -> value " + post + ", y now " + y);
        int i = 3;
        System.out.println("i++ * 2 = " + (i++ * 2) + " (i now " + i + ")");
        System.out.println("++i * 2 = " + (++i * 2) + " (i now " + i + ")");
        int val = 5;
        val = val++;
        System.out.println("val = val++ leaves val = " + val);

        section("In loops");
        StringBuilder out = new StringBuilder();
        int n = 10;
        while (n-- > 0) out.append(n).append(' ');
        System.out.println("while (n-- > 0): " + out);
        out.setLength(0);
        n = 10;
        while (--n > 0) out.append(n).append(' ');
        System.out.println("while (--n > 0): " + out);

        section("! logical NOT");
        int age = 20, score = 40;
        System.out.println("!(x > 3) = " + !(x > 3));
        // System.out.println(!x > 3);   // COMPILE ERROR — ! needs a boolean
        System.out.println(!(age < 18 || score < 50) + " == " + (age >= 18 && score >= 50));

        section("~ bitwise complement: ~n == -(n + 1)");
        for (int v : new int[]{0, 1, 5, -1}) System.out.println("~" + v + " = " + ~v);
        int flags = 0xFF, WRITE_FLAG = 0b10;
        flags &= ~WRITE_FLAG;
        System.out.println("0xFF with write bit cleared = " + flags);
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
