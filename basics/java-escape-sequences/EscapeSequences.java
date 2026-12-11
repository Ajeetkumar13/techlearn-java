/*
 * Escape Sequences in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-escape-sequences
 *
 * Run:  java basics/java-escape-sequences/EscapeSequences.java
 */
public class EscapeSequences {

    public static void main(String[] args) {
        section("Standard escapes");
        System.out.println("Tab:\there");
        System.out.println("Line\nBreak");
        System.out.println("Single \'quote\' and Double \"quote\"");
        System.out.println("Back\\slash");
        System.out.println("char values: \\t=" + (int) '\t' + " \\n=" + (int) '\n' + " \\r=" + (int) '\r'
                + " \\b=" + (int) '\b' + " \\f=" + (int) '\f');

        section("Windows paths and regex");
        System.out.println("C:\\Users\\Alice\\Documents\\file.txt");
        System.out.println("regex for whitespace: " + "\\s+");
        System.out.println("C:\\Users\\Alice".replaceAll("\\\\", "/"));

        section("\\n vs %n vs lineSeparator");
        String ls = System.lineSeparator();
        System.out.println("this OS line separator length = " + ls.length());
        System.out.printf("printf with %%n%n");

        section("Unicode escapes");
        System.out.println('\u03A9' + " " + '\u2665' + " " + '\u20AC' + " " + "\u4F60\u597D" + " Java\u2122");
        String emoji = "\uD83D\uDE00";
        System.out.println(emoji + " length=" + emoji.length() + " codePoints=" + emoji.codePointCount(0, emoji.length()));

        section("Octal escapes (legacy)");
        System.out.println("'\\101' = " + '\101' + ", '\\132' = " + '\132');

        section("Text blocks (Java 15+)");
        String json = """
                {
                    "service": "order-service",
                    "active": true
                }
                """;
        System.out.print(json);
        String longLine = """
                This is a very long string that \
                has no newline in the output.
                """;
        System.out.print(longLine);
        String padded = """
                Alice  \s
                """;
        System.out.println("trailing space kept with \\s: [" + padded.stripTrailing().length() + " vs " + (padded.length() - 1) + " chars]");
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
