package org.example.design.behaviour.strategy;

public class PaymentContext {

    PaymentStrategy paymentStrategy;

    public void setStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void payBill(double amount)
    {
        paymentStrategy.pay(amount);

    }


}
