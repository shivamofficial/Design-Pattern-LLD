package org.example.design.Creational.FactoryPattern;

public class NetBankingPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using NetBanking.");




    }
}
