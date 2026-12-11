/*
 * Literals in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-literals
 *
 * Run:  java basics/java-literals/Literals.java
 */
public class Literals {

    public static void main(String[] args) {
        section("Integer literals");
        int million = 1_000_000;                    // underscores are just for readability
        long cardNumber = 1234_5678_9012_3456L;     // 16 digits needs long (too big for int)
        long population = 8_000_000_000L;
        System.out.println(million + " " + cardNumber + " " + population);
        System.out.println("hex 0xFF = " + 0xFF + ", binary 0b1010_1010 = " + 0b1010_1010);
        System.out.println("octal 0777 = " + 0777 + ", and the trap: 010 = " + 010);
        // long wrong = 3_000_000_000;   // COMPILE ERROR — integer number too large

        section("Floating-point literals");
        double avogadro = 6.022e23;
        float lightSpeed = 3.0e8f;
        // float bad = 3.14;            // COMPILE ERROR — possible lossy conversion
        System.out.println(avogadro + " " + lightSpeed + " hex float 0x1.8p1 = " + 0x1.8p1);
        System.out.println("1.0/0.0 = " + (1.0 / 0.0) + ", 0.0/0.0 = " + (0.0 / 0.0));

        section("Character literals");
        char tab = '\t', backslash = '\\', quote = '\'', dq = '"';
        System.out.println("[" + tab + "] " + backslash + " " + quote + " " + dq);
        System.out.println("Unicode: " + '\u03A9' + " " + '\u20B9' + " " + '\u00A9');
        char fromInt = 65, fromHex = 0x42;
        System.out.println("char a = 65 -> " + fromInt + ", char b = 0x42 -> " + fromHex);
        char c = 'A';
        System.out.println("c + 1 = " + (c + 1) + ", (char)(c + 1) = " + (char) (c + 1));

        section("Boolean literals");
        boolean yes = true, no = false;
        // boolean b = 1;               // COMPILE ERROR — int is not boolean in Java
        System.out.println(yes + " " + no);

        section("String literals");
        System.out.println("She said \"Hello\"");
        System.out.println("C:\\Users\\Alice");
        System.out.println("Sum: " + 1 + 2 + "  vs  Sum: " + (1 + 2));
        String json = """
                {
                    "name": "Alice",
                    "age": 25
                }
                """;
        System.out.print(json);
        String p = "Hello", q = "Hello", r = new String("Hello");
        System.out.println("pool p == q: " + (p == q) + ", p == new String: " + (p == r) + ", equals: " + p.equals(r));

        section("null literal");
        String nothing = null;
        System.out.println("\"Value: \" + null = " + ("Value: " + nothing));
        System.out.println("null instanceof String = " + (nothing instanceof String));
        // int x = null;                // COMPILE ERROR — primitives cannot be null
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
