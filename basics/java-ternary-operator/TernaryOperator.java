/*
 * Ternary Operator in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-ternary-operator
 *
 * Run:  java basics/java-ternary-operator/TernaryOperator.java
 */
public class TernaryOperator {

    static String classify(int x) {
        if (x > 100) return "huge";
        if (x > 10)  return "big";
        if (x > 0)   return "medium";
        return "small";
    }

    static String grade(int score) {
        return score >= 90 ? "A"
             : score >= 80 ? "B"
             : score >= 70 ? "C"
             : score >= 60 ? "D"
             : "F";
    }

    public static void main(String[] args) {
        section("Basic usage");
        int age = 20;
        System.out.println(age >= 18 ? "adult" : "minor");
        int x = -7;
        System.out.println("abs(-7) = " + (x >= 0 ? x : -x));

        section("Type rules");
        int i = 5;
        double d = 3.14;
        double widened = true ? i : d;           // int widened to double
        System.out.println("true ? 5 : 3.14 -> " + widened + "  (note the .0)");
        Object mixed = age > 0 ? "string" : 42;  // common type is Object
        System.out.println("mixed type -> " + mixed.getClass().getSimpleName());
        byte byteResult = true ? 1 : 200;        // constant expression whose value (1) fits in byte -> compiles
        System.out.println("byte b = true ? 1 : 200 -> " + byteResult);

        section("Null unboxing trap");
        boolean condition = false;
        Integer boxed = condition ? 42 : null;   // fine — stays an Integer
        System.out.println("Integer result: " + boxed);
        try {
            int unboxed = condition ? 42 : null; // unboxes null -> NullPointerException
            System.out.println(unboxed);
        } catch (NullPointerException e) {
            System.out.println("int result -> NullPointerException");
        }

        section("Where it shines");
        for (int count : new int[]{1, 5}) {
            System.out.println("You have " + count + " message" + (count == 1 ? "" : "s"));
        }
        String username = null;
        System.out.println("Display name: " + (username != null ? username : "Guest"));

        section("Nested ternary vs a method");
        System.out.println("grade(75) = " + grade(75) + ", classify(50) = " + classify(50));
        int p = 3, q = 9, r = 6;
        String largest = p > q ? (p > r ? "p" : "r") : (q > r ? "q" : "r");
        System.out.println("largest of p, q, r = " + largest);
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
