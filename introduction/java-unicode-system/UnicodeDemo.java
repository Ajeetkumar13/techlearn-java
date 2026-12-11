import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * char vs code points, surrogate pairs, escapes, and UTF-8 files.
 * If you see ? instead of symbols (common on Windows), run:
 *   java -Dstdout.encoding=UTF-8 UnicodeDemo
 * and use a UTF-8 terminal (Windows Terminal, or "chcp 65001" in cmd).
 * Tutorial: https://tech-learn.dev/java/introduction/java-unicode-system
 */
public class UnicodeDemo {

    public static void main(String[] args) throws IOException {
        // char and Unicode escapes
        char omega = 'Ω';
        char rupee = '₹';
        System.out.println("omega=" + omega + "  rupee=" + rupee + "  'A' as int=" + (int) 'A');

        // Normal escapes inside literals
        System.out.println("tab:[\t]  quote:[\"]  backslash:[\\]");

        // Surrogate pairs: one emoji, two chars
        String emoji = "😀";
        System.out.println("emoji.length()          = " + emoji.length());
        System.out.println("emoji.codePointCount()  = " + emoji.codePointCount(0, emoji.length()));

        String mixed = "A😀B";             // A + 😀 + B
        System.out.println("mixed.length()          = " + mixed.length());
        System.out.println("mixed code points       = " + mixed.codePointCount(0, mixed.length()));

        System.out.print("codePoints(): ");
        mixed.codePoints().forEach(cp -> System.out.print("[" + Character.toString(cp) + "]"));
        System.out.println();

        // Character class
        System.out.println("isLetter('α')=" + Character.isLetter('α')
                + "  isLetter('中')=" + Character.isLetter('中')
                + "  toLowerCase('Ω')=" + Character.toLowerCase('Ω'));
        int cp = "😀".codePointAt(0);
        System.out.println("getType(😀)=" + Character.getType(cp)
                + " (OTHER_SYMBOL=" + Character.OTHER_SYMBOL + ")");
        System.out.println("UnicodeBlock of α = " + Character.UnicodeBlock.of('α'));

        // Always say UTF-8 explicitly when reading and writing files
        Path file = Files.createTempFile("unicode-demo", ".txt");
        Files.writeString(file, "Hello 世界 🌍", StandardCharsets.UTF_8);
        String back = Files.readString(file, StandardCharsets.UTF_8);
        System.out.println("Round-trip through a UTF-8 file: " + back);
        System.out.println("Default charset: " + java.nio.charset.Charset.defaultCharset() + " (UTF-8 by default since Java 18)");
        Files.delete(file);
    }
}
