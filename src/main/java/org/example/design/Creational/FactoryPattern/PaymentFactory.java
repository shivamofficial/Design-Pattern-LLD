package org.example.design.Creational.FactoryPattern;

public class PaymentFactory {
    public static Payment getPaymentMethod(String type)
    {
        switch(type.toLowerCase())
        {
            case "upi":
                return new UpiPayment();
            case "card":
                return new CardPayment();
            case "netbanking":
                return new NetBankingPayment();
            default:
                throw new IllegalArgumentException("Invalid payment method: " + type);

        }
    }
}
