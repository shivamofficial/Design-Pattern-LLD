package org.example.design.behaviour.strategy;

public class Test {
    public static void main(String[] args) {

        PaymentContext context=new PaymentContext();

        context.setStrategy(new UPIPayment());
        context.payBill(300.0);

        context.setStrategy(new CardPayment());
        context.payBill(1000);
    }
}


