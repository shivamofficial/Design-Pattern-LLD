package org.example.design.StructuralDesign.Adapter;

public class PayPalAdapter implements PaymentProcessor{

    PayPalGateway payPalGateway;

    public PayPalAdapter(PayPalGateway payPalGateway) {
        this.payPalGateway = payPalGateway;
    }

    @Override
    public void pay(double amount) {
     payPalGateway.makePayment(amount);
    }
}
