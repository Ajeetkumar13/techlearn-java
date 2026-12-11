import java.util.ArrayList;

/**
 * Literals (true, false, null), contextual keywords that are still legal names,
 * var, and null in a pattern-matching switch. Requires Java 21.
 * Tutorial: https://tech-learn.dev/java/introduction/java-reserved-words
 */
public class ReservedWordsDemo {

    record Point(int x, int y) { }

    static String describe(Object obj) {
        return switch (obj) {                         // Java 21: pattern matching for switch
            case null -> "null value";
            case String s -> "String of length " + s.length();
            case Integer i when i > 100 -> "big Integer " + i;
            case Integer i -> "Integer " + i;
            default -> "something else: " + obj.getClass().getSimpleName();   // switch must cover every input
        };
    }

    public static void main(String[] args) {
        // Literals: values, not keywords, but you still can't use them as names
        boolean isReady = true;
        String name = null;
        System.out.println("isReady=" + isReady + ", name=" + name);

        // Contextual keywords are ordinary identifiers outside their special position
        String module = "payment";
        int requires = 5;
        int record = 100;
        int yield = 1;
        System.out.println("module=" + module + ", requires=" + requires + ", record=" + record + ", yield=" + yield);

        // var: the compiler infers the type
        var list = new ArrayList<String>();
        list.add("inferred as ArrayList<String>");
        var count = 42;
        System.out.println(list.get(0) + ", count is an int: " + (count + 1));

        System.out.println(describe(null));
        System.out.println(describe("hello"));
        System.out.println(describe(500));
        System.out.println(describe(7));
        System.out.println(describe(new Point(1, 2)));
    }
}
