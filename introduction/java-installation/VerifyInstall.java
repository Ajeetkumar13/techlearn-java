import javax.tools.ToolProvider;

/**
 * Run this right after installing Java to confirm everything works.
 *   javac VerifyInstall.java
 *   java VerifyInstall
 * Tutorial: https://tech-learn.dev/java/introduction/java-installation
 */
public class VerifyInstall {

    public static void main(String[] args) {
        Runtime.Version v = Runtime.version();
        System.out.println("Java works!");
        System.out.println("Version : " + v + (isLts(v.feature()) ? "  (LTS)" : "  (non-LTS: only 6 months of updates)"));
        System.out.println("Vendor  : " + System.getProperty("java.vendor"));
        System.out.println("Home    : " + System.getProperty("java.home"));
        System.out.println("javac   : " + (ToolProvider.getSystemJavaCompiler() != null ? "available" : "MISSING - install a JDK"));
    }

    private static boolean isLts(int feature) {
        return feature == 8 || feature == 11 || feature == 17 || feature == 21 || feature == 25;
    }
}
