package org.example.design.StructuralDesign.Adapter;

public class EcommerceClient {
    public static void main(String[] args) {
        String selected = "GPay";  // assume user selected GPay from UI

        PaymentProcessor processor = PaymentFactory.getPaymentProcessor(selected);
        processor.pay(500);   // client still calls only .pay()

    }
}
