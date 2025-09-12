package org.example.design.StructuralDesign.Adapter;

public class BeforeAdapterDemo {
    public static void main(String[] args) {

        // Direct integration with third-party APIs

        // PayPal
        PayPalGateway paypal = new PayPalGateway();
        paypal.makePayment(250.0);

        // Stripe
        StripeGateway stripe = new StripeGateway();
        stripe.doPayment(499.0);

        // Razorpay
        RazorpayGateway razorpay = new RazorpayGateway();
        razorpay.processRazorpayPayment(999.0);

        // If tomorrow we add GPay → client must learn its new API 😓
    }


    }


