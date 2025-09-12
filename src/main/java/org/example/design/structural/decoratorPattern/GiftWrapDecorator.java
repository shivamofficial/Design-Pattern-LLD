package org.example.design.structural.decoratorPattern;

public class GiftWrapDecorator extends ProductDecorator{
    public GiftWrapDecorator(Product product) {
        super(product);
    }

    @Override
    public String getDescription() {
        return super.getDescription()+ ", Gift Wrapped";
    }

    @Override
    public double getCost() {
        return super.getCost() + 200.0;
    }
}
