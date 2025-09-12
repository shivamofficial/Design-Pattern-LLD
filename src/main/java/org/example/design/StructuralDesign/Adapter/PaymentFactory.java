package org.example.design.StructuralDesign.Adapter;

public class PaymentFactory {

    public static PaymentProcessor getPaymentProcessor(String type)
    {
        return switch(type)
        {
            case "PayPal" -> new PayPalAdapter(new PayPalGateway());
           // case "Stripe" -> new StripeAdapter(new StripeGateway());
           // case "GPay"   -> new GPayAdapter(new GPayGateway());
            default -> throw new IllegalArgumentException("Unknown payment type");
        };
    }
}
