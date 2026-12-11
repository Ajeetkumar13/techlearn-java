import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * One runnable file showing the five features from the tutorial.
 * Tutorial: https://tech-learn.dev/java/introduction/java-features
 */
public class FeaturesDemo {

    // ── 2. Object-oriented: encapsulation, inheritance, polymorphism, abstraction ──
    static class BankAccount {
        private double balance;                       // encapsulation: hidden state

        void deposit(double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            balance += amount;
        }

        double getBalance() { return balance; }
    }

    static class SavingsAccount extends BankAccount { // inheritance: SavingsAccount IS-A BankAccount
        private final double interestRate;

        SavingsAccount(double interestRate) { this.interestRate = interestRate; }

        void addInterest() { deposit(getBalance() * interestRate); }
    }

    interface PaymentMethod {                          // abstraction: callers only see pay()
        String pay(double amount);
    }

    record Upi(String upiId) implements PaymentMethod {
        public String pay(double amount) { return "Paid " + amount + " via UPI to " + upiId; }
    }

    record Card(String last4) implements PaymentMethod {
        public String pay(double amount) { return "Paid " + amount + " with card ending " + last4; }
    }

    public static void main(String[] args) throws Exception {

        // ── 1. Platform independent: the same .class file reports whatever OS it runs on ──
        System.out.println("1. Running on " + System.getProperty("os.name")
                + " (" + System.getProperty("os.arch") + ")");

        // ── 2. Object-oriented ──
        SavingsAccount account = new SavingsAccount(0.05);
        account.deposit(1000);
        account.addInterest();
        System.out.println("2. Savings balance after interest: " + account.getBalance());

        List<PaymentMethod> methods = List.of(new Upi("ajeet@upi"), new Card("4417"));
        for (PaymentMethod m : methods) {
            System.out.println("   " + m.pay(250));   // polymorphism: same call, different behavior
        }

        // ── 3. Strongly typed: this line would not compile, so it is commented out ──
        // int age = "twenty-five";   // error: incompatible types: String cannot be converted to int
        int age = 25;
        System.out.println("3. age is an int: " + age);

        // ── 4. Robust: bad array access throws an exception instead of corrupting memory ──
        int[] scores = new int[3];
        try {
            scores[5] = 10;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("4. Caught safely: " + e.getMessage());
        }

        // ── 5. Multithreading built in: run tasks in parallel with the standard library ──
        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {
            List<Future<String>> results = pool.invokeAll(List.of(
                    () -> "task A on " + Thread.currentThread().getName(),
                    () -> "task B on " + Thread.currentThread().getName(),
                    () -> "task C on " + Thread.currentThread().getName()));
            System.out.println("5. Parallel results:");
            for (Future<String> r : results) {
                System.out.println("   " + r.get());
            }
        }
    }
}
