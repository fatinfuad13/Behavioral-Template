// Strategy Interface
interface PaymentStrategy {
    void pay(double amount);
}

// Concrete Strategy 1: Credit Card
class CreditCardPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using Credit Card.");
    }
}

// Concrete Strategy 2: BKash
class BKashPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using BKash.");
    }
}

// Concrete Strategy 3: Cryptocurrency (Bitcoin)
class CryptoPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using Bitcoin.");
    }
}

// Context Class
class PaymentContext {
    private PaymentStrategy strategy;

    // Allow switching strategy during runtime
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void processPayment(double amount) {
        if (strategy == null) {
            System.out.println("Please select a payment method first!");
            return;
        }
        strategy.pay(amount);
    }
}

// Main class (Client)
public class PaymentSystemDemo {
    public static void main(String[] args) {

        PaymentContext context = new PaymentContext();

        // Customer chooses Credit Card
        context.setPaymentStrategy(new CreditCardPayment());
        context.processPayment(1000);

        // Customer switches to BKash
        context.setPaymentStrategy(new BKashPayment());
        context.processPayment(500);

        // Customer switches to Crypto
        context.setPaymentStrategy(new CryptoPayment());
        context.processPayment(2000);
    }
}
