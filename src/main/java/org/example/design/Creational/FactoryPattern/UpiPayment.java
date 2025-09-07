package org.example.design.Creational.FactoryPattern;

public class UpiPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI.");
    }
}
