import java.io.File;

/**
 * Compile once, then run the same App.class on Windows, macOS and Linux.
 * The output changes because the JVM underneath changes; the bytecode does not.
 * Tutorial: https://tech-learn.dev/java/introduction/java-platform-independence
 */
public class App {

    public static void main(String[] args) {
        System.out.println("Running on     : " + System.getProperty("os.name"));
        System.out.println("CPU arch       : " + System.getProperty("os.arch"));
        System.out.println("JVM            : " + System.getProperty("java.vm.name"));
        System.out.println("Path separator : " + File.separator + "   (Java picks the right one for you)");

        // Portable way to build a path: never hardcode "\" or "/"
        File config = new File(System.getProperty("user.home"), "app" + File.separator + "config.properties");
        System.out.println("Config path    : " + config.getPath());
    }
}
