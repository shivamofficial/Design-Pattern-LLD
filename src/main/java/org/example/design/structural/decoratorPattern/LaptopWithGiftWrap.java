package org.example.design.structural.decoratorPattern;

public class LaptopWithGiftWrap extends Laptop{

    @Override
    public String getDescription() {
        return super.getDescription() + ", Gift Wrapped";
    }

    @Override
    public double getCost() {
        return super.getCost() + 200.0;
    }

}
