import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * The coding standards from the tutorial applied in one small, runnable class:
 * file layout order, constants, immutability, guard clauses, Optional,
 * specific exceptions with a cause, and try-with-resources.
 * Tutorial: https://tech-learn.dev/java/introduction/java-coding-standards
 */
public class OrderService {

    // Constants first
    private static final double HIGH_VALUE_THRESHOLD = 50_000.0;
    private static final int LEGAL_AGE = 18;

    // Immutable value object
    record User(String email, int age, boolean premium, int yearsActive) { }

    static class OrderProcessingException extends RuntimeException {
        OrderProcessingException(String message, Throwable cause) {
            super(message, cause);                    // keep the original exception as the cause
        }
    }

    // Instance fields
    private final Map<String, User> usersByEmail = new HashMap<>();

    // Constructor
    public OrderService() {
        usersByEmail.put("asha@example.com", new User("asha@example.com", 30, true, 7));
        usersByEmail.put("ravi@example.com", new User("ravi@example.com", 17, false, 1));
    }

    // Public methods
    public Optional<User> findByEmail(String email) {
        return Optional.ofNullable(usersByEmail.get(email));   // never return null
    }

    public String getDiscount(User user) {
        if (user == null) return "0%";                // guard clauses instead of nested ifs
        if (!user.premium()) return "0%";
        if (user.yearsActive() <= 5) return "0%";
        return "20%";
    }

    public boolean needsManualReview(User user, double amount) {
        return user.age() >= LEGAL_AGE && amount > HIGH_VALUE_THRESHOLD;   // no magic numbers
    }

    public int countLines(String text) {
        try (BufferedReader reader = new BufferedReader(new StringReader(text))) {   // closed automatically
            return (int) reader.lines().count();
        } catch (IOException e) {
            throw new OrderProcessingException("Could not read order text", e);
        }
    }

    public static void main(String[] args) {
        OrderService service = new OrderService();

        service.findByEmail("asha@example.com")
                .ifPresent(user -> System.out.println("Asha's discount: " + service.getDiscount(user)));

        String missing = service.findByEmail("nobody@example.com")
                .map(User::email)
                .orElse("not found");
        System.out.println("Lookup of unknown user: " + missing);

        User asha = service.findByEmail("asha@example.com").orElseThrow();
        System.out.println("Review 75,000 order? " + service.needsManualReview(asha, 75_000));
        System.out.println("Lines in order note: " + service.countLines("item 1\nitem 2\nitem 3"));
    }
}
