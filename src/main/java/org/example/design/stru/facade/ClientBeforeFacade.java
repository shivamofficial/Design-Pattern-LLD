package org.example.design.stru.facade;

public class ClientBeforeFacade {

    public static void main(String[] args) {

        // Client talking to multiple services directly ❌
        InventoryService inventory = new InventoryService();
        PaymentService payment = new PaymentService();
        ShippingService shipping = new ShippingService();
        NotificationService notification = new NotificationService();


        // Too many steps exposed to client
        if (inventory.checkStock("Laptop")) {
            if (payment.makePayment("Laptop", 50000)) {
                shipping.shipProduct("Laptop");
                notification.sendConfirmation("Laptop");
            }
        }
    }
}
