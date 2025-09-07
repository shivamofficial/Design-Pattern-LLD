package org.example.design.create.builder;

import java.lang.constant.Constable;

public class Product {
    private int id;
    private String name;
    private double price;

    // optional fields
    private String description;
    private double discount;
    private double rating;
    private String seller;



    Product(ProductBuilder builder)
    {
        this.id = builder.id;
        this.name = builder.name;
        this.price = builder.price;
        this.description = builder.description;
        this.discount = builder.discount;
        this.rating =builder. rating;
        this.seller = builder.seller;
    }

    @Override
    public String toString() {
        return "Product [id=" + id +
                ", name=" + name +
                ", price=" + price +
                ", description=" + description +
                ", discount=" + discount +
                ", rating=" + rating +
                ", seller=" + seller + "]";
    }
}
