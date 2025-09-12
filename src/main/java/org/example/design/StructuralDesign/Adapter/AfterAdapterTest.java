package org.example.design.StructuralDesign.Adapter;

public class AfterAdapterTest {
    public static void main(String[] args) {
        // Client now works with a single interface PaymentProcessor

        PaymentProcessor paypal=new PayPalAdapter(new PayPalGateway());
        paypal.pay(200.00);

//        PaymentProcessor stripeProcessor = new StripeAdapter(new StripeGateway());
//        stripeProcessor.pay(499.0);
//
//        PaymentProcessor razorpayProcessor = new RazorpayAdapter(new RazorpayGateway());
//        razorpayProcessor.pay(999.0);

        // Tomorrow if GPay or PhonePe comes → just add new adapter





    }
}
