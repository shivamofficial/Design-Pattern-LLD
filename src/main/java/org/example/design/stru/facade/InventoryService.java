package org.example.design.stru.facade;

public class InventoryService {
    public boolean checkStock(String Product) {
        System.out.println("Checking stock for " + Product);
        return true;
    }
}
