package org.example.design.stru.facade;

public class OrderFacade {

    private InventoryService inventory;
    private PaymentService payment;
    private ShippingService shipping;
    private NotificationService notification;

    public OrderFacade(){
        this.inventory = new InventoryService();
        this.payment = new PaymentService();
        this.shipping = new ShippingService();
        this.notification = new NotificationService();
    }


    public void placeOrder(String product,double amount)
    {

        System.out.println("\nPlacing order for " + product);

        if(inventory.checkStock(product))
        {
            if(payment.makePayment(product,amount))
            {
                shipping.shipProduct(product);
                notification.sendConfirmation(product);
                System.out.println("Order placed successfully");
            }
        }

    }
}
