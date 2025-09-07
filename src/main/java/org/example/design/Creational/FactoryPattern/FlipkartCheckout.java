package org.example.design.Creational.FactoryPattern;

public class FlipkartCheckout {
    public static void main(String[] args) {

        // Payment type comes dynamically (e.g., from user input / DB / config)
        Payment p1 = PaymentFactory.getPaymentMethod("upi");
        p1.pay(1200);

        Payment p2 = PaymentFactory.getPaymentMethod("card");
        p2.pay(3000);

        Payment p3 = PaymentFactory.getPaymentMethod("phonepe");
        p3.pay(499);






    }
}
