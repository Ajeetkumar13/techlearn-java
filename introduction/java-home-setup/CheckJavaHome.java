import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Checks the JAVA_HOME mistakes from the tutorial: not set, pointing at bin/,
 * pointing at a runtime without javac, or pointing at a different Java than the one on PATH.
 * Tutorial: https://tech-learn.dev/java/introduction/java-home-setup
 */
public class CheckJavaHome {

    public static void main(String[] args) {
        String javaHome = System.getenv("JAVA_HOME");
        String running = System.getProperty("java.home");
        String exe = System.getProperty("os.name").startsWith("Windows") ? "javac.exe" : "javac";

        System.out.println("JAVA_HOME           : " + (javaHome == null ? "(not set)" : javaHome));
        System.out.println("Java running this   : " + running);

        if (javaHome == null || javaHome.isBlank()) {
            System.out.println("PROBLEM: JAVA_HOME is not set. Maven, Gradle and many IDEs need it.");
            return;
        }
        Path home = Path.of(javaHome);
        if (home.getFileName() != null && home.getFileName().toString().equals("bin")) {
            System.out.println("PROBLEM: JAVA_HOME points at the bin folder. Remove the trailing /bin.");
        } else if (!Files.exists(home.resolve("bin").resolve(exe))) {
            System.out.println("PROBLEM: no " + exe + " under JAVA_HOME/bin. It points at a runtime (JRE), not a JDK.");
        } else if (!Path.of(running).toAbsolutePath().normalize().startsWith(home.toAbsolutePath().normalize())) {
            System.out.println("WARNING: JAVA_HOME and the java on your PATH are different installations.");
        } else {
            System.out.println("OK: JAVA_HOME points at a JDK and matches the java on your PATH.");
        }
    }
}
