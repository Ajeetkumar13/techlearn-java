/**
 * Shows that a plain JDK is Java SE: it contains java.* modules,
 * but no Jakarta EE APIs (those come from libraries such as Spring Boot or an app server).
 * Tutorial: https://tech-learn.dev/java/introduction/java-editions
 */
public class EditionCheck {

    public static void main(String[] args) {
        System.out.println("Java version : " + System.getProperty("java.version"));
        System.out.println("Vendor       : " + System.getProperty("java.vendor"));
        System.out.println("Runtime name : " + System.getProperty("java.runtime.name"));

        long seModules = ModuleLayer.boot().modules().stream()
                .filter(m -> m.getName().startsWith("java."))
                .count();
        System.out.println("java.* modules in this runtime: " + seModules);

        System.out.println("Has java.sql (part of Java SE)?        " + isPresent("java.sql.Connection"));
        System.out.println("Has java.net.http (part of Java SE)?   " + isPresent("java.net.http.HttpClient"));
        System.out.println("Has jakarta.servlet (Jakarta EE)?      " + isPresent("jakarta.servlet.Servlet"));
        System.out.println("Has jakarta.persistence (Jakarta EE)?  " + isPresent("jakarta.persistence.Entity"));
    }

    private static boolean isPresent(String className) {
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }
}
