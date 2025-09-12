package org.example.design.structural.decoratorPattern;

abstract  class ProductDecorator implements Product{

    protected Product product;

    public ProductDecorator(Product product) {
        this.product = product;
    }

    @Override
    public String getDescription() {
        return product.getDescription();
    }

    @Override
    public double getCost() {
        return product.getCost();
    }
}
