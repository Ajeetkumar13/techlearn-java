import java.util.ArrayList;
import java.util.List;

/**
 * Every naming convention from the tutorial in one compiling file.
 * Tutorial: https://tech-learn.dev/java/introduction/java-naming-conventions
 */
public class NamingConventions {                      // class: UpperCamelCase noun

    static final int MAX_RETRY_COUNT = 3;             // constant: UPPER_SNAKE_CASE
    static final String DEFAULT_CURRENCY = "USD";

    enum PaymentMethod { CREDIT_CARD, NET_BANKING, UPI }   // enum type: UpperCamelCase, values: UPPER_SNAKE_CASE

    interface Printable {                             // interface: adjective or noun
        String print();
    }

    static class Box<T> {                             // type parameter: single uppercase letter
        private final T value;
        Box(T value) { this.value = value; }
        T get() { return value; }
    }

    static class Customer implements Printable {
        private String customerName;                  // field: lowerCamelCase noun
        private boolean active;

        Customer(String customerName, boolean active) {
            this.customerName = customerName;
            this.active = active;
        }

        public String getCustomerName() { return customerName; }       // getter: get + FieldName
        public void setCustomerName(String customerName) { this.customerName = customerName; }
        public boolean isActive() { return active; }                    // boolean getter: is + FieldName

        @Override
        public String print() { return customerName + (active ? " (active)" : " (inactive)"); }
    }

    static double calculateTotal(List<Double> prices) {                // method: lowerCamelCase verb
        double totalAmount = 0;                                         // local variable: lowerCamelCase
        for (double price : prices) {
            totalAmount += price;
        }
        return totalAmount;
    }

    public static void main(String[] args) {
        List<Double> cartPrices = new ArrayList<>(List.of(199.0, 49.5, 20.0));
        Customer customer = new Customer("Asha", true);
        Box<PaymentMethod> paymentBox = new Box<>(PaymentMethod.UPI);

        System.out.println("Customer : " + customer.print());
        System.out.println("Total    : " + calculateTotal(cartPrices) + " " + DEFAULT_CURRENCY);
        System.out.println("Payment  : " + paymentBox.get());
        System.out.println("Retries  : " + MAX_RETRY_COUNT);
    }
}
