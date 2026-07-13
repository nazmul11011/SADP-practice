package Structural_Design_Patterns.Adapter;

interface PaymentProcessor {
    void pay(double amount);
}

class Paypal {
    void sendPayment(double amount, String type) {
        System.out.println("Paid " + amount + " using PayPal" + type);
    }
}

class Stripe {
    void makeCharge(double amount) {
        System.out.println("Paid " + amount + " using Stripe");
    }
}

class PaypalAdapter implements PaymentProcessor {
    private Paypal paypal;

    public PaypalAdapter(Paypal paypal) {
        this.paypal = paypal;
    }

    @Override
    public void pay(double amount) {
        paypal.sendPayment(amount, "normal"); // adapting method
    }
}

class StripeAdapter implements PaymentProcessor {
    private Stripe stripe;

    public StripeAdapter(Stripe stripe) {
        this.stripe = stripe;
    }

    @Override
    public void pay(double amount) {
        stripe.makeCharge(amount); // adapting method
    }
}

public class Main {
    public static void main(String[] args) {
        PaymentProcessor paypal = new PaypalAdapter(new Paypal());
        PaymentProcessor stripe = new StripeAdapter(new Stripe());

        paypal.pay(100.0);
        stripe.pay(200.0);
    }
}
