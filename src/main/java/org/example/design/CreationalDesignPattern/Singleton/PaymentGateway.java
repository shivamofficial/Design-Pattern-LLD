package org.example.design.CreationalDesignPattern.Singleton;

public class PaymentGateway {

    // Volatile ensures visibility and prevents instruction reordering
    private static volatile PaymentGateway instance;

    // Private constructor prevents direct instantiation
    private PaymentGateway()
    {
        System.out.println("PaymentGateway constructor called: " + this);
    }
    // Double-Checked Locking Singleton

    public static PaymentGateway getInstance()
    {
        if(instance==null)
        {
            synchronized (PaymentGateway.class)
            {
                if(instance==null)
                {
                    instance=new PaymentGateway();
                }
            }
        }
        return instance;
    }

    public void processPayment(String method,double amount)
    {
        System.out.println(Thread.currentThread().getName() +
                " Processing " + method + " payment of ₹" + amount +
                " using instance: " + this);
    }

}
