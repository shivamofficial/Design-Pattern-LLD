package org.example.design.structural.decoratorPattern;

public class WarrantyDecorator extends ProductDecorator{
    public WarrantyDecorator(Product product) {
        super(product);
    }

    @Override
    public String getDescription() {
        return super.getDescription()+ ", Warranty Extended";
    }

    @Override
    public double getCost() {
        return super.getCost() + 1200.0;
    }
}
