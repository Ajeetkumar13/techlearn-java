/*
 * Operators in Java (overview) — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-operators
 *
 * Run:  java basics/java-operators/Operators.java
 */
public class Operators {

    static int calls = 0;

    static boolean expensive() {
        calls++;
        return true;
    }

    public static void main(String[] args) {
        section("Precedence");
        System.out.println("2 + 3 * 4 = " + (2 + 3 * 4));
        System.out.println("(2 + 3) * 4 = " + ((2 + 3) * 4));
        System.out.println("true || false && false = " + (true || false && false));

        section("Associativity");
        System.out.println("10 - 3 - 2 = " + (10 - 3 - 2) + "  (left to right)");
        int a, b, c;
        a = b = c = 10;                 // right to left
        System.out.println("a = b = c = 10 -> " + a + " " + b + " " + c);
        int n = 0;
        String sign = n > 0 ? "positive" : n < 0 ? "negative" : "zero";
        System.out.println("nested ternary for 0 -> " + sign);

        section("Short-circuit evaluation");
        String name = null;
        System.out.println("name != null && name.length() > 0 -> " + (name != null && name.length() > 0));
        boolean r1 = false && expensive();
        System.out.println("false && expensive(): calls = " + calls);
        boolean r2 = false & expensive();
        System.out.println("false &  expensive(): calls = " + calls + "  (both sides ran)");

        section("Type promotion in expressions");
        byte x = 10, y = 20;
        int sum = x + y;
        System.out.println("byte + byte -> int: " + sum);
        System.out.println("7 / 2 = " + (7 / 2) + ", (double) 7 / 2 = " + ((double) 7 / 2));
        System.out.println("\"Sum: \" + 1 + 2 = " + ("Sum: " + 1 + 2) + ", with parens = " + ("Sum: " + (1 + 2)));
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
