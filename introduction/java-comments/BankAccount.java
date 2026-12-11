/**
 * Represents a bank account with basic deposit and withdrawal operations.
 *
 * <p>Generate HTML docs for this class with:
 * {@code javadoc -d docs BankAccount.java}</p>
 *
 * Tutorial: https://tech-learn.dev/java/introduction/java-comments
 *
 * @author Ajeet Kumar
 * @since 1.0
 */
public class BankAccount {

    /** The current balance. Never negative; withdrawals that would make it negative are rejected. */
    private double balance;

    /**
     * Deposits the specified amount into this account.
     *
     * @param amount the amount to deposit; must be greater than zero
     * @throws IllegalArgumentException if {@code amount} is zero or negative
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.balance += amount;
    }

    /**
     * Withdraws the specified amount from this account.
     *
     * @param amount the amount to withdraw; must not exceed the current balance
     * @throws IllegalStateException if the balance is too low
     */
    public void withdraw(double amount) {
        // Check before subtracting so the balance can never go negative,
        // even for a moment (another thread could read it in between).
        if (amount > balance) {
            throw new IllegalStateException("Insufficient funds");
        }
        this.balance -= amount;
    }

    /**
     * Returns the current balance of this account.
     *
     * @return the current balance, always &gt;= 0
     */
    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(500);
        account.withdraw(120);
        System.out.println("Balance: " + account.getBalance());

        /* Multi-line comment: the next call is expected to fail,
           to show the exception documented with @throws above. */
        try {
            account.withdraw(10_000);
        } catch (IllegalStateException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
