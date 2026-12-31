package SOLID;
// 1. Abstraction (Interface) -> High-level policy ispe depend karegi
interface PaymentGateway {
    void pay(double amount);
}

// 2. Low-level modules -> Ye bhi ABSTRACTION pe depend (implement) kar rahe hain!
class RazorpayGateway implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " via Razorpay");
    }
}

class StripeGateway implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " via Stripe");
    }
}

// Testing ke liye Fake/Mock gateway bhi aasaani se ban sakta hai!
class MockPaymentGateway implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("[TEST] Mock payment of Rs." + amount + " succeeded");
    }
}

// 3. High-level module -> Sirf PaymentGateway interface ko jaanta hai
class CheckoutService {
    private final PaymentGateway paymentGateway;

    // Dependency bahar se inject ho rahi hai (Constructor Injection)
    public CheckoutService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void checkout(double amount) {
        System.out.println("Validating cart...");
        paymentGateway.pay(amount);
        System.out.println("Order placed!");
    }
}
public class DIP {
}
