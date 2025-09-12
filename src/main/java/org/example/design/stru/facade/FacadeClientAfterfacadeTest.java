package org.example.design.stru.facade;

public class FacadeClientAfterfacadeTest {
    public static void main(String[] args) {
        OrderFacade orderFacade=new OrderFacade();
        orderFacade.placeOrder("Laptop",50000);
    }
}

