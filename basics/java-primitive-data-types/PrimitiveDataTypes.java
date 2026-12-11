/*
 * Primitive Data Types in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-primitive-data-types
 *
 * Run:  java basics/java-primitive-data-types/PrimitiveDataTypes.java
 */
import java.math.BigDecimal;

public class PrimitiveDataTypes {

    // Fields get default values automatically
    static byte dByte; static short dShort; static int dInt; static long dLong;
    static float dFloat; static double dDouble; static char dChar; static boolean dBoolean;

    public static void main(String[] args) {
        section("byte");
        System.out.println("range: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println("(byte) 128 = " + (byte) 128 + ", (byte) 200 = " + (byte) 200);
        byte x = 10, y = 20;
        // byte sum = x + y;          // COMPILE ERROR — byte + byte is int
        byte sum = (byte) (x + y);
        System.out.println("byte sum with cast = " + sum);

        section("short");
        System.out.println("range: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);

        section("int");
        System.out.println("range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("255 as hex/binary/octal: " + 0xFF + " " + 0b11111111 + " " + 0377);
        System.out.println("MAX_VALUE + 1 = " + (Integer.MAX_VALUE + 1) + "  (silent overflow)");
        try {
            Math.addExact(Integer.MAX_VALUE, 1);
        } catch (ArithmeticException e) {
            System.out.println("Math.addExact throws: " + e.getMessage());
        }
        System.out.println("10 / 3 = " + (10 / 3) + ", 10 % 3 = " + (10 % 3));

        section("long");
        long population = 8_000_000_000L;   // L suffix required above int range
        // long wrong = 3_000_000_000;      // COMPILE ERROR — integer number too large
        System.out.println("population = " + population + ", Long.MAX_VALUE = " + Long.MAX_VALUE);
        long start = System.nanoTime();
        long elapsed = System.nanoTime() - start;
        System.out.println("elapsed ns (timer demo) = " + elapsed);

        section("float");
        // float bad = 3.14;              // COMPILE ERROR — 3.14 is a double literal
        float big = 1234567.89f;
        System.out.println("1234567.89f prints as " + big + "  (~7 digits of precision)");
        System.out.println("1.0f / 0.0f = " + (1.0f / 0.0f) + ", 0.0f / 0.0f = " + (0.0f / 0.0f));

        section("double");
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2));
        System.out.println("0.1 + 0.2 == 0.3 ? " + (0.1 + 0.2 == 0.3));
        System.out.println("with epsilon: " + (Math.abs((0.1 + 0.2) - 0.3) < 1e-10));
        System.out.println("BigDecimal: " + new BigDecimal("0.1").add(new BigDecimal("0.2")));

        section("char");
        char c = 'A';
        System.out.println("(int) 'A' = " + (int) c + ", (char)(c + 1) = " + (char) (c + 1));
        System.out.println("'A' + 1 = " + (c + 1) + "  (int arithmetic)");
        System.out.println("Unicode: " + 'Ω' + " " + '₹');
        StringBuilder alphabet = new StringBuilder();
        for (char ch = 'A'; ch <= 'Z'; ch++) alphabet.append(ch);
        System.out.println(alphabet);

        section("boolean");
        boolean a = true, b = false;
        System.out.println("a && b = " + (a && b) + ", a || b = " + (a || b) + ", !a = " + !a + ", a ^ b = " + (a ^ b));
        // int n = (int) a;              // COMPILE ERROR — boolean cannot be cast

        section("default values (fields only)");
        System.out.println(dByte + " " + dShort + " " + dInt + " " + dLong + " " + dFloat + " "
                + dDouble + " " + (int) dChar + " " + dBoolean);
        // Local variables have NO default:
        // int z; System.out.println(z);   // COMPILE ERROR — might not have been initialized
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
