/*
 * Data Types in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/data-types
 *
 * Run:  java basics/data-types/DataTypes.java
 */
import java.math.BigDecimal;
import java.util.Arrays;

public class DataTypes {

    public static void main(String[] args) {
        System.out.println("== The 8 primitive types ==");
        byte    b = 100;
        short   s = 30000;
        int     i = 100000;
        long    l = 9999999999L;
        float   f = 3.14f;
        double  d = 3.14159265;
        char    c = 'A';
        boolean flag = true;
        System.out.println(b + " " + s + " " + i + " " + l + " " + f + " " + d + " " + c + " " + flag);

        System.out.println("\n== Why not double (or float) for money ==");
        System.out.println("0.1 + 0.2 as double     = " + (0.1 + 0.2));
        System.out.println("0.1 + 0.2 as BigDecimal = " + new BigDecimal("0.1").add(new BigDecimal("0.2")));

        System.out.println("\n== Reference types ==");
        String name = "TechLearn";
        int[] scores = {85, 90, 78, 95};
        String[] cities = {"Dubai", "London", "Tokyo"};
        System.out.println(name + " " + Arrays.toString(scores) + " " + Arrays.toString(cities));

        System.out.println("\n== Type casting ==");
        int whole = 100;
        double widened = whole;            // widening: automatic
        double pi = 3.14159;
        int approx = (int) pi;             // narrowing: explicit, decimals cut off
        int parsed = Integer.parseInt("42");  // String -> int
        System.out.println(widened + " " + approx + " " + parsed);
    }
}
