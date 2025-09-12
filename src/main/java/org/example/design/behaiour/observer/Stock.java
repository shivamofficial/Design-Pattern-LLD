//package org.example.design.behaiour.observer;
//
//public class Stock {
//    private double price;
//    public void setPrice(double price) {
//        this.price = price;
//        // ❌ tightly coupled
//        sendEmail(price);
//        sendSMS(price);
//        sendPush(price);
//    }
//}
