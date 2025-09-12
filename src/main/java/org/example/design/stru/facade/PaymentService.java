package org.example.design.stru.facade;

public class PaymentService {
    public boolean makePayment(String Product, double amount) {
        System.out.println("Processing payment of ₹" + amount + " for " + Product);
        return true;
    }
}
