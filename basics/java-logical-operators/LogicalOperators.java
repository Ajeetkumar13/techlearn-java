/*
 * Logical Operators in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-logical-operators
 *
 * Run:  java basics/java-logical-operators/LogicalOperators.java
 */
public class LogicalOperators {

    static boolean validateName(String name) {
        System.out.println("  validateName ran");
        return name != null && !name.isBlank();
    }

    static boolean validateEmail(String email) {
        System.out.println("  validateEmail ran");
        return email != null && email.contains("@");
    }

    public static void main(String[] args) {
        section("Truth tables");
        boolean[] values = {true, false};
        System.out.println("A     B     A&&B  A||B  A^B");
        for (boolean a : values) {
            for (boolean b : values) {
                System.out.printf("%-5b %-5b %-5b %-5b %-5b%n", a, b, a && b, a || b, a ^ b);
            }
        }

        section("&& short-circuits — safe division and null checks");
        int x = 0;
        System.out.println("(x != 0) && (10 / x > 1) = " + ((x != 0) && (10 / x > 1)));
        String name = null;
        System.out.println("name != null && name.length() > 0 = " + (name != null && name.length() > 0));

        section("! and De Morgan");
        int age = 20, score = 60;
        System.out.println(!(age < 18 || score < 50) + " == " + (age >= 18 && score >= 50));

        section("& vs && — side effects");
        System.out.println("With &&:");
        boolean r1 = validateName("") && validateEmail("a@b.com");
        System.out.println("With &:");
        boolean r2 = validateName("") & validateEmail("a@b.com");
        System.out.println("results: " + r1 + " " + r2);

        section("& and | on ints are bitwise");
        System.out.println("5 & 3 = " + (5 & 3) + ", 5 | 3 = " + (5 | 3));

        section("Guard with ||");
        for (String input : new String[]{null, "", "ok"}) {
            if (input == null || input.isEmpty()) {
                System.out.println("skipping [" + input + "]");
                continue;
            }
            System.out.println("processing " + input);
        }
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
