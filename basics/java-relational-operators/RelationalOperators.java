/*
 * Relational Operators in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-relational-operators
 *
 * Run:  java basics/java-relational-operators/RelationalOperators.java
 */
import java.math.BigDecimal;
import java.util.Objects;

public class RelationalOperators {

    public static void main(String[] args) {
        section("The six relational operators");
        int a = 10, b = 20;
        System.out.println((a == b) + " " + (a != b) + " " + (a > b) + " " + (a < b) + " " + (a >= b) + " " + (a <= b));

        section("== on primitives vs objects");
        char c1 = 'A', c2 = 65;
        System.out.println("'A' == 65: " + (c1 == c2));
        String s1 = new String("Hello"), s2 = new String("Hello");
        System.out.println("new String ==: " + (s1 == s2) + ", equals: " + s1.equals(s2));
        System.out.println("Objects.equals(null, null): " + Objects.equals(null, null));

        section("Comparing Strings");
        String status = null;
        System.out.println("\"ACTIVE\".equals(null): " + "ACTIVE".equals(status));
        System.out.println("\"Apple\".compareTo(\"Banana\") = " + "Apple".compareTo("Banana"));
        System.out.println("equalsIgnoreCase: " + "active".equalsIgnoreCase("ACTIVE"));

        section("Wrapper pitfalls");
        Integer i100a = 100, i100b = 100, i200a = 200, i200b = 200;
        System.out.println("100 == 100: " + (i100a == i100b) + ", 200 == 200: " + (i200a == i200b)
                + ", 200 equals 200: " + i200a.equals(i200b));

        section("Floating point");
        double sum = 0.1 + 0.2;
        System.out.println("0.1 + 0.2 == 0.3: " + (sum == 0.3) + ", value " + sum);
        System.out.println("within epsilon: " + (Math.abs(sum - 0.3) < 1e-10));
        System.out.println("BigDecimal compareTo: " + (new BigDecimal("0.1").add(new BigDecimal("0.2")).compareTo(new BigDecimal("0.3")) == 0));
        System.out.println("new BigDecimal(0.1) = " + new BigDecimal(0.1));

        section("char comparisons");
        char ch = 'G';
        System.out.println("uppercase? " + (ch >= 'A' && ch <= 'Z') + ", 'A' < 'a'? " + ('A' < 'a'));
        char grade = 'B';
        switch (grade) {
            case 'A' -> System.out.println("Excellent");
            case 'B' -> System.out.println("Good");
            default  -> System.out.println("Keep going");
        }
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
