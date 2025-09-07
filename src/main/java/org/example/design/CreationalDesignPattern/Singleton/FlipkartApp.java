package org.example.design.CreationalDesignPattern.Singleton;

public class FlipkartApp {

    public static void main(String[] args) throws InterruptedException {

      Runnable task =()->{
          PaymentGateway gateway=PaymentGateway.getInstance();
          gateway.processPayment("PhonePay",900.00);

      };

      Thread user1=new Thread(task,"user1");
        Thread user2=new Thread(task,"user2");
        Thread user3=new Thread(task,"user3");


        user1.start();
        user2.start();
        user3.start();

        // Wait for all threads to finish
        user1.join();
        user2.join();
        user3.join();

        System.out.println("All users finished payments.");
    }
}


