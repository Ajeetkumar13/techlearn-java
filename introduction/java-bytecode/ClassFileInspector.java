import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * Reads the first 8 bytes of a compiled .class file: the 0xCAFEBABE magic number
 * and the class file version, which tells you which Java release compiled it.
 *
 * Usage: java ClassFileInspector.java            (inspects its own class file)
 * Tutorial: https://tech-learn.dev/java/introduction/java-bytecode
 */
public class ClassFileInspector {

    public static void main(String[] args) throws IOException {
        try (InputStream raw = ClassFileInspector.class.getResourceAsStream("ClassFileInspector.class")) {
            if (raw == null) {
                System.out.println("Compile first: javac ClassFileInspector.java && java ClassFileInspector");
                return;
            }
            DataInputStream in = new DataInputStream(raw);
            int magic = in.readInt();
            int minor = in.readUnsignedShort();
            int major = in.readUnsignedShort();

            System.out.printf("Magic number : 0x%X%n", magic);
            System.out.println("Major version: " + major + "  (= Java " + (major - 44) + ")");
            System.out.println("Minor version: " + minor);
        }
    }
}
