package org.example.design.structural.decoratorPattern;

public class LaptopWithWarranty extends Laptop{
    @Override
    public String getDescription() {
        return super.getDescription()+ ", Extended Warranty";
    }

    @Override
    public double getCost() {
        return super.getCost()+1500;
    }
}

// If customer wants GiftWrap + Warranty + Personalization → new class needed ❌